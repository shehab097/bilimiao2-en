@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.listener.v1

@pbandk.Export
public sealed class CardModuleType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.listener.v1.CardModuleType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "CardModuleType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object MODULE_INVALID : CardModuleType(0, "Module_invalid")
    public object MODULE_HEADER : CardModuleType(1, "Module_header")
    public object MODULE_ARCHIVE : CardModuleType(2, "Module_archive")
    public object MODULE_CBTN : CardModuleType(3, "Module_cbtn")
    public class UNRECOGNIZED(value: Int) : CardModuleType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.listener.v1.CardModuleType> {
        public val values: List<bilibili.app.listener.v1.CardModuleType> by lazy { listOf(MODULE_INVALID, MODULE_HEADER, MODULE_ARCHIVE, MODULE_CBTN) }
        override fun fromValue(value: Int): bilibili.app.listener.v1.CardModuleType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.listener.v1.CardModuleType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No CardModuleType with name: $name")
    }
}

@pbandk.Export
public sealed class ListOrder(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.listener.v1.ListOrder && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ListOrder.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NO_ORDER : ListOrder(0, "NO_ORDER")
    public object ORDER_NORMAL : ListOrder(1, "ORDER_NORMAL")
    public object ORDER_REVERSE : ListOrder(2, "ORDER_REVERSE")
    public object ORDER_RANDOM : ListOrder(3, "ORDER_RANDOM")
    public class UNRECOGNIZED(value: Int) : ListOrder(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.listener.v1.ListOrder> {
        public val values: List<bilibili.app.listener.v1.ListOrder> by lazy { listOf(NO_ORDER, ORDER_NORMAL, ORDER_REVERSE, ORDER_RANDOM) }
        override fun fromValue(value: Int): bilibili.app.listener.v1.ListOrder = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.listener.v1.ListOrder = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ListOrder with name: $name")
    }
}

@pbandk.Export
public sealed class ListSortField(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.listener.v1.ListSortField && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ListSortField.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NO_SORT : ListSortField(0, "NO_SORT")
    public object SORT_CTIME : ListSortField(1, "SORT_CTIME")
    public object SORT_VIEWCNT : ListSortField(2, "SORT_VIEWCNT")
    public object SORT_FAVCNT : ListSortField(3, "SORT_FAVCNT")
    public class UNRECOGNIZED(value: Int) : ListSortField(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.listener.v1.ListSortField> {
        public val values: List<bilibili.app.listener.v1.ListSortField> by lazy { listOf(NO_SORT, SORT_CTIME, SORT_VIEWCNT, SORT_FAVCNT) }
        override fun fromValue(value: Int): bilibili.app.listener.v1.ListSortField = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.listener.v1.ListSortField = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ListSortField with name: $name")
    }
}

@pbandk.Export
public sealed class PlaylistSource(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.listener.v1.PlaylistSource && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "PlaylistSource.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object DEFAULT : PlaylistSource(0, "DEFAULT")
    public object MEM_SPACE : PlaylistSource(1, "MEM_SPACE")
    public object AUDIO_COLLECTION : PlaylistSource(2, "AUDIO_COLLECTION")
    public object AUDIO_CARD : PlaylistSource(3, "AUDIO_CARD")
    public object USER_FAVOURITE : PlaylistSource(4, "USER_FAVOURITE")
    public object UP_ARCHIVE : PlaylistSource(5, "UP_ARCHIVE")
    public object AUDIO_CACHE : PlaylistSource(6, "AUDIO_CACHE")
    public object PICK_CARD : PlaylistSource(7, "PICK_CARD")
    public object MEDIA_LIST : PlaylistSource(8, "MEDIA_LIST")
    public class UNRECOGNIZED(value: Int) : PlaylistSource(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.listener.v1.PlaylistSource> {
        public val values: List<bilibili.app.listener.v1.PlaylistSource> by lazy { listOf(DEFAULT, MEM_SPACE, AUDIO_COLLECTION, AUDIO_CARD, USER_FAVOURITE, UP_ARCHIVE, AUDIO_CACHE, PICK_CARD, MEDIA_LIST) }
        override fun fromValue(value: Int): bilibili.app.listener.v1.PlaylistSource = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.listener.v1.PlaylistSource = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No PlaylistSource with name: $name")
    }
}

@pbandk.Export
public sealed class TopCardType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.listener.v1.TopCardType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "TopCardType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNSPECIFIED : TopCardType(0, "UNSPECIFIED")
    public object LISTEN_HISTORY : TopCardType(1, "LISTEN_HISTORY")
    public object FAVORITE_FOLDER : TopCardType(2, "FAVORITE_FOLDER")
    public object UP_RECALL : TopCardType(3, "UP_RECALL")
    public object PICK_TODAY : TopCardType(4, "PICK_TODAY")
    public class UNRECOGNIZED(value: Int) : TopCardType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.listener.v1.TopCardType> {
        public val values: List<bilibili.app.listener.v1.TopCardType> by lazy { listOf(UNSPECIFIED, LISTEN_HISTORY, FAVORITE_FOLDER, UP_RECALL, PICK_TODAY) }
        override fun fromValue(value: Int): bilibili.app.listener.v1.TopCardType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.listener.v1.TopCardType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No TopCardType with name: $name")
    }
}

@pbandk.Export
public data class Author(
    val mid: Long = 0L,
    val name: String = "",
    val avatar: String = "",
    val relation: bilibili.app.listener.v1.FollowRelation? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.Author = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.Author> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.Author> {
        public val defaultInstance: bilibili.app.listener.v1.Author by lazy { bilibili.app.listener.v1.Author() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.Author = bilibili.app.listener.v1.Author.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.Author> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.Author",
            messageClass = bilibili.app.listener.v1.Author::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.listener.v1.Author::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.listener.v1.Author::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "avatar",
                        value = bilibili.app.listener.v1.Author::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FollowRelation.Companion),
                        jsonName = "relation",
                        value = bilibili.app.listener.v1.Author::relation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BKArcDetailsReq(
    val items: List<bilibili.app.listener.v1.PlayItem> = emptyList(),
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.BKArcDetailsReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.BKArcDetailsReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.BKArcDetailsReq> {
        public val defaultInstance: bilibili.app.listener.v1.BKArcDetailsReq by lazy { bilibili.app.listener.v1.BKArcDetailsReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.BKArcDetailsReq = bilibili.app.listener.v1.BKArcDetailsReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.BKArcDetailsReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.BKArcDetailsReq",
            messageClass = bilibili.app.listener.v1.BKArcDetailsReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.PlayItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion)),
                        jsonName = "items",
                        value = bilibili.app.listener.v1.BKArcDetailsReq::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playerArgs",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.listener.v1.BKArcDetailsReq::playerArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BKArcDetailsResp(
    val list: List<bilibili.app.listener.v1.DetailItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.BKArcDetailsResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.BKArcDetailsResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.BKArcDetailsResp> {
        public val defaultInstance: bilibili.app.listener.v1.BKArcDetailsResp by lazy { bilibili.app.listener.v1.BKArcDetailsResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.BKArcDetailsResp = bilibili.app.listener.v1.BKArcDetailsResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.BKArcDetailsResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.BKArcDetailsResp",
            messageClass = bilibili.app.listener.v1.BKArcDetailsResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.DetailItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.DetailItem.Companion)),
                        jsonName = "list",
                        value = bilibili.app.listener.v1.BKArcDetailsResp::list
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BKArchive(
    val oid: Long = 0L,
    val title: String = "",
    val cover: String = "",
    val desc: String = "",
    val duration: Long = 0L,
    val rid: Int = 0,
    val rname: String = "",
    val publish: Long = 0L,
    val displayedOid: String = "",
    val copyright: Int = 0,
    val rights: bilibili.app.listener.v1.BKArcRights? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.BKArchive = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.BKArchive> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.BKArchive> {
        public val defaultInstance: bilibili.app.listener.v1.BKArchive by lazy { bilibili.app.listener.v1.BKArchive() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.BKArchive = bilibili.app.listener.v1.BKArchive.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.BKArchive> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.BKArchive",
            messageClass = bilibili.app.listener.v1.BKArchive::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.app.listener.v1.BKArchive::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.listener.v1.BKArchive::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.listener.v1.BKArchive::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.listener.v1.BKArchive::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.listener.v1.BKArchive::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rid",
                        value = bilibili.app.listener.v1.BKArchive::rid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rname",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rname",
                        value = bilibili.app.listener.v1.BKArchive::rname
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "publish",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "publish",
                        value = bilibili.app.listener.v1.BKArchive::publish
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "displayed_oid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "displayedOid",
                        value = bilibili.app.listener.v1.BKArchive::displayedOid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "copyright",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "copyright",
                        value = bilibili.app.listener.v1.BKArchive::copyright
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rights",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.BKArcRights.Companion),
                        jsonName = "rights",
                        value = bilibili.app.listener.v1.BKArchive::rights
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BKArcPart(
    val oid: Long = 0L,
    val subId: Long = 0L,
    val title: String = "",
    val duration: Long = 0L,
    val page: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.BKArcPart = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.BKArcPart> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.BKArcPart> {
        public val defaultInstance: bilibili.app.listener.v1.BKArcPart by lazy { bilibili.app.listener.v1.BKArcPart() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.BKArcPart = bilibili.app.listener.v1.BKArcPart.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.BKArcPart> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.BKArcPart",
            messageClass = bilibili.app.listener.v1.BKArcPart::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.app.listener.v1.BKArcPart::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "subId",
                        value = bilibili.app.listener.v1.BKArcPart::subId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.listener.v1.BKArcPart::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.listener.v1.BKArcPart::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "page",
                        value = bilibili.app.listener.v1.BKArcPart::page
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BKArcRights(
    val noReprint: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.BKArcRights = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.BKArcRights> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.BKArcRights> {
        public val defaultInstance: bilibili.app.listener.v1.BKArcRights by lazy { bilibili.app.listener.v1.BKArcRights() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.BKArcRights = bilibili.app.listener.v1.BKArcRights.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.BKArcRights> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.BKArcRights",
            messageClass = bilibili.app.listener.v1.BKArcRights::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "no_reprint",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "noReprint",
                        value = bilibili.app.listener.v1.BKArcRights::noReprint
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BKStat(
    val like: Int = 0,
    val coin: Int = 0,
    val favourite: Int = 0,
    val reply: Int = 0,
    val share: Int = 0,
    val view: Int = 0,
    val hasLike: Boolean = false,
    val hasCoin: Boolean = false,
    val hasFav: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.BKStat = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.BKStat> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.BKStat> {
        public val defaultInstance: bilibili.app.listener.v1.BKStat by lazy { bilibili.app.listener.v1.BKStat() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.BKStat = bilibili.app.listener.v1.BKStat.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.BKStat> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.BKStat",
            messageClass = bilibili.app.listener.v1.BKStat::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "like",
                        value = bilibili.app.listener.v1.BKStat::like
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coin",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coin",
                        value = bilibili.app.listener.v1.BKStat::coin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "favourite",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "favourite",
                        value = bilibili.app.listener.v1.BKStat::favourite
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reply",
                        value = bilibili.app.listener.v1.BKStat::reply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "share",
                        value = bilibili.app.listener.v1.BKStat::share
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "view",
                        value = bilibili.app.listener.v1.BKStat::view
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_like",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasLike",
                        value = bilibili.app.listener.v1.BKStat::hasLike
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_coin",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasCoin",
                        value = bilibili.app.listener.v1.BKStat::hasCoin
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_fav",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasFav",
                        value = bilibili.app.listener.v1.BKStat::hasFav
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardModule(
    val moduleType: Int = 0,
    val module: Module<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Module<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class ModuleHeader(moduleHeader: bilibili.app.listener.v1.PkcmHeader) : Module<bilibili.app.listener.v1.PkcmHeader>(moduleHeader)
        public class ModuleArchive(moduleArchive: bilibili.app.listener.v1.PkcmArchive) : Module<bilibili.app.listener.v1.PkcmArchive>(moduleArchive)
        public class ModuleCbtn(moduleCbtn: bilibili.app.listener.v1.PkcmCenterButton) : Module<bilibili.app.listener.v1.PkcmCenterButton>(moduleCbtn)
    }

    val moduleHeader: bilibili.app.listener.v1.PkcmHeader?
        get() = (module as? Module.ModuleHeader)?.value
    val moduleArchive: bilibili.app.listener.v1.PkcmArchive?
        get() = (module as? Module.ModuleArchive)?.value
    val moduleCbtn: bilibili.app.listener.v1.PkcmCenterButton?
        get() = (module as? Module.ModuleCbtn)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.CardModule = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.CardModule> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.CardModule> {
        public val defaultInstance: bilibili.app.listener.v1.CardModule by lazy { bilibili.app.listener.v1.CardModule() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.CardModule = bilibili.app.listener.v1.CardModule.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.CardModule> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.CardModule",
            messageClass = bilibili.app.listener.v1.CardModule::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "moduleType",
                        value = bilibili.app.listener.v1.CardModule::moduleType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_header",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PkcmHeader.Companion),
                        oneofMember = true,
                        jsonName = "moduleHeader",
                        value = bilibili.app.listener.v1.CardModule::moduleHeader
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_archive",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PkcmArchive.Companion),
                        oneofMember = true,
                        jsonName = "moduleArchive",
                        value = bilibili.app.listener.v1.CardModule::moduleArchive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "module_cbtn",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PkcmCenterButton.Companion),
                        oneofMember = true,
                        jsonName = "moduleCbtn",
                        value = bilibili.app.listener.v1.CardModule::moduleCbtn
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ClickReq(
    val sid: Long = 0L,
    val action: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.ClickReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.ClickReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.ClickReq> {
        public val defaultInstance: bilibili.app.listener.v1.ClickReq by lazy { bilibili.app.listener.v1.ClickReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.ClickReq = bilibili.app.listener.v1.ClickReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.ClickReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.ClickReq",
            messageClass = bilibili.app.listener.v1.ClickReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "sid",
                        value = bilibili.app.listener.v1.ClickReq::sid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "action",
                        value = bilibili.app.listener.v1.ClickReq::action
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ClickResp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.ClickResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.ClickResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.ClickResp> {
        public val defaultInstance: bilibili.app.listener.v1.ClickResp by lazy { bilibili.app.listener.v1.ClickResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.ClickResp = bilibili.app.listener.v1.ClickResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.ClickResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.ClickResp",
            messageClass = bilibili.app.listener.v1.ClickResp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class CoinAddReq(
    val item: bilibili.app.listener.v1.PlayItem? = null,
    val num: Int = 0,
    val thumbUp: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.CoinAddReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.CoinAddReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.CoinAddReq> {
        public val defaultInstance: bilibili.app.listener.v1.CoinAddReq by lazy { bilibili.app.listener.v1.CoinAddReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.CoinAddReq = bilibili.app.listener.v1.CoinAddReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.CoinAddReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.CoinAddReq",
            messageClass = bilibili.app.listener.v1.CoinAddReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.CoinAddReq::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "num",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "num",
                        value = bilibili.app.listener.v1.CoinAddReq::num
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "thumb_up",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "thumbUp",
                        value = bilibili.app.listener.v1.CoinAddReq::thumbUp
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CoinAddResp(
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.CoinAddResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.CoinAddResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.CoinAddResp> {
        public val defaultInstance: bilibili.app.listener.v1.CoinAddResp by lazy { bilibili.app.listener.v1.CoinAddResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.CoinAddResp = bilibili.app.listener.v1.CoinAddResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.CoinAddResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.CoinAddResp",
            messageClass = bilibili.app.listener.v1.CoinAddResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.CoinAddResp::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DashItem(
    val id: Int = 0,
    val baseUrl: String = "",
    val backupUrl: List<String> = emptyList(),
    val bandwidth: Int = 0,
    val mimeType: String = "",
    val codecs: String = "",
    val segmentBase: bilibili.app.listener.v1.DashSegmentBase? = null,
    val codecid: Int = 0,
    val md5: String = "",
    val size: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.DashItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.DashItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.DashItem> {
        public val defaultInstance: bilibili.app.listener.v1.DashItem by lazy { bilibili.app.listener.v1.DashItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.DashItem = bilibili.app.listener.v1.DashItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.DashItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.DashItem",
            messageClass = bilibili.app.listener.v1.DashItem::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "id",
                        value = bilibili.app.listener.v1.DashItem::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "base_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "baseUrl",
                        value = bilibili.app.listener.v1.DashItem::baseUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "backup_url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "backupUrl",
                        value = bilibili.app.listener.v1.DashItem::backupUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bandwidth",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bandwidth",
                        value = bilibili.app.listener.v1.DashItem::bandwidth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mime_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mimeType",
                        value = bilibili.app.listener.v1.DashItem::mimeType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "codecs",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "codecs",
                        value = bilibili.app.listener.v1.DashItem::codecs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "segment_base",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.DashSegmentBase.Companion),
                        jsonName = "segmentBase",
                        value = bilibili.app.listener.v1.DashItem::segmentBase
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "codecid",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "codecid",
                        value = bilibili.app.listener.v1.DashItem::codecid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "md5",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "md5",
                        value = bilibili.app.listener.v1.DashItem::md5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "size",
                        value = bilibili.app.listener.v1.DashItem::size
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DashSegmentBase(
    val initialization: String = "",
    val indexRange: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.DashSegmentBase = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.DashSegmentBase> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.DashSegmentBase> {
        public val defaultInstance: bilibili.app.listener.v1.DashSegmentBase by lazy { bilibili.app.listener.v1.DashSegmentBase() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.DashSegmentBase = bilibili.app.listener.v1.DashSegmentBase.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.DashSegmentBase> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.DashSegmentBase",
            messageClass = bilibili.app.listener.v1.DashSegmentBase::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "initialization",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "initialization",
                        value = bilibili.app.listener.v1.DashSegmentBase::initialization
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "index_range",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "indexRange",
                        value = bilibili.app.listener.v1.DashSegmentBase::indexRange
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DetailItem(
    val item: bilibili.app.listener.v1.PlayItem? = null,
    val arc: bilibili.app.listener.v1.BKArchive? = null,
    val parts: List<bilibili.app.listener.v1.BKArcPart> = emptyList(),
    val owner: bilibili.app.listener.v1.Author? = null,
    val stat: bilibili.app.listener.v1.BKStat? = null,
    val lastPart: Long = 0L,
    val progress: Long = 0L,
    val playable: Int = 0,
    val message: String = "",
    val playerInfo: Map<Long, bilibili.app.listener.v1.PlayInfo?> = emptyMap(),
    val associatedItem: bilibili.app.listener.v1.PlayItem? = null,
    val lastPlayTime: Long = 0L,
    val historyTag: String = "",
    val deviceType: bilibili.app.interfaces.v1.DeviceType? = null,
    val ugcSeasonInfo: bilibili.app.listener.v1.FavFolder? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.DetailItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.DetailItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.DetailItem> {
        public val defaultInstance: bilibili.app.listener.v1.DetailItem by lazy { bilibili.app.listener.v1.DetailItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.DetailItem = bilibili.app.listener.v1.DetailItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.DetailItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.DetailItem",
            messageClass = bilibili.app.listener.v1.DetailItem::class,
            messageCompanion = this,
            fields = buildList(15) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.DetailItem::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.BKArchive.Companion),
                        jsonName = "arc",
                        value = bilibili.app.listener.v1.DetailItem::arc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "parts",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.BKArcPart>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.BKArcPart.Companion)),
                        jsonName = "parts",
                        value = bilibili.app.listener.v1.DetailItem::parts
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "owner",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.Author.Companion),
                        jsonName = "owner",
                        value = bilibili.app.listener.v1.DetailItem::owner
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.BKStat.Companion),
                        jsonName = "stat",
                        value = bilibili.app.listener.v1.DetailItem::stat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_part",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "lastPart",
                        value = bilibili.app.listener.v1.DetailItem::lastPart
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "progress",
                        value = bilibili.app.listener.v1.DetailItem::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playable",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playable",
                        value = bilibili.app.listener.v1.DetailItem::playable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.DetailItem::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_info",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Map<Long, bilibili.app.listener.v1.PlayInfo?>(keyType = pbandk.FieldDescriptor.Type.Primitive.Int64(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayInfo.Companion)),
                        jsonName = "playerInfo",
                        value = bilibili.app.listener.v1.DetailItem::playerInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "associated_item",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "associatedItem",
                        value = bilibili.app.listener.v1.DetailItem::associatedItem
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_play_time",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "lastPlayTime",
                        value = bilibili.app.listener.v1.DetailItem::lastPlayTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "history_tag",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "historyTag",
                        value = bilibili.app.listener.v1.DetailItem::historyTag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "device_type",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.DeviceType.Companion),
                        jsonName = "deviceType",
                        value = bilibili.app.listener.v1.DetailItem::deviceType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc_season_info",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavFolder.Companion),
                        jsonName = "ugcSeasonInfo",
                        value = bilibili.app.listener.v1.DetailItem::ugcSeasonInfo
                    )
                )
            }
        )
    }

    public data class PlayerInfoEntry(
        override val key: Long = 0L,
        override val value: bilibili.app.listener.v1.PlayInfo? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<Long, bilibili.app.listener.v1.PlayInfo?> {
        override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.DetailItem.PlayerInfoEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.DetailItem.PlayerInfoEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.DetailItem.PlayerInfoEntry> {
            public val defaultInstance: bilibili.app.listener.v1.DetailItem.PlayerInfoEntry by lazy { bilibili.app.listener.v1.DetailItem.PlayerInfoEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.DetailItem.PlayerInfoEntry = bilibili.app.listener.v1.DetailItem.PlayerInfoEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.DetailItem.PlayerInfoEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.app.listener.v1.DetailItem.PlayerInfoEntry",
                messageClass = bilibili.app.listener.v1.DetailItem.PlayerInfoEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "key",
                            value = bilibili.app.listener.v1.DetailItem.PlayerInfoEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayInfo.Companion),
                            jsonName = "value",
                            value = bilibili.app.listener.v1.DetailItem.PlayerInfoEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class EventReq(
    val eventType: Int = 0,
    val item: bilibili.app.listener.v1.PlayItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.EventReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.EventReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.EventReq> {
        public val defaultInstance: bilibili.app.listener.v1.EventReq by lazy { bilibili.app.listener.v1.EventReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.EventReq = bilibili.app.listener.v1.EventReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.EventReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.EventReq",
            messageClass = bilibili.app.listener.v1.EventReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "eventType",
                        value = bilibili.app.listener.v1.EventReq::eventType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.EventReq::item
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class EventResp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.EventResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.EventResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.EventResp> {
        public val defaultInstance: bilibili.app.listener.v1.EventResp by lazy { bilibili.app.listener.v1.EventResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.EventResp = bilibili.app.listener.v1.EventResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.EventResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.EventResp",
            messageClass = bilibili.app.listener.v1.EventResp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class EventTracking(
    val operator: String = "",
    val batch: String = "",
    val trackId: String = "",
    val entityType: String = "",
    val entityId: String = "",
    val trackJson: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.EventTracking = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.EventTracking> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.EventTracking> {
        public val defaultInstance: bilibili.app.listener.v1.EventTracking by lazy { bilibili.app.listener.v1.EventTracking() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.EventTracking = bilibili.app.listener.v1.EventTracking.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.EventTracking> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.EventTracking",
            messageClass = bilibili.app.listener.v1.EventTracking::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "operator",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "operator",
                        value = bilibili.app.listener.v1.EventTracking::operator
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "batch",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "batch",
                        value = bilibili.app.listener.v1.EventTracking::batch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "track_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackId",
                        value = bilibili.app.listener.v1.EventTracking::trackId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "entity_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "entityType",
                        value = bilibili.app.listener.v1.EventTracking::entityType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "entity_id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "entityId",
                        value = bilibili.app.listener.v1.EventTracking::entityId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "track_json",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackJson",
                        value = bilibili.app.listener.v1.EventTracking::trackJson
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavFolder(
    val fid: Long = 0L,
    val folderType: Int = 0,
    val owner: bilibili.app.listener.v1.FavFolderAuthor? = null,
    val name: String = "",
    val cover: String = "",
    val desc: String = "",
    val count: Int = 0,
    val attr: Int = 0,
    val state: Int = 0,
    val favored: Int = 0,
    val ctime: Long = 0L,
    val mtime: Long = 0L,
    val statFavCnt: Int = 0,
    val statShareCnt: Int = 0,
    val statLikeCnt: Int = 0,
    val statPlayCnt: Int = 0,
    val statReplyCnt: Int = 0,
    val favState: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavFolder = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolder> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavFolder> {
        public val defaultInstance: bilibili.app.listener.v1.FavFolder by lazy { bilibili.app.listener.v1.FavFolder() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavFolder = bilibili.app.listener.v1.FavFolder.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolder> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavFolder",
            messageClass = bilibili.app.listener.v1.FavFolder::class,
            messageCompanion = this,
            fields = buildList(18) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fid",
                        value = bilibili.app.listener.v1.FavFolder::fid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "folderType",
                        value = bilibili.app.listener.v1.FavFolder::folderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "owner",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavFolderAuthor.Companion),
                        jsonName = "owner",
                        value = bilibili.app.listener.v1.FavFolder::owner
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.listener.v1.FavFolder::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.listener.v1.FavFolder::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.listener.v1.FavFolder::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "count",
                        value = bilibili.app.listener.v1.FavFolder::count
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attr",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "attr",
                        value = bilibili.app.listener.v1.FavFolder::attr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.app.listener.v1.FavFolder::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "favored",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "favored",
                        value = bilibili.app.listener.v1.FavFolder::favored
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ctime",
                        value = bilibili.app.listener.v1.FavFolder::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mtime",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mtime",
                        value = bilibili.app.listener.v1.FavFolder::mtime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat_fav_cnt",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "statFavCnt",
                        value = bilibili.app.listener.v1.FavFolder::statFavCnt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat_share_cnt",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "statShareCnt",
                        value = bilibili.app.listener.v1.FavFolder::statShareCnt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat_like_cnt",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "statLikeCnt",
                        value = bilibili.app.listener.v1.FavFolder::statLikeCnt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat_Play_cnt",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "statPlayCnt",
                        value = bilibili.app.listener.v1.FavFolder::statPlayCnt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat_reply_cnt",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "statReplyCnt",
                        value = bilibili.app.listener.v1.FavFolder::statReplyCnt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav_state",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "favState",
                        value = bilibili.app.listener.v1.FavFolder::favState
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavFolderAction(
    val fid: Long = 0L,
    val folderType: Int = 0,
    val action: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavFolderAction = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderAction> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavFolderAction> {
        public val defaultInstance: bilibili.app.listener.v1.FavFolderAction by lazy { bilibili.app.listener.v1.FavFolderAction() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavFolderAction = bilibili.app.listener.v1.FavFolderAction.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderAction> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavFolderAction",
            messageClass = bilibili.app.listener.v1.FavFolderAction::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fid",
                        value = bilibili.app.listener.v1.FavFolderAction::fid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "folderType",
                        value = bilibili.app.listener.v1.FavFolderAction::folderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "action",
                        value = bilibili.app.listener.v1.FavFolderAction::action
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavFolderAuthor(
    val mid: Long = 0L,
    val name: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavFolderAuthor = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderAuthor> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavFolderAuthor> {
        public val defaultInstance: bilibili.app.listener.v1.FavFolderAuthor by lazy { bilibili.app.listener.v1.FavFolderAuthor() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavFolderAuthor = bilibili.app.listener.v1.FavFolderAuthor.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderAuthor> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavFolderAuthor",
            messageClass = bilibili.app.listener.v1.FavFolderAuthor::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.listener.v1.FavFolderAuthor::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.listener.v1.FavFolderAuthor::name
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavFolderCreateReq(
    val name: String = "",
    val desc: String = "",
    val public: Int = 0,
    val folderType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavFolderCreateReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderCreateReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavFolderCreateReq> {
        public val defaultInstance: bilibili.app.listener.v1.FavFolderCreateReq by lazy { bilibili.app.listener.v1.FavFolderCreateReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavFolderCreateReq = bilibili.app.listener.v1.FavFolderCreateReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderCreateReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavFolderCreateReq",
            messageClass = bilibili.app.listener.v1.FavFolderCreateReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.listener.v1.FavFolderCreateReq::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.listener.v1.FavFolderCreateReq::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "public",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "public",
                        value = bilibili.app.listener.v1.FavFolderCreateReq::public
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "folderType",
                        value = bilibili.app.listener.v1.FavFolderCreateReq::folderType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavFolderCreateResp(
    val fid: Long = 0L,
    val folderType: Int = 0,
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavFolderCreateResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderCreateResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavFolderCreateResp> {
        public val defaultInstance: bilibili.app.listener.v1.FavFolderCreateResp by lazy { bilibili.app.listener.v1.FavFolderCreateResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavFolderCreateResp = bilibili.app.listener.v1.FavFolderCreateResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderCreateResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavFolderCreateResp",
            messageClass = bilibili.app.listener.v1.FavFolderCreateResp::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fid",
                        value = bilibili.app.listener.v1.FavFolderCreateResp::fid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "folderType",
                        value = bilibili.app.listener.v1.FavFolderCreateResp::folderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.FavFolderCreateResp::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavFolderDeleteReq(
    val fid: Long = 0L,
    val folderType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavFolderDeleteReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderDeleteReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavFolderDeleteReq> {
        public val defaultInstance: bilibili.app.listener.v1.FavFolderDeleteReq by lazy { bilibili.app.listener.v1.FavFolderDeleteReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavFolderDeleteReq = bilibili.app.listener.v1.FavFolderDeleteReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderDeleteReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavFolderDeleteReq",
            messageClass = bilibili.app.listener.v1.FavFolderDeleteReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fid",
                        value = bilibili.app.listener.v1.FavFolderDeleteReq::fid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "folderType",
                        value = bilibili.app.listener.v1.FavFolderDeleteReq::folderType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavFolderDeleteResp(
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavFolderDeleteResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderDeleteResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavFolderDeleteResp> {
        public val defaultInstance: bilibili.app.listener.v1.FavFolderDeleteResp by lazy { bilibili.app.listener.v1.FavFolderDeleteResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavFolderDeleteResp = bilibili.app.listener.v1.FavFolderDeleteResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderDeleteResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavFolderDeleteResp",
            messageClass = bilibili.app.listener.v1.FavFolderDeleteResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.FavFolderDeleteResp::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavFolderDetailReq(
    val fid: Long = 0L,
    val folderType: Int = 0,
    val favMid: Long = 0L,
    val lastItem: bilibili.app.listener.v1.FavItem? = null,
    val pageSize: Int = 0,
    val needFolderInfo: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavFolderDetailReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderDetailReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavFolderDetailReq> {
        public val defaultInstance: bilibili.app.listener.v1.FavFolderDetailReq by lazy { bilibili.app.listener.v1.FavFolderDetailReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavFolderDetailReq = bilibili.app.listener.v1.FavFolderDetailReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderDetailReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavFolderDetailReq",
            messageClass = bilibili.app.listener.v1.FavFolderDetailReq::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fid",
                        value = bilibili.app.listener.v1.FavFolderDetailReq::fid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "folderType",
                        value = bilibili.app.listener.v1.FavFolderDetailReq::folderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav_mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "favMid",
                        value = bilibili.app.listener.v1.FavFolderDetailReq::favMid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_item",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavItem.Companion),
                        jsonName = "lastItem",
                        value = bilibili.app.listener.v1.FavFolderDetailReq::lastItem
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_size",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pageSize",
                        value = bilibili.app.listener.v1.FavFolderDetailReq::pageSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "need_folder_info",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "needFolderInfo",
                        value = bilibili.app.listener.v1.FavFolderDetailReq::needFolderInfo
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavFolderDetailResp(
    val total: Int = 0,
    val reachEnd: Boolean = false,
    val list: List<bilibili.app.listener.v1.FavItemDetail> = emptyList(),
    val folderInfo: bilibili.app.listener.v1.FavFolder? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavFolderDetailResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderDetailResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavFolderDetailResp> {
        public val defaultInstance: bilibili.app.listener.v1.FavFolderDetailResp by lazy { bilibili.app.listener.v1.FavFolderDetailResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavFolderDetailResp = bilibili.app.listener.v1.FavFolderDetailResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderDetailResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavFolderDetailResp",
            messageClass = bilibili.app.listener.v1.FavFolderDetailResp::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "total",
                        value = bilibili.app.listener.v1.FavFolderDetailResp::total
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reach_end",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "reachEnd",
                        value = bilibili.app.listener.v1.FavFolderDetailResp::reachEnd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.FavItemDetail>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavItemDetail.Companion)),
                        jsonName = "list",
                        value = bilibili.app.listener.v1.FavFolderDetailResp::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder_info",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavFolder.Companion),
                        jsonName = "folderInfo",
                        value = bilibili.app.listener.v1.FavFolderDetailResp::folderInfo
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavFolderListReq(
    val folderTypes: List<Int> = emptyList(),
    val item: bilibili.app.listener.v1.PlayItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavFolderListReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderListReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavFolderListReq> {
        public val defaultInstance: bilibili.app.listener.v1.FavFolderListReq by lazy { bilibili.app.listener.v1.FavFolderListReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavFolderListReq = bilibili.app.listener.v1.FavFolderListReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderListReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavFolderListReq",
            messageClass = bilibili.app.listener.v1.FavFolderListReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder_types",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<Int>(valueType = pbandk.FieldDescriptor.Type.Primitive.Int32(), packed = true),
                        jsonName = "folderTypes",
                        value = bilibili.app.listener.v1.FavFolderListReq::folderTypes
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.FavFolderListReq::item
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavFolderListResp(
    val list: List<bilibili.app.listener.v1.FavFolder> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavFolderListResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderListResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavFolderListResp> {
        public val defaultInstance: bilibili.app.listener.v1.FavFolderListResp by lazy { bilibili.app.listener.v1.FavFolderListResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavFolderListResp = bilibili.app.listener.v1.FavFolderListResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderListResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavFolderListResp",
            messageClass = bilibili.app.listener.v1.FavFolderListResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.FavFolder>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavFolder.Companion)),
                        jsonName = "list",
                        value = bilibili.app.listener.v1.FavFolderListResp::list
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavFolderMeta(
    val fid: Long = 0L,
    val folderType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavFolderMeta = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderMeta> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavFolderMeta> {
        public val defaultInstance: bilibili.app.listener.v1.FavFolderMeta by lazy { bilibili.app.listener.v1.FavFolderMeta() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavFolderMeta = bilibili.app.listener.v1.FavFolderMeta.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavFolderMeta> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavFolderMeta",
            messageClass = bilibili.app.listener.v1.FavFolderMeta::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fid",
                        value = bilibili.app.listener.v1.FavFolderMeta::fid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "folderType",
                        value = bilibili.app.listener.v1.FavFolderMeta::folderType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavItem(
    val itemType: Int = 0,
    val oid: Long = 0L,
    val fid: Long = 0L,
    val mid: Long = 0L,
    val mtime: Long = 0L,
    val ctime: Long = 0L,
    val et: bilibili.app.listener.v1.EventTracking? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavItem> {
        public val defaultInstance: bilibili.app.listener.v1.FavItem by lazy { bilibili.app.listener.v1.FavItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavItem = bilibili.app.listener.v1.FavItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavItem",
            messageClass = bilibili.app.listener.v1.FavItem::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "itemType",
                        value = bilibili.app.listener.v1.FavItem::itemType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.app.listener.v1.FavItem::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fid",
                        value = bilibili.app.listener.v1.FavItem::fid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.listener.v1.FavItem::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mtime",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mtime",
                        value = bilibili.app.listener.v1.FavItem::mtime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ctime",
                        value = bilibili.app.listener.v1.FavItem::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "et",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.EventTracking.Companion),
                        jsonName = "et",
                        value = bilibili.app.listener.v1.FavItem::et
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavItemAddReq(
    val fid: Long = 0L,
    val folderType: Int = 0,
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Play(play: bilibili.app.listener.v1.PlayItem) : Item<bilibili.app.listener.v1.PlayItem>(play)
        public class Fav(fav: bilibili.app.listener.v1.FavItem) : Item<bilibili.app.listener.v1.FavItem>(fav)
    }

    val play: bilibili.app.listener.v1.PlayItem?
        get() = (item as? Item.Play)?.value
    val fav: bilibili.app.listener.v1.FavItem?
        get() = (item as? Item.Fav)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavItemAddReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemAddReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavItemAddReq> {
        public val defaultInstance: bilibili.app.listener.v1.FavItemAddReq by lazy { bilibili.app.listener.v1.FavItemAddReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavItemAddReq = bilibili.app.listener.v1.FavItemAddReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemAddReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavItemAddReq",
            messageClass = bilibili.app.listener.v1.FavItemAddReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fid",
                        value = bilibili.app.listener.v1.FavItemAddReq::fid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "folderType",
                        value = bilibili.app.listener.v1.FavItemAddReq::folderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        oneofMember = true,
                        jsonName = "play",
                        value = bilibili.app.listener.v1.FavItemAddReq::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavItem.Companion),
                        oneofMember = true,
                        jsonName = "fav",
                        value = bilibili.app.listener.v1.FavItemAddReq::fav
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavItemAddResp(
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavItemAddResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemAddResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavItemAddResp> {
        public val defaultInstance: bilibili.app.listener.v1.FavItemAddResp by lazy { bilibili.app.listener.v1.FavItemAddResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavItemAddResp = bilibili.app.listener.v1.FavItemAddResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemAddResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavItemAddResp",
            messageClass = bilibili.app.listener.v1.FavItemAddResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.FavItemAddResp::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavItemAuthor(
    val mid: Long = 0L,
    val name: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavItemAuthor = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemAuthor> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavItemAuthor> {
        public val defaultInstance: bilibili.app.listener.v1.FavItemAuthor by lazy { bilibili.app.listener.v1.FavItemAuthor() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavItemAuthor = bilibili.app.listener.v1.FavItemAuthor.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemAuthor> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavItemAuthor",
            messageClass = bilibili.app.listener.v1.FavItemAuthor::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.listener.v1.FavItemAuthor::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.listener.v1.FavItemAuthor::name
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavItemBatchReq(
    val actions: List<bilibili.app.listener.v1.FavFolderAction> = emptyList(),
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Play(play: bilibili.app.listener.v1.PlayItem) : Item<bilibili.app.listener.v1.PlayItem>(play)
        public class Fav(fav: bilibili.app.listener.v1.FavItem) : Item<bilibili.app.listener.v1.FavItem>(fav)
    }

    val play: bilibili.app.listener.v1.PlayItem?
        get() = (item as? Item.Play)?.value
    val fav: bilibili.app.listener.v1.FavItem?
        get() = (item as? Item.Fav)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavItemBatchReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemBatchReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavItemBatchReq> {
        public val defaultInstance: bilibili.app.listener.v1.FavItemBatchReq by lazy { bilibili.app.listener.v1.FavItemBatchReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavItemBatchReq = bilibili.app.listener.v1.FavItemBatchReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemBatchReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavItemBatchReq",
            messageClass = bilibili.app.listener.v1.FavItemBatchReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "actions",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.FavFolderAction>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavFolderAction.Companion)),
                        jsonName = "actions",
                        value = bilibili.app.listener.v1.FavItemBatchReq::actions
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        oneofMember = true,
                        jsonName = "play",
                        value = bilibili.app.listener.v1.FavItemBatchReq::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavItem.Companion),
                        oneofMember = true,
                        jsonName = "fav",
                        value = bilibili.app.listener.v1.FavItemBatchReq::fav
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavItemBatchResp(
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavItemBatchResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemBatchResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavItemBatchResp> {
        public val defaultInstance: bilibili.app.listener.v1.FavItemBatchResp by lazy { bilibili.app.listener.v1.FavItemBatchResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavItemBatchResp = bilibili.app.listener.v1.FavItemBatchResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemBatchResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavItemBatchResp",
            messageClass = bilibili.app.listener.v1.FavItemBatchResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.FavItemBatchResp::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavItemDelReq(
    val fid: Long = 0L,
    val folderType: Int = 0,
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Play(play: bilibili.app.listener.v1.PlayItem) : Item<bilibili.app.listener.v1.PlayItem>(play)
        public class Fav(fav: bilibili.app.listener.v1.FavItem) : Item<bilibili.app.listener.v1.FavItem>(fav)
    }

    val play: bilibili.app.listener.v1.PlayItem?
        get() = (item as? Item.Play)?.value
    val fav: bilibili.app.listener.v1.FavItem?
        get() = (item as? Item.Fav)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavItemDelReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemDelReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavItemDelReq> {
        public val defaultInstance: bilibili.app.listener.v1.FavItemDelReq by lazy { bilibili.app.listener.v1.FavItemDelReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavItemDelReq = bilibili.app.listener.v1.FavItemDelReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemDelReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavItemDelReq",
            messageClass = bilibili.app.listener.v1.FavItemDelReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fid",
                        value = bilibili.app.listener.v1.FavItemDelReq::fid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "folderType",
                        value = bilibili.app.listener.v1.FavItemDelReq::folderType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        oneofMember = true,
                        jsonName = "play",
                        value = bilibili.app.listener.v1.FavItemDelReq::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavItem.Companion),
                        oneofMember = true,
                        jsonName = "fav",
                        value = bilibili.app.listener.v1.FavItemDelReq::fav
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavItemDelResp(
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavItemDelResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemDelResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavItemDelResp> {
        public val defaultInstance: bilibili.app.listener.v1.FavItemDelResp by lazy { bilibili.app.listener.v1.FavItemDelResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavItemDelResp = bilibili.app.listener.v1.FavItemDelResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemDelResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavItemDelResp",
            messageClass = bilibili.app.listener.v1.FavItemDelResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.FavItemDelResp::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavItemDetail(
    val item: bilibili.app.listener.v1.FavItem? = null,
    val owner: bilibili.app.listener.v1.FavItemAuthor? = null,
    val stat: bilibili.app.listener.v1.FavItemStat? = null,
    val cover: String = "",
    val name: String = "",
    val duration: Long = 0L,
    val state: Int = 0,
    val message: String = "",
    val parts: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavItemDetail = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemDetail> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavItemDetail> {
        public val defaultInstance: bilibili.app.listener.v1.FavItemDetail by lazy { bilibili.app.listener.v1.FavItemDetail() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavItemDetail = bilibili.app.listener.v1.FavItemDetail.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemDetail> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavItemDetail",
            messageClass = bilibili.app.listener.v1.FavItemDetail::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.FavItemDetail::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "owner",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavItemAuthor.Companion),
                        jsonName = "owner",
                        value = bilibili.app.listener.v1.FavItemDetail::owner
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavItemStat.Companion),
                        jsonName = "stat",
                        value = bilibili.app.listener.v1.FavItemDetail::stat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.listener.v1.FavItemDetail::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.listener.v1.FavItemDetail::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.listener.v1.FavItemDetail::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.app.listener.v1.FavItemDetail::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.FavItemDetail::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "parts",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "parts",
                        value = bilibili.app.listener.v1.FavItemDetail::parts
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavItemStat(
    val view: Int = 0,
    val reply: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavItemStat = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemStat> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavItemStat> {
        public val defaultInstance: bilibili.app.listener.v1.FavItemStat by lazy { bilibili.app.listener.v1.FavItemStat() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavItemStat = bilibili.app.listener.v1.FavItemStat.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavItemStat> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavItemStat",
            messageClass = bilibili.app.listener.v1.FavItemStat::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "view",
                        value = bilibili.app.listener.v1.FavItemStat::view
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "reply",
                        value = bilibili.app.listener.v1.FavItemStat::reply
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavoredInAnyFoldersReq(
    val folderTypes: List<Int> = emptyList(),
    val item: bilibili.app.listener.v1.PlayItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavoredInAnyFoldersReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavoredInAnyFoldersReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavoredInAnyFoldersReq> {
        public val defaultInstance: bilibili.app.listener.v1.FavoredInAnyFoldersReq by lazy { bilibili.app.listener.v1.FavoredInAnyFoldersReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavoredInAnyFoldersReq = bilibili.app.listener.v1.FavoredInAnyFoldersReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavoredInAnyFoldersReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavoredInAnyFoldersReq",
            messageClass = bilibili.app.listener.v1.FavoredInAnyFoldersReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder_types",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<Int>(valueType = pbandk.FieldDescriptor.Type.Primitive.Int32(), packed = true),
                        jsonName = "folderTypes",
                        value = bilibili.app.listener.v1.FavoredInAnyFoldersReq::folderTypes
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.FavoredInAnyFoldersReq::item
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavoredInAnyFoldersResp(
    val folders: List<bilibili.app.listener.v1.FavFolderMeta> = emptyList(),
    val item: bilibili.app.listener.v1.PlayItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavoredInAnyFoldersResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavoredInAnyFoldersResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavoredInAnyFoldersResp> {
        public val defaultInstance: bilibili.app.listener.v1.FavoredInAnyFoldersResp by lazy { bilibili.app.listener.v1.FavoredInAnyFoldersResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavoredInAnyFoldersResp = bilibili.app.listener.v1.FavoredInAnyFoldersResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavoredInAnyFoldersResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavoredInAnyFoldersResp",
            messageClass = bilibili.app.listener.v1.FavoredInAnyFoldersResp::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folders",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.FavFolderMeta>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.FavFolderMeta.Companion)),
                        jsonName = "folders",
                        value = bilibili.app.listener.v1.FavoredInAnyFoldersResp::folders
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.FavoredInAnyFoldersResp::item
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavTabShowReq(
    val mid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavTabShowReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavTabShowReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavTabShowReq> {
        public val defaultInstance: bilibili.app.listener.v1.FavTabShowReq by lazy { bilibili.app.listener.v1.FavTabShowReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavTabShowReq = bilibili.app.listener.v1.FavTabShowReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavTabShowReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavTabShowReq",
            messageClass = bilibili.app.listener.v1.FavTabShowReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.listener.v1.FavTabShowReq::mid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FavTabShowResp(
    val showMenu: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FavTabShowResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavTabShowResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FavTabShowResp> {
        public val defaultInstance: bilibili.app.listener.v1.FavTabShowResp by lazy { bilibili.app.listener.v1.FavTabShowResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FavTabShowResp = bilibili.app.listener.v1.FavTabShowResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FavTabShowResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FavTabShowResp",
            messageClass = bilibili.app.listener.v1.FavTabShowResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_menu",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showMenu",
                        value = bilibili.app.listener.v1.FavTabShowResp::showMenu
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FollowRelation(
    val status: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FollowRelation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FollowRelation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FollowRelation> {
        public val defaultInstance: bilibili.app.listener.v1.FollowRelation by lazy { bilibili.app.listener.v1.FollowRelation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FollowRelation = bilibili.app.listener.v1.FollowRelation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FollowRelation> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FollowRelation",
            messageClass = bilibili.app.listener.v1.FollowRelation::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.app.listener.v1.FollowRelation::status
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class FormatDescription(
    val quality: Int = 0,
    val format: String = "",
    val description: String = "",
    val displayDesc: String = "",
    val superscript: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.FormatDescription = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FormatDescription> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.FormatDescription> {
        public val defaultInstance: bilibili.app.listener.v1.FormatDescription by lazy { bilibili.app.listener.v1.FormatDescription() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.FormatDescription = bilibili.app.listener.v1.FormatDescription.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.FormatDescription> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.FormatDescription",
            messageClass = bilibili.app.listener.v1.FormatDescription::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "quality",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "quality",
                        value = bilibili.app.listener.v1.FormatDescription::quality
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "format",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "format",
                        value = bilibili.app.listener.v1.FormatDescription::format
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "description",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "description",
                        value = bilibili.app.listener.v1.FormatDescription::description
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_desc",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "displayDesc",
                        value = bilibili.app.listener.v1.FormatDescription::displayDesc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "superscript",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "superscript",
                        value = bilibili.app.listener.v1.FormatDescription::superscript
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MainFavMusicMenuListReq(
    val tabType: Int = 0,
    val offset: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MainFavMusicMenuListReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MainFavMusicMenuListReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MainFavMusicMenuListReq> {
        public val defaultInstance: bilibili.app.listener.v1.MainFavMusicMenuListReq by lazy { bilibili.app.listener.v1.MainFavMusicMenuListReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MainFavMusicMenuListReq = bilibili.app.listener.v1.MainFavMusicMenuListReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MainFavMusicMenuListReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MainFavMusicMenuListReq",
            messageClass = bilibili.app.listener.v1.MainFavMusicMenuListReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "tabType",
                        value = bilibili.app.listener.v1.MainFavMusicMenuListReq::tabType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.app.listener.v1.MainFavMusicMenuListReq::offset
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MainFavMusicMenuListResp(
    val tabType: Int = 0,
    val menuList: List<bilibili.app.listener.v1.MusicMenu> = emptyList(),
    val hasMore: Boolean = false,
    val offset: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MainFavMusicMenuListResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MainFavMusicMenuListResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MainFavMusicMenuListResp> {
        public val defaultInstance: bilibili.app.listener.v1.MainFavMusicMenuListResp by lazy { bilibili.app.listener.v1.MainFavMusicMenuListResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MainFavMusicMenuListResp = bilibili.app.listener.v1.MainFavMusicMenuListResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MainFavMusicMenuListResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MainFavMusicMenuListResp",
            messageClass = bilibili.app.listener.v1.MainFavMusicMenuListResp::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "tabType",
                        value = bilibili.app.listener.v1.MainFavMusicMenuListResp::tabType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "menu_list",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.MusicMenu>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.MusicMenu.Companion)),
                        jsonName = "menuList",
                        value = bilibili.app.listener.v1.MainFavMusicMenuListResp::menuList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_more",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasMore",
                        value = bilibili.app.listener.v1.MainFavMusicMenuListResp::hasMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.app.listener.v1.MainFavMusicMenuListResp::offset
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MainFavMusicSubTabListReq(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MainFavMusicSubTabListReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MainFavMusicSubTabListReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MainFavMusicSubTabListReq> {
        public val defaultInstance: bilibili.app.listener.v1.MainFavMusicSubTabListReq by lazy { bilibili.app.listener.v1.MainFavMusicSubTabListReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MainFavMusicSubTabListReq = bilibili.app.listener.v1.MainFavMusicSubTabListReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MainFavMusicSubTabListReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MainFavMusicSubTabListReq",
            messageClass = bilibili.app.listener.v1.MainFavMusicSubTabListReq::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class MainFavMusicSubTabListResp(
    val tabs: List<bilibili.app.listener.v1.MusicSubTab> = emptyList(),
    val defaultTabRes: bilibili.app.listener.v1.MainFavMusicMenuListResp? = null,
    val firstPageRes: Map<Int, bilibili.app.listener.v1.MainFavMusicMenuListResp?> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MainFavMusicSubTabListResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MainFavMusicSubTabListResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MainFavMusicSubTabListResp> {
        public val defaultInstance: bilibili.app.listener.v1.MainFavMusicSubTabListResp by lazy { bilibili.app.listener.v1.MainFavMusicSubTabListResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MainFavMusicSubTabListResp = bilibili.app.listener.v1.MainFavMusicSubTabListResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MainFavMusicSubTabListResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MainFavMusicSubTabListResp",
            messageClass = bilibili.app.listener.v1.MainFavMusicSubTabListResp::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tabs",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.MusicSubTab>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.MusicSubTab.Companion)),
                        jsonName = "tabs",
                        value = bilibili.app.listener.v1.MainFavMusicSubTabListResp::tabs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "default_tab_res",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.MainFavMusicMenuListResp.Companion),
                        jsonName = "defaultTabRes",
                        value = bilibili.app.listener.v1.MainFavMusicSubTabListResp::defaultTabRes
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "first_page_res",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Map<Int, bilibili.app.listener.v1.MainFavMusicMenuListResp?>(keyType = pbandk.FieldDescriptor.Type.Primitive.Int32(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.MainFavMusicMenuListResp.Companion)),
                        jsonName = "firstPageRes",
                        value = bilibili.app.listener.v1.MainFavMusicSubTabListResp::firstPageRes
                    )
                )
            }
        )
    }

    public data class FirstPageResEntry(
        override val key: Int = 0,
        override val value: bilibili.app.listener.v1.MainFavMusicMenuListResp? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<Int, bilibili.app.listener.v1.MainFavMusicMenuListResp?> {
        override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MainFavMusicSubTabListResp.FirstPageResEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MainFavMusicSubTabListResp.FirstPageResEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MainFavMusicSubTabListResp.FirstPageResEntry> {
            public val defaultInstance: bilibili.app.listener.v1.MainFavMusicSubTabListResp.FirstPageResEntry by lazy { bilibili.app.listener.v1.MainFavMusicSubTabListResp.FirstPageResEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MainFavMusicSubTabListResp.FirstPageResEntry = bilibili.app.listener.v1.MainFavMusicSubTabListResp.FirstPageResEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MainFavMusicSubTabListResp.FirstPageResEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.app.listener.v1.MainFavMusicSubTabListResp.FirstPageResEntry",
                messageClass = bilibili.app.listener.v1.MainFavMusicSubTabListResp.FirstPageResEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                            jsonName = "key",
                            value = bilibili.app.listener.v1.MainFavMusicSubTabListResp.FirstPageResEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.MainFavMusicMenuListResp.Companion),
                            jsonName = "value",
                            value = bilibili.app.listener.v1.MainFavMusicSubTabListResp.FirstPageResEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class MedialistItem(
    val item: bilibili.app.listener.v1.PlayItem? = null,
    val title: String = "",
    val cover: String = "",
    val duration: Long = 0L,
    val parts: Int = 0,
    val upMid: Long = 0L,
    val upName: String = "",
    val state: Int = 0,
    val message: String = "",
    val statView: Long = 0L,
    val statReply: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MedialistItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MedialistItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MedialistItem> {
        public val defaultInstance: bilibili.app.listener.v1.MedialistItem by lazy { bilibili.app.listener.v1.MedialistItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MedialistItem = bilibili.app.listener.v1.MedialistItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MedialistItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MedialistItem",
            messageClass = bilibili.app.listener.v1.MedialistItem::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.MedialistItem::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.listener.v1.MedialistItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.listener.v1.MedialistItem::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.listener.v1.MedialistItem::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "parts",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "parts",
                        value = bilibili.app.listener.v1.MedialistItem::parts
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_mid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upMid",
                        value = bilibili.app.listener.v1.MedialistItem::upMid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_name",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "upName",
                        value = bilibili.app.listener.v1.MedialistItem::upName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.app.listener.v1.MedialistItem::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.MedialistItem::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat_view",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "statView",
                        value = bilibili.app.listener.v1.MedialistItem::statView
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat_reply",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "statReply",
                        value = bilibili.app.listener.v1.MedialistItem::statReply
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MedialistReq(
    val listType: Long = 0L,
    val bizId: Long = 0L,
    val offset: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MedialistReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MedialistReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MedialistReq> {
        public val defaultInstance: bilibili.app.listener.v1.MedialistReq by lazy { bilibili.app.listener.v1.MedialistReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MedialistReq = bilibili.app.listener.v1.MedialistReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MedialistReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MedialistReq",
            messageClass = bilibili.app.listener.v1.MedialistReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "listType",
                        value = bilibili.app.listener.v1.MedialistReq::listType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bizId",
                        value = bilibili.app.listener.v1.MedialistReq::bizId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.app.listener.v1.MedialistReq::offset
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MedialistResp(
    val total: Long = 0L,
    val hasMore: Boolean = false,
    val offset: String = "",
    val items: List<bilibili.app.listener.v1.MedialistItem> = emptyList(),
    val upInfo: bilibili.app.listener.v1.MedialistUpInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MedialistResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MedialistResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MedialistResp> {
        public val defaultInstance: bilibili.app.listener.v1.MedialistResp by lazy { bilibili.app.listener.v1.MedialistResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MedialistResp = bilibili.app.listener.v1.MedialistResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MedialistResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MedialistResp",
            messageClass = bilibili.app.listener.v1.MedialistResp::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "total",
                        value = bilibili.app.listener.v1.MedialistResp::total
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_more",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasMore",
                        value = bilibili.app.listener.v1.MedialistResp::hasMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "offset",
                        value = bilibili.app.listener.v1.MedialistResp::offset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.MedialistItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.MedialistItem.Companion)),
                        jsonName = "items",
                        value = bilibili.app.listener.v1.MedialistResp::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_info",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.MedialistUpInfo.Companion),
                        jsonName = "upInfo",
                        value = bilibili.app.listener.v1.MedialistResp::upInfo
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MedialistUpInfo(
    val mid: Long = 0L,
    val avatar: String = "",
    val fans: Long = 0L,
    val name: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MedialistUpInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MedialistUpInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MedialistUpInfo> {
        public val defaultInstance: bilibili.app.listener.v1.MedialistUpInfo by lazy { bilibili.app.listener.v1.MedialistUpInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MedialistUpInfo = bilibili.app.listener.v1.MedialistUpInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MedialistUpInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MedialistUpInfo",
            messageClass = bilibili.app.listener.v1.MedialistUpInfo::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.listener.v1.MedialistUpInfo::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "avatar",
                        value = bilibili.app.listener.v1.MedialistUpInfo::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fans",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fans",
                        value = bilibili.app.listener.v1.MedialistUpInfo::fans
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.listener.v1.MedialistUpInfo::name
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MenuDeleteReq(
    val id: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MenuDeleteReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MenuDeleteReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MenuDeleteReq> {
        public val defaultInstance: bilibili.app.listener.v1.MenuDeleteReq by lazy { bilibili.app.listener.v1.MenuDeleteReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MenuDeleteReq = bilibili.app.listener.v1.MenuDeleteReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MenuDeleteReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MenuDeleteReq",
            messageClass = bilibili.app.listener.v1.MenuDeleteReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.listener.v1.MenuDeleteReq::id
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MenuDeleteResp(
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MenuDeleteResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MenuDeleteResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MenuDeleteResp> {
        public val defaultInstance: bilibili.app.listener.v1.MenuDeleteResp by lazy { bilibili.app.listener.v1.MenuDeleteResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MenuDeleteResp = bilibili.app.listener.v1.MenuDeleteResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MenuDeleteResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MenuDeleteResp",
            messageClass = bilibili.app.listener.v1.MenuDeleteResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.MenuDeleteResp::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MenuEditReq(
    val id: Long = 0L,
    val title: String = "",
    val desc: String = "",
    val isPublic: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MenuEditReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MenuEditReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MenuEditReq> {
        public val defaultInstance: bilibili.app.listener.v1.MenuEditReq by lazy { bilibili.app.listener.v1.MenuEditReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MenuEditReq = bilibili.app.listener.v1.MenuEditReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MenuEditReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MenuEditReq",
            messageClass = bilibili.app.listener.v1.MenuEditReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.listener.v1.MenuEditReq::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.listener.v1.MenuEditReq::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.listener.v1.MenuEditReq::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_public",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isPublic",
                        value = bilibili.app.listener.v1.MenuEditReq::isPublic
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MenuEditResp(
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MenuEditResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MenuEditResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MenuEditResp> {
        public val defaultInstance: bilibili.app.listener.v1.MenuEditResp by lazy { bilibili.app.listener.v1.MenuEditResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MenuEditResp = bilibili.app.listener.v1.MenuEditResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MenuEditResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MenuEditResp",
            messageClass = bilibili.app.listener.v1.MenuEditResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.MenuEditResp::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MenuSubscribeReq(
    val action: Int = 0,
    val targetId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MenuSubscribeReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MenuSubscribeReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MenuSubscribeReq> {
        public val defaultInstance: bilibili.app.listener.v1.MenuSubscribeReq by lazy { bilibili.app.listener.v1.MenuSubscribeReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MenuSubscribeReq = bilibili.app.listener.v1.MenuSubscribeReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MenuSubscribeReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MenuSubscribeReq",
            messageClass = bilibili.app.listener.v1.MenuSubscribeReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "action",
                        value = bilibili.app.listener.v1.MenuSubscribeReq::action
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "target_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "targetId",
                        value = bilibili.app.listener.v1.MenuSubscribeReq::targetId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MenuSubscribeResp(
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MenuSubscribeResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MenuSubscribeResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MenuSubscribeResp> {
        public val defaultInstance: bilibili.app.listener.v1.MenuSubscribeResp by lazy { bilibili.app.listener.v1.MenuSubscribeResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MenuSubscribeResp = bilibili.app.listener.v1.MenuSubscribeResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MenuSubscribeResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MenuSubscribeResp",
            messageClass = bilibili.app.listener.v1.MenuSubscribeResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.MenuSubscribeResp::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MusicMenu(
    val id: Long = 0L,
    val menuType: Int = 0,
    val title: String = "",
    val desc: String = "",
    val cover: String = "",
    val owner: bilibili.app.listener.v1.MusicMenuAuthor? = null,
    val state: Int = 0,
    val attr: Long = 0L,
    val stat: bilibili.app.listener.v1.MusicMenuStat? = null,
    val total: Long = 0L,
    val ctime: Long = 0L,
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MusicMenu = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MusicMenu> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MusicMenu> {
        public val defaultInstance: bilibili.app.listener.v1.MusicMenu by lazy { bilibili.app.listener.v1.MusicMenu() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MusicMenu = bilibili.app.listener.v1.MusicMenu.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MusicMenu> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MusicMenu",
            messageClass = bilibili.app.listener.v1.MusicMenu::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.listener.v1.MusicMenu::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "menu_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "menuType",
                        value = bilibili.app.listener.v1.MusicMenu::menuType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.listener.v1.MusicMenu::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.listener.v1.MusicMenu::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.listener.v1.MusicMenu::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "owner",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.MusicMenuAuthor.Companion),
                        jsonName = "owner",
                        value = bilibili.app.listener.v1.MusicMenu::owner
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.app.listener.v1.MusicMenu::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attr",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "attr",
                        value = bilibili.app.listener.v1.MusicMenu::attr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.MusicMenuStat.Companion),
                        jsonName = "stat",
                        value = bilibili.app.listener.v1.MusicMenu::stat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "total",
                        value = bilibili.app.listener.v1.MusicMenu::total
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ctime",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ctime",
                        value = bilibili.app.listener.v1.MusicMenu::ctime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.listener.v1.MusicMenu::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MusicMenuAuthor(
    val mid: Long = 0L,
    val name: String = "",
    val avatar: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MusicMenuAuthor = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MusicMenuAuthor> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MusicMenuAuthor> {
        public val defaultInstance: bilibili.app.listener.v1.MusicMenuAuthor by lazy { bilibili.app.listener.v1.MusicMenuAuthor() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MusicMenuAuthor = bilibili.app.listener.v1.MusicMenuAuthor.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MusicMenuAuthor> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MusicMenuAuthor",
            messageClass = bilibili.app.listener.v1.MusicMenuAuthor::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.listener.v1.MusicMenuAuthor::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.listener.v1.MusicMenuAuthor::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "avatar",
                        value = bilibili.app.listener.v1.MusicMenuAuthor::avatar
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MusicMenuStat(
    val play: Long = 0L,
    val reply: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MusicMenuStat = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MusicMenuStat> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MusicMenuStat> {
        public val defaultInstance: bilibili.app.listener.v1.MusicMenuStat by lazy { bilibili.app.listener.v1.MusicMenuStat() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MusicMenuStat = bilibili.app.listener.v1.MusicMenuStat.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MusicMenuStat> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MusicMenuStat",
            messageClass = bilibili.app.listener.v1.MusicMenuStat::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "play",
                        value = bilibili.app.listener.v1.MusicMenuStat::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reply",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reply",
                        value = bilibili.app.listener.v1.MusicMenuStat::reply
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MusicSubTab(
    val name: String = "",
    val tabType: Int = 0,
    val total: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.MusicSubTab = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MusicSubTab> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.MusicSubTab> {
        public val defaultInstance: bilibili.app.listener.v1.MusicSubTab by lazy { bilibili.app.listener.v1.MusicSubTab() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.MusicSubTab = bilibili.app.listener.v1.MusicSubTab.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.MusicSubTab> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.MusicSubTab",
            messageClass = bilibili.app.listener.v1.MusicSubTab::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.listener.v1.MusicSubTab::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "tabType",
                        value = bilibili.app.listener.v1.MusicSubTab::tabType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "total",
                        value = bilibili.app.listener.v1.MusicSubTab::total
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PageOption(
    val pageSize: Int = 0,
    val direction: Int = 0,
    val lastItem: bilibili.app.listener.v1.PlayItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PageOption = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PageOption> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PageOption> {
        public val defaultInstance: bilibili.app.listener.v1.PageOption by lazy { bilibili.app.listener.v1.PageOption() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PageOption = bilibili.app.listener.v1.PageOption.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PageOption> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PageOption",
            messageClass = bilibili.app.listener.v1.PageOption::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_size",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pageSize",
                        value = bilibili.app.listener.v1.PageOption::pageSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "direction",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "direction",
                        value = bilibili.app.listener.v1.PageOption::direction
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_item",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "lastItem",
                        value = bilibili.app.listener.v1.PageOption::lastItem
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PickArchive(
    val item: bilibili.app.listener.v1.PlayItem? = null,
    val title: String = "",
    val owner: bilibili.app.listener.v1.PickArchiveAuthor? = null,
    val cover: String = "",
    val duration: Long = 0L,
    val parts: Int = 0,
    val statView: Int = 0,
    val statReply: Int = 0,
    val state: Int = 0,
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PickArchive = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickArchive> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PickArchive> {
        public val defaultInstance: bilibili.app.listener.v1.PickArchive by lazy { bilibili.app.listener.v1.PickArchive() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PickArchive = bilibili.app.listener.v1.PickArchive.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickArchive> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PickArchive",
            messageClass = bilibili.app.listener.v1.PickArchive::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.PickArchive::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.listener.v1.PickArchive::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "owner",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PickArchiveAuthor.Companion),
                        jsonName = "owner",
                        value = bilibili.app.listener.v1.PickArchive::owner
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.listener.v1.PickArchive::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.listener.v1.PickArchive::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "parts",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "parts",
                        value = bilibili.app.listener.v1.PickArchive::parts
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat_view",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "statView",
                        value = bilibili.app.listener.v1.PickArchive::statView
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat_reply",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "statReply",
                        value = bilibili.app.listener.v1.PickArchive::statReply
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.app.listener.v1.PickArchive::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.PickArchive::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PickArchiveAuthor(
    val mid: Long = 0L,
    val name: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PickArchiveAuthor = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickArchiveAuthor> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PickArchiveAuthor> {
        public val defaultInstance: bilibili.app.listener.v1.PickArchiveAuthor by lazy { bilibili.app.listener.v1.PickArchiveAuthor() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PickArchiveAuthor = bilibili.app.listener.v1.PickArchiveAuthor.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickArchiveAuthor> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PickArchiveAuthor",
            messageClass = bilibili.app.listener.v1.PickArchiveAuthor::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.listener.v1.PickArchiveAuthor::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.listener.v1.PickArchiveAuthor::name
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PickCard(
    val pickId: Long = 0L,
    val cardId: Long = 0L,
    val cardName: String = "",
    val modules: List<bilibili.app.listener.v1.CardModule> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PickCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PickCard> {
        public val defaultInstance: bilibili.app.listener.v1.PickCard by lazy { bilibili.app.listener.v1.PickCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PickCard = bilibili.app.listener.v1.PickCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PickCard",
            messageClass = bilibili.app.listener.v1.PickCard::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pick_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pickId",
                        value = bilibili.app.listener.v1.PickCard::pickId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cardId",
                        value = bilibili.app.listener.v1.PickCard::cardId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_name",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardName",
                        value = bilibili.app.listener.v1.PickCard::cardName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "modules",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.CardModule>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.CardModule.Companion)),
                        jsonName = "modules",
                        value = bilibili.app.listener.v1.PickCard::modules
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PickCardDetailReq(
    val cardId: Long = 0L,
    val pickId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PickCardDetailReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickCardDetailReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PickCardDetailReq> {
        public val defaultInstance: bilibili.app.listener.v1.PickCardDetailReq by lazy { bilibili.app.listener.v1.PickCardDetailReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PickCardDetailReq = bilibili.app.listener.v1.PickCardDetailReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickCardDetailReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PickCardDetailReq",
            messageClass = bilibili.app.listener.v1.PickCardDetailReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cardId",
                        value = bilibili.app.listener.v1.PickCardDetailReq::cardId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pick_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pickId",
                        value = bilibili.app.listener.v1.PickCardDetailReq::pickId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PickCardDetailResp(
    val cardId: Long = 0L,
    val pickId: Long = 0L,
    val modules: List<bilibili.app.listener.v1.CardModule> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PickCardDetailResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickCardDetailResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PickCardDetailResp> {
        public val defaultInstance: bilibili.app.listener.v1.PickCardDetailResp by lazy { bilibili.app.listener.v1.PickCardDetailResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PickCardDetailResp = bilibili.app.listener.v1.PickCardDetailResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickCardDetailResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PickCardDetailResp",
            messageClass = bilibili.app.listener.v1.PickCardDetailResp::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cardId",
                        value = bilibili.app.listener.v1.PickCardDetailResp::cardId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pick_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pickId",
                        value = bilibili.app.listener.v1.PickCardDetailResp::pickId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "modules",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.CardModule>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.CardModule.Companion)),
                        jsonName = "modules",
                        value = bilibili.app.listener.v1.PickCardDetailResp::modules
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PickFeedReq(
    val offset: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PickFeedReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickFeedReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PickFeedReq> {
        public val defaultInstance: bilibili.app.listener.v1.PickFeedReq by lazy { bilibili.app.listener.v1.PickFeedReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PickFeedReq = bilibili.app.listener.v1.PickFeedReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickFeedReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PickFeedReq",
            messageClass = bilibili.app.listener.v1.PickFeedReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "offset",
                        value = bilibili.app.listener.v1.PickFeedReq::offset
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PickFeedResp(
    val offset: Long = 0L,
    val cards: List<bilibili.app.listener.v1.PickCard> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PickFeedResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickFeedResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PickFeedResp> {
        public val defaultInstance: bilibili.app.listener.v1.PickFeedResp by lazy { bilibili.app.listener.v1.PickFeedResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PickFeedResp = bilibili.app.listener.v1.PickFeedResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PickFeedResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PickFeedResp",
            messageClass = bilibili.app.listener.v1.PickFeedResp::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "offset",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "offset",
                        value = bilibili.app.listener.v1.PickFeedResp::offset
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cards",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.PickCard>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PickCard.Companion)),
                        jsonName = "cards",
                        value = bilibili.app.listener.v1.PickFeedResp::cards
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PkcmArchive(
    val arc: bilibili.app.listener.v1.PickArchive? = null,
    val pickReason: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PkcmArchive = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PkcmArchive> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PkcmArchive> {
        public val defaultInstance: bilibili.app.listener.v1.PkcmArchive by lazy { bilibili.app.listener.v1.PkcmArchive() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PkcmArchive = bilibili.app.listener.v1.PkcmArchive.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PkcmArchive> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PkcmArchive",
            messageClass = bilibili.app.listener.v1.PkcmArchive::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PickArchive.Companion),
                        jsonName = "arc",
                        value = bilibili.app.listener.v1.PkcmArchive::arc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pick_reason",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pickReason",
                        value = bilibili.app.listener.v1.PkcmArchive::pickReason
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PkcmCenterButton(
    val iconHead: String = "",
    val iconTail: String = "",
    val title: String = "",
    val uri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PkcmCenterButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PkcmCenterButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PkcmCenterButton> {
        public val defaultInstance: bilibili.app.listener.v1.PkcmCenterButton by lazy { bilibili.app.listener.v1.PkcmCenterButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PkcmCenterButton = bilibili.app.listener.v1.PkcmCenterButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PkcmCenterButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PkcmCenterButton",
            messageClass = bilibili.app.listener.v1.PkcmCenterButton::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_head",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconHead",
                        value = bilibili.app.listener.v1.PkcmCenterButton::iconHead
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_tail",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconTail",
                        value = bilibili.app.listener.v1.PkcmCenterButton::iconTail
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.listener.v1.PkcmCenterButton::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.listener.v1.PkcmCenterButton::uri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PkcmHeader(
    val title: String = "",
    val desc: String = "",
    val btnIcon: String = "",
    val btnText: String = "",
    val btnUri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PkcmHeader = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PkcmHeader> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PkcmHeader> {
        public val defaultInstance: bilibili.app.listener.v1.PkcmHeader by lazy { bilibili.app.listener.v1.PkcmHeader() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PkcmHeader = bilibili.app.listener.v1.PkcmHeader.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PkcmHeader> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PkcmHeader",
            messageClass = bilibili.app.listener.v1.PkcmHeader::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.listener.v1.PkcmHeader::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.listener.v1.PkcmHeader::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "btn_icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "btnIcon",
                        value = bilibili.app.listener.v1.PkcmHeader::btnIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "btn_text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "btnText",
                        value = bilibili.app.listener.v1.PkcmHeader::btnText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "btn_uri",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "btnUri",
                        value = bilibili.app.listener.v1.PkcmHeader::btnUri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayActionReportReq(
    val item: bilibili.app.listener.v1.PlayItem? = null,
    val fromSpmid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlayActionReportReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayActionReportReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlayActionReportReq> {
        public val defaultInstance: bilibili.app.listener.v1.PlayActionReportReq by lazy { bilibili.app.listener.v1.PlayActionReportReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlayActionReportReq = bilibili.app.listener.v1.PlayActionReportReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayActionReportReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlayActionReportReq",
            messageClass = bilibili.app.listener.v1.PlayActionReportReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.PlayActionReportReq::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_spmid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSpmid",
                        value = bilibili.app.listener.v1.PlayActionReportReq::fromSpmid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayDASH(
    val duration: Int = 0,
    val minBufferTime: Float = 0.0F,
    val audio: List<bilibili.app.listener.v1.DashItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlayDASH = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayDASH> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlayDASH> {
        public val defaultInstance: bilibili.app.listener.v1.PlayDASH by lazy { bilibili.app.listener.v1.PlayDASH() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlayDASH = bilibili.app.listener.v1.PlayDASH.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayDASH> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlayDASH",
            messageClass = bilibili.app.listener.v1.PlayDASH::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "duration",
                        value = bilibili.app.listener.v1.PlayDASH::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "min_buffer_time",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "minBufferTime",
                        value = bilibili.app.listener.v1.PlayDASH::minBufferTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "audio",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.DashItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.DashItem.Companion)),
                        jsonName = "audio",
                        value = bilibili.app.listener.v1.PlayDASH::audio
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayHistoryAddReq(
    val item: bilibili.app.listener.v1.PlayItem? = null,
    val progress: Long = 0L,
    val duration: Long = 0L,
    val playStyle: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlayHistoryAddReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayHistoryAddReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlayHistoryAddReq> {
        public val defaultInstance: bilibili.app.listener.v1.PlayHistoryAddReq by lazy { bilibili.app.listener.v1.PlayHistoryAddReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlayHistoryAddReq = bilibili.app.listener.v1.PlayHistoryAddReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayHistoryAddReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlayHistoryAddReq",
            messageClass = bilibili.app.listener.v1.PlayHistoryAddReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.PlayHistoryAddReq::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "progress",
                        value = bilibili.app.listener.v1.PlayHistoryAddReq::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.listener.v1.PlayHistoryAddReq::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_style",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playStyle",
                        value = bilibili.app.listener.v1.PlayHistoryAddReq::playStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayHistoryDelReq(
    val items: List<bilibili.app.listener.v1.PlayItem> = emptyList(),
    val truncate: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlayHistoryDelReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayHistoryDelReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlayHistoryDelReq> {
        public val defaultInstance: bilibili.app.listener.v1.PlayHistoryDelReq by lazy { bilibili.app.listener.v1.PlayHistoryDelReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlayHistoryDelReq = bilibili.app.listener.v1.PlayHistoryDelReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayHistoryDelReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlayHistoryDelReq",
            messageClass = bilibili.app.listener.v1.PlayHistoryDelReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.PlayItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion)),
                        jsonName = "items",
                        value = bilibili.app.listener.v1.PlayHistoryDelReq::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "truncate",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "truncate",
                        value = bilibili.app.listener.v1.PlayHistoryDelReq::truncate
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayHistoryReq(
    val pageOpt: bilibili.app.listener.v1.PageOption? = null,
    val localTodayZero: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlayHistoryReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayHistoryReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlayHistoryReq> {
        public val defaultInstance: bilibili.app.listener.v1.PlayHistoryReq by lazy { bilibili.app.listener.v1.PlayHistoryReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlayHistoryReq = bilibili.app.listener.v1.PlayHistoryReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayHistoryReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlayHistoryReq",
            messageClass = bilibili.app.listener.v1.PlayHistoryReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_opt",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PageOption.Companion),
                        jsonName = "pageOpt",
                        value = bilibili.app.listener.v1.PlayHistoryReq::pageOpt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "local_today_zero",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "localTodayZero",
                        value = bilibili.app.listener.v1.PlayHistoryReq::localTodayZero
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayHistoryResp(
    val total: Int = 0,
    val reachEnd: Boolean = false,
    val list: List<bilibili.app.listener.v1.DetailItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlayHistoryResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayHistoryResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlayHistoryResp> {
        public val defaultInstance: bilibili.app.listener.v1.PlayHistoryResp by lazy { bilibili.app.listener.v1.PlayHistoryResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlayHistoryResp = bilibili.app.listener.v1.PlayHistoryResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayHistoryResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlayHistoryResp",
            messageClass = bilibili.app.listener.v1.PlayHistoryResp::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "total",
                        value = bilibili.app.listener.v1.PlayHistoryResp::total
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reach_end",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "reachEnd",
                        value = bilibili.app.listener.v1.PlayHistoryResp::reachEnd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.DetailItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.DetailItem.Companion)),
                        jsonName = "list",
                        value = bilibili.app.listener.v1.PlayHistoryResp::list
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayInfo(
    val qn: Int = 0,
    val format: String = "",
    val qnType: Int = 0,
    val fnver: Int = 0,
    val fnval: Int = 0,
    val formats: List<Int> = emptyList(),
    val videoCodecid: Int = 0,
    val length: Long = 0L,
    val code: Int = 0,
    val message: String = "",
    val expireTime: Long = 0L,
    val volume: bilibili.app.playurl.v1.VolumeInfo? = null,
    val info: Info<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Info<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class PlayUrl(playUrl: bilibili.app.listener.v1.PlayURL) : Info<bilibili.app.listener.v1.PlayURL>(playUrl)
        public class PlayDash(playDash: bilibili.app.listener.v1.PlayDASH) : Info<bilibili.app.listener.v1.PlayDASH>(playDash)
    }

    val playUrl: bilibili.app.listener.v1.PlayURL?
        get() = (info as? Info.PlayUrl)?.value
    val playDash: bilibili.app.listener.v1.PlayDASH?
        get() = (info as? Info.PlayDash)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlayInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlayInfo> {
        public val defaultInstance: bilibili.app.listener.v1.PlayInfo by lazy { bilibili.app.listener.v1.PlayInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlayInfo = bilibili.app.listener.v1.PlayInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlayInfo",
            messageClass = bilibili.app.listener.v1.PlayInfo::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qn",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "qn",
                        value = bilibili.app.listener.v1.PlayInfo::qn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "format",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "format",
                        value = bilibili.app.listener.v1.PlayInfo::format
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qn_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "qnType",
                        value = bilibili.app.listener.v1.PlayInfo::qnType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_url",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayURL.Companion),
                        oneofMember = true,
                        jsonName = "playUrl",
                        value = bilibili.app.listener.v1.PlayInfo::playUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_dash",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayDASH.Companion),
                        oneofMember = true,
                        jsonName = "playDash",
                        value = bilibili.app.listener.v1.PlayInfo::playDash
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnver",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnver",
                        value = bilibili.app.listener.v1.PlayInfo::fnver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnval",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fnval",
                        value = bilibili.app.listener.v1.PlayInfo::fnval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "formats",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Repeated<Int>(valueType = pbandk.FieldDescriptor.Type.Primitive.Int32(), packed = true),
                        jsonName = "formats",
                        value = bilibili.app.listener.v1.PlayInfo::formats
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_codecid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "videoCodecid",
                        value = bilibili.app.listener.v1.PlayInfo::videoCodecid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "length",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "length",
                        value = bilibili.app.listener.v1.PlayInfo::length
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "code",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "code",
                        value = bilibili.app.listener.v1.PlayInfo::code
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.PlayInfo::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "expire_time",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "expireTime",
                        value = bilibili.app.listener.v1.PlayInfo::expireTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "volume",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.playurl.v1.VolumeInfo.Companion),
                        jsonName = "volume",
                        value = bilibili.app.listener.v1.PlayInfo::volume
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayItem(
    val itemType: Int = 0,
    val oid: Long = 0L,
    val subId: List<Long> = emptyList(),
    val et: bilibili.app.listener.v1.EventTracking? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlayItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlayItem> {
        public val defaultInstance: bilibili.app.listener.v1.PlayItem by lazy { bilibili.app.listener.v1.PlayItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlayItem = bilibili.app.listener.v1.PlayItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlayItem",
            messageClass = bilibili.app.listener.v1.PlayItem::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "itemType",
                        value = bilibili.app.listener.v1.PlayItem::itemType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.app.listener.v1.PlayItem::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<Long>(valueType = pbandk.FieldDescriptor.Type.Primitive.Int64(), packed = true),
                        jsonName = "subId",
                        value = bilibili.app.listener.v1.PlayItem::subId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "et",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.EventTracking.Companion),
                        jsonName = "et",
                        value = bilibili.app.listener.v1.PlayItem::et
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlaylistAddReq(
    val items: List<bilibili.app.listener.v1.PlayItem> = emptyList(),
    val pos: Pos<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Pos<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class After(after: bilibili.app.listener.v1.PlayItem) : Pos<bilibili.app.listener.v1.PlayItem>(after)
        public class Head(head: Boolean = false) : Pos<Boolean>(head)
        public class Tail(tail: Boolean = false) : Pos<Boolean>(tail)
    }

    val after: bilibili.app.listener.v1.PlayItem?
        get() = (pos as? Pos.After)?.value
    val head: Boolean?
        get() = (pos as? Pos.Head)?.value
    val tail: Boolean?
        get() = (pos as? Pos.Tail)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlaylistAddReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlaylistAddReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlaylistAddReq> {
        public val defaultInstance: bilibili.app.listener.v1.PlaylistAddReq by lazy { bilibili.app.listener.v1.PlaylistAddReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlaylistAddReq = bilibili.app.listener.v1.PlaylistAddReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlaylistAddReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlaylistAddReq",
            messageClass = bilibili.app.listener.v1.PlaylistAddReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.PlayItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion)),
                        jsonName = "items",
                        value = bilibili.app.listener.v1.PlaylistAddReq::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "after",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        oneofMember = true,
                        jsonName = "after",
                        value = bilibili.app.listener.v1.PlaylistAddReq::after
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "head",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(hasPresence = true),
                        oneofMember = true,
                        jsonName = "head",
                        value = bilibili.app.listener.v1.PlaylistAddReq::head
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tail",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(hasPresence = true),
                        oneofMember = true,
                        jsonName = "tail",
                        value = bilibili.app.listener.v1.PlaylistAddReq::tail
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlaylistDelReq(
    val items: List<bilibili.app.listener.v1.PlayItem> = emptyList(),
    val truncate: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlaylistDelReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlaylistDelReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlaylistDelReq> {
        public val defaultInstance: bilibili.app.listener.v1.PlaylistDelReq by lazy { bilibili.app.listener.v1.PlaylistDelReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlaylistDelReq = bilibili.app.listener.v1.PlaylistDelReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlaylistDelReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlaylistDelReq",
            messageClass = bilibili.app.listener.v1.PlaylistDelReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.PlayItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion)),
                        jsonName = "items",
                        value = bilibili.app.listener.v1.PlaylistDelReq::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "truncate",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "truncate",
                        value = bilibili.app.listener.v1.PlaylistDelReq::truncate
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlaylistReq(
    val from: Int = 0,
    val id: Long = 0L,
    val anchor: bilibili.app.listener.v1.PlayItem? = null,
    val pageOpt: bilibili.app.listener.v1.PageOption? = null,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    val extraId: Long = 0L,
    val sortOpt: bilibili.app.listener.v1.SortOption? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlaylistReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlaylistReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlaylistReq> {
        public val defaultInstance: bilibili.app.listener.v1.PlaylistReq by lazy { bilibili.app.listener.v1.PlaylistReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlaylistReq = bilibili.app.listener.v1.PlaylistReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlaylistReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlaylistReq",
            messageClass = bilibili.app.listener.v1.PlaylistReq::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "from",
                        value = bilibili.app.listener.v1.PlaylistReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.listener.v1.PlaylistReq::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "anchor",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "anchor",
                        value = bilibili.app.listener.v1.PlaylistReq::anchor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_opt",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PageOption.Companion),
                        jsonName = "pageOpt",
                        value = bilibili.app.listener.v1.PlaylistReq::pageOpt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.listener.v1.PlaylistReq::playerArgs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra_id",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "extraId",
                        value = bilibili.app.listener.v1.PlaylistReq::extraId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sort_opt",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.SortOption.Companion),
                        jsonName = "sortOpt",
                        value = bilibili.app.listener.v1.PlaylistReq::sortOpt
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlaylistResp(
    val total: Int = 0,
    val reachStart: Boolean = false,
    val reachEnd: Boolean = false,
    val list: List<bilibili.app.listener.v1.DetailItem> = emptyList(),
    val lastPlay: bilibili.app.listener.v1.PlayItem? = null,
    val lastProgress: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlaylistResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlaylistResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlaylistResp> {
        public val defaultInstance: bilibili.app.listener.v1.PlaylistResp by lazy { bilibili.app.listener.v1.PlaylistResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlaylistResp = bilibili.app.listener.v1.PlaylistResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlaylistResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlaylistResp",
            messageClass = bilibili.app.listener.v1.PlaylistResp::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "total",
                        value = bilibili.app.listener.v1.PlaylistResp::total
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reach_start",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "reachStart",
                        value = bilibili.app.listener.v1.PlaylistResp::reachStart
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reach_end",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "reachEnd",
                        value = bilibili.app.listener.v1.PlaylistResp::reachEnd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.DetailItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.DetailItem.Companion)),
                        jsonName = "list",
                        value = bilibili.app.listener.v1.PlaylistResp::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_play",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "lastPlay",
                        value = bilibili.app.listener.v1.PlaylistResp::lastPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_progress",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "lastProgress",
                        value = bilibili.app.listener.v1.PlaylistResp::lastProgress
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayURL(
    val durl: List<bilibili.app.listener.v1.ResponseUrl> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlayURL = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayURL> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlayURL> {
        public val defaultInstance: bilibili.app.listener.v1.PlayURL by lazy { bilibili.app.listener.v1.PlayURL() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlayURL = bilibili.app.listener.v1.PlayURL.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayURL> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlayURL",
            messageClass = bilibili.app.listener.v1.PlayURL::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "durl",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.ResponseUrl>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.ResponseUrl.Companion)),
                        jsonName = "durl",
                        value = bilibili.app.listener.v1.PlayURL::durl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayURLReq(
    val item: bilibili.app.listener.v1.PlayItem? = null,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlayURLReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayURLReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlayURLReq> {
        public val defaultInstance: bilibili.app.listener.v1.PlayURLReq by lazy { bilibili.app.listener.v1.PlayURLReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlayURLReq = bilibili.app.listener.v1.PlayURLReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayURLReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlayURLReq",
            messageClass = bilibili.app.listener.v1.PlayURLReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.PlayURLReq::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.listener.v1.PlayURLReq::playerArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayURLResp(
    val item: bilibili.app.listener.v1.PlayItem? = null,
    val playable: Int = 0,
    val message: String = "",
    val playerInfo: Map<Long, bilibili.app.listener.v1.PlayInfo?> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlayURLResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayURLResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlayURLResp> {
        public val defaultInstance: bilibili.app.listener.v1.PlayURLResp by lazy { bilibili.app.listener.v1.PlayURLResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlayURLResp = bilibili.app.listener.v1.PlayURLResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayURLResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.PlayURLResp",
            messageClass = bilibili.app.listener.v1.PlayURLResp::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.PlayURLResp::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playable",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playable",
                        value = bilibili.app.listener.v1.PlayURLResp::playable
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.PlayURLResp::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "playerInfo",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Map<Long, bilibili.app.listener.v1.PlayInfo?>(keyType = pbandk.FieldDescriptor.Type.Primitive.Int64(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayInfo.Companion)),
                        jsonName = "playerInfo",
                        value = bilibili.app.listener.v1.PlayURLResp::playerInfo
                    )
                )
            }
        )
    }

    public data class PlayerInfoEntry(
        override val key: Long = 0L,
        override val value: bilibili.app.listener.v1.PlayInfo? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<Long, bilibili.app.listener.v1.PlayInfo?> {
        override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.PlayURLResp.PlayerInfoEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayURLResp.PlayerInfoEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.PlayURLResp.PlayerInfoEntry> {
            public val defaultInstance: bilibili.app.listener.v1.PlayURLResp.PlayerInfoEntry by lazy { bilibili.app.listener.v1.PlayURLResp.PlayerInfoEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.PlayURLResp.PlayerInfoEntry = bilibili.app.listener.v1.PlayURLResp.PlayerInfoEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.PlayURLResp.PlayerInfoEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.app.listener.v1.PlayURLResp.PlayerInfoEntry",
                messageClass = bilibili.app.listener.v1.PlayURLResp.PlayerInfoEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "key",
                            value = bilibili.app.listener.v1.PlayURLResp.PlayerInfoEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayInfo.Companion),
                            jsonName = "value",
                            value = bilibili.app.listener.v1.PlayURLResp.PlayerInfoEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class RcmdPlaylistReq(
    val from: Int = 0,
    val id: Long = 0L,
    val needHistory: Boolean = false,
    val needTopCards: Boolean = false,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.RcmdPlaylistReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.RcmdPlaylistReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.RcmdPlaylistReq> {
        public val defaultInstance: bilibili.app.listener.v1.RcmdPlaylistReq by lazy { bilibili.app.listener.v1.RcmdPlaylistReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.RcmdPlaylistReq = bilibili.app.listener.v1.RcmdPlaylistReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.RcmdPlaylistReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.RcmdPlaylistReq",
            messageClass = bilibili.app.listener.v1.RcmdPlaylistReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "from",
                        value = bilibili.app.listener.v1.RcmdPlaylistReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.listener.v1.RcmdPlaylistReq::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "need_history",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "needHistory",
                        value = bilibili.app.listener.v1.RcmdPlaylistReq::needHistory
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "need_top_cards",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "needTopCards",
                        value = bilibili.app.listener.v1.RcmdPlaylistReq::needTopCards
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.listener.v1.RcmdPlaylistReq::playerArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RcmdPlaylistResp(
    val list: List<bilibili.app.listener.v1.DetailItem> = emptyList(),
    val historyLen: Long = 0L,
    val topCards: List<bilibili.app.listener.v1.TopCard> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.RcmdPlaylistResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.RcmdPlaylistResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.RcmdPlaylistResp> {
        public val defaultInstance: bilibili.app.listener.v1.RcmdPlaylistResp by lazy { bilibili.app.listener.v1.RcmdPlaylistResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.RcmdPlaylistResp = bilibili.app.listener.v1.RcmdPlaylistResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.RcmdPlaylistResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.RcmdPlaylistResp",
            messageClass = bilibili.app.listener.v1.RcmdPlaylistResp::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.DetailItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.DetailItem.Companion)),
                        jsonName = "list",
                        value = bilibili.app.listener.v1.RcmdPlaylistResp::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "history_len",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "historyLen",
                        value = bilibili.app.listener.v1.RcmdPlaylistResp::historyLen
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_cards",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.listener.v1.TopCard>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.TopCard.Companion)),
                        jsonName = "topCards",
                        value = bilibili.app.listener.v1.RcmdPlaylistResp::topCards
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ResponseUrl(
    val order: Int = 0,
    val length: Long = 0L,
    val size: Long = 0L,
    val ahead: String = "",
    val vhead: String = "",
    val url: String = "",
    val backupUrl: List<String> = emptyList(),
    val md5: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.ResponseUrl = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.ResponseUrl> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.ResponseUrl> {
        public val defaultInstance: bilibili.app.listener.v1.ResponseUrl by lazy { bilibili.app.listener.v1.ResponseUrl() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.ResponseUrl = bilibili.app.listener.v1.ResponseUrl.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.ResponseUrl> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.ResponseUrl",
            messageClass = bilibili.app.listener.v1.ResponseUrl::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "order",
                        value = bilibili.app.listener.v1.ResponseUrl::order
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "length",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "length",
                        value = bilibili.app.listener.v1.ResponseUrl::length
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "size",
                        value = bilibili.app.listener.v1.ResponseUrl::size
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ahead",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "ahead",
                        value = bilibili.app.listener.v1.ResponseUrl::ahead
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vhead",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vhead",
                        value = bilibili.app.listener.v1.ResponseUrl::vhead
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.listener.v1.ResponseUrl::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "backup_url",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "backupUrl",
                        value = bilibili.app.listener.v1.ResponseUrl::backupUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "md5",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "md5",
                        value = bilibili.app.listener.v1.ResponseUrl::md5
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SortOption(
    val order: Int = 0,
    val sortField: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.SortOption = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.SortOption> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.SortOption> {
        public val defaultInstance: bilibili.app.listener.v1.SortOption by lazy { bilibili.app.listener.v1.SortOption() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.SortOption = bilibili.app.listener.v1.SortOption.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.SortOption> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.SortOption",
            messageClass = bilibili.app.listener.v1.SortOption::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "order",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "order",
                        value = bilibili.app.listener.v1.SortOption::order
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sort_field",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "sortField",
                        value = bilibili.app.listener.v1.SortOption::sortField
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThumbUpReq(
    val item: bilibili.app.listener.v1.PlayItem? = null,
    val action: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.ThumbUpReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.ThumbUpReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.ThumbUpReq> {
        public val defaultInstance: bilibili.app.listener.v1.ThumbUpReq by lazy { bilibili.app.listener.v1.ThumbUpReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.ThumbUpReq = bilibili.app.listener.v1.ThumbUpReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.ThumbUpReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.ThumbUpReq",
            messageClass = bilibili.app.listener.v1.ThumbUpReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.ThumbUpReq::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "action",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "action",
                        value = bilibili.app.listener.v1.ThumbUpReq::action
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThumbUpResp(
    val message: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.ThumbUpResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.ThumbUpResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.ThumbUpResp> {
        public val defaultInstance: bilibili.app.listener.v1.ThumbUpResp by lazy { bilibili.app.listener.v1.ThumbUpResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.ThumbUpResp = bilibili.app.listener.v1.ThumbUpResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.ThumbUpResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.ThumbUpResp",
            messageClass = bilibili.app.listener.v1.ThumbUpResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.ThumbUpResp::message
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TopCard(
    val title: String = "",
    val playStyle: Int = 0,
    val cardType: Int = 0,
    val pos: Long = 0L,
    val titleIcon: String = "",
    val card: Card<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Card<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class ListenHistory(listenHistory: bilibili.app.listener.v1.TpcdHistory) : Card<bilibili.app.listener.v1.TpcdHistory>(listenHistory)
        public class FavFolder(favFolder: bilibili.app.listener.v1.TpcdFavFolder) : Card<bilibili.app.listener.v1.TpcdFavFolder>(favFolder)
        public class UpRecall(upRecall: bilibili.app.listener.v1.TpcdUpRecall) : Card<bilibili.app.listener.v1.TpcdUpRecall>(upRecall)
        public class PickToday(pickToday: bilibili.app.listener.v1.TpcdPickToday) : Card<bilibili.app.listener.v1.TpcdPickToday>(pickToday)
    }

    val listenHistory: bilibili.app.listener.v1.TpcdHistory?
        get() = (card as? Card.ListenHistory)?.value
    val favFolder: bilibili.app.listener.v1.TpcdFavFolder?
        get() = (card as? Card.FavFolder)?.value
    val upRecall: bilibili.app.listener.v1.TpcdUpRecall?
        get() = (card as? Card.UpRecall)?.value
    val pickToday: bilibili.app.listener.v1.TpcdPickToday?
        get() = (card as? Card.PickToday)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.TopCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TopCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.TopCard> {
        public val defaultInstance: bilibili.app.listener.v1.TopCard by lazy { bilibili.app.listener.v1.TopCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.TopCard = bilibili.app.listener.v1.TopCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TopCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.TopCard",
            messageClass = bilibili.app.listener.v1.TopCard::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.listener.v1.TopCard::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_style",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "playStyle",
                        value = bilibili.app.listener.v1.TopCard::playStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "cardType",
                        value = bilibili.app.listener.v1.TopCard::cardType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "listen_history",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.TpcdHistory.Companion),
                        oneofMember = true,
                        jsonName = "listenHistory",
                        value = bilibili.app.listener.v1.TopCard::listenHistory
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav_folder",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.TpcdFavFolder.Companion),
                        oneofMember = true,
                        jsonName = "favFolder",
                        value = bilibili.app.listener.v1.TopCard::favFolder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_recall",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.TpcdUpRecall.Companion),
                        oneofMember = true,
                        jsonName = "upRecall",
                        value = bilibili.app.listener.v1.TopCard::upRecall
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pick_today",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.TpcdPickToday.Companion),
                        oneofMember = true,
                        jsonName = "pickToday",
                        value = bilibili.app.listener.v1.TopCard::pickToday
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pos",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pos",
                        value = bilibili.app.listener.v1.TopCard::pos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title_icon",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "titleIcon",
                        value = bilibili.app.listener.v1.TopCard::titleIcon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TpcdFavFolder(
    val item: bilibili.app.listener.v1.DetailItem? = null,
    val text: String = "",
    val pic: String = "",
    val fid: Long = 0L,
    val folderType: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.TpcdFavFolder = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TpcdFavFolder> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.TpcdFavFolder> {
        public val defaultInstance: bilibili.app.listener.v1.TpcdFavFolder by lazy { bilibili.app.listener.v1.TpcdFavFolder() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.TpcdFavFolder = bilibili.app.listener.v1.TpcdFavFolder.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TpcdFavFolder> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.TpcdFavFolder",
            messageClass = bilibili.app.listener.v1.TpcdFavFolder::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.DetailItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.TpcdFavFolder::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.listener.v1.TpcdFavFolder::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pic",
                        value = bilibili.app.listener.v1.TpcdFavFolder::pic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fid",
                        value = bilibili.app.listener.v1.TpcdFavFolder::fid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "folder_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "folderType",
                        value = bilibili.app.listener.v1.TpcdFavFolder::folderType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TpcdHistory(
    val item: bilibili.app.listener.v1.DetailItem? = null,
    val text: String = "",
    val pic: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.TpcdHistory = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TpcdHistory> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.TpcdHistory> {
        public val defaultInstance: bilibili.app.listener.v1.TpcdHistory by lazy { bilibili.app.listener.v1.TpcdHistory() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.TpcdHistory = bilibili.app.listener.v1.TpcdHistory.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TpcdHistory> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.TpcdHistory",
            messageClass = bilibili.app.listener.v1.TpcdHistory::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.DetailItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.TpcdHistory::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.listener.v1.TpcdHistory::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pic",
                        value = bilibili.app.listener.v1.TpcdHistory::pic
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TpcdPickToday(
    val item: bilibili.app.listener.v1.DetailItem? = null,
    val text: String = "",
    val pic: String = "",
    val pickId: Long = 0L,
    val pickCardId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.TpcdPickToday = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TpcdPickToday> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.TpcdPickToday> {
        public val defaultInstance: bilibili.app.listener.v1.TpcdPickToday by lazy { bilibili.app.listener.v1.TpcdPickToday() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.TpcdPickToday = bilibili.app.listener.v1.TpcdPickToday.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TpcdPickToday> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.TpcdPickToday",
            messageClass = bilibili.app.listener.v1.TpcdPickToday::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.DetailItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.TpcdPickToday::item
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.listener.v1.TpcdPickToday::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pic",
                        value = bilibili.app.listener.v1.TpcdPickToday::pic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pick_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pickId",
                        value = bilibili.app.listener.v1.TpcdPickToday::pickId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pick_card_id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pickCardId",
                        value = bilibili.app.listener.v1.TpcdPickToday::pickCardId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TpcdUpRecall(
    val upMid: Long = 0L,
    val text: String = "",
    val avatar: String = "",
    val medialistType: Long = 0L,
    val medialistBizId: Long = 0L,
    val item: bilibili.app.listener.v1.DetailItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.TpcdUpRecall = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TpcdUpRecall> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.TpcdUpRecall> {
        public val defaultInstance: bilibili.app.listener.v1.TpcdUpRecall by lazy { bilibili.app.listener.v1.TpcdUpRecall() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.TpcdUpRecall = bilibili.app.listener.v1.TpcdUpRecall.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TpcdUpRecall> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.TpcdUpRecall",
            messageClass = bilibili.app.listener.v1.TpcdUpRecall::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upMid",
                        value = bilibili.app.listener.v1.TpcdUpRecall::upMid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.listener.v1.TpcdUpRecall::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "avatar",
                        value = bilibili.app.listener.v1.TpcdUpRecall::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medialist_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "medialistType",
                        value = bilibili.app.listener.v1.TpcdUpRecall::medialistType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "medialist_biz_id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "medialistBizId",
                        value = bilibili.app.listener.v1.TpcdUpRecall::medialistBizId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.DetailItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.TpcdUpRecall::item
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TripleLikeReq(
    val item: bilibili.app.listener.v1.PlayItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.TripleLikeReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TripleLikeReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.TripleLikeReq> {
        public val defaultInstance: bilibili.app.listener.v1.TripleLikeReq by lazy { bilibili.app.listener.v1.TripleLikeReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.TripleLikeReq = bilibili.app.listener.v1.TripleLikeReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TripleLikeReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.TripleLikeReq",
            messageClass = bilibili.app.listener.v1.TripleLikeReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.listener.v1.PlayItem.Companion),
                        jsonName = "item",
                        value = bilibili.app.listener.v1.TripleLikeReq::item
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TripleLikeResp(
    val message: String = "",
    val thumbOk: Boolean = false,
    val coinOk: Boolean = false,
    val favOk: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.listener.v1.TripleLikeResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TripleLikeResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.listener.v1.TripleLikeResp> {
        public val defaultInstance: bilibili.app.listener.v1.TripleLikeResp by lazy { bilibili.app.listener.v1.TripleLikeResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.listener.v1.TripleLikeResp = bilibili.app.listener.v1.TripleLikeResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.listener.v1.TripleLikeResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.listener.v1.TripleLikeResp",
            messageClass = bilibili.app.listener.v1.TripleLikeResp::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "message",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "message",
                        value = bilibili.app.listener.v1.TripleLikeResp::message
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "thumb_ok",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "thumbOk",
                        value = bilibili.app.listener.v1.TripleLikeResp::thumbOk
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coin_ok",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "coinOk",
                        value = bilibili.app.listener.v1.TripleLikeResp::coinOk
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav_ok",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "favOk",
                        value = bilibili.app.listener.v1.TripleLikeResp::favOk
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForAuthor")
public fun Author?.orDefault(): bilibili.app.listener.v1.Author = this ?: Author.defaultInstance

private fun Author.protoMergeImpl(plus: pbandk.Message?): Author = (plus as? Author)?.let {
    it.copy(
        relation = relation?.plus(plus.relation) ?: plus.relation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Author.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Author {
    var mid = 0L
    var name = ""
    var avatar = ""
    var relation: bilibili.app.listener.v1.FollowRelation? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> avatar = _fieldValue as String
            4 -> relation = _fieldValue as bilibili.app.listener.v1.FollowRelation
        }
    }

    return Author(mid, name, avatar, relation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBKArcDetailsReq")
public fun BKArcDetailsReq?.orDefault(): bilibili.app.listener.v1.BKArcDetailsReq = this ?: BKArcDetailsReq.defaultInstance

private fun BKArcDetailsReq.protoMergeImpl(plus: pbandk.Message?): BKArcDetailsReq = (plus as? BKArcDetailsReq)?.let {
    it.copy(
        items = items + plus.items,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BKArcDetailsReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BKArcDetailsReq {
    var items: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.PlayItem>? = null
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.PlayItem> }
            2 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
        }
    }

    return BKArcDetailsReq(pbandk.ListWithSize.Builder.fixed(items), playerArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBKArcDetailsResp")
public fun BKArcDetailsResp?.orDefault(): bilibili.app.listener.v1.BKArcDetailsResp = this ?: BKArcDetailsResp.defaultInstance

private fun BKArcDetailsResp.protoMergeImpl(plus: pbandk.Message?): BKArcDetailsResp = (plus as? BKArcDetailsResp)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BKArcDetailsResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BKArcDetailsResp {
    var list: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.DetailItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.DetailItem> }
        }
    }

    return BKArcDetailsResp(pbandk.ListWithSize.Builder.fixed(list), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBKArchive")
public fun BKArchive?.orDefault(): bilibili.app.listener.v1.BKArchive = this ?: BKArchive.defaultInstance

private fun BKArchive.protoMergeImpl(plus: pbandk.Message?): BKArchive = (plus as? BKArchive)?.let {
    it.copy(
        rights = rights?.plus(plus.rights) ?: plus.rights,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BKArchive.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BKArchive {
    var oid = 0L
    var title = ""
    var cover = ""
    var desc = ""
    var duration = 0L
    var rid = 0
    var rname = ""
    var publish = 0L
    var displayedOid = ""
    var copyright = 0
    var rights: bilibili.app.listener.v1.BKArcRights? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> oid = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> cover = _fieldValue as String
            4 -> desc = _fieldValue as String
            5 -> duration = _fieldValue as Long
            6 -> rid = _fieldValue as Int
            7 -> rname = _fieldValue as String
            8 -> publish = _fieldValue as Long
            9 -> displayedOid = _fieldValue as String
            10 -> copyright = _fieldValue as Int
            11 -> rights = _fieldValue as bilibili.app.listener.v1.BKArcRights
        }
    }

    return BKArchive(oid, title, cover, desc,
        duration, rid, rname, publish,
        displayedOid, copyright, rights, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBKArcPart")
public fun BKArcPart?.orDefault(): bilibili.app.listener.v1.BKArcPart = this ?: BKArcPart.defaultInstance

private fun BKArcPart.protoMergeImpl(plus: pbandk.Message?): BKArcPart = (plus as? BKArcPart)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BKArcPart.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BKArcPart {
    var oid = 0L
    var subId = 0L
    var title = ""
    var duration = 0L
    var page = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> oid = _fieldValue as Long
            2 -> subId = _fieldValue as Long
            3 -> title = _fieldValue as String
            4 -> duration = _fieldValue as Long
            5 -> page = _fieldValue as Int
        }
    }

    return BKArcPart(oid, subId, title, duration,
        page, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBKArcRights")
public fun BKArcRights?.orDefault(): bilibili.app.listener.v1.BKArcRights = this ?: BKArcRights.defaultInstance

private fun BKArcRights.protoMergeImpl(plus: pbandk.Message?): BKArcRights = (plus as? BKArcRights)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BKArcRights.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BKArcRights {
    var noReprint = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> noReprint = _fieldValue as Int
        }
    }

    return BKArcRights(noReprint, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBKStat")
public fun BKStat?.orDefault(): bilibili.app.listener.v1.BKStat = this ?: BKStat.defaultInstance

private fun BKStat.protoMergeImpl(plus: pbandk.Message?): BKStat = (plus as? BKStat)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BKStat.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BKStat {
    var like = 0
    var coin = 0
    var favourite = 0
    var reply = 0
    var share = 0
    var view = 0
    var hasLike = false
    var hasCoin = false
    var hasFav = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> like = _fieldValue as Int
            2 -> coin = _fieldValue as Int
            3 -> favourite = _fieldValue as Int
            4 -> reply = _fieldValue as Int
            5 -> share = _fieldValue as Int
            6 -> view = _fieldValue as Int
            7 -> hasLike = _fieldValue as Boolean
            8 -> hasCoin = _fieldValue as Boolean
            9 -> hasFav = _fieldValue as Boolean
        }
    }

    return BKStat(like, coin, favourite, reply,
        share, view, hasLike, hasCoin,
        hasFav, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardModule")
public fun CardModule?.orDefault(): bilibili.app.listener.v1.CardModule = this ?: CardModule.defaultInstance

private fun CardModule.protoMergeImpl(plus: pbandk.Message?): CardModule = (plus as? CardModule)?.let {
    it.copy(
        module = when {
            module is CardModule.Module.ModuleHeader && plus.module is CardModule.Module.ModuleHeader ->
                CardModule.Module.ModuleHeader(module.value + plus.module.value)
            module is CardModule.Module.ModuleArchive && plus.module is CardModule.Module.ModuleArchive ->
                CardModule.Module.ModuleArchive(module.value + plus.module.value)
            module is CardModule.Module.ModuleCbtn && plus.module is CardModule.Module.ModuleCbtn ->
                CardModule.Module.ModuleCbtn(module.value + plus.module.value)
            else ->
                plus.module ?: module
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardModule.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardModule {
    var moduleType = 0
    var module: CardModule.Module<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> moduleType = _fieldValue as Int
            2 -> module = CardModule.Module.ModuleHeader(_fieldValue as bilibili.app.listener.v1.PkcmHeader)
            3 -> module = CardModule.Module.ModuleArchive(_fieldValue as bilibili.app.listener.v1.PkcmArchive)
            4 -> module = CardModule.Module.ModuleCbtn(_fieldValue as bilibili.app.listener.v1.PkcmCenterButton)
        }
    }

    return CardModule(moduleType, module, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForClickReq")
public fun ClickReq?.orDefault(): bilibili.app.listener.v1.ClickReq = this ?: ClickReq.defaultInstance

private fun ClickReq.protoMergeImpl(plus: pbandk.Message?): ClickReq = (plus as? ClickReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ClickReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ClickReq {
    var sid = 0L
    var action = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sid = _fieldValue as Long
            2 -> action = _fieldValue as Int
        }
    }

    return ClickReq(sid, action, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForClickResp")
public fun ClickResp?.orDefault(): bilibili.app.listener.v1.ClickResp = this ?: ClickResp.defaultInstance

private fun ClickResp.protoMergeImpl(plus: pbandk.Message?): ClickResp = (plus as? ClickResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ClickResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ClickResp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return ClickResp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCoinAddReq")
public fun CoinAddReq?.orDefault(): bilibili.app.listener.v1.CoinAddReq = this ?: CoinAddReq.defaultInstance

private fun CoinAddReq.protoMergeImpl(plus: pbandk.Message?): CoinAddReq = (plus as? CoinAddReq)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CoinAddReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CoinAddReq {
    var item: bilibili.app.listener.v1.PlayItem? = null
    var num = 0
    var thumbUp = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
            2 -> num = _fieldValue as Int
            3 -> thumbUp = _fieldValue as Boolean
        }
    }

    return CoinAddReq(item, num, thumbUp, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCoinAddResp")
public fun CoinAddResp?.orDefault(): bilibili.app.listener.v1.CoinAddResp = this ?: CoinAddResp.defaultInstance

private fun CoinAddResp.protoMergeImpl(plus: pbandk.Message?): CoinAddResp = (plus as? CoinAddResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CoinAddResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CoinAddResp {
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> message = _fieldValue as String
        }
    }

    return CoinAddResp(message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDashItem")
public fun DashItem?.orDefault(): bilibili.app.listener.v1.DashItem = this ?: DashItem.defaultInstance

private fun DashItem.protoMergeImpl(plus: pbandk.Message?): DashItem = (plus as? DashItem)?.let {
    it.copy(
        backupUrl = backupUrl + plus.backupUrl,
        segmentBase = segmentBase?.plus(plus.segmentBase) ?: plus.segmentBase,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DashItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DashItem {
    var id = 0
    var baseUrl = ""
    var backupUrl: pbandk.ListWithSize.Builder<String>? = null
    var bandwidth = 0
    var mimeType = ""
    var codecs = ""
    var segmentBase: bilibili.app.listener.v1.DashSegmentBase? = null
    var codecid = 0
    var md5 = ""
    var size = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Int
            2 -> baseUrl = _fieldValue as String
            3 -> backupUrl = (backupUrl ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            4 -> bandwidth = _fieldValue as Int
            5 -> mimeType = _fieldValue as String
            6 -> codecs = _fieldValue as String
            12 -> segmentBase = _fieldValue as bilibili.app.listener.v1.DashSegmentBase
            13 -> codecid = _fieldValue as Int
            14 -> md5 = _fieldValue as String
            15 -> size = _fieldValue as Long
        }
    }

    return DashItem(id, baseUrl, pbandk.ListWithSize.Builder.fixed(backupUrl), bandwidth,
        mimeType, codecs, segmentBase, codecid,
        md5, size, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDashSegmentBase")
public fun DashSegmentBase?.orDefault(): bilibili.app.listener.v1.DashSegmentBase = this ?: DashSegmentBase.defaultInstance

private fun DashSegmentBase.protoMergeImpl(plus: pbandk.Message?): DashSegmentBase = (plus as? DashSegmentBase)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DashSegmentBase.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DashSegmentBase {
    var initialization = ""
    var indexRange = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> initialization = _fieldValue as String
            2 -> indexRange = _fieldValue as String
        }
    }

    return DashSegmentBase(initialization, indexRange, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDetailItem")
public fun DetailItem?.orDefault(): bilibili.app.listener.v1.DetailItem = this ?: DetailItem.defaultInstance

private fun DetailItem.protoMergeImpl(plus: pbandk.Message?): DetailItem = (plus as? DetailItem)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        arc = arc?.plus(plus.arc) ?: plus.arc,
        parts = parts + plus.parts,
        owner = owner?.plus(plus.owner) ?: plus.owner,
        stat = stat?.plus(plus.stat) ?: plus.stat,
        playerInfo = playerInfo + plus.playerInfo,
        associatedItem = associatedItem?.plus(plus.associatedItem) ?: plus.associatedItem,
        deviceType = deviceType?.plus(plus.deviceType) ?: plus.deviceType,
        ugcSeasonInfo = ugcSeasonInfo?.plus(plus.ugcSeasonInfo) ?: plus.ugcSeasonInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DetailItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DetailItem {
    var item: bilibili.app.listener.v1.PlayItem? = null
    var arc: bilibili.app.listener.v1.BKArchive? = null
    var parts: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.BKArcPart>? = null
    var owner: bilibili.app.listener.v1.Author? = null
    var stat: bilibili.app.listener.v1.BKStat? = null
    var lastPart = 0L
    var progress = 0L
    var playable = 0
    var message = ""
    var playerInfo: pbandk.MessageMap.Builder<Long, bilibili.app.listener.v1.PlayInfo?>? = null
    var associatedItem: bilibili.app.listener.v1.PlayItem? = null
    var lastPlayTime = 0L
    var historyTag = ""
    var deviceType: bilibili.app.interfaces.v1.DeviceType? = null
    var ugcSeasonInfo: bilibili.app.listener.v1.FavFolder? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
            2 -> arc = _fieldValue as bilibili.app.listener.v1.BKArchive
            3 -> parts = (parts ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.BKArcPart> }
            4 -> owner = _fieldValue as bilibili.app.listener.v1.Author
            5 -> stat = _fieldValue as bilibili.app.listener.v1.BKStat
            6 -> lastPart = _fieldValue as Long
            7 -> progress = _fieldValue as Long
            8 -> playable = _fieldValue as Int
            9 -> message = _fieldValue as String
            10 -> playerInfo = (playerInfo ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<Long, bilibili.app.listener.v1.PlayInfo?>> }
            11 -> associatedItem = _fieldValue as bilibili.app.listener.v1.PlayItem
            12 -> lastPlayTime = _fieldValue as Long
            13 -> historyTag = _fieldValue as String
            14 -> deviceType = _fieldValue as bilibili.app.interfaces.v1.DeviceType
            15 -> ugcSeasonInfo = _fieldValue as bilibili.app.listener.v1.FavFolder
        }
    }

    return DetailItem(item, arc, pbandk.ListWithSize.Builder.fixed(parts), owner,
        stat, lastPart, progress, playable,
        message, pbandk.MessageMap.Builder.fixed(playerInfo), associatedItem, lastPlayTime,
        historyTag, deviceType, ugcSeasonInfo, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDetailItemPlayerInfoEntry")
public fun DetailItem.PlayerInfoEntry?.orDefault(): bilibili.app.listener.v1.DetailItem.PlayerInfoEntry = this ?: DetailItem.PlayerInfoEntry.defaultInstance

private fun DetailItem.PlayerInfoEntry.protoMergeImpl(plus: pbandk.Message?): DetailItem.PlayerInfoEntry = (plus as? DetailItem.PlayerInfoEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DetailItem.PlayerInfoEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DetailItem.PlayerInfoEntry {
    var key = 0L
    var value: bilibili.app.listener.v1.PlayInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as Long
            2 -> value = _fieldValue as bilibili.app.listener.v1.PlayInfo
        }
    }

    return DetailItem.PlayerInfoEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEventReq")
public fun EventReq?.orDefault(): bilibili.app.listener.v1.EventReq = this ?: EventReq.defaultInstance

private fun EventReq.protoMergeImpl(plus: pbandk.Message?): EventReq = (plus as? EventReq)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EventReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EventReq {
    var eventType = 0
    var item: bilibili.app.listener.v1.PlayItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> eventType = _fieldValue as Int
            2 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
        }
    }

    return EventReq(eventType, item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEventResp")
public fun EventResp?.orDefault(): bilibili.app.listener.v1.EventResp = this ?: EventResp.defaultInstance

private fun EventResp.protoMergeImpl(plus: pbandk.Message?): EventResp = (plus as? EventResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EventResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EventResp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return EventResp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEventTracking")
public fun EventTracking?.orDefault(): bilibili.app.listener.v1.EventTracking = this ?: EventTracking.defaultInstance

private fun EventTracking.protoMergeImpl(plus: pbandk.Message?): EventTracking = (plus as? EventTracking)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EventTracking.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EventTracking {
    var operator = ""
    var batch = ""
    var trackId = ""
    var entityType = ""
    var entityId = ""
    var trackJson = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> operator = _fieldValue as String
            2 -> batch = _fieldValue as String
            3 -> trackId = _fieldValue as String
            4 -> entityType = _fieldValue as String
            5 -> entityId = _fieldValue as String
            6 -> trackJson = _fieldValue as String
        }
    }

    return EventTracking(operator, batch, trackId, entityType,
        entityId, trackJson, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavFolder")
public fun FavFolder?.orDefault(): bilibili.app.listener.v1.FavFolder = this ?: FavFolder.defaultInstance

private fun FavFolder.protoMergeImpl(plus: pbandk.Message?): FavFolder = (plus as? FavFolder)?.let {
    it.copy(
        owner = owner?.plus(plus.owner) ?: plus.owner,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavFolder.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavFolder {
    var fid = 0L
    var folderType = 0
    var owner: bilibili.app.listener.v1.FavFolderAuthor? = null
    var name = ""
    var cover = ""
    var desc = ""
    var count = 0
    var attr = 0
    var state = 0
    var favored = 0
    var ctime = 0L
    var mtime = 0L
    var statFavCnt = 0
    var statShareCnt = 0
    var statLikeCnt = 0
    var statPlayCnt = 0
    var statReplyCnt = 0
    var favState = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> fid = _fieldValue as Long
            2 -> folderType = _fieldValue as Int
            3 -> owner = _fieldValue as bilibili.app.listener.v1.FavFolderAuthor
            4 -> name = _fieldValue as String
            5 -> cover = _fieldValue as String
            6 -> desc = _fieldValue as String
            7 -> count = _fieldValue as Int
            8 -> attr = _fieldValue as Int
            9 -> state = _fieldValue as Int
            10 -> favored = _fieldValue as Int
            11 -> ctime = _fieldValue as Long
            12 -> mtime = _fieldValue as Long
            13 -> statFavCnt = _fieldValue as Int
            14 -> statShareCnt = _fieldValue as Int
            15 -> statLikeCnt = _fieldValue as Int
            16 -> statPlayCnt = _fieldValue as Int
            17 -> statReplyCnt = _fieldValue as Int
            18 -> favState = _fieldValue as Int
        }
    }

    return FavFolder(fid, folderType, owner, name,
        cover, desc, count, attr,
        state, favored, ctime, mtime,
        statFavCnt, statShareCnt, statLikeCnt, statPlayCnt,
        statReplyCnt, favState, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavFolderAction")
public fun FavFolderAction?.orDefault(): bilibili.app.listener.v1.FavFolderAction = this ?: FavFolderAction.defaultInstance

private fun FavFolderAction.protoMergeImpl(plus: pbandk.Message?): FavFolderAction = (plus as? FavFolderAction)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavFolderAction.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavFolderAction {
    var fid = 0L
    var folderType = 0
    var action = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> fid = _fieldValue as Long
            2 -> folderType = _fieldValue as Int
            3 -> action = _fieldValue as Int
        }
    }

    return FavFolderAction(fid, folderType, action, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavFolderAuthor")
public fun FavFolderAuthor?.orDefault(): bilibili.app.listener.v1.FavFolderAuthor = this ?: FavFolderAuthor.defaultInstance

private fun FavFolderAuthor.protoMergeImpl(plus: pbandk.Message?): FavFolderAuthor = (plus as? FavFolderAuthor)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavFolderAuthor.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavFolderAuthor {
    var mid = 0L
    var name = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
        }
    }

    return FavFolderAuthor(mid, name, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavFolderCreateReq")
public fun FavFolderCreateReq?.orDefault(): bilibili.app.listener.v1.FavFolderCreateReq = this ?: FavFolderCreateReq.defaultInstance

private fun FavFolderCreateReq.protoMergeImpl(plus: pbandk.Message?): FavFolderCreateReq = (plus as? FavFolderCreateReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavFolderCreateReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavFolderCreateReq {
    var name = ""
    var desc = ""
    var public = 0
    var folderType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> name = _fieldValue as String
            2 -> desc = _fieldValue as String
            3 -> public = _fieldValue as Int
            4 -> folderType = _fieldValue as Int
        }
    }

    return FavFolderCreateReq(name, desc, public, folderType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavFolderCreateResp")
public fun FavFolderCreateResp?.orDefault(): bilibili.app.listener.v1.FavFolderCreateResp = this ?: FavFolderCreateResp.defaultInstance

private fun FavFolderCreateResp.protoMergeImpl(plus: pbandk.Message?): FavFolderCreateResp = (plus as? FavFolderCreateResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavFolderCreateResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavFolderCreateResp {
    var fid = 0L
    var folderType = 0
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> fid = _fieldValue as Long
            2 -> folderType = _fieldValue as Int
            3 -> message = _fieldValue as String
        }
    }

    return FavFolderCreateResp(fid, folderType, message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavFolderDeleteReq")
public fun FavFolderDeleteReq?.orDefault(): bilibili.app.listener.v1.FavFolderDeleteReq = this ?: FavFolderDeleteReq.defaultInstance

private fun FavFolderDeleteReq.protoMergeImpl(plus: pbandk.Message?): FavFolderDeleteReq = (plus as? FavFolderDeleteReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavFolderDeleteReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavFolderDeleteReq {
    var fid = 0L
    var folderType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> fid = _fieldValue as Long
            2 -> folderType = _fieldValue as Int
        }
    }

    return FavFolderDeleteReq(fid, folderType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavFolderDeleteResp")
public fun FavFolderDeleteResp?.orDefault(): bilibili.app.listener.v1.FavFolderDeleteResp = this ?: FavFolderDeleteResp.defaultInstance

private fun FavFolderDeleteResp.protoMergeImpl(plus: pbandk.Message?): FavFolderDeleteResp = (plus as? FavFolderDeleteResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavFolderDeleteResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavFolderDeleteResp {
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> message = _fieldValue as String
        }
    }

    return FavFolderDeleteResp(message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavFolderDetailReq")
public fun FavFolderDetailReq?.orDefault(): bilibili.app.listener.v1.FavFolderDetailReq = this ?: FavFolderDetailReq.defaultInstance

private fun FavFolderDetailReq.protoMergeImpl(plus: pbandk.Message?): FavFolderDetailReq = (plus as? FavFolderDetailReq)?.let {
    it.copy(
        lastItem = lastItem?.plus(plus.lastItem) ?: plus.lastItem,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavFolderDetailReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavFolderDetailReq {
    var fid = 0L
    var folderType = 0
    var favMid = 0L
    var lastItem: bilibili.app.listener.v1.FavItem? = null
    var pageSize = 0
    var needFolderInfo = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> fid = _fieldValue as Long
            2 -> folderType = _fieldValue as Int
            3 -> favMid = _fieldValue as Long
            4 -> lastItem = _fieldValue as bilibili.app.listener.v1.FavItem
            5 -> pageSize = _fieldValue as Int
            6 -> needFolderInfo = _fieldValue as Boolean
        }
    }

    return FavFolderDetailReq(fid, folderType, favMid, lastItem,
        pageSize, needFolderInfo, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavFolderDetailResp")
public fun FavFolderDetailResp?.orDefault(): bilibili.app.listener.v1.FavFolderDetailResp = this ?: FavFolderDetailResp.defaultInstance

private fun FavFolderDetailResp.protoMergeImpl(plus: pbandk.Message?): FavFolderDetailResp = (plus as? FavFolderDetailResp)?.let {
    it.copy(
        list = list + plus.list,
        folderInfo = folderInfo?.plus(plus.folderInfo) ?: plus.folderInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavFolderDetailResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavFolderDetailResp {
    var total = 0
    var reachEnd = false
    var list: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.FavItemDetail>? = null
    var folderInfo: bilibili.app.listener.v1.FavFolder? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> total = _fieldValue as Int
            2 -> reachEnd = _fieldValue as Boolean
            3 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.FavItemDetail> }
            4 -> folderInfo = _fieldValue as bilibili.app.listener.v1.FavFolder
        }
    }

    return FavFolderDetailResp(total, reachEnd, pbandk.ListWithSize.Builder.fixed(list), folderInfo, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavFolderListReq")
public fun FavFolderListReq?.orDefault(): bilibili.app.listener.v1.FavFolderListReq = this ?: FavFolderListReq.defaultInstance

private fun FavFolderListReq.protoMergeImpl(plus: pbandk.Message?): FavFolderListReq = (plus as? FavFolderListReq)?.let {
    it.copy(
        folderTypes = folderTypes + plus.folderTypes,
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavFolderListReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavFolderListReq {
    var folderTypes: pbandk.ListWithSize.Builder<Int>? = null
    var item: bilibili.app.listener.v1.PlayItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> folderTypes = (folderTypes ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Int> }
            2 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
        }
    }

    return FavFolderListReq(pbandk.ListWithSize.Builder.fixed(folderTypes), item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavFolderListResp")
public fun FavFolderListResp?.orDefault(): bilibili.app.listener.v1.FavFolderListResp = this ?: FavFolderListResp.defaultInstance

private fun FavFolderListResp.protoMergeImpl(plus: pbandk.Message?): FavFolderListResp = (plus as? FavFolderListResp)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavFolderListResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavFolderListResp {
    var list: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.FavFolder>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.FavFolder> }
        }
    }

    return FavFolderListResp(pbandk.ListWithSize.Builder.fixed(list), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavFolderMeta")
public fun FavFolderMeta?.orDefault(): bilibili.app.listener.v1.FavFolderMeta = this ?: FavFolderMeta.defaultInstance

private fun FavFolderMeta.protoMergeImpl(plus: pbandk.Message?): FavFolderMeta = (plus as? FavFolderMeta)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavFolderMeta.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavFolderMeta {
    var fid = 0L
    var folderType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> fid = _fieldValue as Long
            2 -> folderType = _fieldValue as Int
        }
    }

    return FavFolderMeta(fid, folderType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavItem")
public fun FavItem?.orDefault(): bilibili.app.listener.v1.FavItem = this ?: FavItem.defaultInstance

private fun FavItem.protoMergeImpl(plus: pbandk.Message?): FavItem = (plus as? FavItem)?.let {
    it.copy(
        et = et?.plus(plus.et) ?: plus.et,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavItem {
    var itemType = 0
    var oid = 0L
    var fid = 0L
    var mid = 0L
    var mtime = 0L
    var ctime = 0L
    var et: bilibili.app.listener.v1.EventTracking? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> itemType = _fieldValue as Int
            2 -> oid = _fieldValue as Long
            3 -> fid = _fieldValue as Long
            4 -> mid = _fieldValue as Long
            5 -> mtime = _fieldValue as Long
            6 -> ctime = _fieldValue as Long
            7 -> et = _fieldValue as bilibili.app.listener.v1.EventTracking
        }
    }

    return FavItem(itemType, oid, fid, mid,
        mtime, ctime, et, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavItemAddReq")
public fun FavItemAddReq?.orDefault(): bilibili.app.listener.v1.FavItemAddReq = this ?: FavItemAddReq.defaultInstance

private fun FavItemAddReq.protoMergeImpl(plus: pbandk.Message?): FavItemAddReq = (plus as? FavItemAddReq)?.let {
    it.copy(
        item = when {
            item is FavItemAddReq.Item.Play && plus.item is FavItemAddReq.Item.Play ->
                FavItemAddReq.Item.Play(item.value + plus.item.value)
            item is FavItemAddReq.Item.Fav && plus.item is FavItemAddReq.Item.Fav ->
                FavItemAddReq.Item.Fav(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavItemAddReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavItemAddReq {
    var fid = 0L
    var folderType = 0
    var item: FavItemAddReq.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> fid = _fieldValue as Long
            2 -> folderType = _fieldValue as Int
            3 -> item = FavItemAddReq.Item.Play(_fieldValue as bilibili.app.listener.v1.PlayItem)
            4 -> item = FavItemAddReq.Item.Fav(_fieldValue as bilibili.app.listener.v1.FavItem)
        }
    }

    return FavItemAddReq(fid, folderType, item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavItemAddResp")
public fun FavItemAddResp?.orDefault(): bilibili.app.listener.v1.FavItemAddResp = this ?: FavItemAddResp.defaultInstance

private fun FavItemAddResp.protoMergeImpl(plus: pbandk.Message?): FavItemAddResp = (plus as? FavItemAddResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavItemAddResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavItemAddResp {
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> message = _fieldValue as String
        }
    }

    return FavItemAddResp(message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavItemAuthor")
public fun FavItemAuthor?.orDefault(): bilibili.app.listener.v1.FavItemAuthor = this ?: FavItemAuthor.defaultInstance

private fun FavItemAuthor.protoMergeImpl(plus: pbandk.Message?): FavItemAuthor = (plus as? FavItemAuthor)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavItemAuthor.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavItemAuthor {
    var mid = 0L
    var name = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
        }
    }

    return FavItemAuthor(mid, name, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavItemBatchReq")
public fun FavItemBatchReq?.orDefault(): bilibili.app.listener.v1.FavItemBatchReq = this ?: FavItemBatchReq.defaultInstance

private fun FavItemBatchReq.protoMergeImpl(plus: pbandk.Message?): FavItemBatchReq = (plus as? FavItemBatchReq)?.let {
    it.copy(
        actions = actions + plus.actions,
        item = when {
            item is FavItemBatchReq.Item.Play && plus.item is FavItemBatchReq.Item.Play ->
                FavItemBatchReq.Item.Play(item.value + plus.item.value)
            item is FavItemBatchReq.Item.Fav && plus.item is FavItemBatchReq.Item.Fav ->
                FavItemBatchReq.Item.Fav(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavItemBatchReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavItemBatchReq {
    var actions: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.FavFolderAction>? = null
    var item: FavItemBatchReq.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> actions = (actions ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.FavFolderAction> }
            2 -> item = FavItemBatchReq.Item.Play(_fieldValue as bilibili.app.listener.v1.PlayItem)
            3 -> item = FavItemBatchReq.Item.Fav(_fieldValue as bilibili.app.listener.v1.FavItem)
        }
    }

    return FavItemBatchReq(pbandk.ListWithSize.Builder.fixed(actions), item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavItemBatchResp")
public fun FavItemBatchResp?.orDefault(): bilibili.app.listener.v1.FavItemBatchResp = this ?: FavItemBatchResp.defaultInstance

private fun FavItemBatchResp.protoMergeImpl(plus: pbandk.Message?): FavItemBatchResp = (plus as? FavItemBatchResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavItemBatchResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavItemBatchResp {
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> message = _fieldValue as String
        }
    }

    return FavItemBatchResp(message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavItemDelReq")
public fun FavItemDelReq?.orDefault(): bilibili.app.listener.v1.FavItemDelReq = this ?: FavItemDelReq.defaultInstance

private fun FavItemDelReq.protoMergeImpl(plus: pbandk.Message?): FavItemDelReq = (plus as? FavItemDelReq)?.let {
    it.copy(
        item = when {
            item is FavItemDelReq.Item.Play && plus.item is FavItemDelReq.Item.Play ->
                FavItemDelReq.Item.Play(item.value + plus.item.value)
            item is FavItemDelReq.Item.Fav && plus.item is FavItemDelReq.Item.Fav ->
                FavItemDelReq.Item.Fav(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavItemDelReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavItemDelReq {
    var fid = 0L
    var folderType = 0
    var item: FavItemDelReq.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> fid = _fieldValue as Long
            2 -> folderType = _fieldValue as Int
            3 -> item = FavItemDelReq.Item.Play(_fieldValue as bilibili.app.listener.v1.PlayItem)
            4 -> item = FavItemDelReq.Item.Fav(_fieldValue as bilibili.app.listener.v1.FavItem)
        }
    }

    return FavItemDelReq(fid, folderType, item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavItemDelResp")
public fun FavItemDelResp?.orDefault(): bilibili.app.listener.v1.FavItemDelResp = this ?: FavItemDelResp.defaultInstance

private fun FavItemDelResp.protoMergeImpl(plus: pbandk.Message?): FavItemDelResp = (plus as? FavItemDelResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavItemDelResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavItemDelResp {
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> message = _fieldValue as String
        }
    }

    return FavItemDelResp(message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavItemDetail")
public fun FavItemDetail?.orDefault(): bilibili.app.listener.v1.FavItemDetail = this ?: FavItemDetail.defaultInstance

private fun FavItemDetail.protoMergeImpl(plus: pbandk.Message?): FavItemDetail = (plus as? FavItemDetail)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        owner = owner?.plus(plus.owner) ?: plus.owner,
        stat = stat?.plus(plus.stat) ?: plus.stat,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavItemDetail.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavItemDetail {
    var item: bilibili.app.listener.v1.FavItem? = null
    var owner: bilibili.app.listener.v1.FavItemAuthor? = null
    var stat: bilibili.app.listener.v1.FavItemStat? = null
    var cover = ""
    var name = ""
    var duration = 0L
    var state = 0
    var message = ""
    var parts = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.FavItem
            2 -> owner = _fieldValue as bilibili.app.listener.v1.FavItemAuthor
            3 -> stat = _fieldValue as bilibili.app.listener.v1.FavItemStat
            4 -> cover = _fieldValue as String
            5 -> name = _fieldValue as String
            6 -> duration = _fieldValue as Long
            7 -> state = _fieldValue as Int
            8 -> message = _fieldValue as String
            9 -> parts = _fieldValue as Int
        }
    }

    return FavItemDetail(item, owner, stat, cover,
        name, duration, state, message,
        parts, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavItemStat")
public fun FavItemStat?.orDefault(): bilibili.app.listener.v1.FavItemStat = this ?: FavItemStat.defaultInstance

private fun FavItemStat.protoMergeImpl(plus: pbandk.Message?): FavItemStat = (plus as? FavItemStat)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavItemStat.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavItemStat {
    var view = 0
    var reply = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> view = _fieldValue as Int
            2 -> reply = _fieldValue as Int
        }
    }

    return FavItemStat(view, reply, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavoredInAnyFoldersReq")
public fun FavoredInAnyFoldersReq?.orDefault(): bilibili.app.listener.v1.FavoredInAnyFoldersReq = this ?: FavoredInAnyFoldersReq.defaultInstance

private fun FavoredInAnyFoldersReq.protoMergeImpl(plus: pbandk.Message?): FavoredInAnyFoldersReq = (plus as? FavoredInAnyFoldersReq)?.let {
    it.copy(
        folderTypes = folderTypes + plus.folderTypes,
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavoredInAnyFoldersReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavoredInAnyFoldersReq {
    var folderTypes: pbandk.ListWithSize.Builder<Int>? = null
    var item: bilibili.app.listener.v1.PlayItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> folderTypes = (folderTypes ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Int> }
            2 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
        }
    }

    return FavoredInAnyFoldersReq(pbandk.ListWithSize.Builder.fixed(folderTypes), item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavoredInAnyFoldersResp")
public fun FavoredInAnyFoldersResp?.orDefault(): bilibili.app.listener.v1.FavoredInAnyFoldersResp = this ?: FavoredInAnyFoldersResp.defaultInstance

private fun FavoredInAnyFoldersResp.protoMergeImpl(plus: pbandk.Message?): FavoredInAnyFoldersResp = (plus as? FavoredInAnyFoldersResp)?.let {
    it.copy(
        folders = folders + plus.folders,
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavoredInAnyFoldersResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavoredInAnyFoldersResp {
    var folders: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.FavFolderMeta>? = null
    var item: bilibili.app.listener.v1.PlayItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> folders = (folders ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.FavFolderMeta> }
            2 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
        }
    }

    return FavoredInAnyFoldersResp(pbandk.ListWithSize.Builder.fixed(folders), item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavTabShowReq")
public fun FavTabShowReq?.orDefault(): bilibili.app.listener.v1.FavTabShowReq = this ?: FavTabShowReq.defaultInstance

private fun FavTabShowReq.protoMergeImpl(plus: pbandk.Message?): FavTabShowReq = (plus as? FavTabShowReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavTabShowReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavTabShowReq {
    var mid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
        }
    }

    return FavTabShowReq(mid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFavTabShowResp")
public fun FavTabShowResp?.orDefault(): bilibili.app.listener.v1.FavTabShowResp = this ?: FavTabShowResp.defaultInstance

private fun FavTabShowResp.protoMergeImpl(plus: pbandk.Message?): FavTabShowResp = (plus as? FavTabShowResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FavTabShowResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FavTabShowResp {
    var showMenu = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> showMenu = _fieldValue as Boolean
        }
    }

    return FavTabShowResp(showMenu, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFollowRelation")
public fun FollowRelation?.orDefault(): bilibili.app.listener.v1.FollowRelation = this ?: FollowRelation.defaultInstance

private fun FollowRelation.protoMergeImpl(plus: pbandk.Message?): FollowRelation = (plus as? FollowRelation)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FollowRelation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FollowRelation {
    var status = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> status = _fieldValue as Int
        }
    }

    return FollowRelation(status, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForFormatDescription")
public fun FormatDescription?.orDefault(): bilibili.app.listener.v1.FormatDescription = this ?: FormatDescription.defaultInstance

private fun FormatDescription.protoMergeImpl(plus: pbandk.Message?): FormatDescription = (plus as? FormatDescription)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun FormatDescription.Companion.decodeWithImpl(u: pbandk.MessageDecoder): FormatDescription {
    var quality = 0
    var format = ""
    var description = ""
    var displayDesc = ""
    var superscript = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> quality = _fieldValue as Int
            2 -> format = _fieldValue as String
            3 -> description = _fieldValue as String
            4 -> displayDesc = _fieldValue as String
            5 -> superscript = _fieldValue as String
        }
    }

    return FormatDescription(quality, format, description, displayDesc,
        superscript, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMainFavMusicMenuListReq")
public fun MainFavMusicMenuListReq?.orDefault(): bilibili.app.listener.v1.MainFavMusicMenuListReq = this ?: MainFavMusicMenuListReq.defaultInstance

private fun MainFavMusicMenuListReq.protoMergeImpl(plus: pbandk.Message?): MainFavMusicMenuListReq = (plus as? MainFavMusicMenuListReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MainFavMusicMenuListReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MainFavMusicMenuListReq {
    var tabType = 0
    var offset = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> tabType = _fieldValue as Int
            2 -> offset = _fieldValue as String
        }
    }

    return MainFavMusicMenuListReq(tabType, offset, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMainFavMusicMenuListResp")
public fun MainFavMusicMenuListResp?.orDefault(): bilibili.app.listener.v1.MainFavMusicMenuListResp = this ?: MainFavMusicMenuListResp.defaultInstance

private fun MainFavMusicMenuListResp.protoMergeImpl(plus: pbandk.Message?): MainFavMusicMenuListResp = (plus as? MainFavMusicMenuListResp)?.let {
    it.copy(
        menuList = menuList + plus.menuList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MainFavMusicMenuListResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MainFavMusicMenuListResp {
    var tabType = 0
    var menuList: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.MusicMenu>? = null
    var hasMore = false
    var offset = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> tabType = _fieldValue as Int
            2 -> menuList = (menuList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.MusicMenu> }
            3 -> hasMore = _fieldValue as Boolean
            4 -> offset = _fieldValue as String
        }
    }

    return MainFavMusicMenuListResp(tabType, pbandk.ListWithSize.Builder.fixed(menuList), hasMore, offset, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMainFavMusicSubTabListReq")
public fun MainFavMusicSubTabListReq?.orDefault(): bilibili.app.listener.v1.MainFavMusicSubTabListReq = this ?: MainFavMusicSubTabListReq.defaultInstance

private fun MainFavMusicSubTabListReq.protoMergeImpl(plus: pbandk.Message?): MainFavMusicSubTabListReq = (plus as? MainFavMusicSubTabListReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MainFavMusicSubTabListReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MainFavMusicSubTabListReq {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return MainFavMusicSubTabListReq(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMainFavMusicSubTabListResp")
public fun MainFavMusicSubTabListResp?.orDefault(): bilibili.app.listener.v1.MainFavMusicSubTabListResp = this ?: MainFavMusicSubTabListResp.defaultInstance

private fun MainFavMusicSubTabListResp.protoMergeImpl(plus: pbandk.Message?): MainFavMusicSubTabListResp = (plus as? MainFavMusicSubTabListResp)?.let {
    it.copy(
        tabs = tabs + plus.tabs,
        defaultTabRes = defaultTabRes?.plus(plus.defaultTabRes) ?: plus.defaultTabRes,
        firstPageRes = firstPageRes + plus.firstPageRes,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MainFavMusicSubTabListResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MainFavMusicSubTabListResp {
    var tabs: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.MusicSubTab>? = null
    var defaultTabRes: bilibili.app.listener.v1.MainFavMusicMenuListResp? = null
    var firstPageRes: pbandk.MessageMap.Builder<Int, bilibili.app.listener.v1.MainFavMusicMenuListResp?>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> tabs = (tabs ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.MusicSubTab> }
            2 -> defaultTabRes = _fieldValue as bilibili.app.listener.v1.MainFavMusicMenuListResp
            3 -> firstPageRes = (firstPageRes ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<Int, bilibili.app.listener.v1.MainFavMusicMenuListResp?>> }
        }
    }

    return MainFavMusicSubTabListResp(pbandk.ListWithSize.Builder.fixed(tabs), defaultTabRes, pbandk.MessageMap.Builder.fixed(firstPageRes), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMainFavMusicSubTabListRespFirstPageResEntry")
public fun MainFavMusicSubTabListResp.FirstPageResEntry?.orDefault(): bilibili.app.listener.v1.MainFavMusicSubTabListResp.FirstPageResEntry = this ?: MainFavMusicSubTabListResp.FirstPageResEntry.defaultInstance

private fun MainFavMusicSubTabListResp.FirstPageResEntry.protoMergeImpl(plus: pbandk.Message?): MainFavMusicSubTabListResp.FirstPageResEntry = (plus as? MainFavMusicSubTabListResp.FirstPageResEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MainFavMusicSubTabListResp.FirstPageResEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MainFavMusicSubTabListResp.FirstPageResEntry {
    var key = 0
    var value: bilibili.app.listener.v1.MainFavMusicMenuListResp? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as Int
            2 -> value = _fieldValue as bilibili.app.listener.v1.MainFavMusicMenuListResp
        }
    }

    return MainFavMusicSubTabListResp.FirstPageResEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMedialistItem")
public fun MedialistItem?.orDefault(): bilibili.app.listener.v1.MedialistItem = this ?: MedialistItem.defaultInstance

private fun MedialistItem.protoMergeImpl(plus: pbandk.Message?): MedialistItem = (plus as? MedialistItem)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MedialistItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MedialistItem {
    var item: bilibili.app.listener.v1.PlayItem? = null
    var title = ""
    var cover = ""
    var duration = 0L
    var parts = 0
    var upMid = 0L
    var upName = ""
    var state = 0
    var message = ""
    var statView = 0L
    var statReply = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
            2 -> title = _fieldValue as String
            3 -> cover = _fieldValue as String
            4 -> duration = _fieldValue as Long
            5 -> parts = _fieldValue as Int
            6 -> upMid = _fieldValue as Long
            7 -> upName = _fieldValue as String
            8 -> state = _fieldValue as Int
            9 -> message = _fieldValue as String
            10 -> statView = _fieldValue as Long
            11 -> statReply = _fieldValue as Long
        }
    }

    return MedialistItem(item, title, cover, duration,
        parts, upMid, upName, state,
        message, statView, statReply, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMedialistReq")
public fun MedialistReq?.orDefault(): bilibili.app.listener.v1.MedialistReq = this ?: MedialistReq.defaultInstance

private fun MedialistReq.protoMergeImpl(plus: pbandk.Message?): MedialistReq = (plus as? MedialistReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MedialistReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MedialistReq {
    var listType = 0L
    var bizId = 0L
    var offset = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> listType = _fieldValue as Long
            2 -> bizId = _fieldValue as Long
            3 -> offset = _fieldValue as String
        }
    }

    return MedialistReq(listType, bizId, offset, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMedialistResp")
public fun MedialistResp?.orDefault(): bilibili.app.listener.v1.MedialistResp = this ?: MedialistResp.defaultInstance

private fun MedialistResp.protoMergeImpl(plus: pbandk.Message?): MedialistResp = (plus as? MedialistResp)?.let {
    it.copy(
        items = items + plus.items,
        upInfo = upInfo?.plus(plus.upInfo) ?: plus.upInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MedialistResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MedialistResp {
    var total = 0L
    var hasMore = false
    var offset = ""
    var items: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.MedialistItem>? = null
    var upInfo: bilibili.app.listener.v1.MedialistUpInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> total = _fieldValue as Long
            2 -> hasMore = _fieldValue as Boolean
            3 -> offset = _fieldValue as String
            4 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.MedialistItem> }
            5 -> upInfo = _fieldValue as bilibili.app.listener.v1.MedialistUpInfo
        }
    }

    return MedialistResp(total, hasMore, offset, pbandk.ListWithSize.Builder.fixed(items),
        upInfo, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMedialistUpInfo")
public fun MedialistUpInfo?.orDefault(): bilibili.app.listener.v1.MedialistUpInfo = this ?: MedialistUpInfo.defaultInstance

private fun MedialistUpInfo.protoMergeImpl(plus: pbandk.Message?): MedialistUpInfo = (plus as? MedialistUpInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MedialistUpInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MedialistUpInfo {
    var mid = 0L
    var avatar = ""
    var fans = 0L
    var name = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> avatar = _fieldValue as String
            3 -> fans = _fieldValue as Long
            4 -> name = _fieldValue as String
        }
    }

    return MedialistUpInfo(mid, avatar, fans, name, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMenuDeleteReq")
public fun MenuDeleteReq?.orDefault(): bilibili.app.listener.v1.MenuDeleteReq = this ?: MenuDeleteReq.defaultInstance

private fun MenuDeleteReq.protoMergeImpl(plus: pbandk.Message?): MenuDeleteReq = (plus as? MenuDeleteReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MenuDeleteReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MenuDeleteReq {
    var id = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
        }
    }

    return MenuDeleteReq(id, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMenuDeleteResp")
public fun MenuDeleteResp?.orDefault(): bilibili.app.listener.v1.MenuDeleteResp = this ?: MenuDeleteResp.defaultInstance

private fun MenuDeleteResp.protoMergeImpl(plus: pbandk.Message?): MenuDeleteResp = (plus as? MenuDeleteResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MenuDeleteResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MenuDeleteResp {
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> message = _fieldValue as String
        }
    }

    return MenuDeleteResp(message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMenuEditReq")
public fun MenuEditReq?.orDefault(): bilibili.app.listener.v1.MenuEditReq = this ?: MenuEditReq.defaultInstance

private fun MenuEditReq.protoMergeImpl(plus: pbandk.Message?): MenuEditReq = (plus as? MenuEditReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MenuEditReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MenuEditReq {
    var id = 0L
    var title = ""
    var desc = ""
    var isPublic = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> title = _fieldValue as String
            3 -> desc = _fieldValue as String
            4 -> isPublic = _fieldValue as Int
        }
    }

    return MenuEditReq(id, title, desc, isPublic, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMenuEditResp")
public fun MenuEditResp?.orDefault(): bilibili.app.listener.v1.MenuEditResp = this ?: MenuEditResp.defaultInstance

private fun MenuEditResp.protoMergeImpl(plus: pbandk.Message?): MenuEditResp = (plus as? MenuEditResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MenuEditResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MenuEditResp {
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> message = _fieldValue as String
        }
    }

    return MenuEditResp(message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMenuSubscribeReq")
public fun MenuSubscribeReq?.orDefault(): bilibili.app.listener.v1.MenuSubscribeReq = this ?: MenuSubscribeReq.defaultInstance

private fun MenuSubscribeReq.protoMergeImpl(plus: pbandk.Message?): MenuSubscribeReq = (plus as? MenuSubscribeReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MenuSubscribeReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MenuSubscribeReq {
    var action = 0
    var targetId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> action = _fieldValue as Int
            2 -> targetId = _fieldValue as Long
        }
    }

    return MenuSubscribeReq(action, targetId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMenuSubscribeResp")
public fun MenuSubscribeResp?.orDefault(): bilibili.app.listener.v1.MenuSubscribeResp = this ?: MenuSubscribeResp.defaultInstance

private fun MenuSubscribeResp.protoMergeImpl(plus: pbandk.Message?): MenuSubscribeResp = (plus as? MenuSubscribeResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MenuSubscribeResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MenuSubscribeResp {
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> message = _fieldValue as String
        }
    }

    return MenuSubscribeResp(message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMusicMenu")
public fun MusicMenu?.orDefault(): bilibili.app.listener.v1.MusicMenu = this ?: MusicMenu.defaultInstance

private fun MusicMenu.protoMergeImpl(plus: pbandk.Message?): MusicMenu = (plus as? MusicMenu)?.let {
    it.copy(
        owner = owner?.plus(plus.owner) ?: plus.owner,
        stat = stat?.plus(plus.stat) ?: plus.stat,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MusicMenu.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MusicMenu {
    var id = 0L
    var menuType = 0
    var title = ""
    var desc = ""
    var cover = ""
    var owner: bilibili.app.listener.v1.MusicMenuAuthor? = null
    var state = 0
    var attr = 0L
    var stat: bilibili.app.listener.v1.MusicMenuStat? = null
    var total = 0L
    var ctime = 0L
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> menuType = _fieldValue as Int
            3 -> title = _fieldValue as String
            4 -> desc = _fieldValue as String
            5 -> cover = _fieldValue as String
            6 -> owner = _fieldValue as bilibili.app.listener.v1.MusicMenuAuthor
            7 -> state = _fieldValue as Int
            8 -> attr = _fieldValue as Long
            9 -> stat = _fieldValue as bilibili.app.listener.v1.MusicMenuStat
            10 -> total = _fieldValue as Long
            11 -> ctime = _fieldValue as Long
            12 -> uri = _fieldValue as String
        }
    }

    return MusicMenu(id, menuType, title, desc,
        cover, owner, state, attr,
        stat, total, ctime, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMusicMenuAuthor")
public fun MusicMenuAuthor?.orDefault(): bilibili.app.listener.v1.MusicMenuAuthor = this ?: MusicMenuAuthor.defaultInstance

private fun MusicMenuAuthor.protoMergeImpl(plus: pbandk.Message?): MusicMenuAuthor = (plus as? MusicMenuAuthor)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MusicMenuAuthor.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MusicMenuAuthor {
    var mid = 0L
    var name = ""
    var avatar = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> avatar = _fieldValue as String
        }
    }

    return MusicMenuAuthor(mid, name, avatar, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMusicMenuStat")
public fun MusicMenuStat?.orDefault(): bilibili.app.listener.v1.MusicMenuStat = this ?: MusicMenuStat.defaultInstance

private fun MusicMenuStat.protoMergeImpl(plus: pbandk.Message?): MusicMenuStat = (plus as? MusicMenuStat)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MusicMenuStat.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MusicMenuStat {
    var play = 0L
    var reply = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> play = _fieldValue as Long
            2 -> reply = _fieldValue as Long
        }
    }

    return MusicMenuStat(play, reply, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMusicSubTab")
public fun MusicSubTab?.orDefault(): bilibili.app.listener.v1.MusicSubTab = this ?: MusicSubTab.defaultInstance

private fun MusicSubTab.protoMergeImpl(plus: pbandk.Message?): MusicSubTab = (plus as? MusicSubTab)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MusicSubTab.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MusicSubTab {
    var name = ""
    var tabType = 0
    var total = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> name = _fieldValue as String
            2 -> tabType = _fieldValue as Int
            3 -> total = _fieldValue as Long
        }
    }

    return MusicSubTab(name, tabType, total, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPageOption")
public fun PageOption?.orDefault(): bilibili.app.listener.v1.PageOption = this ?: PageOption.defaultInstance

private fun PageOption.protoMergeImpl(plus: pbandk.Message?): PageOption = (plus as? PageOption)?.let {
    it.copy(
        lastItem = lastItem?.plus(plus.lastItem) ?: plus.lastItem,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PageOption.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PageOption {
    var pageSize = 0
    var direction = 0
    var lastItem: bilibili.app.listener.v1.PlayItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pageSize = _fieldValue as Int
            2 -> direction = _fieldValue as Int
            3 -> lastItem = _fieldValue as bilibili.app.listener.v1.PlayItem
        }
    }

    return PageOption(pageSize, direction, lastItem, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPickArchive")
public fun PickArchive?.orDefault(): bilibili.app.listener.v1.PickArchive = this ?: PickArchive.defaultInstance

private fun PickArchive.protoMergeImpl(plus: pbandk.Message?): PickArchive = (plus as? PickArchive)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        owner = owner?.plus(plus.owner) ?: plus.owner,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PickArchive.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PickArchive {
    var item: bilibili.app.listener.v1.PlayItem? = null
    var title = ""
    var owner: bilibili.app.listener.v1.PickArchiveAuthor? = null
    var cover = ""
    var duration = 0L
    var parts = 0
    var statView = 0
    var statReply = 0
    var state = 0
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
            2 -> title = _fieldValue as String
            3 -> owner = _fieldValue as bilibili.app.listener.v1.PickArchiveAuthor
            4 -> cover = _fieldValue as String
            5 -> duration = _fieldValue as Long
            6 -> parts = _fieldValue as Int
            7 -> statView = _fieldValue as Int
            8 -> statReply = _fieldValue as Int
            9 -> state = _fieldValue as Int
            10 -> message = _fieldValue as String
        }
    }

    return PickArchive(item, title, owner, cover,
        duration, parts, statView, statReply,
        state, message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPickArchiveAuthor")
public fun PickArchiveAuthor?.orDefault(): bilibili.app.listener.v1.PickArchiveAuthor = this ?: PickArchiveAuthor.defaultInstance

private fun PickArchiveAuthor.protoMergeImpl(plus: pbandk.Message?): PickArchiveAuthor = (plus as? PickArchiveAuthor)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PickArchiveAuthor.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PickArchiveAuthor {
    var mid = 0L
    var name = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> name = _fieldValue as String
        }
    }

    return PickArchiveAuthor(mid, name, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPickCard")
public fun PickCard?.orDefault(): bilibili.app.listener.v1.PickCard = this ?: PickCard.defaultInstance

private fun PickCard.protoMergeImpl(plus: pbandk.Message?): PickCard = (plus as? PickCard)?.let {
    it.copy(
        modules = modules + plus.modules,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PickCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PickCard {
    var pickId = 0L
    var cardId = 0L
    var cardName = ""
    var modules: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.CardModule>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pickId = _fieldValue as Long
            2 -> cardId = _fieldValue as Long
            3 -> cardName = _fieldValue as String
            4 -> modules = (modules ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.CardModule> }
        }
    }

    return PickCard(pickId, cardId, cardName, pbandk.ListWithSize.Builder.fixed(modules), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPickCardDetailReq")
public fun PickCardDetailReq?.orDefault(): bilibili.app.listener.v1.PickCardDetailReq = this ?: PickCardDetailReq.defaultInstance

private fun PickCardDetailReq.protoMergeImpl(plus: pbandk.Message?): PickCardDetailReq = (plus as? PickCardDetailReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PickCardDetailReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PickCardDetailReq {
    var cardId = 0L
    var pickId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cardId = _fieldValue as Long
            2 -> pickId = _fieldValue as Long
        }
    }

    return PickCardDetailReq(cardId, pickId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPickCardDetailResp")
public fun PickCardDetailResp?.orDefault(): bilibili.app.listener.v1.PickCardDetailResp = this ?: PickCardDetailResp.defaultInstance

private fun PickCardDetailResp.protoMergeImpl(plus: pbandk.Message?): PickCardDetailResp = (plus as? PickCardDetailResp)?.let {
    it.copy(
        modules = modules + plus.modules,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PickCardDetailResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PickCardDetailResp {
    var cardId = 0L
    var pickId = 0L
    var modules: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.CardModule>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cardId = _fieldValue as Long
            2 -> pickId = _fieldValue as Long
            3 -> modules = (modules ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.CardModule> }
        }
    }

    return PickCardDetailResp(cardId, pickId, pbandk.ListWithSize.Builder.fixed(modules), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPickFeedReq")
public fun PickFeedReq?.orDefault(): bilibili.app.listener.v1.PickFeedReq = this ?: PickFeedReq.defaultInstance

private fun PickFeedReq.protoMergeImpl(plus: pbandk.Message?): PickFeedReq = (plus as? PickFeedReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PickFeedReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PickFeedReq {
    var offset = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> offset = _fieldValue as Long
        }
    }

    return PickFeedReq(offset, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPickFeedResp")
public fun PickFeedResp?.orDefault(): bilibili.app.listener.v1.PickFeedResp = this ?: PickFeedResp.defaultInstance

private fun PickFeedResp.protoMergeImpl(plus: pbandk.Message?): PickFeedResp = (plus as? PickFeedResp)?.let {
    it.copy(
        cards = cards + plus.cards,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PickFeedResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PickFeedResp {
    var offset = 0L
    var cards: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.PickCard>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> offset = _fieldValue as Long
            2 -> cards = (cards ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.PickCard> }
        }
    }

    return PickFeedResp(offset, pbandk.ListWithSize.Builder.fixed(cards), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPkcmArchive")
public fun PkcmArchive?.orDefault(): bilibili.app.listener.v1.PkcmArchive = this ?: PkcmArchive.defaultInstance

private fun PkcmArchive.protoMergeImpl(plus: pbandk.Message?): PkcmArchive = (plus as? PkcmArchive)?.let {
    it.copy(
        arc = arc?.plus(plus.arc) ?: plus.arc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PkcmArchive.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PkcmArchive {
    var arc: bilibili.app.listener.v1.PickArchive? = null
    var pickReason = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> arc = _fieldValue as bilibili.app.listener.v1.PickArchive
            2 -> pickReason = _fieldValue as String
        }
    }

    return PkcmArchive(arc, pickReason, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPkcmCenterButton")
public fun PkcmCenterButton?.orDefault(): bilibili.app.listener.v1.PkcmCenterButton = this ?: PkcmCenterButton.defaultInstance

private fun PkcmCenterButton.protoMergeImpl(plus: pbandk.Message?): PkcmCenterButton = (plus as? PkcmCenterButton)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PkcmCenterButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PkcmCenterButton {
    var iconHead = ""
    var iconTail = ""
    var title = ""
    var uri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> iconHead = _fieldValue as String
            2 -> iconTail = _fieldValue as String
            3 -> title = _fieldValue as String
            4 -> uri = _fieldValue as String
        }
    }

    return PkcmCenterButton(iconHead, iconTail, title, uri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPkcmHeader")
public fun PkcmHeader?.orDefault(): bilibili.app.listener.v1.PkcmHeader = this ?: PkcmHeader.defaultInstance

private fun PkcmHeader.protoMergeImpl(plus: pbandk.Message?): PkcmHeader = (plus as? PkcmHeader)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PkcmHeader.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PkcmHeader {
    var title = ""
    var desc = ""
    var btnIcon = ""
    var btnText = ""
    var btnUri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> desc = _fieldValue as String
            3 -> btnIcon = _fieldValue as String
            4 -> btnText = _fieldValue as String
            5 -> btnUri = _fieldValue as String
        }
    }

    return PkcmHeader(title, desc, btnIcon, btnText,
        btnUri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayActionReportReq")
public fun PlayActionReportReq?.orDefault(): bilibili.app.listener.v1.PlayActionReportReq = this ?: PlayActionReportReq.defaultInstance

private fun PlayActionReportReq.protoMergeImpl(plus: pbandk.Message?): PlayActionReportReq = (plus as? PlayActionReportReq)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayActionReportReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayActionReportReq {
    var item: bilibili.app.listener.v1.PlayItem? = null
    var fromSpmid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
            2 -> fromSpmid = _fieldValue as String
        }
    }

    return PlayActionReportReq(item, fromSpmid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayDASH")
public fun PlayDASH?.orDefault(): bilibili.app.listener.v1.PlayDASH = this ?: PlayDASH.defaultInstance

private fun PlayDASH.protoMergeImpl(plus: pbandk.Message?): PlayDASH = (plus as? PlayDASH)?.let {
    it.copy(
        audio = audio + plus.audio,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayDASH.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayDASH {
    var duration = 0
    var minBufferTime = 0.0F
    var audio: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.DashItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> duration = _fieldValue as Int
            2 -> minBufferTime = _fieldValue as Float
            3 -> audio = (audio ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.DashItem> }
        }
    }

    return PlayDASH(duration, minBufferTime, pbandk.ListWithSize.Builder.fixed(audio), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayHistoryAddReq")
public fun PlayHistoryAddReq?.orDefault(): bilibili.app.listener.v1.PlayHistoryAddReq = this ?: PlayHistoryAddReq.defaultInstance

private fun PlayHistoryAddReq.protoMergeImpl(plus: pbandk.Message?): PlayHistoryAddReq = (plus as? PlayHistoryAddReq)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayHistoryAddReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayHistoryAddReq {
    var item: bilibili.app.listener.v1.PlayItem? = null
    var progress = 0L
    var duration = 0L
    var playStyle = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
            2 -> progress = _fieldValue as Long
            3 -> duration = _fieldValue as Long
            4 -> playStyle = _fieldValue as Int
        }
    }

    return PlayHistoryAddReq(item, progress, duration, playStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayHistoryDelReq")
public fun PlayHistoryDelReq?.orDefault(): bilibili.app.listener.v1.PlayHistoryDelReq = this ?: PlayHistoryDelReq.defaultInstance

private fun PlayHistoryDelReq.protoMergeImpl(plus: pbandk.Message?): PlayHistoryDelReq = (plus as? PlayHistoryDelReq)?.let {
    it.copy(
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayHistoryDelReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayHistoryDelReq {
    var items: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.PlayItem>? = null
    var truncate = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.PlayItem> }
            2 -> truncate = _fieldValue as Boolean
        }
    }

    return PlayHistoryDelReq(pbandk.ListWithSize.Builder.fixed(items), truncate, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayHistoryReq")
public fun PlayHistoryReq?.orDefault(): bilibili.app.listener.v1.PlayHistoryReq = this ?: PlayHistoryReq.defaultInstance

private fun PlayHistoryReq.protoMergeImpl(plus: pbandk.Message?): PlayHistoryReq = (plus as? PlayHistoryReq)?.let {
    it.copy(
        pageOpt = pageOpt?.plus(plus.pageOpt) ?: plus.pageOpt,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayHistoryReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayHistoryReq {
    var pageOpt: bilibili.app.listener.v1.PageOption? = null
    var localTodayZero = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pageOpt = _fieldValue as bilibili.app.listener.v1.PageOption
            2 -> localTodayZero = _fieldValue as Long
        }
    }

    return PlayHistoryReq(pageOpt, localTodayZero, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayHistoryResp")
public fun PlayHistoryResp?.orDefault(): bilibili.app.listener.v1.PlayHistoryResp = this ?: PlayHistoryResp.defaultInstance

private fun PlayHistoryResp.protoMergeImpl(plus: pbandk.Message?): PlayHistoryResp = (plus as? PlayHistoryResp)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayHistoryResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayHistoryResp {
    var total = 0
    var reachEnd = false
    var list: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.DetailItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> total = _fieldValue as Int
            2 -> reachEnd = _fieldValue as Boolean
            3 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.DetailItem> }
        }
    }

    return PlayHistoryResp(total, reachEnd, pbandk.ListWithSize.Builder.fixed(list), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayInfo")
public fun PlayInfo?.orDefault(): bilibili.app.listener.v1.PlayInfo = this ?: PlayInfo.defaultInstance

private fun PlayInfo.protoMergeImpl(plus: pbandk.Message?): PlayInfo = (plus as? PlayInfo)?.let {
    it.copy(
        formats = formats + plus.formats,
        volume = volume?.plus(plus.volume) ?: plus.volume,
        info = when {
            info is PlayInfo.Info.PlayUrl && plus.info is PlayInfo.Info.PlayUrl ->
                PlayInfo.Info.PlayUrl(info.value + plus.info.value)
            info is PlayInfo.Info.PlayDash && plus.info is PlayInfo.Info.PlayDash ->
                PlayInfo.Info.PlayDash(info.value + plus.info.value)
            else ->
                plus.info ?: info
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayInfo {
    var qn = 0
    var format = ""
    var qnType = 0
    var fnver = 0
    var fnval = 0
    var formats: pbandk.ListWithSize.Builder<Int>? = null
    var videoCodecid = 0
    var length = 0L
    var code = 0
    var message = ""
    var expireTime = 0L
    var volume: bilibili.app.playurl.v1.VolumeInfo? = null
    var info: PlayInfo.Info<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> qn = _fieldValue as Int
            2 -> format = _fieldValue as String
            3 -> qnType = _fieldValue as Int
            4 -> info = PlayInfo.Info.PlayUrl(_fieldValue as bilibili.app.listener.v1.PlayURL)
            5 -> info = PlayInfo.Info.PlayDash(_fieldValue as bilibili.app.listener.v1.PlayDASH)
            6 -> fnver = _fieldValue as Int
            7 -> fnval = _fieldValue as Int
            8 -> formats = (formats ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Int> }
            9 -> videoCodecid = _fieldValue as Int
            10 -> length = _fieldValue as Long
            11 -> code = _fieldValue as Int
            12 -> message = _fieldValue as String
            13 -> expireTime = _fieldValue as Long
            14 -> volume = _fieldValue as bilibili.app.playurl.v1.VolumeInfo
        }
    }

    return PlayInfo(qn, format, qnType, fnver,
        fnval, pbandk.ListWithSize.Builder.fixed(formats), videoCodecid, length,
        code, message, expireTime, volume,
        info, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayItem")
public fun PlayItem?.orDefault(): bilibili.app.listener.v1.PlayItem = this ?: PlayItem.defaultInstance

private fun PlayItem.protoMergeImpl(plus: pbandk.Message?): PlayItem = (plus as? PlayItem)?.let {
    it.copy(
        subId = subId + plus.subId,
        et = et?.plus(plus.et) ?: plus.et,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayItem {
    var itemType = 0
    var oid = 0L
    var subId: pbandk.ListWithSize.Builder<Long>? = null
    var et: bilibili.app.listener.v1.EventTracking? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> itemType = _fieldValue as Int
            3 -> oid = _fieldValue as Long
            4 -> subId = (subId ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Long> }
            5 -> et = _fieldValue as bilibili.app.listener.v1.EventTracking
        }
    }

    return PlayItem(itemType, oid, pbandk.ListWithSize.Builder.fixed(subId), et, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlaylistAddReq")
public fun PlaylistAddReq?.orDefault(): bilibili.app.listener.v1.PlaylistAddReq = this ?: PlaylistAddReq.defaultInstance

private fun PlaylistAddReq.protoMergeImpl(plus: pbandk.Message?): PlaylistAddReq = (plus as? PlaylistAddReq)?.let {
    it.copy(
        items = items + plus.items,
        pos = when {
            pos is PlaylistAddReq.Pos.After && plus.pos is PlaylistAddReq.Pos.After ->
                PlaylistAddReq.Pos.After(pos.value + plus.pos.value)
            else ->
                plus.pos ?: pos
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlaylistAddReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlaylistAddReq {
    var items: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.PlayItem>? = null
    var pos: PlaylistAddReq.Pos<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.PlayItem> }
            2 -> pos = PlaylistAddReq.Pos.After(_fieldValue as bilibili.app.listener.v1.PlayItem)
            3 -> pos = PlaylistAddReq.Pos.Head(_fieldValue as Boolean)
            4 -> pos = PlaylistAddReq.Pos.Tail(_fieldValue as Boolean)
        }
    }

    return PlaylistAddReq(pbandk.ListWithSize.Builder.fixed(items), pos, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlaylistDelReq")
public fun PlaylistDelReq?.orDefault(): bilibili.app.listener.v1.PlaylistDelReq = this ?: PlaylistDelReq.defaultInstance

private fun PlaylistDelReq.protoMergeImpl(plus: pbandk.Message?): PlaylistDelReq = (plus as? PlaylistDelReq)?.let {
    it.copy(
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlaylistDelReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlaylistDelReq {
    var items: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.PlayItem>? = null
    var truncate = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.PlayItem> }
            2 -> truncate = _fieldValue as Boolean
        }
    }

    return PlaylistDelReq(pbandk.ListWithSize.Builder.fixed(items), truncate, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlaylistReq")
public fun PlaylistReq?.orDefault(): bilibili.app.listener.v1.PlaylistReq = this ?: PlaylistReq.defaultInstance

private fun PlaylistReq.protoMergeImpl(plus: pbandk.Message?): PlaylistReq = (plus as? PlaylistReq)?.let {
    it.copy(
        anchor = anchor?.plus(plus.anchor) ?: plus.anchor,
        pageOpt = pageOpt?.plus(plus.pageOpt) ?: plus.pageOpt,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        sortOpt = sortOpt?.plus(plus.sortOpt) ?: plus.sortOpt,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlaylistReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlaylistReq {
    var from = 0
    var id = 0L
    var anchor: bilibili.app.listener.v1.PlayItem? = null
    var pageOpt: bilibili.app.listener.v1.PageOption? = null
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null
    var extraId = 0L
    var sortOpt: bilibili.app.listener.v1.SortOption? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> from = _fieldValue as Int
            2 -> id = _fieldValue as Long
            3 -> anchor = _fieldValue as bilibili.app.listener.v1.PlayItem
            4 -> pageOpt = _fieldValue as bilibili.app.listener.v1.PageOption
            5 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
            6 -> extraId = _fieldValue as Long
            7 -> sortOpt = _fieldValue as bilibili.app.listener.v1.SortOption
        }
    }

    return PlaylistReq(from, id, anchor, pageOpt,
        playerArgs, extraId, sortOpt, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlaylistResp")
public fun PlaylistResp?.orDefault(): bilibili.app.listener.v1.PlaylistResp = this ?: PlaylistResp.defaultInstance

private fun PlaylistResp.protoMergeImpl(plus: pbandk.Message?): PlaylistResp = (plus as? PlaylistResp)?.let {
    it.copy(
        list = list + plus.list,
        lastPlay = lastPlay?.plus(plus.lastPlay) ?: plus.lastPlay,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlaylistResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlaylistResp {
    var total = 0
    var reachStart = false
    var reachEnd = false
    var list: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.DetailItem>? = null
    var lastPlay: bilibili.app.listener.v1.PlayItem? = null
    var lastProgress = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> total = _fieldValue as Int
            2 -> reachStart = _fieldValue as Boolean
            3 -> reachEnd = _fieldValue as Boolean
            4 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.DetailItem> }
            5 -> lastPlay = _fieldValue as bilibili.app.listener.v1.PlayItem
            6 -> lastProgress = _fieldValue as Long
        }
    }

    return PlaylistResp(total, reachStart, reachEnd, pbandk.ListWithSize.Builder.fixed(list),
        lastPlay, lastProgress, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayURL")
public fun PlayURL?.orDefault(): bilibili.app.listener.v1.PlayURL = this ?: PlayURL.defaultInstance

private fun PlayURL.protoMergeImpl(plus: pbandk.Message?): PlayURL = (plus as? PlayURL)?.let {
    it.copy(
        durl = durl + plus.durl,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayURL.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayURL {
    var durl: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.ResponseUrl>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> durl = (durl ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.ResponseUrl> }
        }
    }

    return PlayURL(pbandk.ListWithSize.Builder.fixed(durl), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayURLReq")
public fun PlayURLReq?.orDefault(): bilibili.app.listener.v1.PlayURLReq = this ?: PlayURLReq.defaultInstance

private fun PlayURLReq.protoMergeImpl(plus: pbandk.Message?): PlayURLReq = (plus as? PlayURLReq)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayURLReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayURLReq {
    var item: bilibili.app.listener.v1.PlayItem? = null
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
            2 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
        }
    }

    return PlayURLReq(item, playerArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayURLResp")
public fun PlayURLResp?.orDefault(): bilibili.app.listener.v1.PlayURLResp = this ?: PlayURLResp.defaultInstance

private fun PlayURLResp.protoMergeImpl(plus: pbandk.Message?): PlayURLResp = (plus as? PlayURLResp)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        playerInfo = playerInfo + plus.playerInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayURLResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayURLResp {
    var item: bilibili.app.listener.v1.PlayItem? = null
    var playable = 0
    var message = ""
    var playerInfo: pbandk.MessageMap.Builder<Long, bilibili.app.listener.v1.PlayInfo?>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
            2 -> playable = _fieldValue as Int
            3 -> message = _fieldValue as String
            4 -> playerInfo = (playerInfo ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<Long, bilibili.app.listener.v1.PlayInfo?>> }
        }
    }

    return PlayURLResp(item, playable, message, pbandk.MessageMap.Builder.fixed(playerInfo), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayURLRespPlayerInfoEntry")
public fun PlayURLResp.PlayerInfoEntry?.orDefault(): bilibili.app.listener.v1.PlayURLResp.PlayerInfoEntry = this ?: PlayURLResp.PlayerInfoEntry.defaultInstance

private fun PlayURLResp.PlayerInfoEntry.protoMergeImpl(plus: pbandk.Message?): PlayURLResp.PlayerInfoEntry = (plus as? PlayURLResp.PlayerInfoEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayURLResp.PlayerInfoEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayURLResp.PlayerInfoEntry {
    var key = 0L
    var value: bilibili.app.listener.v1.PlayInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as Long
            2 -> value = _fieldValue as bilibili.app.listener.v1.PlayInfo
        }
    }

    return PlayURLResp.PlayerInfoEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRcmdPlaylistReq")
public fun RcmdPlaylistReq?.orDefault(): bilibili.app.listener.v1.RcmdPlaylistReq = this ?: RcmdPlaylistReq.defaultInstance

private fun RcmdPlaylistReq.protoMergeImpl(plus: pbandk.Message?): RcmdPlaylistReq = (plus as? RcmdPlaylistReq)?.let {
    it.copy(
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RcmdPlaylistReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RcmdPlaylistReq {
    var from = 0
    var id = 0L
    var needHistory = false
    var needTopCards = false
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> from = _fieldValue as Int
            2 -> id = _fieldValue as Long
            3 -> needHistory = _fieldValue as Boolean
            4 -> needTopCards = _fieldValue as Boolean
            5 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
        }
    }

    return RcmdPlaylistReq(from, id, needHistory, needTopCards,
        playerArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRcmdPlaylistResp")
public fun RcmdPlaylistResp?.orDefault(): bilibili.app.listener.v1.RcmdPlaylistResp = this ?: RcmdPlaylistResp.defaultInstance

private fun RcmdPlaylistResp.protoMergeImpl(plus: pbandk.Message?): RcmdPlaylistResp = (plus as? RcmdPlaylistResp)?.let {
    it.copy(
        list = list + plus.list,
        topCards = topCards + plus.topCards,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RcmdPlaylistResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RcmdPlaylistResp {
    var list: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.DetailItem>? = null
    var historyLen = 0L
    var topCards: pbandk.ListWithSize.Builder<bilibili.app.listener.v1.TopCard>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.DetailItem> }
            2 -> historyLen = _fieldValue as Long
            3 -> topCards = (topCards ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.listener.v1.TopCard> }
        }
    }

    return RcmdPlaylistResp(pbandk.ListWithSize.Builder.fixed(list), historyLen, pbandk.ListWithSize.Builder.fixed(topCards), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForResponseUrl")
public fun ResponseUrl?.orDefault(): bilibili.app.listener.v1.ResponseUrl = this ?: ResponseUrl.defaultInstance

private fun ResponseUrl.protoMergeImpl(plus: pbandk.Message?): ResponseUrl = (plus as? ResponseUrl)?.let {
    it.copy(
        backupUrl = backupUrl + plus.backupUrl,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ResponseUrl.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ResponseUrl {
    var order = 0
    var length = 0L
    var size = 0L
    var ahead = ""
    var vhead = ""
    var url = ""
    var backupUrl: pbandk.ListWithSize.Builder<String>? = null
    var md5 = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> order = _fieldValue as Int
            2 -> length = _fieldValue as Long
            3 -> size = _fieldValue as Long
            4 -> ahead = _fieldValue as String
            5 -> vhead = _fieldValue as String
            6 -> url = _fieldValue as String
            7 -> backupUrl = (backupUrl ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            8 -> md5 = _fieldValue as String
        }
    }

    return ResponseUrl(order, length, size, ahead,
        vhead, url, pbandk.ListWithSize.Builder.fixed(backupUrl), md5, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSortOption")
public fun SortOption?.orDefault(): bilibili.app.listener.v1.SortOption = this ?: SortOption.defaultInstance

private fun SortOption.protoMergeImpl(plus: pbandk.Message?): SortOption = (plus as? SortOption)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SortOption.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SortOption {
    var order = 0
    var sortField = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> order = _fieldValue as Int
            2 -> sortField = _fieldValue as Int
        }
    }

    return SortOption(order, sortField, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThumbUpReq")
public fun ThumbUpReq?.orDefault(): bilibili.app.listener.v1.ThumbUpReq = this ?: ThumbUpReq.defaultInstance

private fun ThumbUpReq.protoMergeImpl(plus: pbandk.Message?): ThumbUpReq = (plus as? ThumbUpReq)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThumbUpReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThumbUpReq {
    var item: bilibili.app.listener.v1.PlayItem? = null
    var action = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
            2 -> action = _fieldValue as Int
        }
    }

    return ThumbUpReq(item, action, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThumbUpResp")
public fun ThumbUpResp?.orDefault(): bilibili.app.listener.v1.ThumbUpResp = this ?: ThumbUpResp.defaultInstance

private fun ThumbUpResp.protoMergeImpl(plus: pbandk.Message?): ThumbUpResp = (plus as? ThumbUpResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThumbUpResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThumbUpResp {
    var message = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> message = _fieldValue as String
        }
    }

    return ThumbUpResp(message, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTopCard")
public fun TopCard?.orDefault(): bilibili.app.listener.v1.TopCard = this ?: TopCard.defaultInstance

private fun TopCard.protoMergeImpl(plus: pbandk.Message?): TopCard = (plus as? TopCard)?.let {
    it.copy(
        card = when {
            card is TopCard.Card.ListenHistory && plus.card is TopCard.Card.ListenHistory ->
                TopCard.Card.ListenHistory(card.value + plus.card.value)
            card is TopCard.Card.FavFolder && plus.card is TopCard.Card.FavFolder ->
                TopCard.Card.FavFolder(card.value + plus.card.value)
            card is TopCard.Card.UpRecall && plus.card is TopCard.Card.UpRecall ->
                TopCard.Card.UpRecall(card.value + plus.card.value)
            card is TopCard.Card.PickToday && plus.card is TopCard.Card.PickToday ->
                TopCard.Card.PickToday(card.value + plus.card.value)
            else ->
                plus.card ?: card
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TopCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TopCard {
    var title = ""
    var playStyle = 0
    var cardType = 0
    var pos = 0L
    var titleIcon = ""
    var card: TopCard.Card<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> playStyle = _fieldValue as Int
            3 -> cardType = _fieldValue as Int
            4 -> card = TopCard.Card.ListenHistory(_fieldValue as bilibili.app.listener.v1.TpcdHistory)
            5 -> card = TopCard.Card.FavFolder(_fieldValue as bilibili.app.listener.v1.TpcdFavFolder)
            6 -> card = TopCard.Card.UpRecall(_fieldValue as bilibili.app.listener.v1.TpcdUpRecall)
            7 -> card = TopCard.Card.PickToday(_fieldValue as bilibili.app.listener.v1.TpcdPickToday)
            8 -> pos = _fieldValue as Long
            9 -> titleIcon = _fieldValue as String
        }
    }

    return TopCard(title, playStyle, cardType, pos,
        titleIcon, card, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTpcdFavFolder")
public fun TpcdFavFolder?.orDefault(): bilibili.app.listener.v1.TpcdFavFolder = this ?: TpcdFavFolder.defaultInstance

private fun TpcdFavFolder.protoMergeImpl(plus: pbandk.Message?): TpcdFavFolder = (plus as? TpcdFavFolder)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TpcdFavFolder.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TpcdFavFolder {
    var item: bilibili.app.listener.v1.DetailItem? = null
    var text = ""
    var pic = ""
    var fid = 0L
    var folderType = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.DetailItem
            2 -> text = _fieldValue as String
            3 -> pic = _fieldValue as String
            4 -> fid = _fieldValue as Long
            5 -> folderType = _fieldValue as Int
        }
    }

    return TpcdFavFolder(item, text, pic, fid,
        folderType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTpcdHistory")
public fun TpcdHistory?.orDefault(): bilibili.app.listener.v1.TpcdHistory = this ?: TpcdHistory.defaultInstance

private fun TpcdHistory.protoMergeImpl(plus: pbandk.Message?): TpcdHistory = (plus as? TpcdHistory)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TpcdHistory.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TpcdHistory {
    var item: bilibili.app.listener.v1.DetailItem? = null
    var text = ""
    var pic = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.DetailItem
            2 -> text = _fieldValue as String
            3 -> pic = _fieldValue as String
        }
    }

    return TpcdHistory(item, text, pic, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTpcdPickToday")
public fun TpcdPickToday?.orDefault(): bilibili.app.listener.v1.TpcdPickToday = this ?: TpcdPickToday.defaultInstance

private fun TpcdPickToday.protoMergeImpl(plus: pbandk.Message?): TpcdPickToday = (plus as? TpcdPickToday)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TpcdPickToday.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TpcdPickToday {
    var item: bilibili.app.listener.v1.DetailItem? = null
    var text = ""
    var pic = ""
    var pickId = 0L
    var pickCardId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.DetailItem
            2 -> text = _fieldValue as String
            3 -> pic = _fieldValue as String
            4 -> pickId = _fieldValue as Long
            5 -> pickCardId = _fieldValue as Long
        }
    }

    return TpcdPickToday(item, text, pic, pickId,
        pickCardId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTpcdUpRecall")
public fun TpcdUpRecall?.orDefault(): bilibili.app.listener.v1.TpcdUpRecall = this ?: TpcdUpRecall.defaultInstance

private fun TpcdUpRecall.protoMergeImpl(plus: pbandk.Message?): TpcdUpRecall = (plus as? TpcdUpRecall)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TpcdUpRecall.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TpcdUpRecall {
    var upMid = 0L
    var text = ""
    var avatar = ""
    var medialistType = 0L
    var medialistBizId = 0L
    var item: bilibili.app.listener.v1.DetailItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> upMid = _fieldValue as Long
            2 -> text = _fieldValue as String
            3 -> avatar = _fieldValue as String
            4 -> medialistType = _fieldValue as Long
            5 -> medialistBizId = _fieldValue as Long
            6 -> item = _fieldValue as bilibili.app.listener.v1.DetailItem
        }
    }

    return TpcdUpRecall(upMid, text, avatar, medialistType,
        medialistBizId, item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTripleLikeReq")
public fun TripleLikeReq?.orDefault(): bilibili.app.listener.v1.TripleLikeReq = this ?: TripleLikeReq.defaultInstance

private fun TripleLikeReq.protoMergeImpl(plus: pbandk.Message?): TripleLikeReq = (plus as? TripleLikeReq)?.let {
    it.copy(
        item = item?.plus(plus.item) ?: plus.item,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TripleLikeReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TripleLikeReq {
    var item: bilibili.app.listener.v1.PlayItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = _fieldValue as bilibili.app.listener.v1.PlayItem
        }
    }

    return TripleLikeReq(item, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTripleLikeResp")
public fun TripleLikeResp?.orDefault(): bilibili.app.listener.v1.TripleLikeResp = this ?: TripleLikeResp.defaultInstance

private fun TripleLikeResp.protoMergeImpl(plus: pbandk.Message?): TripleLikeResp = (plus as? TripleLikeResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TripleLikeResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TripleLikeResp {
    var message = ""
    var thumbOk = false
    var coinOk = false
    var favOk = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> message = _fieldValue as String
            2 -> thumbOk = _fieldValue as Boolean
            3 -> coinOk = _fieldValue as Boolean
            4 -> favOk = _fieldValue as Boolean
        }
    }

    return TripleLikeResp(message, thumbOk, coinOk, favOk, unknownFields)
}
