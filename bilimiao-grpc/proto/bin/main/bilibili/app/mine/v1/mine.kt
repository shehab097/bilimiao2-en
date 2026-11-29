@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.mine.v1

@pbandk.Export
public sealed class ArcState(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.mine.v1.ArcState && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ArcState.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object STATE_UNKNOWN : ArcState(0, "STATE_UNKNOWN")
    public object OPEN : ArcState(1, "OPEN")
    public object ORANGE : ArcState(2, "ORANGE")
    public object WAIT : ArcState(3, "WAIT")
    public object RECICLE : ArcState(4, "RECICLE")
    public object LOCK : ArcState(5, "LOCK")
    public object FIXED : ArcState(6, "FIXED")
    public object USER_DELAY : ArcState(7, "USER_DELAY")
    public object FAST_PUB : ArcState(8, "FAST_PUB")
    public object XCODE_FAIL : ArcState(9, "XCODE_FAIL")
    public class UNRECOGNIZED(value: Int) : ArcState(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.mine.v1.ArcState> {
        public val values: List<bilibili.app.mine.v1.ArcState> by lazy { listOf(STATE_UNKNOWN, OPEN, ORANGE, WAIT, RECICLE, LOCK, FIXED, USER_DELAY, FAST_PUB, XCODE_FAIL) }
        override fun fromValue(value: Int): bilibili.app.mine.v1.ArcState = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.mine.v1.ArcState = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ArcState with name: $name")
    }
}

@pbandk.Export
public sealed class CardType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.mine.v1.CardType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "CardType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object CARD_UNKNOWN : CardType(0, "CARD_UNKNOWN")
    public object PUBGUIDE : CardType(1, "PUBGUIDE")
    public object UGC : CardType(2, "UGC")
    public object OPUS : CardType(3, "OPUS")
    public object MORE : CardType(4, "MORE")
    public class UNRECOGNIZED(value: Int) : CardType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.mine.v1.CardType> {
        public val values: List<bilibili.app.mine.v1.CardType> by lazy { listOf(CARD_UNKNOWN, PUBGUIDE, UGC, OPUS, MORE) }
        override fun fromValue(value: Int): bilibili.app.mine.v1.CardType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.mine.v1.CardType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No CardType with name: $name")
    }
}

