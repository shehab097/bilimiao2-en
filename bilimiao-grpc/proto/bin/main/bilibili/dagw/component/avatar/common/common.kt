@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.dagw.component.avatar.common

@pbandk.Export
public data class BasicRenderSpec(
    val opacity: Double = 0.0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.common.BasicRenderSpec = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.BasicRenderSpec> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.common.BasicRenderSpec> {
        public val defaultInstance: bilibili.dagw.component.avatar.common.BasicRenderSpec by lazy { bilibili.dagw.component.avatar.common.BasicRenderSpec() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.common.BasicRenderSpec = bilibili.dagw.component.avatar.common.BasicRenderSpec.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.BasicRenderSpec> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.common.BasicRenderSpec",
            messageClass = bilibili.dagw.component.avatar.common.BasicRenderSpec::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opacity",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "opacity",
                        value = bilibili.dagw.component.avatar.common.BasicRenderSpec::opacity
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ColorConfig(
    val isDarkModeAware: Boolean = false,
    val day: bilibili.dagw.component.avatar.common.ColorSpec? = null,
    val night: bilibili.dagw.component.avatar.common.ColorSpec? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.common.ColorConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.ColorConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.common.ColorConfig> {
        public val defaultInstance: bilibili.dagw.component.avatar.common.ColorConfig by lazy { bilibili.dagw.component.avatar.common.ColorConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.common.ColorConfig = bilibili.dagw.component.avatar.common.ColorConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.ColorConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.common.ColorConfig",
            messageClass = bilibili.dagw.component.avatar.common.ColorConfig::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_dark_mode_aware",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isDarkModeAware",
                        value = bilibili.dagw.component.avatar.common.ColorConfig::isDarkModeAware
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "day",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.ColorSpec.Companion),
                        jsonName = "day",
                        value = bilibili.dagw.component.avatar.common.ColorConfig::day
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "night",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.ColorSpec.Companion),
                        jsonName = "night",
                        value = bilibili.dagw.component.avatar.common.ColorConfig::night
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ColorSpec(
    val argb: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.common.ColorSpec = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.ColorSpec> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.common.ColorSpec> {
        public val defaultInstance: bilibili.dagw.component.avatar.common.ColorSpec by lazy { bilibili.dagw.component.avatar.common.ColorSpec() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.common.ColorSpec = bilibili.dagw.component.avatar.common.ColorSpec.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.ColorSpec> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.common.ColorSpec",
            messageClass = bilibili.dagw.component.avatar.common.ColorSpec::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "argb",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "argb",
                        value = bilibili.dagw.component.avatar.common.ColorSpec::argb
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LayerGeneralSpec(
    val posSpec: bilibili.dagw.component.avatar.common.PositionSpec? = null,
    val sizeSpec: bilibili.dagw.component.avatar.common.SizeSpec? = null,
    val renderSpec: bilibili.dagw.component.avatar.common.BasicRenderSpec? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.common.LayerGeneralSpec = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.LayerGeneralSpec> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.common.LayerGeneralSpec> {
        public val defaultInstance: bilibili.dagw.component.avatar.common.LayerGeneralSpec by lazy { bilibili.dagw.component.avatar.common.LayerGeneralSpec() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.common.LayerGeneralSpec = bilibili.dagw.component.avatar.common.LayerGeneralSpec.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.LayerGeneralSpec> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.common.LayerGeneralSpec",
            messageClass = bilibili.dagw.component.avatar.common.LayerGeneralSpec::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pos_spec",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.PositionSpec.Companion),
                        jsonName = "posSpec",
                        value = bilibili.dagw.component.avatar.common.LayerGeneralSpec::posSpec
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "size_spec",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.SizeSpec.Companion),
                        jsonName = "sizeSpec",
                        value = bilibili.dagw.component.avatar.common.LayerGeneralSpec::sizeSpec
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "render_spec",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.BasicRenderSpec.Companion),
                        jsonName = "renderSpec",
                        value = bilibili.dagw.component.avatar.common.LayerGeneralSpec::renderSpec
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class MaskProperty(
    val generalSpec: bilibili.dagw.component.avatar.common.LayerGeneralSpec? = null,
    val maskSrc: bilibili.dagw.component.avatar.common.ResourceSource? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.common.MaskProperty = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.MaskProperty> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.common.MaskProperty> {
        public val defaultInstance: bilibili.dagw.component.avatar.common.MaskProperty by lazy { bilibili.dagw.component.avatar.common.MaskProperty() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.common.MaskProperty = bilibili.dagw.component.avatar.common.MaskProperty.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.MaskProperty> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.common.MaskProperty",
            messageClass = bilibili.dagw.component.avatar.common.MaskProperty::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "general_spec",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.LayerGeneralSpec.Companion),
                        jsonName = "generalSpec",
                        value = bilibili.dagw.component.avatar.common.MaskProperty::generalSpec
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mask_src",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.ResourceSource.Companion),
                        jsonName = "maskSrc",
                        value = bilibili.dagw.component.avatar.common.MaskProperty::maskSrc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class NativeDrawRes(
    val drawType: Int = 0,
    val fillMode: Int = 0,
    val colorConfig: bilibili.dagw.component.avatar.common.ColorConfig? = null,
    val edgeWeight: Double = 0.0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.common.NativeDrawRes = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.NativeDrawRes> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.common.NativeDrawRes> {
        public val defaultInstance: bilibili.dagw.component.avatar.common.NativeDrawRes by lazy { bilibili.dagw.component.avatar.common.NativeDrawRes() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.common.NativeDrawRes = bilibili.dagw.component.avatar.common.NativeDrawRes.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.NativeDrawRes> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.common.NativeDrawRes",
            messageClass = bilibili.dagw.component.avatar.common.NativeDrawRes::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "draw_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "drawType",
                        value = bilibili.dagw.component.avatar.common.NativeDrawRes::drawType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fill_mode",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "fillMode",
                        value = bilibili.dagw.component.avatar.common.NativeDrawRes::fillMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color_config",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.ColorConfig.Companion),
                        jsonName = "colorConfig",
                        value = bilibili.dagw.component.avatar.common.NativeDrawRes::colorConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "edge_weight",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "edgeWeight",
                        value = bilibili.dagw.component.avatar.common.NativeDrawRes::edgeWeight
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PositionSpec(
    val coordinatePos: Int = 0,
    val axisX: Double = 0.0,
    val axisY: Double = 0.0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.common.PositionSpec = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.PositionSpec> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.common.PositionSpec> {
        public val defaultInstance: bilibili.dagw.component.avatar.common.PositionSpec by lazy { bilibili.dagw.component.avatar.common.PositionSpec() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.common.PositionSpec = bilibili.dagw.component.avatar.common.PositionSpec.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.PositionSpec> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.common.PositionSpec",
            messageClass = bilibili.dagw.component.avatar.common.PositionSpec::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coordinate_pos",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "coordinatePos",
                        value = bilibili.dagw.component.avatar.common.PositionSpec::coordinatePos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "axis_x",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "axisX",
                        value = bilibili.dagw.component.avatar.common.PositionSpec::axisX
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "axis_y",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "axisY",
                        value = bilibili.dagw.component.avatar.common.PositionSpec::axisY
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RemoteRes(
    val url: String = "",
    val bfsStyle: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.common.RemoteRes = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.RemoteRes> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.common.RemoteRes> {
        public val defaultInstance: bilibili.dagw.component.avatar.common.RemoteRes by lazy { bilibili.dagw.component.avatar.common.RemoteRes() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.common.RemoteRes = bilibili.dagw.component.avatar.common.RemoteRes.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.RemoteRes> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.common.RemoteRes",
            messageClass = bilibili.dagw.component.avatar.common.RemoteRes::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.dagw.component.avatar.common.RemoteRes::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bfs_style",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bfsStyle",
                        value = bilibili.dagw.component.avatar.common.RemoteRes::bfsStyle
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ResourceSource(
    val srcType: Int = 0,
    val placeholder: Int = 0,
    val res: Res<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Res<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class Remote(remote: bilibili.dagw.component.avatar.common.RemoteRes) : Res<bilibili.dagw.component.avatar.common.RemoteRes>(remote)
        public class Local(local: bilibili.dagw.component.avatar.common.ResourceSource.LocalRes = bilibili.dagw.component.avatar.common.ResourceSource.LocalRes.fromValue(0)) : Res<bilibili.dagw.component.avatar.common.ResourceSource.LocalRes>(local)
        public class Draw(draw: bilibili.dagw.component.avatar.common.NativeDrawRes) : Res<bilibili.dagw.component.avatar.common.NativeDrawRes>(draw)
    }

    val remote: bilibili.dagw.component.avatar.common.RemoteRes?
        get() = (res as? Res.Remote)?.value
    val local: bilibili.dagw.component.avatar.common.ResourceSource.LocalRes?
        get() = (res as? Res.Local)?.value
    val draw: bilibili.dagw.component.avatar.common.NativeDrawRes?
        get() = (res as? Res.Draw)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.common.ResourceSource = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.ResourceSource> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.common.ResourceSource> {
        public val defaultInstance: bilibili.dagw.component.avatar.common.ResourceSource by lazy { bilibili.dagw.component.avatar.common.ResourceSource() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.common.ResourceSource = bilibili.dagw.component.avatar.common.ResourceSource.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.ResourceSource> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.common.ResourceSource",
            messageClass = bilibili.dagw.component.avatar.common.ResourceSource::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "src_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "srcType",
                        value = bilibili.dagw.component.avatar.common.ResourceSource::srcType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "placeholder",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "placeholder",
                        value = bilibili.dagw.component.avatar.common.ResourceSource::placeholder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "remote",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.RemoteRes.Companion),
                        oneofMember = true,
                        jsonName = "remote",
                        value = bilibili.dagw.component.avatar.common.ResourceSource::remote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "local",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dagw.component.avatar.common.ResourceSource.LocalRes.Companion, hasPresence = true),
                        oneofMember = true,
                        jsonName = "local",
                        value = bilibili.dagw.component.avatar.common.ResourceSource::local
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "draw",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.NativeDrawRes.Companion),
                        oneofMember = true,
                        jsonName = "draw",
                        value = bilibili.dagw.component.avatar.common.ResourceSource::draw
                    )
                )
            }
        )
    }

    public sealed class LocalRes(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
        override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dagw.component.avatar.common.ResourceSource.LocalRes && other.value == value
        override fun hashCode(): Int = value.hashCode()
        override fun toString(): String = "ResourceSource.LocalRes.${name ?: "UNRECOGNIZED"}(value=$value)"

        public object INVALID : LocalRes(0, "LOCAL_RES_INVALID")
        public object ICON_VIP : LocalRes(1, "LOCAL_RES_ICON_VIP")
        public object ICON_SMALL_VIP : LocalRes(2, "LOCAL_RES_ICON_SMALL_VIP")
        public object ICON_PERSONAL_VERIFY : LocalRes(3, "LOCAL_RES_ICON_PERSONAL_VERIFY")
        public object ICON_ENTERPRISE_VERIFY : LocalRes(4, "LOCAL_RES_ICON_ENTERPRISE_VERIFY")
        public object ICON_NFT_MAINLAND : LocalRes(5, "LOCAL_RES_ICON_NFT_MAINLAND")
        public object DEFAULT_AVATAR : LocalRes(6, "LOCAL_RES_DEFAULT_AVATAR")
        public class UNRECOGNIZED(value: Int) : LocalRes(value)

        public companion object : pbandk.Message.Enum.Companion<bilibili.dagw.component.avatar.common.ResourceSource.LocalRes> {
            public val values: List<bilibili.dagw.component.avatar.common.ResourceSource.LocalRes> by lazy { listOf(INVALID, ICON_VIP, ICON_SMALL_VIP, ICON_PERSONAL_VERIFY, ICON_ENTERPRISE_VERIFY, ICON_NFT_MAINLAND, DEFAULT_AVATAR) }
            override fun fromValue(value: Int): bilibili.dagw.component.avatar.common.ResourceSource.LocalRes = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
            override fun fromName(name: String): bilibili.dagw.component.avatar.common.ResourceSource.LocalRes = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No LocalRes with name: $name")
        }
    }
}

@pbandk.Export
public data class SizeSpec(
    val width: Double = 0.0,
    val height: Double = 0.0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.common.SizeSpec = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.SizeSpec> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.common.SizeSpec> {
        public val defaultInstance: bilibili.dagw.component.avatar.common.SizeSpec by lazy { bilibili.dagw.component.avatar.common.SizeSpec() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.common.SizeSpec = bilibili.dagw.component.avatar.common.SizeSpec.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.common.SizeSpec> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.common.SizeSpec",
            messageClass = bilibili.dagw.component.avatar.common.SizeSpec::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "width",
                        value = bilibili.dagw.component.avatar.common.SizeSpec::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "height",
                        value = bilibili.dagw.component.avatar.common.SizeSpec::height
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForBasicRenderSpec")
public fun BasicRenderSpec?.orDefault(): bilibili.dagw.component.avatar.common.BasicRenderSpec = this ?: BasicRenderSpec.defaultInstance

private fun BasicRenderSpec.protoMergeImpl(plus: pbandk.Message?): BasicRenderSpec = (plus as? BasicRenderSpec)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BasicRenderSpec.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BasicRenderSpec {
    var opacity = 0.0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> opacity = _fieldValue as Double
        }
    }

    return BasicRenderSpec(opacity, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForColorConfig")
public fun ColorConfig?.orDefault(): bilibili.dagw.component.avatar.common.ColorConfig = this ?: ColorConfig.defaultInstance

private fun ColorConfig.protoMergeImpl(plus: pbandk.Message?): ColorConfig = (plus as? ColorConfig)?.let {
    it.copy(
        day = day?.plus(plus.day) ?: plus.day,
        night = night?.plus(plus.night) ?: plus.night,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ColorConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ColorConfig {
    var isDarkModeAware = false
    var day: bilibili.dagw.component.avatar.common.ColorSpec? = null
    var night: bilibili.dagw.component.avatar.common.ColorSpec? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isDarkModeAware = _fieldValue as Boolean
            2 -> day = _fieldValue as bilibili.dagw.component.avatar.common.ColorSpec
            3 -> night = _fieldValue as bilibili.dagw.component.avatar.common.ColorSpec
        }
    }

    return ColorConfig(isDarkModeAware, day, night, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForColorSpec")
public fun ColorSpec?.orDefault(): bilibili.dagw.component.avatar.common.ColorSpec = this ?: ColorSpec.defaultInstance

private fun ColorSpec.protoMergeImpl(plus: pbandk.Message?): ColorSpec = (plus as? ColorSpec)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ColorSpec.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ColorSpec {
    var argb = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> argb = _fieldValue as String
        }
    }

    return ColorSpec(argb, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLayerGeneralSpec")
public fun LayerGeneralSpec?.orDefault(): bilibili.dagw.component.avatar.common.LayerGeneralSpec = this ?: LayerGeneralSpec.defaultInstance

private fun LayerGeneralSpec.protoMergeImpl(plus: pbandk.Message?): LayerGeneralSpec = (plus as? LayerGeneralSpec)?.let {
    it.copy(
        posSpec = posSpec?.plus(plus.posSpec) ?: plus.posSpec,
        sizeSpec = sizeSpec?.plus(plus.sizeSpec) ?: plus.sizeSpec,
        renderSpec = renderSpec?.plus(plus.renderSpec) ?: plus.renderSpec,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LayerGeneralSpec.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LayerGeneralSpec {
    var posSpec: bilibili.dagw.component.avatar.common.PositionSpec? = null
    var sizeSpec: bilibili.dagw.component.avatar.common.SizeSpec? = null
    var renderSpec: bilibili.dagw.component.avatar.common.BasicRenderSpec? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> posSpec = _fieldValue as bilibili.dagw.component.avatar.common.PositionSpec
            2 -> sizeSpec = _fieldValue as bilibili.dagw.component.avatar.common.SizeSpec
            3 -> renderSpec = _fieldValue as bilibili.dagw.component.avatar.common.BasicRenderSpec
        }
    }

    return LayerGeneralSpec(posSpec, sizeSpec, renderSpec, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMaskProperty")
public fun MaskProperty?.orDefault(): bilibili.dagw.component.avatar.common.MaskProperty = this ?: MaskProperty.defaultInstance

private fun MaskProperty.protoMergeImpl(plus: pbandk.Message?): MaskProperty = (plus as? MaskProperty)?.let {
    it.copy(
        generalSpec = generalSpec?.plus(plus.generalSpec) ?: plus.generalSpec,
        maskSrc = maskSrc?.plus(plus.maskSrc) ?: plus.maskSrc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun MaskProperty.Companion.decodeWithImpl(u: pbandk.MessageDecoder): MaskProperty {
    var generalSpec: bilibili.dagw.component.avatar.common.LayerGeneralSpec? = null
    var maskSrc: bilibili.dagw.component.avatar.common.ResourceSource? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> generalSpec = _fieldValue as bilibili.dagw.component.avatar.common.LayerGeneralSpec
            2 -> maskSrc = _fieldValue as bilibili.dagw.component.avatar.common.ResourceSource
        }
    }

    return MaskProperty(generalSpec, maskSrc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNativeDrawRes")
public fun NativeDrawRes?.orDefault(): bilibili.dagw.component.avatar.common.NativeDrawRes = this ?: NativeDrawRes.defaultInstance

private fun NativeDrawRes.protoMergeImpl(plus: pbandk.Message?): NativeDrawRes = (plus as? NativeDrawRes)?.let {
    it.copy(
        colorConfig = colorConfig?.plus(plus.colorConfig) ?: plus.colorConfig,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NativeDrawRes.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NativeDrawRes {
    var drawType = 0
    var fillMode = 0
    var colorConfig: bilibili.dagw.component.avatar.common.ColorConfig? = null
    var edgeWeight = 0.0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> drawType = _fieldValue as Int
            2 -> fillMode = _fieldValue as Int
            3 -> colorConfig = _fieldValue as bilibili.dagw.component.avatar.common.ColorConfig
            4 -> edgeWeight = _fieldValue as Double
        }
    }

    return NativeDrawRes(drawType, fillMode, colorConfig, edgeWeight, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPositionSpec")
public fun PositionSpec?.orDefault(): bilibili.dagw.component.avatar.common.PositionSpec = this ?: PositionSpec.defaultInstance

private fun PositionSpec.protoMergeImpl(plus: pbandk.Message?): PositionSpec = (plus as? PositionSpec)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PositionSpec.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PositionSpec {
    var coordinatePos = 0
    var axisX = 0.0
    var axisY = 0.0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> coordinatePos = _fieldValue as Int
            2 -> axisX = _fieldValue as Double
            3 -> axisY = _fieldValue as Double
        }
    }

    return PositionSpec(coordinatePos, axisX, axisY, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRemoteRes")
public fun RemoteRes?.orDefault(): bilibili.dagw.component.avatar.common.RemoteRes = this ?: RemoteRes.defaultInstance

private fun RemoteRes.protoMergeImpl(plus: pbandk.Message?): RemoteRes = (plus as? RemoteRes)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RemoteRes.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RemoteRes {
    var url = ""
    var bfsStyle = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> url = _fieldValue as String
            2 -> bfsStyle = _fieldValue as String
        }
    }

    return RemoteRes(url, bfsStyle, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForResourceSource")
public fun ResourceSource?.orDefault(): bilibili.dagw.component.avatar.common.ResourceSource = this ?: ResourceSource.defaultInstance

private fun ResourceSource.protoMergeImpl(plus: pbandk.Message?): ResourceSource = (plus as? ResourceSource)?.let {
    it.copy(
        res = when {
            res is ResourceSource.Res.Remote && plus.res is ResourceSource.Res.Remote ->
                ResourceSource.Res.Remote(res.value + plus.res.value)
            res is ResourceSource.Res.Draw && plus.res is ResourceSource.Res.Draw ->
                ResourceSource.Res.Draw(res.value + plus.res.value)
            else ->
                plus.res ?: res
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ResourceSource.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ResourceSource {
    var srcType = 0
    var placeholder = 0
    var res: ResourceSource.Res<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> srcType = _fieldValue as Int
            2 -> placeholder = _fieldValue as Int
            3 -> res = ResourceSource.Res.Remote(_fieldValue as bilibili.dagw.component.avatar.common.RemoteRes)
            4 -> res = ResourceSource.Res.Local(_fieldValue as bilibili.dagw.component.avatar.common.ResourceSource.LocalRes)
            5 -> res = ResourceSource.Res.Draw(_fieldValue as bilibili.dagw.component.avatar.common.NativeDrawRes)
        }
    }

    return ResourceSource(srcType, placeholder, res, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSizeSpec")
public fun SizeSpec?.orDefault(): bilibili.dagw.component.avatar.common.SizeSpec = this ?: SizeSpec.defaultInstance

private fun SizeSpec.protoMergeImpl(plus: pbandk.Message?): SizeSpec = (plus as? SizeSpec)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SizeSpec.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SizeSpec {
    var width = 0.0
    var height = 0.0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> width = _fieldValue as Double
            2 -> height = _fieldValue as Double
        }
    }

    return SizeSpec(width, height, unknownFields)
}
