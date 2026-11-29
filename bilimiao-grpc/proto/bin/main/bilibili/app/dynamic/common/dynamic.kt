@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.dynamic.common

@pbandk.Export
public sealed class WHRatio(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.dynamic.common.WHRatio && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "WHRatio.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object W_H_RATIO_1_1 : WHRatio(0, "W_H_RATIO_1_1")
    public object W_H_RATIO_16_9 : WHRatio(1, "W_H_RATIO_16_9")
    public object W_H_RATIO_3_4 : WHRatio(2, "W_H_RATIO_3_4")
    public object W_H_RATIO_CUSTOM : WHRatio(3, "W_H_RATIO_CUSTOM")
    public class UNRECOGNIZED(value: Int) : WHRatio(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.dynamic.common.WHRatio> {
        public val values: List<bilibili.app.dynamic.common.WHRatio> by lazy { listOf(W_H_RATIO_1_1, W_H_RATIO_16_9, W_H_RATIO_3_4, W_H_RATIO_CUSTOM) }
        override fun fromValue(value: Int): bilibili.app.dynamic.common.WHRatio = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.dynamic.common.WHRatio = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No WHRatio with name: $name")
    }
}

@pbandk.Export
public data class ItemWHRatio(
    val ratio: Int = 0,
    val width: Int = 0,
    val height: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.dynamic.common.ItemWHRatio = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.common.ItemWHRatio> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.dynamic.common.ItemWHRatio> {
        public val defaultInstance: bilibili.app.dynamic.common.ItemWHRatio by lazy { bilibili.app.dynamic.common.ItemWHRatio() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.dynamic.common.ItemWHRatio = bilibili.app.dynamic.common.ItemWHRatio.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.dynamic.common.ItemWHRatio> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.dynamic.common.ItemWHRatio",
            messageClass = bilibili.app.dynamic.common.ItemWHRatio::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ratio",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "ratio",
                        value = bilibili.app.dynamic.common.ItemWHRatio::ratio
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "width",
                        value = bilibili.app.dynamic.common.ItemWHRatio::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "height",
                        value = bilibili.app.dynamic.common.ItemWHRatio::height
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForItemWHRatio")
public fun ItemWHRatio?.orDefault(): bilibili.app.dynamic.common.ItemWHRatio = this ?: ItemWHRatio.defaultInstance

private fun ItemWHRatio.protoMergeImpl(plus: pbandk.Message?): ItemWHRatio = (plus as? ItemWHRatio)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ItemWHRatio.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ItemWHRatio {
    var ratio = 0
    var width = 0
    var height = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> ratio = _fieldValue as Int
            2 -> width = _fieldValue as Int
            3 -> height = _fieldValue as Int
        }
    }

    return ItemWHRatio(ratio, width, height, unknownFields)
}
