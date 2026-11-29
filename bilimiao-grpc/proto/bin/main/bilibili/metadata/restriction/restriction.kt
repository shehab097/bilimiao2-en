@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.metadata.restriction

@pbandk.Export
public sealed class ModeType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.metadata.restriction.ModeType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ModeType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NORMAL : ModeType(0, "NORMAL")
    public object TEENAGERS : ModeType(1, "TEENAGERS")
    public object LESSONS : ModeType(2, "LESSONS")
    public object BASIC : ModeType(3, "BASIC")
    public class UNRECOGNIZED(value: Int) : ModeType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.metadata.restriction.ModeType> {
        public val values: List<bilibili.metadata.restriction.ModeType> by lazy { listOf(NORMAL, TEENAGERS, LESSONS, BASIC) }
        override fun fromValue(value: Int): bilibili.metadata.restriction.ModeType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.metadata.restriction.ModeType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ModeType with name: $name")
    }
}

@pbandk.Export
public data class Restriction(
    val teenagersMode: Boolean = false,
    val lessonsMode: Boolean = false,
    val mode: bilibili.metadata.restriction.ModeType = bilibili.metadata.restriction.ModeType.fromValue(0),
    val review: Boolean = false,
    val disableRcmd: Boolean = false,
    val basicMode: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.metadata.restriction.Restriction = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.restriction.Restriction> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.metadata.restriction.Restriction> {
        public val defaultInstance: bilibili.metadata.restriction.Restriction by lazy { bilibili.metadata.restriction.Restriction() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.metadata.restriction.Restriction = bilibili.metadata.restriction.Restriction.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.restriction.Restriction> = pbandk.MessageDescriptor(
            fullName = "bilibili.metadata.restriction.Restriction",
            messageClass = bilibili.metadata.restriction.Restriction::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "teenagers_mode",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "teenagersMode",
                        value = bilibili.metadata.restriction.Restriction::teenagersMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lessons_mode",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "lessonsMode",
                        value = bilibili.metadata.restriction.Restriction::lessonsMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mode",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.metadata.restriction.ModeType.Companion),
                        jsonName = "mode",
                        value = bilibili.metadata.restriction.Restriction::mode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "review",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "review",
                        value = bilibili.metadata.restriction.Restriction::review
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disable_rcmd",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "disableRcmd",
                        value = bilibili.metadata.restriction.Restriction::disableRcmd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "basic_mode",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "basicMode",
                        value = bilibili.metadata.restriction.Restriction::basicMode
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForRestriction")
public fun Restriction?.orDefault(): bilibili.metadata.restriction.Restriction = this ?: Restriction.defaultInstance

private fun Restriction.protoMergeImpl(plus: pbandk.Message?): Restriction = (plus as? Restriction)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Restriction.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Restriction {
    var teenagersMode = false
    var lessonsMode = false
    var mode: bilibili.metadata.restriction.ModeType = bilibili.metadata.restriction.ModeType.fromValue(0)
    var review = false
    var disableRcmd = false
    var basicMode = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> teenagersMode = _fieldValue as Boolean
            2 -> lessonsMode = _fieldValue as Boolean
            3 -> mode = _fieldValue as bilibili.metadata.restriction.ModeType
            4 -> review = _fieldValue as Boolean
            5 -> disableRcmd = _fieldValue as Boolean
            6 -> basicMode = _fieldValue as Boolean
        }
    }

    return Restriction(teenagersMode, lessonsMode, mode, review,
        disableRcmd, basicMode, unknownFields)
}
