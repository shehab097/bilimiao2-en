@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.interfaces.v1

@pbandk.Export
public sealed class DT(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.interfaces.v1.DT && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "DT.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKNOWN : DT(0, "Unknown")
    public object PHONE : DT(1, "Phone")
    public object PAD : DT(2, "Pad")
    public object PC : DT(3, "PC")
    public object TV : DT(4, "TV")
    public object CAR : DT(5, "Car")
    public object IOT : DT(6, "Iot")
    public object AND_PAD : DT(7, "AndPad")
    public class UNRECOGNIZED(value: Int) : DT(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.interfaces.v1.DT> {
        public val values: List<bilibili.app.interfaces.v1.DT> by lazy { listOf(UNKNOWN, PHONE, PAD, PC, TV, CAR, IOT, AND_PAD) }
        override fun fromValue(value: Int): bilibili.app.interfaces.v1.DT = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.interfaces.v1.DT = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No DT with name: $name")
    }
}

@pbandk.Export
public sealed class HistorySource(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.interfaces.v1.HistorySource && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "HistorySource.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object HISTORY_VALUE : HistorySource(0, "history_VALUE")
    public object SHOPPING_VALUE : HistorySource(1, "shopping_VALUE")
    public class UNRECOGNIZED(value: Int) : HistorySource(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.interfaces.v1.HistorySource> {
        public val values: List<bilibili.app.interfaces.v1.HistorySource> by lazy { listOf(HISTORY_VALUE, SHOPPING_VALUE) }
        override fun fromValue(value: Int): bilibili.app.interfaces.v1.HistorySource = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.interfaces.v1.HistorySource = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No HistorySource with name: $name")
    }
}

@pbandk.Export
public data class CardArticle(
    val covers: List<String> = emptyList(),
    val name: String = "",
    val mid: Long = 0L,
    val displayAttention: Boolean = false,
    val badge: String = "",
    val relation: bilibili.app.interfaces.v1.Relation? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.CardArticle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CardArticle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.CardArticle> {
        public val defaultInstance: bilibili.app.interfaces.v1.CardArticle by lazy { bilibili.app.interfaces.v1.CardArticle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.CardArticle = bilibili.app.interfaces.v1.CardArticle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CardArticle> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.CardArticle",
            messageClass = bilibili.app.interfaces.v1.CardArticle::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "covers",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "covers",
                        value = bilibili.app.interfaces.v1.CardArticle::covers
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.interfaces.v1.CardArticle::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.interfaces.v1.CardArticle::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "displayAttention",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "displayAttention",
                        value = bilibili.app.interfaces.v1.CardArticle::displayAttention
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.interfaces.v1.CardArticle::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.app.interfaces.v1.CardArticle::relation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardCheese(
    val cover: String = "",
    val progress: Long = 0L,
    val duration: Long = 0L,
    val subtitle: String = "",
    val state: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.CardCheese = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CardCheese> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.CardCheese> {
        public val defaultInstance: bilibili.app.interfaces.v1.CardCheese by lazy { bilibili.app.interfaces.v1.CardCheese() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.CardCheese = bilibili.app.interfaces.v1.CardCheese.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CardCheese> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.CardCheese",
            messageClass = bilibili.app.interfaces.v1.CardCheese::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.interfaces.v1.CardCheese::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "progress",
                        value = bilibili.app.interfaces.v1.CardCheese::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.interfaces.v1.CardCheese::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.app.interfaces.v1.CardCheese::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "state",
                        value = bilibili.app.interfaces.v1.CardCheese::state
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardLive(
    val cover: String = "",
    val name: String = "",
    val mid: Long = 0L,
    val tag: String = "",
    val ststus: Int = 0,
    val displayAttention: Boolean = false,
    val relation: bilibili.app.interfaces.v1.Relation? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.CardLive = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CardLive> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.CardLive> {
        public val defaultInstance: bilibili.app.interfaces.v1.CardLive by lazy { bilibili.app.interfaces.v1.CardLive() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.CardLive = bilibili.app.interfaces.v1.CardLive.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CardLive> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.CardLive",
            messageClass = bilibili.app.interfaces.v1.CardLive::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.interfaces.v1.CardLive::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.interfaces.v1.CardLive::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.interfaces.v1.CardLive::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tag",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tag",
                        value = bilibili.app.interfaces.v1.CardLive::tag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ststus",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ststus",
                        value = bilibili.app.interfaces.v1.CardLive::ststus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_attention",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "displayAttention",
                        value = bilibili.app.interfaces.v1.CardLive::displayAttention
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.app.interfaces.v1.CardLive::relation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardOGV(
    val cover: String = "",
    val progress: Long = 0L,
    val duration: Long = 0L,
    val subtitle: String = "",
    val badge: String = "",
    val state: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.CardOGV = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CardOGV> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.CardOGV> {
        public val defaultInstance: bilibili.app.interfaces.v1.CardOGV by lazy { bilibili.app.interfaces.v1.CardOGV() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.CardOGV = bilibili.app.interfaces.v1.CardOGV.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CardOGV> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.CardOGV",
            messageClass = bilibili.app.interfaces.v1.CardOGV::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.interfaces.v1.CardOGV::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "progress",
                        value = bilibili.app.interfaces.v1.CardOGV::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.interfaces.v1.CardOGV::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.app.interfaces.v1.CardOGV::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "badge",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "badge",
                        value = bilibili.app.interfaces.v1.CardOGV::badge
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "state",
                        value = bilibili.app.interfaces.v1.CardOGV::state
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardUGC(
    val cover: String = "",
    val progress: Long = 0L,
    val duration: Long = 0L,
    val name: String = "",
    val mid: Long = 0L,
    val displayAttention: Boolean = false,
    val cid: Long = 0L,
    val page: Int = 0,
    val subtitle: String = "",
    val relation: bilibili.app.interfaces.v1.Relation? = null,
    val bvid: String = "",
    val videos: Long = 0L,
    val shortLink: String = "",
    val shareSubtitle: String = "",
    val view: Long = 0L,
    val state: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.CardUGC = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CardUGC> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.CardUGC> {
        public val defaultInstance: bilibili.app.interfaces.v1.CardUGC by lazy { bilibili.app.interfaces.v1.CardUGC() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.CardUGC = bilibili.app.interfaces.v1.CardUGC.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CardUGC> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.CardUGC",
            messageClass = bilibili.app.interfaces.v1.CardUGC::class,
            messageCompanion = this,
            fields = buildList(16) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.interfaces.v1.CardUGC::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "progress",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "progress",
                        value = bilibili.app.interfaces.v1.CardUGC::progress
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.interfaces.v1.CardUGC::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.interfaces.v1.CardUGC::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.app.interfaces.v1.CardUGC::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_attention",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "displayAttention",
                        value = bilibili.app.interfaces.v1.CardUGC::displayAttention
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.interfaces.v1.CardUGC::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "page",
                        value = bilibili.app.interfaces.v1.CardUGC::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.app.interfaces.v1.CardUGC::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.app.interfaces.v1.CardUGC::relation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.interfaces.v1.CardUGC::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "videos",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "videos",
                        value = bilibili.app.interfaces.v1.CardUGC::videos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "short_link",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shortLink",
                        value = bilibili.app.interfaces.v1.CardUGC::shortLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_subtitle",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareSubtitle",
                        value = bilibili.app.interfaces.v1.CardUGC::shareSubtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "view",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "view",
                        value = bilibili.app.interfaces.v1.CardUGC::view
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "state",
                        value = bilibili.app.interfaces.v1.CardUGC::state
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ClearReq(
    val business: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.ClearReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.ClearReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.ClearReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.ClearReq by lazy { bilibili.app.interfaces.v1.ClearReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.ClearReq = bilibili.app.interfaces.v1.ClearReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.ClearReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.ClearReq",
            messageClass = bilibili.app.interfaces.v1.ClearReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "business",
                        value = bilibili.app.interfaces.v1.ClearReq::business
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Cursor(
    val max: Long = 0L,
    val maxTp: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.Cursor = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Cursor> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.Cursor> {
        public val defaultInstance: bilibili.app.interfaces.v1.Cursor by lazy { bilibili.app.interfaces.v1.Cursor() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.Cursor = bilibili.app.interfaces.v1.Cursor.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Cursor> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.Cursor",
            messageClass = bilibili.app.interfaces.v1.Cursor::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "max",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "max",
                        value = bilibili.app.interfaces.v1.Cursor::max
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "maxTp",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "maxTp",
                        value = bilibili.app.interfaces.v1.Cursor::maxTp
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CursorItem(
    val title: String = "",
    val uri: String = "",
    val viewAt: Long = 0L,
    val kid: Long = 0L,
    val oid: Long = 0L,
    val business: String = "",
    val tp: Int = 0,
    val dt: bilibili.app.interfaces.v1.DeviceType? = null,
    val hasShare: Boolean = false,
    val cardItem: CardItem<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class CardItem<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class CardUgc(cardUgc: bilibili.app.interfaces.v1.CardUGC) : CardItem<bilibili.app.interfaces.v1.CardUGC>(cardUgc)
        public class CardOgv(cardOgv: bilibili.app.interfaces.v1.CardOGV) : CardItem<bilibili.app.interfaces.v1.CardOGV>(cardOgv)
        public class CardArticle(cardArticle: bilibili.app.interfaces.v1.CardArticle) : CardItem<bilibili.app.interfaces.v1.CardArticle>(cardArticle)
        public class CardLive(cardLive: bilibili.app.interfaces.v1.CardLive) : CardItem<bilibili.app.interfaces.v1.CardLive>(cardLive)
        public class CardCheese(cardCheese: bilibili.app.interfaces.v1.CardCheese) : CardItem<bilibili.app.interfaces.v1.CardCheese>(cardCheese)
    }

    val cardUgc: bilibili.app.interfaces.v1.CardUGC?
        get() = (cardItem as? CardItem.CardUgc)?.value
    val cardOgv: bilibili.app.interfaces.v1.CardOGV?
        get() = (cardItem as? CardItem.CardOgv)?.value
    val cardArticle: bilibili.app.interfaces.v1.CardArticle?
        get() = (cardItem as? CardItem.CardArticle)?.value
    val cardLive: bilibili.app.interfaces.v1.CardLive?
        get() = (cardItem as? CardItem.CardLive)?.value
    val cardCheese: bilibili.app.interfaces.v1.CardCheese?
        get() = (cardItem as? CardItem.CardCheese)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.CursorItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CursorItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.CursorItem> {
        public val defaultInstance: bilibili.app.interfaces.v1.CursorItem by lazy { bilibili.app.interfaces.v1.CursorItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.CursorItem = bilibili.app.interfaces.v1.CursorItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CursorItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.CursorItem",
            messageClass = bilibili.app.interfaces.v1.CursorItem::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_ugc",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.CardUGC.Companion),
                        oneofMember = true,
                        jsonName = "cardUgc",
                        value = bilibili.app.interfaces.v1.CursorItem::cardUgc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_ogv",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.CardOGV.Companion),
                        oneofMember = true,
                        jsonName = "cardOgv",
                        value = bilibili.app.interfaces.v1.CursorItem::cardOgv
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_article",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.CardArticle.Companion),
                        oneofMember = true,
                        jsonName = "cardArticle",
                        value = bilibili.app.interfaces.v1.CursorItem::cardArticle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_live",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.CardLive.Companion),
                        oneofMember = true,
                        jsonName = "cardLive",
                        value = bilibili.app.interfaces.v1.CursorItem::cardLive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_cheese",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.CardCheese.Companion),
                        oneofMember = true,
                        jsonName = "cardCheese",
                        value = bilibili.app.interfaces.v1.CursorItem::cardCheese
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.interfaces.v1.CursorItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.interfaces.v1.CursorItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "viewAt",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "viewAt",
                        value = bilibili.app.interfaces.v1.CursorItem::viewAt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "kid",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "kid",
                        value = bilibili.app.interfaces.v1.CursorItem::kid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.app.interfaces.v1.CursorItem::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "business",
                        value = bilibili.app.interfaces.v1.CursorItem::business
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tp",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "tp",
                        value = bilibili.app.interfaces.v1.CursorItem::tp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dt",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.DeviceType.Companion),
                        jsonName = "dt",
                        value = bilibili.app.interfaces.v1.CursorItem::dt
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_share",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasShare",
                        value = bilibili.app.interfaces.v1.CursorItem::hasShare
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CursorReply(
    val items: List<bilibili.app.interfaces.v1.CursorItem> = emptyList(),
    val tab: List<bilibili.app.interfaces.v1.CursorTab> = emptyList(),
    val cursor: bilibili.app.interfaces.v1.Cursor? = null,
    val hasMore: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.CursorReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CursorReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.CursorReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.CursorReply by lazy { bilibili.app.interfaces.v1.CursorReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.CursorReply = bilibili.app.interfaces.v1.CursorReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CursorReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.CursorReply",
            messageClass = bilibili.app.interfaces.v1.CursorReply::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.CursorItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.CursorItem.Companion)),
                        jsonName = "items",
                        value = bilibili.app.interfaces.v1.CursorReply::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.CursorTab>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.CursorTab.Companion)),
                        jsonName = "tab",
                        value = bilibili.app.interfaces.v1.CursorReply::tab
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Cursor.Companion),
                        jsonName = "cursor",
                        value = bilibili.app.interfaces.v1.CursorReply::cursor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hasMore",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasMore",
                        value = bilibili.app.interfaces.v1.CursorReply::hasMore
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CursorReq(
    val cursor: bilibili.app.interfaces.v1.Cursor? = null,
    val business: String = "",
    val playerPreload: bilibili.app.interfaces.v1.PlayerPreloadParams? = null,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.CursorReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CursorReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.CursorReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.CursorReq by lazy { bilibili.app.interfaces.v1.CursorReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.CursorReq = bilibili.app.interfaces.v1.CursorReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CursorReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.CursorReq",
            messageClass = bilibili.app.interfaces.v1.CursorReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Cursor.Companion),
                        jsonName = "cursor",
                        value = bilibili.app.interfaces.v1.CursorReq::cursor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "business",
                        value = bilibili.app.interfaces.v1.CursorReq::business
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_preload",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.PlayerPreloadParams.Companion),
                        jsonName = "playerPreload",
                        value = bilibili.app.interfaces.v1.CursorReq::playerPreload
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.interfaces.v1.CursorReq::playerArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CursorTab(
    val business: String = "",
    val name: String = "",
    val router: String = "",
    val focus: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.CursorTab = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CursorTab> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.CursorTab> {
        public val defaultInstance: bilibili.app.interfaces.v1.CursorTab by lazy { bilibili.app.interfaces.v1.CursorTab() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.CursorTab = bilibili.app.interfaces.v1.CursorTab.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CursorTab> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.CursorTab",
            messageClass = bilibili.app.interfaces.v1.CursorTab::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "business",
                        value = bilibili.app.interfaces.v1.CursorTab::business
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.interfaces.v1.CursorTab::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "router",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "router",
                        value = bilibili.app.interfaces.v1.CursorTab::router
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "focus",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "focus",
                        value = bilibili.app.interfaces.v1.CursorTab::focus
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CursorV2Reply(
    val items: List<bilibili.app.interfaces.v1.CursorItem> = emptyList(),
    val cursor: bilibili.app.interfaces.v1.Cursor? = null,
    val hasMore: Boolean = false,
    val emptyLink: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.CursorV2Reply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CursorV2Reply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.CursorV2Reply> {
        public val defaultInstance: bilibili.app.interfaces.v1.CursorV2Reply by lazy { bilibili.app.interfaces.v1.CursorV2Reply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.CursorV2Reply = bilibili.app.interfaces.v1.CursorV2Reply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CursorV2Reply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.CursorV2Reply",
            messageClass = bilibili.app.interfaces.v1.CursorV2Reply::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.CursorItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.CursorItem.Companion)),
                        jsonName = "items",
                        value = bilibili.app.interfaces.v1.CursorV2Reply::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Cursor.Companion),
                        jsonName = "cursor",
                        value = bilibili.app.interfaces.v1.CursorV2Reply::cursor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hasMore",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasMore",
                        value = bilibili.app.interfaces.v1.CursorV2Reply::hasMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "empty_link",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "emptyLink",
                        value = bilibili.app.interfaces.v1.CursorV2Reply::emptyLink
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CursorV2Req(
    val cursor: bilibili.app.interfaces.v1.Cursor? = null,
    val business: String = "",
    val playerPreload: bilibili.app.interfaces.v1.PlayerPreloadParams? = null,
    val playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null,
    val isLocal: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.CursorV2Req = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CursorV2Req> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.CursorV2Req> {
        public val defaultInstance: bilibili.app.interfaces.v1.CursorV2Req by lazy { bilibili.app.interfaces.v1.CursorV2Req() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.CursorV2Req = bilibili.app.interfaces.v1.CursorV2Req.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.CursorV2Req> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.CursorV2Req",
            messageClass = bilibili.app.interfaces.v1.CursorV2Req::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cursor",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Cursor.Companion),
                        jsonName = "cursor",
                        value = bilibili.app.interfaces.v1.CursorV2Req::cursor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "business",
                        value = bilibili.app.interfaces.v1.CursorV2Req::business
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_preload",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.PlayerPreloadParams.Companion),
                        jsonName = "playerPreload",
                        value = bilibili.app.interfaces.v1.CursorV2Req::playerPreload
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.archive.middleware.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.interfaces.v1.CursorV2Req::playerArgs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_local",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isLocal",
                        value = bilibili.app.interfaces.v1.CursorV2Req::isLocal
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DeleteReq(
    val hisInfo: List<bilibili.app.interfaces.v1.HisInfo> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.DeleteReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.DeleteReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.DeleteReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.DeleteReq by lazy { bilibili.app.interfaces.v1.DeleteReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.DeleteReq = bilibili.app.interfaces.v1.DeleteReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.DeleteReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.DeleteReq",
            messageClass = bilibili.app.interfaces.v1.DeleteReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "his_info",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.HisInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.HisInfo.Companion)),
                        jsonName = "hisInfo",
                        value = bilibili.app.interfaces.v1.DeleteReq::hisInfo
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DeviceType(
    val type: bilibili.app.interfaces.v1.DT = bilibili.app.interfaces.v1.DT.fromValue(0),
    val icon: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.DeviceType = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.DeviceType> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.DeviceType> {
        public val defaultInstance: bilibili.app.interfaces.v1.DeviceType by lazy { bilibili.app.interfaces.v1.DeviceType() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.DeviceType = bilibili.app.interfaces.v1.DeviceType.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.DeviceType> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.DeviceType",
            messageClass = bilibili.app.interfaces.v1.DeviceType::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.interfaces.v1.DT.Companion),
                        jsonName = "type",
                        value = bilibili.app.interfaces.v1.DeviceType::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.interfaces.v1.DeviceType::icon
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HisInfo(
    val business: String = "",
    val kid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.HisInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.HisInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.HisInfo> {
        public val defaultInstance: bilibili.app.interfaces.v1.HisInfo by lazy { bilibili.app.interfaces.v1.HisInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.HisInfo = bilibili.app.interfaces.v1.HisInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.HisInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.HisInfo",
            messageClass = bilibili.app.interfaces.v1.HisInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "business",
                        value = bilibili.app.interfaces.v1.HisInfo::business
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "kid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "kid",
                        value = bilibili.app.interfaces.v1.HisInfo::kid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HistoryTabReply(
    val tab: List<bilibili.app.interfaces.v1.CursorTab> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.HistoryTabReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.HistoryTabReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.HistoryTabReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.HistoryTabReply by lazy { bilibili.app.interfaces.v1.HistoryTabReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.HistoryTabReply = bilibili.app.interfaces.v1.HistoryTabReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.HistoryTabReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.HistoryTabReply",
            messageClass = bilibili.app.interfaces.v1.HistoryTabReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.CursorTab>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.CursorTab.Companion)),
                        jsonName = "tab",
                        value = bilibili.app.interfaces.v1.HistoryTabReply::tab
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HistoryTabReq(
    val business: String = "",
    val source: bilibili.app.interfaces.v1.HistorySource = bilibili.app.interfaces.v1.HistorySource.fromValue(0),
    val keyword: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.HistoryTabReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.HistoryTabReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.HistoryTabReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.HistoryTabReq by lazy { bilibili.app.interfaces.v1.HistoryTabReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.HistoryTabReq = bilibili.app.interfaces.v1.HistoryTabReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.HistoryTabReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.HistoryTabReq",
            messageClass = bilibili.app.interfaces.v1.HistoryTabReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "business",
                        value = bilibili.app.interfaces.v1.HistoryTabReq::business
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.interfaces.v1.HistorySource.Companion),
                        jsonName = "source",
                        value = bilibili.app.interfaces.v1.HistoryTabReq::source
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.app.interfaces.v1.HistoryTabReq::keyword
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LatestHistoryReply(
    val items: bilibili.app.interfaces.v1.CursorItem? = null,
    val scene: String = "",
    val rtime: Long = 0L,
    val flag: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.LatestHistoryReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.LatestHistoryReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.LatestHistoryReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.LatestHistoryReply by lazy { bilibili.app.interfaces.v1.LatestHistoryReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.LatestHistoryReply = bilibili.app.interfaces.v1.LatestHistoryReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.LatestHistoryReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.LatestHistoryReply",
            messageClass = bilibili.app.interfaces.v1.LatestHistoryReply::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.CursorItem.Companion),
                        jsonName = "items",
                        value = bilibili.app.interfaces.v1.LatestHistoryReply::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "scene",
                        value = bilibili.app.interfaces.v1.LatestHistoryReply::scene
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rtime",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rtime",
                        value = bilibili.app.interfaces.v1.LatestHistoryReply::rtime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "flag",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "flag",
                        value = bilibili.app.interfaces.v1.LatestHistoryReply::flag
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LatestHistoryReq(
    val business: String = "",
    val playerPreload: bilibili.app.interfaces.v1.PlayerPreloadParams? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.LatestHistoryReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.LatestHistoryReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.LatestHistoryReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.LatestHistoryReq by lazy { bilibili.app.interfaces.v1.LatestHistoryReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.LatestHistoryReq = bilibili.app.interfaces.v1.LatestHistoryReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.LatestHistoryReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.LatestHistoryReq",
            messageClass = bilibili.app.interfaces.v1.LatestHistoryReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "business",
                        value = bilibili.app.interfaces.v1.LatestHistoryReq::business
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_preload",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.PlayerPreloadParams.Companion),
                        jsonName = "playerPreload",
                        value = bilibili.app.interfaces.v1.LatestHistoryReq::playerPreload
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class NoReply(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.NoReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.NoReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.NoReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.NoReply by lazy { bilibili.app.interfaces.v1.NoReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.NoReply = bilibili.app.interfaces.v1.NoReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.NoReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.NoReply",
            messageClass = bilibili.app.interfaces.v1.NoReply::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class Page(
    val pn: Long = 0L,
    val total: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.Page = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Page> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.Page> {
        public val defaultInstance: bilibili.app.interfaces.v1.Page by lazy { bilibili.app.interfaces.v1.Page() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.Page = bilibili.app.interfaces.v1.Page.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Page> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.Page",
            messageClass = bilibili.app.interfaces.v1.Page::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pn",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pn",
                        value = bilibili.app.interfaces.v1.Page::pn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "total",
                        value = bilibili.app.interfaces.v1.Page::total
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerPreloadParams(
    val qn: Long = 0L,
    val fnver: Long = 0L,
    val fnval: Long = 0L,
    val forceHost: Long = 0L,
    val fourk: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.PlayerPreloadParams = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.PlayerPreloadParams> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.PlayerPreloadParams> {
        public val defaultInstance: bilibili.app.interfaces.v1.PlayerPreloadParams by lazy { bilibili.app.interfaces.v1.PlayerPreloadParams() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.PlayerPreloadParams = bilibili.app.interfaces.v1.PlayerPreloadParams.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.PlayerPreloadParams> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.PlayerPreloadParams",
            messageClass = bilibili.app.interfaces.v1.PlayerPreloadParams::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "qn",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "qn",
                        value = bilibili.app.interfaces.v1.PlayerPreloadParams::qn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnver",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fnver",
                        value = bilibili.app.interfaces.v1.PlayerPreloadParams::fnver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fnval",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fnval",
                        value = bilibili.app.interfaces.v1.PlayerPreloadParams::fnval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "forceHost",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "forceHost",
                        value = bilibili.app.interfaces.v1.PlayerPreloadParams::forceHost
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fourk",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fourk",
                        value = bilibili.app.interfaces.v1.PlayerPreloadParams::fourk
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Relation(
    val status: Int = 0,
    val isFollow: Int = 0,
    val isFollowed: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.Relation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Relation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.Relation> {
        public val defaultInstance: bilibili.app.interfaces.v1.Relation by lazy { bilibili.app.interfaces.v1.Relation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.Relation = bilibili.app.interfaces.v1.Relation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.Relation> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.Relation",
            messageClass = bilibili.app.interfaces.v1.Relation::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.app.interfaces.v1.Relation::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_follow",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isFollow",
                        value = bilibili.app.interfaces.v1.Relation::isFollow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_followed",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isFollowed",
                        value = bilibili.app.interfaces.v1.Relation::isFollowed
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchReply(
    val items: List<bilibili.app.interfaces.v1.CursorItem> = emptyList(),
    val hasMore: Boolean = false,
    val page: bilibili.app.interfaces.v1.Page? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.SearchReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.SearchReply> {
        public val defaultInstance: bilibili.app.interfaces.v1.SearchReply by lazy { bilibili.app.interfaces.v1.SearchReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.SearchReply = bilibili.app.interfaces.v1.SearchReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.SearchReply",
            messageClass = bilibili.app.interfaces.v1.SearchReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.interfaces.v1.CursorItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.CursorItem.Companion)),
                        jsonName = "items",
                        value = bilibili.app.interfaces.v1.SearchReply::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hasMore",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasMore",
                        value = bilibili.app.interfaces.v1.SearchReply::hasMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.interfaces.v1.Page.Companion),
                        jsonName = "page",
                        value = bilibili.app.interfaces.v1.SearchReply::page
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchReq(
    val keyword: String = "",
    val pn: Long = 0L,
    val business: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.interfaces.v1.SearchReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.interfaces.v1.SearchReq> {
        public val defaultInstance: bilibili.app.interfaces.v1.SearchReq by lazy { bilibili.app.interfaces.v1.SearchReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.interfaces.v1.SearchReq = bilibili.app.interfaces.v1.SearchReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.interfaces.v1.SearchReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.interface.v1.SearchReq",
            messageClass = bilibili.app.interfaces.v1.SearchReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.app.interfaces.v1.SearchReq::keyword
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pn",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pn",
                        value = bilibili.app.interfaces.v1.SearchReq::pn
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "business",
                        value = bilibili.app.interfaces.v1.SearchReq::business
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardArticle")
public fun CardArticle?.orDefault(): bilibili.app.interfaces.v1.CardArticle = this ?: CardArticle.defaultInstance

private fun CardArticle.protoMergeImpl(plus: pbandk.Message?): CardArticle = (plus as? CardArticle)?.let {
    it.copy(
        covers = covers + plus.covers,
        relation = relation?.plus(plus.relation) ?: plus.relation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardArticle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardArticle {
    var covers: pbandk.ListWithSize.Builder<String>? = null
    var name = ""
    var mid = 0L
    var displayAttention = false
    var badge = ""
    var relation: bilibili.app.interfaces.v1.Relation? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> covers = (covers ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            2 -> name = _fieldValue as String
            3 -> mid = _fieldValue as Long
            4 -> displayAttention = _fieldValue as Boolean
            5 -> badge = _fieldValue as String
            6 -> relation = _fieldValue as bilibili.app.interfaces.v1.Relation
        }
    }

    return CardArticle(pbandk.ListWithSize.Builder.fixed(covers), name, mid, displayAttention,
        badge, relation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardCheese")
public fun CardCheese?.orDefault(): bilibili.app.interfaces.v1.CardCheese = this ?: CardCheese.defaultInstance

private fun CardCheese.protoMergeImpl(plus: pbandk.Message?): CardCheese = (plus as? CardCheese)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardCheese.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardCheese {
    var cover = ""
    var progress = 0L
    var duration = 0L
    var subtitle = ""
    var state = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cover = _fieldValue as String
            2 -> progress = _fieldValue as Long
            3 -> duration = _fieldValue as Long
            4 -> subtitle = _fieldValue as String
            5 -> state = _fieldValue as Long
        }
    }

    return CardCheese(cover, progress, duration, subtitle,
        state, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardLive")
public fun CardLive?.orDefault(): bilibili.app.interfaces.v1.CardLive = this ?: CardLive.defaultInstance

private fun CardLive.protoMergeImpl(plus: pbandk.Message?): CardLive = (plus as? CardLive)?.let {
    it.copy(
        relation = relation?.plus(plus.relation) ?: plus.relation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardLive.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardLive {
    var cover = ""
    var name = ""
    var mid = 0L
    var tag = ""
    var ststus = 0
    var displayAttention = false
    var relation: bilibili.app.interfaces.v1.Relation? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cover = _fieldValue as String
            2 -> name = _fieldValue as String
            3 -> mid = _fieldValue as Long
            4 -> tag = _fieldValue as String
            5 -> ststus = _fieldValue as Int
            6 -> displayAttention = _fieldValue as Boolean
            7 -> relation = _fieldValue as bilibili.app.interfaces.v1.Relation
        }
    }

    return CardLive(cover, name, mid, tag,
        ststus, displayAttention, relation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardOGV")
public fun CardOGV?.orDefault(): bilibili.app.interfaces.v1.CardOGV = this ?: CardOGV.defaultInstance

private fun CardOGV.protoMergeImpl(plus: pbandk.Message?): CardOGV = (plus as? CardOGV)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardOGV.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardOGV {
    var cover = ""
    var progress = 0L
    var duration = 0L
    var subtitle = ""
    var badge = ""
    var state = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cover = _fieldValue as String
            2 -> progress = _fieldValue as Long
            3 -> duration = _fieldValue as Long
            4 -> subtitle = _fieldValue as String
            5 -> badge = _fieldValue as String
            6 -> state = _fieldValue as Long
        }
    }

    return CardOGV(cover, progress, duration, subtitle,
        badge, state, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardUGC")
public fun CardUGC?.orDefault(): bilibili.app.interfaces.v1.CardUGC = this ?: CardUGC.defaultInstance

private fun CardUGC.protoMergeImpl(plus: pbandk.Message?): CardUGC = (plus as? CardUGC)?.let {
    it.copy(
        relation = relation?.plus(plus.relation) ?: plus.relation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardUGC.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardUGC {
    var cover = ""
    var progress = 0L
    var duration = 0L
    var name = ""
    var mid = 0L
    var displayAttention = false
    var cid = 0L
    var page = 0
    var subtitle = ""
    var relation: bilibili.app.interfaces.v1.Relation? = null
    var bvid = ""
    var videos = 0L
    var shortLink = ""
    var shareSubtitle = ""
    var view = 0L
    var state = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cover = _fieldValue as String
            2 -> progress = _fieldValue as Long
            3 -> duration = _fieldValue as Long
            4 -> name = _fieldValue as String
            5 -> mid = _fieldValue as Long
            6 -> displayAttention = _fieldValue as Boolean
            7 -> cid = _fieldValue as Long
            8 -> page = _fieldValue as Int
            9 -> subtitle = _fieldValue as String
            10 -> relation = _fieldValue as bilibili.app.interfaces.v1.Relation
            11 -> bvid = _fieldValue as String
            12 -> videos = _fieldValue as Long
            13 -> shortLink = _fieldValue as String
            14 -> shareSubtitle = _fieldValue as String
            15 -> view = _fieldValue as Long
            16 -> state = _fieldValue as Long
        }
    }

    return CardUGC(cover, progress, duration, name,
        mid, displayAttention, cid, page,
        subtitle, relation, bvid, videos,
        shortLink, shareSubtitle, view, state, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForClearReq")
public fun ClearReq?.orDefault(): bilibili.app.interfaces.v1.ClearReq = this ?: ClearReq.defaultInstance

private fun ClearReq.protoMergeImpl(plus: pbandk.Message?): ClearReq = (plus as? ClearReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ClearReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ClearReq {
    var business = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> business = _fieldValue as String
        }
    }

    return ClearReq(business, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCursor")
public fun Cursor?.orDefault(): bilibili.app.interfaces.v1.Cursor = this ?: Cursor.defaultInstance

private fun Cursor.protoMergeImpl(plus: pbandk.Message?): Cursor = (plus as? Cursor)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Cursor.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Cursor {
    var max = 0L
    var maxTp = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> max = _fieldValue as Long
            2 -> maxTp = _fieldValue as Int
        }
    }

    return Cursor(max, maxTp, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCursorItem")
public fun CursorItem?.orDefault(): bilibili.app.interfaces.v1.CursorItem = this ?: CursorItem.defaultInstance

private fun CursorItem.protoMergeImpl(plus: pbandk.Message?): CursorItem = (plus as? CursorItem)?.let {
    it.copy(
        dt = dt?.plus(plus.dt) ?: plus.dt,
        cardItem = when {
            cardItem is CursorItem.CardItem.CardUgc && plus.cardItem is CursorItem.CardItem.CardUgc ->
                CursorItem.CardItem.CardUgc(cardItem.value + plus.cardItem.value)
            cardItem is CursorItem.CardItem.CardOgv && plus.cardItem is CursorItem.CardItem.CardOgv ->
                CursorItem.CardItem.CardOgv(cardItem.value + plus.cardItem.value)
            cardItem is CursorItem.CardItem.CardArticle && plus.cardItem is CursorItem.CardItem.CardArticle ->
                CursorItem.CardItem.CardArticle(cardItem.value + plus.cardItem.value)
            cardItem is CursorItem.CardItem.CardLive && plus.cardItem is CursorItem.CardItem.CardLive ->
                CursorItem.CardItem.CardLive(cardItem.value + plus.cardItem.value)
            cardItem is CursorItem.CardItem.CardCheese && plus.cardItem is CursorItem.CardItem.CardCheese ->
                CursorItem.CardItem.CardCheese(cardItem.value + plus.cardItem.value)
            else ->
                plus.cardItem ?: cardItem
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CursorItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CursorItem {
    var title = ""
    var uri = ""
    var viewAt = 0L
    var kid = 0L
    var oid = 0L
    var business = ""
    var tp = 0
    var dt: bilibili.app.interfaces.v1.DeviceType? = null
    var hasShare = false
    var cardItem: CursorItem.CardItem<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cardItem = CursorItem.CardItem.CardUgc(_fieldValue as bilibili.app.interfaces.v1.CardUGC)
            2 -> cardItem = CursorItem.CardItem.CardOgv(_fieldValue as bilibili.app.interfaces.v1.CardOGV)
            3 -> cardItem = CursorItem.CardItem.CardArticle(_fieldValue as bilibili.app.interfaces.v1.CardArticle)
            4 -> cardItem = CursorItem.CardItem.CardLive(_fieldValue as bilibili.app.interfaces.v1.CardLive)
            5 -> cardItem = CursorItem.CardItem.CardCheese(_fieldValue as bilibili.app.interfaces.v1.CardCheese)
            6 -> title = _fieldValue as String
            7 -> uri = _fieldValue as String
            8 -> viewAt = _fieldValue as Long
            9 -> kid = _fieldValue as Long
            10 -> oid = _fieldValue as Long
            11 -> business = _fieldValue as String
            12 -> tp = _fieldValue as Int
            13 -> dt = _fieldValue as bilibili.app.interfaces.v1.DeviceType
            14 -> hasShare = _fieldValue as Boolean
        }
    }

    return CursorItem(title, uri, viewAt, kid,
        oid, business, tp, dt,
        hasShare, cardItem, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCursorReply")
public fun CursorReply?.orDefault(): bilibili.app.interfaces.v1.CursorReply = this ?: CursorReply.defaultInstance

private fun CursorReply.protoMergeImpl(plus: pbandk.Message?): CursorReply = (plus as? CursorReply)?.let {
    it.copy(
        items = items + plus.items,
        tab = tab + plus.tab,
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CursorReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CursorReply {
    var items: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.CursorItem>? = null
    var tab: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.CursorTab>? = null
    var cursor: bilibili.app.interfaces.v1.Cursor? = null
    var hasMore = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.CursorItem> }
            2 -> tab = (tab ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.CursorTab> }
            3 -> cursor = _fieldValue as bilibili.app.interfaces.v1.Cursor
            4 -> hasMore = _fieldValue as Boolean
        }
    }

    return CursorReply(pbandk.ListWithSize.Builder.fixed(items), pbandk.ListWithSize.Builder.fixed(tab), cursor, hasMore, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCursorReq")
public fun CursorReq?.orDefault(): bilibili.app.interfaces.v1.CursorReq = this ?: CursorReq.defaultInstance

private fun CursorReq.protoMergeImpl(plus: pbandk.Message?): CursorReq = (plus as? CursorReq)?.let {
    it.copy(
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        playerPreload = playerPreload?.plus(plus.playerPreload) ?: plus.playerPreload,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CursorReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CursorReq {
    var cursor: bilibili.app.interfaces.v1.Cursor? = null
    var business = ""
    var playerPreload: bilibili.app.interfaces.v1.PlayerPreloadParams? = null
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cursor = _fieldValue as bilibili.app.interfaces.v1.Cursor
            2 -> business = _fieldValue as String
            3 -> playerPreload = _fieldValue as bilibili.app.interfaces.v1.PlayerPreloadParams
            4 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
        }
    }

    return CursorReq(cursor, business, playerPreload, playerArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCursorTab")
public fun CursorTab?.orDefault(): bilibili.app.interfaces.v1.CursorTab = this ?: CursorTab.defaultInstance

private fun CursorTab.protoMergeImpl(plus: pbandk.Message?): CursorTab = (plus as? CursorTab)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CursorTab.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CursorTab {
    var business = ""
    var name = ""
    var router = ""
    var focus = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> business = _fieldValue as String
            2 -> name = _fieldValue as String
            3 -> router = _fieldValue as String
            4 -> focus = _fieldValue as Boolean
        }
    }

    return CursorTab(business, name, router, focus, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCursorV2Reply")
public fun CursorV2Reply?.orDefault(): bilibili.app.interfaces.v1.CursorV2Reply = this ?: CursorV2Reply.defaultInstance

private fun CursorV2Reply.protoMergeImpl(plus: pbandk.Message?): CursorV2Reply = (plus as? CursorV2Reply)?.let {
    it.copy(
        items = items + plus.items,
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CursorV2Reply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CursorV2Reply {
    var items: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.CursorItem>? = null
    var cursor: bilibili.app.interfaces.v1.Cursor? = null
    var hasMore = false
    var emptyLink = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.CursorItem> }
            2 -> cursor = _fieldValue as bilibili.app.interfaces.v1.Cursor
            3 -> hasMore = _fieldValue as Boolean
            4 -> emptyLink = _fieldValue as String
        }
    }

    return CursorV2Reply(pbandk.ListWithSize.Builder.fixed(items), cursor, hasMore, emptyLink, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCursorV2Req")
public fun CursorV2Req?.orDefault(): bilibili.app.interfaces.v1.CursorV2Req = this ?: CursorV2Req.defaultInstance

private fun CursorV2Req.protoMergeImpl(plus: pbandk.Message?): CursorV2Req = (plus as? CursorV2Req)?.let {
    it.copy(
        cursor = cursor?.plus(plus.cursor) ?: plus.cursor,
        playerPreload = playerPreload?.plus(plus.playerPreload) ?: plus.playerPreload,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CursorV2Req.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CursorV2Req {
    var cursor: bilibili.app.interfaces.v1.Cursor? = null
    var business = ""
    var playerPreload: bilibili.app.interfaces.v1.PlayerPreloadParams? = null
    var playerArgs: bilibili.app.archive.middleware.v1.PlayerArgs? = null
    var isLocal = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cursor = _fieldValue as bilibili.app.interfaces.v1.Cursor
            2 -> business = _fieldValue as String
            3 -> playerPreload = _fieldValue as bilibili.app.interfaces.v1.PlayerPreloadParams
            4 -> playerArgs = _fieldValue as bilibili.app.archive.middleware.v1.PlayerArgs
            5 -> isLocal = _fieldValue as Boolean
        }
    }

    return CursorV2Req(cursor, business, playerPreload, playerArgs,
        isLocal, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDeleteReq")
public fun DeleteReq?.orDefault(): bilibili.app.interfaces.v1.DeleteReq = this ?: DeleteReq.defaultInstance

private fun DeleteReq.protoMergeImpl(plus: pbandk.Message?): DeleteReq = (plus as? DeleteReq)?.let {
    it.copy(
        hisInfo = hisInfo + plus.hisInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DeleteReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DeleteReq {
    var hisInfo: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.HisInfo>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hisInfo = (hisInfo ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.HisInfo> }
        }
    }

    return DeleteReq(pbandk.ListWithSize.Builder.fixed(hisInfo), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDeviceType")
public fun DeviceType?.orDefault(): bilibili.app.interfaces.v1.DeviceType = this ?: DeviceType.defaultInstance

private fun DeviceType.protoMergeImpl(plus: pbandk.Message?): DeviceType = (plus as? DeviceType)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DeviceType.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DeviceType {
    var type: bilibili.app.interfaces.v1.DT = bilibili.app.interfaces.v1.DT.fromValue(0)
    var icon = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.app.interfaces.v1.DT
            2 -> icon = _fieldValue as String
        }
    }

    return DeviceType(type, icon, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHisInfo")
public fun HisInfo?.orDefault(): bilibili.app.interfaces.v1.HisInfo = this ?: HisInfo.defaultInstance

private fun HisInfo.protoMergeImpl(plus: pbandk.Message?): HisInfo = (plus as? HisInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HisInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HisInfo {
    var business = ""
    var kid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> business = _fieldValue as String
            2 -> kid = _fieldValue as Long
        }
    }

    return HisInfo(business, kid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHistoryTabReply")
public fun HistoryTabReply?.orDefault(): bilibili.app.interfaces.v1.HistoryTabReply = this ?: HistoryTabReply.defaultInstance

private fun HistoryTabReply.protoMergeImpl(plus: pbandk.Message?): HistoryTabReply = (plus as? HistoryTabReply)?.let {
    it.copy(
        tab = tab + plus.tab,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HistoryTabReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HistoryTabReply {
    var tab: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.CursorTab>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> tab = (tab ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.CursorTab> }
        }
    }

    return HistoryTabReply(pbandk.ListWithSize.Builder.fixed(tab), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHistoryTabReq")
public fun HistoryTabReq?.orDefault(): bilibili.app.interfaces.v1.HistoryTabReq = this ?: HistoryTabReq.defaultInstance

private fun HistoryTabReq.protoMergeImpl(plus: pbandk.Message?): HistoryTabReq = (plus as? HistoryTabReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HistoryTabReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HistoryTabReq {
    var business = ""
    var source: bilibili.app.interfaces.v1.HistorySource = bilibili.app.interfaces.v1.HistorySource.fromValue(0)
    var keyword = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> business = _fieldValue as String
            2 -> source = _fieldValue as bilibili.app.interfaces.v1.HistorySource
            3 -> keyword = _fieldValue as String
        }
    }

    return HistoryTabReq(business, source, keyword, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLatestHistoryReply")
public fun LatestHistoryReply?.orDefault(): bilibili.app.interfaces.v1.LatestHistoryReply = this ?: LatestHistoryReply.defaultInstance

private fun LatestHistoryReply.protoMergeImpl(plus: pbandk.Message?): LatestHistoryReply = (plus as? LatestHistoryReply)?.let {
    it.copy(
        items = items?.plus(plus.items) ?: plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LatestHistoryReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LatestHistoryReply {
    var items: bilibili.app.interfaces.v1.CursorItem? = null
    var scene = ""
    var rtime = 0L
    var flag = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = _fieldValue as bilibili.app.interfaces.v1.CursorItem
            2 -> scene = _fieldValue as String
            3 -> rtime = _fieldValue as Long
            4 -> flag = _fieldValue as String
        }
    }

    return LatestHistoryReply(items, scene, rtime, flag, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLatestHistoryReq")
public fun LatestHistoryReq?.orDefault(): bilibili.app.interfaces.v1.LatestHistoryReq = this ?: LatestHistoryReq.defaultInstance

private fun LatestHistoryReq.protoMergeImpl(plus: pbandk.Message?): LatestHistoryReq = (plus as? LatestHistoryReq)?.let {
    it.copy(
        playerPreload = playerPreload?.plus(plus.playerPreload) ?: plus.playerPreload,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LatestHistoryReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LatestHistoryReq {
    var business = ""
    var playerPreload: bilibili.app.interfaces.v1.PlayerPreloadParams? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> business = _fieldValue as String
            2 -> playerPreload = _fieldValue as bilibili.app.interfaces.v1.PlayerPreloadParams
        }
    }

    return LatestHistoryReq(business, playerPreload, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNoReply")
public fun NoReply?.orDefault(): bilibili.app.interfaces.v1.NoReply = this ?: NoReply.defaultInstance

private fun NoReply.protoMergeImpl(plus: pbandk.Message?): NoReply = (plus as? NoReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NoReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NoReply {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return NoReply(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPage")
public fun Page?.orDefault(): bilibili.app.interfaces.v1.Page = this ?: Page.defaultInstance

private fun Page.protoMergeImpl(plus: pbandk.Message?): Page = (plus as? Page)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Page.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Page {
    var pn = 0L
    var total = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pn = _fieldValue as Long
            2 -> total = _fieldValue as Long
        }
    }

    return Page(pn, total, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerPreloadParams")
public fun PlayerPreloadParams?.orDefault(): bilibili.app.interfaces.v1.PlayerPreloadParams = this ?: PlayerPreloadParams.defaultInstance

private fun PlayerPreloadParams.protoMergeImpl(plus: pbandk.Message?): PlayerPreloadParams = (plus as? PlayerPreloadParams)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerPreloadParams.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerPreloadParams {
    var qn = 0L
    var fnver = 0L
    var fnval = 0L
    var forceHost = 0L
    var fourk = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> qn = _fieldValue as Long
            2 -> fnver = _fieldValue as Long
            3 -> fnval = _fieldValue as Long
            4 -> forceHost = _fieldValue as Long
            5 -> fourk = _fieldValue as Long
        }
    }

    return PlayerPreloadParams(qn, fnver, fnval, forceHost,
        fourk, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRelation")
public fun Relation?.orDefault(): bilibili.app.interfaces.v1.Relation = this ?: Relation.defaultInstance

private fun Relation.protoMergeImpl(plus: pbandk.Message?): Relation = (plus as? Relation)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Relation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Relation {
    var status = 0
    var isFollow = 0
    var isFollowed = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> status = _fieldValue as Int
            2 -> isFollow = _fieldValue as Int
            3 -> isFollowed = _fieldValue as Int
        }
    }

    return Relation(status, isFollow, isFollowed, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchReply")
public fun SearchReply?.orDefault(): bilibili.app.interfaces.v1.SearchReply = this ?: SearchReply.defaultInstance

private fun SearchReply.protoMergeImpl(plus: pbandk.Message?): SearchReply = (plus as? SearchReply)?.let {
    it.copy(
        items = items + plus.items,
        page = page?.plus(plus.page) ?: plus.page,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchReply {
    var items: pbandk.ListWithSize.Builder<bilibili.app.interfaces.v1.CursorItem>? = null
    var hasMore = false
    var page: bilibili.app.interfaces.v1.Page? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.interfaces.v1.CursorItem> }
            2 -> hasMore = _fieldValue as Boolean
            3 -> page = _fieldValue as bilibili.app.interfaces.v1.Page
        }
    }

    return SearchReply(pbandk.ListWithSize.Builder.fixed(items), hasMore, page, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchReq")
public fun SearchReq?.orDefault(): bilibili.app.interfaces.v1.SearchReq = this ?: SearchReq.defaultInstance

private fun SearchReq.protoMergeImpl(plus: pbandk.Message?): SearchReq = (plus as? SearchReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchReq {
    var keyword = ""
    var pn = 0L
    var business = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> keyword = _fieldValue as String
            2 -> pn = _fieldValue as Long
            3 -> business = _fieldValue as String
        }
    }

    return SearchReq(keyword, pn, business, unknownFields)
}