@pbandk.Export
public sealed class OpusState(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.mine.v1.OpusState && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "OpusState.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object OPUS_UNKNOWN : OpusState(0, "OPUS_UNKNOWN")
    public object OPUS_OPEN : OpusState(1, "OPUS_OPEN")
    public object OPUS_NO_FORWARD : OpusState(2, "OPUS_NO_FORWARD")
    public class UNRECOGNIZED(value: Int) : OpusState(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.mine.v1.OpusState> {
        public val values: List<bilibili.app.mine.v1.OpusState> by lazy { listOf(OPUS_UNKNOWN, OPUS_OPEN, OPUS_NO_FORWARD) }
        override fun fromValue(value: Int): bilibili.app.mine.v1.OpusState = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.mine.v1.OpusState = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No OpusState with name: $name")
    }
}

@pbandk.Export
public data class Arc(
    val date: String = "",
    val stat: bilibili.app.mine.v1.Stat? = null,
    val cover: String = "",
    val duration: Long = 0L,
    val aid: Long = 0L,
    val cid: Long = 0L,
    val state: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.Arc = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.Arc> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.Arc> {
        public val defaultInstance: bilibili.app.mine.v1.Arc by lazy { bilibili.app.mine.v1.Arc() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.Arc = bilibili.app.mine.v1.Arc.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.Arc> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.Arc",
            messageClass = bilibili.app.mine.v1.Arc::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "date",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "date",
                        value = bilibili.app.mine.v1.Arc::date
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.Stat.Companion),
                        jsonName = "stat",
                        value = bilibili.app.mine.v1.Arc::stat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.mine.v1.Arc::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.mine.v1.Arc::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.mine.v1.Arc::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.mine.v1.Arc::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.app.mine.v1.Arc::state
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Button(
    val lightIcon: String = "",
    val darkIcon: String = "",
    val url: String = "",
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.Button = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.Button> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.Button> {
        public val defaultInstance: bilibili.app.mine.v1.Button by lazy { bilibili.app.mine.v1.Button() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.Button = bilibili.app.mine.v1.Button.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.Button> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.Button",
            messageClass = bilibili.app.mine.v1.Button::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "light_icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lightIcon",
                        value = bilibili.app.mine.v1.Button::lightIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dark_icon",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "darkIcon",
                        value = bilibili.app.mine.v1.Button::darkIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.mine.v1.Button::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.mine.v1.Button::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardMore(
    val button: bilibili.app.mine.v1.Button? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.CardMore = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.CardMore> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.CardMore> {
        public val defaultInstance: bilibili.app.mine.v1.CardMore by lazy { bilibili.app.mine.v1.CardMore() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.CardMore = bilibili.app.mine.v1.CardMore.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.CardMore> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.CardMore",
            messageClass = bilibili.app.mine.v1.CardMore::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.Button.Companion),
                        jsonName = "button",
                        value = bilibili.app.mine.v1.CardMore::button
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardOpus(
    val wordParagraph: bilibili.app.dynamic.v2.Paragraph? = null,
    val cover: String = "",
    val url: String = "",
    val statTitle: bilibili.app.mine.v1.SubTitleWithStat? = null,
    val stat: bilibili.app.mine.v1.Stat? = null,
    val date: String = "",
    val dynId: Long = 0L,
    val hasShare: Boolean = false,
    val state: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.CardOpus = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.CardOpus> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.CardOpus> {
        public val defaultInstance: bilibili.app.mine.v1.CardOpus by lazy { bilibili.app.mine.v1.CardOpus() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.CardOpus = bilibili.app.mine.v1.CardOpus.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.CardOpus> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.CardOpus",
            messageClass = bilibili.app.mine.v1.CardOpus::class,
            messageCompanion = this,
            fields = buildList(9) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "word_paragraph",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.dynamic.v2.Paragraph.Companion),
                        jsonName = "wordParagraph",
                        value = bilibili.app.mine.v1.CardOpus::wordParagraph
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.mine.v1.CardOpus::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.mine.v1.CardOpus::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat_title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.SubTitleWithStat.Companion),
                        jsonName = "statTitle",
                        value = bilibili.app.mine.v1.CardOpus::statTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.Stat.Companion),
                        jsonName = "stat",
                        value = bilibili.app.mine.v1.CardOpus::stat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "date",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "date",
                        value = bilibili.app.mine.v1.CardOpus::date
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynId",
                        value = bilibili.app.mine.v1.CardOpus::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_share",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasShare",
                        value = bilibili.app.mine.v1.CardOpus::hasShare
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.app.mine.v1.CardOpus::state
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardPubGuide(
    val title: bilibili.app.mine.v1.Title? = null,
    val button: bilibili.app.mine.v1.Button? = null,
    val material: List<bilibili.app.mine.v1.PubGuideMaterial> = emptyList(),
    val moreButton: bilibili.app.mine.v1.Button? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.CardPubGuide = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.CardPubGuide> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.CardPubGuide> {
        public val defaultInstance: bilibili.app.mine.v1.CardPubGuide by lazy { bilibili.app.mine.v1.CardPubGuide() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.CardPubGuide = bilibili.app.mine.v1.CardPubGuide.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.CardPubGuide> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.CardPubGuide",
            messageClass = bilibili.app.mine.v1.CardPubGuide::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.Title.Companion),
                        jsonName = "title",
                        value = bilibili.app.mine.v1.CardPubGuide::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.Button.Companion),
                        jsonName = "button",
                        value = bilibili.app.mine.v1.CardPubGuide::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "material",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.mine.v1.PubGuideMaterial>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.PubGuideMaterial.Companion)),
                        jsonName = "material",
                        value = bilibili.app.mine.v1.CardPubGuide::material
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "more_button",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.Button.Companion),
                        jsonName = "moreButton",
                        value = bilibili.app.mine.v1.CardPubGuide::moreButton
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CardUGC(
    val title: String = "",
    val titleColor: bilibili.app.mine.v1.Color? = null,
    val arc: bilibili.app.mine.v1.Arc? = null,
    val url: String = "",
    val hasShare: Boolean = false,
    val subtitle: Subtitle<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Subtitle<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class ButtonTitle(buttonTitle: String = "") : Subtitle<String>(buttonTitle)
        public class StatTitle(statTitle: String = "") : Subtitle<String>(statTitle)
    }

    val buttonTitle: String?
        get() = (subtitle as? Subtitle.ButtonTitle)?.value
    val statTitle: String?
        get() = (subtitle as? Subtitle.StatTitle)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.CardUGC = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.CardUGC> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.CardUGC> {
        public val defaultInstance: bilibili.app.mine.v1.CardUGC by lazy { bilibili.app.mine.v1.CardUGC() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.CardUGC = bilibili.app.mine.v1.CardUGC.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.CardUGC> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.CardUGC",
            messageClass = bilibili.app.mine.v1.CardUGC::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.mine.v1.CardUGC::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.Color.Companion),
                        jsonName = "titleColor",
                        value = bilibili.app.mine.v1.CardUGC::titleColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button_title",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(hasPresence = true),
                        oneofMember = true,
                        jsonName = "buttonTitle",
                        value = bilibili.app.mine.v1.CardUGC::buttonTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stat_title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(hasPresence = true),
                        oneofMember = true,
                        jsonName = "statTitle",
                        value = bilibili.app.mine.v1.CardUGC::statTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "arc",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.Arc.Companion),
                        jsonName = "arc",
                        value = bilibili.app.mine.v1.CardUGC::arc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.mine.v1.CardUGC::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_share",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasShare",
                        value = bilibili.app.mine.v1.CardUGC::hasShare
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Color(
    val lightColor: String = "",
    val darkColor: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.Color = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.Color> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.Color> {
        public val defaultInstance: bilibili.app.mine.v1.Color by lazy { bilibili.app.mine.v1.Color() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.Color = bilibili.app.mine.v1.Color.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.Color> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.Color",
            messageClass = bilibili.app.mine.v1.Color::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "light_color",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "lightColor",
                        value = bilibili.app.mine.v1.Color::lightColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dark_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "darkColor",
                        value = bilibili.app.mine.v1.Color::darkColor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PubCard(
    val cardType: bilibili.app.mine.v1.CardType = bilibili.app.mine.v1.CardType.fromValue(0),
    val card: Card<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Card<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class PubGuide(pubGuide: bilibili.app.mine.v1.CardPubGuide) : Card<bilibili.app.mine.v1.CardPubGuide>(pubGuide)
        public class Ugc(ugc: bilibili.app.mine.v1.CardUGC) : Card<bilibili.app.mine.v1.CardUGC>(ugc)
        public class Opus(opus: bilibili.app.mine.v1.CardOpus) : Card<bilibili.app.mine.v1.CardOpus>(opus)
        public class More(more: bilibili.app.mine.v1.CardMore) : Card<bilibili.app.mine.v1.CardMore>(more)
    }

    val pubGuide: bilibili.app.mine.v1.CardPubGuide?
        get() = (card as? Card.PubGuide)?.value
    val ugc: bilibili.app.mine.v1.CardUGC?
        get() = (card as? Card.Ugc)?.value
    val opus: bilibili.app.mine.v1.CardOpus?
        get() = (card as? Card.Opus)?.value
    val more: bilibili.app.mine.v1.CardMore?
        get() = (card as? Card.More)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.PubCard = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.PubCard> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.PubCard> {
        public val defaultInstance: bilibili.app.mine.v1.PubCard by lazy { bilibili.app.mine.v1.PubCard() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.PubCard = bilibili.app.mine.v1.PubCard.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.PubCard> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.PubCard",
            messageClass = bilibili.app.mine.v1.PubCard::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pub_guide",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.CardPubGuide.Companion),
                        oneofMember = true,
                        jsonName = "pubGuide",
                        value = bilibili.app.mine.v1.PubCard::pubGuide
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ugc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.CardUGC.Companion),
                        oneofMember = true,
                        jsonName = "ugc",
                        value = bilibili.app.mine.v1.PubCard::ugc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opus",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.CardOpus.Companion),
                        oneofMember = true,
                        jsonName = "opus",
                        value = bilibili.app.mine.v1.PubCard::opus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "more",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.CardMore.Companion),
                        oneofMember = true,
                        jsonName = "more",
                        value = bilibili.app.mine.v1.PubCard::more
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.mine.v1.CardType.Companion),
                        jsonName = "cardType",
                        value = bilibili.app.mine.v1.PubCard::cardType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PubGuideMaterial(
    val id: Long = 0L,
    val title: bilibili.app.mine.v1.Title? = null,
    val cover: String = "",
    val url: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.PubGuideMaterial = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.PubGuideMaterial> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.PubGuideMaterial> {
        public val defaultInstance: bilibili.app.mine.v1.PubGuideMaterial by lazy { bilibili.app.mine.v1.PubGuideMaterial() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.PubGuideMaterial = bilibili.app.mine.v1.PubGuideMaterial.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.PubGuideMaterial> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.PubGuideMaterial",
            messageClass = bilibili.app.mine.v1.PubGuideMaterial::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.mine.v1.PubGuideMaterial::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.Title.Companion),
                        jsonName = "title",
                        value = bilibili.app.mine.v1.PubGuideMaterial::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.mine.v1.PubGuideMaterial::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.mine.v1.PubGuideMaterial::url
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PubModuleReq(
    val userOriginalState: Long = 0L,
    val dynIds: List<Long> = emptyList(),
    val cardNum: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.PubModuleReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.PubModuleReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.PubModuleReq> {
        public val defaultInstance: bilibili.app.mine.v1.PubModuleReq by lazy { bilibili.app.mine.v1.PubModuleReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.PubModuleReq = bilibili.app.mine.v1.PubModuleReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.PubModuleReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.PubModuleReq",
            messageClass = bilibili.app.mine.v1.PubModuleReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_original_state",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "userOriginalState",
                        value = bilibili.app.mine.v1.PubModuleReq::userOriginalState
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_ids",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<Long>(valueType = pbandk.FieldDescriptor.Type.Primitive.Int64(), packed = true),
                        jsonName = "dynIds",
                        value = bilibili.app.mine.v1.PubModuleReq::dynIds
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_num",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cardNum",
                        value = bilibili.app.mine.v1.PubModuleReq::cardNum
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PubModuleResp(
    val pubCard: List<bilibili.app.mine.v1.PubCard> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.PubModuleResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.PubModuleResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.PubModuleResp> {
        public val defaultInstance: bilibili.app.mine.v1.PubModuleResp by lazy { bilibili.app.mine.v1.PubModuleResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.PubModuleResp = bilibili.app.mine.v1.PubModuleResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.PubModuleResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.PubModuleResp",
            messageClass = bilibili.app.mine.v1.PubModuleResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pub_card",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.mine.v1.PubCard>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.PubCard.Companion)),
                        jsonName = "pubCard",
                        value = bilibili.app.mine.v1.PubModuleResp::pubCard
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Stat(
    val playIcon: String = "",
    val play: String = "",
    val likeIcon: String = "",
    val like: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.Stat = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.Stat> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.Stat> {
        public val defaultInstance: bilibili.app.mine.v1.Stat by lazy { bilibili.app.mine.v1.Stat() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.Stat = bilibili.app.mine.v1.Stat.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.Stat> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.Stat",
            messageClass = bilibili.app.mine.v1.Stat::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playIcon",
                        value = bilibili.app.mine.v1.Stat::playIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "play",
                        value = bilibili.app.mine.v1.Stat::play
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like_icon",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "likeIcon",
                        value = bilibili.app.mine.v1.Stat::likeIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "like",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "like",
                        value = bilibili.app.mine.v1.Stat::like
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SubTitleWithButton(
    val icon: String = "",
    val url: String = "",
    val backgroundColor: bilibili.app.mine.v1.Color? = null,
    val text: String = "",
    val textColor: bilibili.app.mine.v1.Color? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.SubTitleWithButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.SubTitleWithButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.SubTitleWithButton> {
        public val defaultInstance: bilibili.app.mine.v1.SubTitleWithButton by lazy { bilibili.app.mine.v1.SubTitleWithButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.SubTitleWithButton = bilibili.app.mine.v1.SubTitleWithButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.SubTitleWithButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.SubTitleWithButton",
            messageClass = bilibili.app.mine.v1.SubTitleWithButton::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.mine.v1.SubTitleWithButton::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.mine.v1.SubTitleWithButton::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "background_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.Color.Companion),
                        jsonName = "backgroundColor",
                        value = bilibili.app.mine.v1.SubTitleWithButton::backgroundColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.mine.v1.SubTitleWithButton::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.mine.v1.Color.Companion),
                        jsonName = "textColor",
                        value = bilibili.app.mine.v1.SubTitleWithButton::textColor
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SubTitleWithStat(
    val icon: List<String> = emptyList(),
    val text: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.SubTitleWithStat = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.SubTitleWithStat> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.SubTitleWithStat> {
        public val defaultInstance: bilibili.app.mine.v1.SubTitleWithStat by lazy { bilibili.app.mine.v1.SubTitleWithStat() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.SubTitleWithStat = bilibili.app.mine.v1.SubTitleWithStat.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.SubTitleWithStat> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.SubTitleWithStat",
            messageClass = bilibili.app.mine.v1.SubTitleWithStat::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "icon",
                        value = bilibili.app.mine.v1.SubTitleWithStat::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.mine.v1.SubTitleWithStat::text
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Title(
    val main: String = "",
    val sub: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.mine.v1.Title = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.Title> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.mine.v1.Title> {
        public val defaultInstance: bilibili.app.mine.v1.Title by lazy { bilibili.app.mine.v1.Title() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.mine.v1.Title = bilibili.app.mine.v1.Title.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.mine.v1.Title> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.mine.v1.Title",
            messageClass = bilibili.app.mine.v1.Title::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "main",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "main",
                        value = bilibili.app.mine.v1.Title::main
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sub",
                        value = bilibili.app.mine.v1.Title::sub
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForArc")
public fun Arc?.orDefault(): bilibili.app.mine.v1.Arc = this ?: Arc.defaultInstance

private fun Arc.protoMergeImpl(plus: pbandk.Message?): Arc = (plus as? Arc)?.let {
    it.copy(
        stat = stat?.plus(plus.stat) ?: plus.stat,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Arc.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Arc {
    var date = ""
    var stat: bilibili.app.mine.v1.Stat? = null
    var cover = ""
    var duration = 0L
    var aid = 0L
    var cid = 0L
    var state = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> date = _fieldValue as String
            2 -> stat = _fieldValue as bilibili.app.mine.v1.Stat
            3 -> cover = _fieldValue as String
            4 -> duration = _fieldValue as Long
            5 -> aid = _fieldValue as Long
            6 -> cid = _fieldValue as Long
            7 -> state = _fieldValue as Int
        }
    }

    return Arc(date, stat, cover, duration,
        aid, cid, state, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForButton")
public fun Button?.orDefault(): bilibili.app.mine.v1.Button = this ?: Button.defaultInstance

private fun Button.protoMergeImpl(plus: pbandk.Message?): Button = (plus as? Button)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Button.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Button {
    var lightIcon = ""
    var darkIcon = ""
    var url = ""
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> lightIcon = _fieldValue as String
            2 -> darkIcon = _fieldValue as String
            3 -> url = _fieldValue as String
            4 -> text = _fieldValue as String
        }
    }

    return Button(lightIcon, darkIcon, url, text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardMore")
public fun CardMore?.orDefault(): bilibili.app.mine.v1.CardMore = this ?: CardMore.defaultInstance

private fun CardMore.protoMergeImpl(plus: pbandk.Message?): CardMore = (plus as? CardMore)?.let {
    it.copy(
        button = button?.plus(plus.button) ?: plus.button,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardMore.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardMore {
    var button: bilibili.app.mine.v1.Button? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> button = _fieldValue as bilibili.app.mine.v1.Button
        }
    }

    return CardMore(button, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardOpus")
public fun CardOpus?.orDefault(): bilibili.app.mine.v1.CardOpus = this ?: CardOpus.defaultInstance

private fun CardOpus.protoMergeImpl(plus: pbandk.Message?): CardOpus = (plus as? CardOpus)?.let {
    it.copy(
        wordParagraph = wordParagraph?.plus(plus.wordParagraph) ?: plus.wordParagraph,
        statTitle = statTitle?.plus(plus.statTitle) ?: plus.statTitle,
        stat = stat?.plus(plus.stat) ?: plus.stat,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardOpus.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardOpus {
    var wordParagraph: bilibili.app.dynamic.v2.Paragraph? = null
    var cover = ""
    var url = ""
    var statTitle: bilibili.app.mine.v1.SubTitleWithStat? = null
    var stat: bilibili.app.mine.v1.Stat? = null
    var date = ""
    var dynId = 0L
    var hasShare = false
    var state = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> wordParagraph = _fieldValue as bilibili.app.dynamic.v2.Paragraph
            2 -> cover = _fieldValue as String
            3 -> url = _fieldValue as String
            4 -> statTitle = _fieldValue as bilibili.app.mine.v1.SubTitleWithStat
            5 -> stat = _fieldValue as bilibili.app.mine.v1.Stat
            6 -> date = _fieldValue as String
            7 -> dynId = _fieldValue as Long
            8 -> hasShare = _fieldValue as Boolean
            9 -> state = _fieldValue as Int
        }
    }

    return CardOpus(wordParagraph, cover, url, statTitle,
        stat, date, dynId, hasShare,
        state, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardPubGuide")
public fun CardPubGuide?.orDefault(): bilibili.app.mine.v1.CardPubGuide = this ?: CardPubGuide.defaultInstance

private fun CardPubGuide.protoMergeImpl(plus: pbandk.Message?): CardPubGuide = (plus as? CardPubGuide)?.let {
    it.copy(
        title = title?.plus(plus.title) ?: plus.title,
        button = button?.plus(plus.button) ?: plus.button,
        material = material + plus.material,
        moreButton = moreButton?.plus(plus.moreButton) ?: plus.moreButton,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardPubGuide.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardPubGuide {
    var title: bilibili.app.mine.v1.Title? = null
    var button: bilibili.app.mine.v1.Button? = null
    var material: pbandk.ListWithSize.Builder<bilibili.app.mine.v1.PubGuideMaterial>? = null
    var moreButton: bilibili.app.mine.v1.Button? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as bilibili.app.mine.v1.Title
            2 -> button = _fieldValue as bilibili.app.mine.v1.Button
            3 -> material = (material ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.mine.v1.PubGuideMaterial> }
            4 -> moreButton = _fieldValue as bilibili.app.mine.v1.Button
        }
    }

    return CardPubGuide(title, button, pbandk.ListWithSize.Builder.fixed(material), moreButton, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCardUGC")
public fun CardUGC?.orDefault(): bilibili.app.mine.v1.CardUGC = this ?: CardUGC.defaultInstance

private fun CardUGC.protoMergeImpl(plus: pbandk.Message?): CardUGC = (plus as? CardUGC)?.let {
    it.copy(
        titleColor = titleColor?.plus(plus.titleColor) ?: plus.titleColor,
        arc = arc?.plus(plus.arc) ?: plus.arc,
        subtitle = plus.subtitle ?: subtitle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CardUGC.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CardUGC {
    var title = ""
    var titleColor: bilibili.app.mine.v1.Color? = null
    var arc: bilibili.app.mine.v1.Arc? = null
    var url = ""
    var hasShare = false
    var subtitle: CardUGC.Subtitle<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> titleColor = _fieldValue as bilibili.app.mine.v1.Color
            3 -> subtitle = CardUGC.Subtitle.ButtonTitle(_fieldValue as String)
            4 -> subtitle = CardUGC.Subtitle.StatTitle(_fieldValue as String)
            5 -> arc = _fieldValue as bilibili.app.mine.v1.Arc
            6 -> url = _fieldValue as String
            7 -> hasShare = _fieldValue as Boolean
        }
    }

    return CardUGC(title, titleColor, arc, url,
        hasShare, subtitle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForColor")
public fun Color?.orDefault(): bilibili.app.mine.v1.Color = this ?: Color.defaultInstance

private fun Color.protoMergeImpl(plus: pbandk.Message?): Color = (plus as? Color)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Color.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Color {
    var lightColor = ""
    var darkColor = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> lightColor = _fieldValue as String
            2 -> darkColor = _fieldValue as String
        }
    }

    return Color(lightColor, darkColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPubCard")
public fun PubCard?.orDefault(): bilibili.app.mine.v1.PubCard = this ?: PubCard.defaultInstance

private fun PubCard.protoMergeImpl(plus: pbandk.Message?): PubCard = (plus as? PubCard)?.let {
    it.copy(
        card = when {
            card is PubCard.Card.PubGuide && plus.card is PubCard.Card.PubGuide ->
                PubCard.Card.PubGuide(card.value + plus.card.value)
            card is PubCard.Card.Ugc && plus.card is PubCard.Card.Ugc ->
                PubCard.Card.Ugc(card.value + plus.card.value)
            card is PubCard.Card.Opus && plus.card is PubCard.Card.Opus ->
                PubCard.Card.Opus(card.value + plus.card.value)
            card is PubCard.Card.More && plus.card is PubCard.Card.More ->
                PubCard.Card.More(card.value + plus.card.value)
            else ->
                plus.card ?: card
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PubCard.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PubCard {
    var cardType: bilibili.app.mine.v1.CardType = bilibili.app.mine.v1.CardType.fromValue(0)
    var card: PubCard.Card<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> card = PubCard.Card.PubGuide(_fieldValue as bilibili.app.mine.v1.CardPubGuide)
            2 -> card = PubCard.Card.Ugc(_fieldValue as bilibili.app.mine.v1.CardUGC)
            3 -> card = PubCard.Card.Opus(_fieldValue as bilibili.app.mine.v1.CardOpus)
            4 -> card = PubCard.Card.More(_fieldValue as bilibili.app.mine.v1.CardMore)
            5 -> cardType = _fieldValue as bilibili.app.mine.v1.CardType
        }
    }

    return PubCard(cardType, card, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPubGuideMaterial")
public fun PubGuideMaterial?.orDefault(): bilibili.app.mine.v1.PubGuideMaterial = this ?: PubGuideMaterial.defaultInstance

private fun PubGuideMaterial.protoMergeImpl(plus: pbandk.Message?): PubGuideMaterial = (plus as? PubGuideMaterial)?.let {
    it.copy(
        title = title?.plus(plus.title) ?: plus.title,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PubGuideMaterial.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PubGuideMaterial {
    var id = 0L
    var title: bilibili.app.mine.v1.Title? = null
    var cover = ""
    var url = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> title = _fieldValue as bilibili.app.mine.v1.Title
            3 -> cover = _fieldValue as String
            4 -> url = _fieldValue as String
        }
    }

    return PubGuideMaterial(id, title, cover, url, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPubModuleReq")
public fun PubModuleReq?.orDefault(): bilibili.app.mine.v1.PubModuleReq = this ?: PubModuleReq.defaultInstance

private fun PubModuleReq.protoMergeImpl(plus: pbandk.Message?): PubModuleReq = (plus as? PubModuleReq)?.let {
    it.copy(
        dynIds = dynIds + plus.dynIds,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PubModuleReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PubModuleReq {
    var userOriginalState = 0L
    var dynIds: pbandk.ListWithSize.Builder<Long>? = null
    var cardNum = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> userOriginalState = _fieldValue as Long
            2 -> dynIds = (dynIds ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Long> }
            3 -> cardNum = _fieldValue as Long
        }
    }

    return PubModuleReq(userOriginalState, pbandk.ListWithSize.Builder.fixed(dynIds), cardNum, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPubModuleResp")
public fun PubModuleResp?.orDefault(): bilibili.app.mine.v1.PubModuleResp = this ?: PubModuleResp.defaultInstance

private fun PubModuleResp.protoMergeImpl(plus: pbandk.Message?): PubModuleResp = (plus as? PubModuleResp)?.let {
    it.copy(
        pubCard = pubCard + plus.pubCard,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PubModuleResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PubModuleResp {
    var pubCard: pbandk.ListWithSize.Builder<bilibili.app.mine.v1.PubCard>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pubCard = (pubCard ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.mine.v1.PubCard> }
        }
    }

    return PubModuleResp(pbandk.ListWithSize.Builder.fixed(pubCard), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForStat")
public fun Stat?.orDefault(): bilibili.app.mine.v1.Stat = this ?: Stat.defaultInstance

private fun Stat.protoMergeImpl(plus: pbandk.Message?): Stat = (plus as? Stat)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Stat.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Stat {
    var playIcon = ""
    var play = ""
    var likeIcon = ""
    var like = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> playIcon = _fieldValue as String
            2 -> play = _fieldValue as String
            3 -> likeIcon = _fieldValue as String
            4 -> like = _fieldValue as String
        }
    }

    return Stat(playIcon, play, likeIcon, like, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSubTitleWithButton")
public fun SubTitleWithButton?.orDefault(): bilibili.app.mine.v1.SubTitleWithButton = this ?: SubTitleWithButton.defaultInstance

private fun SubTitleWithButton.protoMergeImpl(plus: pbandk.Message?): SubTitleWithButton = (plus as? SubTitleWithButton)?.let {
    it.copy(
        backgroundColor = backgroundColor?.plus(plus.backgroundColor) ?: plus.backgroundColor,
        textColor = textColor?.plus(plus.textColor) ?: plus.textColor,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SubTitleWithButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SubTitleWithButton {
    var icon = ""
    var url = ""
    var backgroundColor: bilibili.app.mine.v1.Color? = null
    var text = ""
    var textColor: bilibili.app.mine.v1.Color? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = _fieldValue as String
            2 -> url = _fieldValue as String
            3 -> backgroundColor = _fieldValue as bilibili.app.mine.v1.Color
            4 -> text = _fieldValue as String
            5 -> textColor = _fieldValue as bilibili.app.mine.v1.Color
        }
    }

    return SubTitleWithButton(icon, url, backgroundColor, text,
        textColor, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSubTitleWithStat")
public fun SubTitleWithStat?.orDefault(): bilibili.app.mine.v1.SubTitleWithStat = this ?: SubTitleWithStat.defaultInstance

private fun SubTitleWithStat.protoMergeImpl(plus: pbandk.Message?): SubTitleWithStat = (plus as? SubTitleWithStat)?.let {
    it.copy(
        icon = icon + plus.icon,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SubTitleWithStat.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SubTitleWithStat {
    var icon: pbandk.ListWithSize.Builder<String>? = null
    var text = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> icon = (icon ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            2 -> text = _fieldValue as String
        }
    }

    return SubTitleWithStat(pbandk.ListWithSize.Builder.fixed(icon), text, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTitle")
public fun Title?.orDefault(): bilibili.app.mine.v1.Title = this ?: Title.defaultInstance

private fun Title.protoMergeImpl(plus: pbandk.Message?): Title = (plus as? Title)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Title.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Title {
    var main = ""
    var sub = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> main = _fieldValue as String
            2 -> sub = _fieldValue as String
        }
    }

    return Title(main, sub, unknownFields)
}
