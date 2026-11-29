@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.dagw.component.avatar.v1

@pbandk.Export
public data class AvatarItem(
    val containerSize: bilibili.dagw.component.avatar.common.SizeSpec? = null,
    val layers: List<bilibili.dagw.component.avatar.v1.LayerGroup> = emptyList(),
    val fallbackLayers: bilibili.dagw.component.avatar.v1.LayerGroup? = null,
    val mid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.AvatarItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.AvatarItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.AvatarItem> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.AvatarItem by lazy { bilibili.dagw.component.avatar.v1.AvatarItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.AvatarItem = bilibili.dagw.component.avatar.v1.AvatarItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.AvatarItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.AvatarItem",
            messageClass = bilibili.dagw.component.avatar.v1.AvatarItem::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "container_size",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.SizeSpec.Companion),
                        jsonName = "containerSize",
                        value = bilibili.dagw.component.avatar.v1.AvatarItem::containerSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "layers",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dagw.component.avatar.v1.LayerGroup>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.LayerGroup.Companion)),
                        jsonName = "layers",
                        value = bilibili.dagw.component.avatar.v1.AvatarItem::layers
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fallback_layers",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.LayerGroup.Companion),
                        jsonName = "fallbackLayers",
                        value = bilibili.dagw.component.avatar.v1.AvatarItem::fallbackLayers
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.dagw.component.avatar.v1.AvatarItem::mid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class BasicLayerResource(
    val resType: Int = 0,
    val payload: Payload<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Payload<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class ResImage(resImage: bilibili.dagw.component.avatar.v1.ResImage) : Payload<bilibili.dagw.component.avatar.v1.ResImage>(resImage)
        public class ResAnimation(resAnimation: bilibili.dagw.component.avatar.v1.ResAnimation) : Payload<bilibili.dagw.component.avatar.v1.ResAnimation>(resAnimation)
        public class ResNativeDraw(resNativeDraw: bilibili.dagw.component.avatar.v1.ResNativeDraw) : Payload<bilibili.dagw.component.avatar.v1.ResNativeDraw>(resNativeDraw)
    }

    val resImage: bilibili.dagw.component.avatar.v1.ResImage?
        get() = (payload as? Payload.ResImage)?.value
    val resAnimation: bilibili.dagw.component.avatar.v1.ResAnimation?
        get() = (payload as? Payload.ResAnimation)?.value
    val resNativeDraw: bilibili.dagw.component.avatar.v1.ResNativeDraw?
        get() = (payload as? Payload.ResNativeDraw)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.BasicLayerResource = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.BasicLayerResource> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.BasicLayerResource> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.BasicLayerResource by lazy { bilibili.dagw.component.avatar.v1.BasicLayerResource() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.BasicLayerResource = bilibili.dagw.component.avatar.v1.BasicLayerResource.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.BasicLayerResource> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.BasicLayerResource",
            messageClass = bilibili.dagw.component.avatar.v1.BasicLayerResource::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "res_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "resType",
                        value = bilibili.dagw.component.avatar.v1.BasicLayerResource::resType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "res_image",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.ResImage.Companion),
                        oneofMember = true,
                        jsonName = "resImage",
                        value = bilibili.dagw.component.avatar.v1.BasicLayerResource::resImage
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "res_animation",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.ResAnimation.Companion),
                        oneofMember = true,
                        jsonName = "resAnimation",
                        value = bilibili.dagw.component.avatar.v1.BasicLayerResource::resAnimation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "res_native_draw",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.ResNativeDraw.Companion),
                        oneofMember = true,
                        jsonName = "resNativeDraw",
                        value = bilibili.dagw.component.avatar.v1.BasicLayerResource::resNativeDraw
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GeneralConfig(
    val webCssStyle: Map<String, String> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.GeneralConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.GeneralConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.GeneralConfig> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.GeneralConfig by lazy { bilibili.dagw.component.avatar.v1.GeneralConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.GeneralConfig = bilibili.dagw.component.avatar.v1.GeneralConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.GeneralConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.GeneralConfig",
            messageClass = bilibili.dagw.component.avatar.v1.GeneralConfig::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "web_css_style",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "webCssStyle",
                        value = bilibili.dagw.component.avatar.v1.GeneralConfig::webCssStyle
                    )
                )
            }
        )
    }

    public data class WebCssStyleEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.GeneralConfig.WebCssStyleEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.GeneralConfig.WebCssStyleEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.GeneralConfig.WebCssStyleEntry> {
            public val defaultInstance: bilibili.dagw.component.avatar.v1.GeneralConfig.WebCssStyleEntry by lazy { bilibili.dagw.component.avatar.v1.GeneralConfig.WebCssStyleEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.GeneralConfig.WebCssStyleEntry = bilibili.dagw.component.avatar.v1.GeneralConfig.WebCssStyleEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.GeneralConfig.WebCssStyleEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.dagw.component.avatar.v1.GeneralConfig.WebCssStyleEntry",
                messageClass = bilibili.dagw.component.avatar.v1.GeneralConfig.WebCssStyleEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.dagw.component.avatar.v1.GeneralConfig.WebCssStyleEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = bilibili.dagw.component.avatar.v1.GeneralConfig.WebCssStyleEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class Layer(
    val layerId: String = "",
    val visible: Boolean = false,
    val generalSpec: bilibili.dagw.component.avatar.common.LayerGeneralSpec? = null,
    val layerConfig: bilibili.dagw.component.avatar.v1.LayerConfig? = null,
    val resource: bilibili.dagw.component.avatar.v1.BasicLayerResource? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.Layer = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.Layer> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.Layer> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.Layer by lazy { bilibili.dagw.component.avatar.v1.Layer() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.Layer = bilibili.dagw.component.avatar.v1.Layer.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.Layer> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.Layer",
            messageClass = bilibili.dagw.component.avatar.v1.Layer::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "layer_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "layerId",
                        value = bilibili.dagw.component.avatar.v1.Layer::layerId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "visible",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "visible",
                        value = bilibili.dagw.component.avatar.v1.Layer::visible
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "general_spec",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.LayerGeneralSpec.Companion),
                        jsonName = "generalSpec",
                        value = bilibili.dagw.component.avatar.v1.Layer::generalSpec
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "layer_config",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.LayerConfig.Companion),
                        jsonName = "layerConfig",
                        value = bilibili.dagw.component.avatar.v1.Layer::layerConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "resource",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.BasicLayerResource.Companion),
                        jsonName = "resource",
                        value = bilibili.dagw.component.avatar.v1.Layer::resource
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LayerConfig(
    val tags: Map<String, bilibili.dagw.component.avatar.v1.LayerTagConfig?> = emptyMap(),
    val isCritical: Boolean = false,
    val allowOverPaint: Boolean = false,
    val layerMask: bilibili.dagw.component.avatar.common.MaskProperty? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.LayerConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.LayerConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.LayerConfig> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.LayerConfig by lazy { bilibili.dagw.component.avatar.v1.LayerConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.LayerConfig = bilibili.dagw.component.avatar.v1.LayerConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.LayerConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.LayerConfig",
            messageClass = bilibili.dagw.component.avatar.v1.LayerConfig::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tags",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Map<String, bilibili.dagw.component.avatar.v1.LayerTagConfig?>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.LayerTagConfig.Companion)),
                        jsonName = "tags",
                        value = bilibili.dagw.component.avatar.v1.LayerConfig::tags
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_critical",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isCritical",
                        value = bilibili.dagw.component.avatar.v1.LayerConfig::isCritical
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "allow_over_paint",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "allowOverPaint",
                        value = bilibili.dagw.component.avatar.v1.LayerConfig::allowOverPaint
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "layer_mask",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.MaskProperty.Companion),
                        jsonName = "layerMask",
                        value = bilibili.dagw.component.avatar.v1.LayerConfig::layerMask
                    )
                )
            }
        )
    }

    public data class TagsEntry(
        override val key: String = "",
        override val value: bilibili.dagw.component.avatar.v1.LayerTagConfig? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, bilibili.dagw.component.avatar.v1.LayerTagConfig?> {
        override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.LayerConfig.TagsEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.LayerConfig.TagsEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.LayerConfig.TagsEntry> {
            public val defaultInstance: bilibili.dagw.component.avatar.v1.LayerConfig.TagsEntry by lazy { bilibili.dagw.component.avatar.v1.LayerConfig.TagsEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.LayerConfig.TagsEntry = bilibili.dagw.component.avatar.v1.LayerConfig.TagsEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.LayerConfig.TagsEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.dagw.component.avatar.v1.LayerConfig.TagsEntry",
                messageClass = bilibili.dagw.component.avatar.v1.LayerConfig.TagsEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.dagw.component.avatar.v1.LayerConfig.TagsEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.LayerTagConfig.Companion),
                            jsonName = "value",
                            value = bilibili.dagw.component.avatar.v1.LayerConfig.TagsEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class LayerGroup(
    val groupId: String = "",
    val layers: List<bilibili.dagw.component.avatar.v1.Layer> = emptyList(),
    val groupMask: bilibili.dagw.component.avatar.common.MaskProperty? = null,
    val isCriticalGroup: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.LayerGroup = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.LayerGroup> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.LayerGroup> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.LayerGroup by lazy { bilibili.dagw.component.avatar.v1.LayerGroup() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.LayerGroup = bilibili.dagw.component.avatar.v1.LayerGroup.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.LayerGroup> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.LayerGroup",
            messageClass = bilibili.dagw.component.avatar.v1.LayerGroup::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "groupId",
                        value = bilibili.dagw.component.avatar.v1.LayerGroup::groupId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "layers",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dagw.component.avatar.v1.Layer>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.Layer.Companion)),
                        jsonName = "layers",
                        value = bilibili.dagw.component.avatar.v1.LayerGroup::layers
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "group_mask",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.MaskProperty.Companion),
                        jsonName = "groupMask",
                        value = bilibili.dagw.component.avatar.v1.LayerGroup::groupMask
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_critical_group",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isCriticalGroup",
                        value = bilibili.dagw.component.avatar.v1.LayerGroup::isCriticalGroup
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LayerTagConfig(
    val configType: Int = 0,
    val config: Config<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Config<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class GeneralConfig(generalConfig: bilibili.dagw.component.avatar.v1.GeneralConfig) : Config<bilibili.dagw.component.avatar.v1.GeneralConfig>(generalConfig)
        public class GyroConfig(gyroConfig: bilibili.dagw.component.avatar.v1.plugin.GyroConfig) : Config<bilibili.dagw.component.avatar.v1.plugin.GyroConfig>(gyroConfig)
        public class CommentDoubleClickConfig(commentDoubleClickConfig: bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig) : Config<bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig>(commentDoubleClickConfig)
        public class LiveAnimeConfig(liveAnimeConfig: bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig) : Config<bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig>(liveAnimeConfig)
    }

    val generalConfig: bilibili.dagw.component.avatar.v1.GeneralConfig?
        get() = (config as? Config.GeneralConfig)?.value
    val gyroConfig: bilibili.dagw.component.avatar.v1.plugin.GyroConfig?
        get() = (config as? Config.GyroConfig)?.value
    val commentDoubleClickConfig: bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig?
        get() = (config as? Config.CommentDoubleClickConfig)?.value
    val liveAnimeConfig: bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig?
        get() = (config as? Config.LiveAnimeConfig)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.LayerTagConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.LayerTagConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.LayerTagConfig> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.LayerTagConfig by lazy { bilibili.dagw.component.avatar.v1.LayerTagConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.LayerTagConfig = bilibili.dagw.component.avatar.v1.LayerTagConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.LayerTagConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.LayerTagConfig",
            messageClass = bilibili.dagw.component.avatar.v1.LayerTagConfig::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "config_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "configType",
                        value = bilibili.dagw.component.avatar.v1.LayerTagConfig::configType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "general_config",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.GeneralConfig.Companion),
                        oneofMember = true,
                        jsonName = "generalConfig",
                        value = bilibili.dagw.component.avatar.v1.LayerTagConfig::generalConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "gyro_config",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.plugin.GyroConfig.Companion),
                        oneofMember = true,
                        jsonName = "gyroConfig",
                        value = bilibili.dagw.component.avatar.v1.LayerTagConfig::gyroConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "comment_doubleClick_config",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig.Companion),
                        oneofMember = true,
                        jsonName = "commentDoubleClickConfig",
                        value = bilibili.dagw.component.avatar.v1.LayerTagConfig::commentDoubleClickConfig
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_anime_config",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig.Companion),
                        oneofMember = true,
                        jsonName = "liveAnimeConfig",
                        value = bilibili.dagw.component.avatar.v1.LayerTagConfig::liveAnimeConfig
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ResAnimation(
    val webpSrc: bilibili.dagw.component.avatar.common.ResourceSource? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.ResAnimation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.ResAnimation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.ResAnimation> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.ResAnimation by lazy { bilibili.dagw.component.avatar.v1.ResAnimation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.ResAnimation = bilibili.dagw.component.avatar.v1.ResAnimation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.ResAnimation> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.ResAnimation",
            messageClass = bilibili.dagw.component.avatar.v1.ResAnimation::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "webp_src",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.ResourceSource.Companion),
                        jsonName = "webpSrc",
                        value = bilibili.dagw.component.avatar.v1.ResAnimation::webpSrc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ResImage(
    val imageSrc: bilibili.dagw.component.avatar.common.ResourceSource? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.ResImage = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.ResImage> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.ResImage> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.ResImage by lazy { bilibili.dagw.component.avatar.v1.ResImage() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.ResImage = bilibili.dagw.component.avatar.v1.ResImage.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.ResImage> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.ResImage",
            messageClass = bilibili.dagw.component.avatar.v1.ResImage::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "image_src",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.ResourceSource.Companion),
                        jsonName = "imageSrc",
                        value = bilibili.dagw.component.avatar.v1.ResImage::imageSrc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ResNativeDraw(
    val drawSrc: bilibili.dagw.component.avatar.common.ResourceSource? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.ResNativeDraw = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.ResNativeDraw> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.ResNativeDraw> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.ResNativeDraw by lazy { bilibili.dagw.component.avatar.v1.ResNativeDraw() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.ResNativeDraw = bilibili.dagw.component.avatar.v1.ResNativeDraw.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.ResNativeDraw> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.ResNativeDraw",
            messageClass = bilibili.dagw.component.avatar.v1.ResNativeDraw::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "draw_src",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.ResourceSource.Companion),
                        jsonName = "drawSrc",
                        value = bilibili.dagw.component.avatar.v1.ResNativeDraw::drawSrc
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForAvatarItem")
public fun AvatarItem?.orDefault(): bilibili.dagw.component.avatar.v1.AvatarItem = this ?: AvatarItem.defaultInstance

private fun AvatarItem.protoMergeImpl(plus: pbandk.Message?): AvatarItem = (plus as? AvatarItem)?.let {
    it.copy(
        containerSize = containerSize?.plus(plus.containerSize) ?: plus.containerSize,
        layers = layers + plus.layers,
        fallbackLayers = fallbackLayers?.plus(plus.fallbackLayers) ?: plus.fallbackLayers,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AvatarItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AvatarItem {
    var containerSize: bilibili.dagw.component.avatar.common.SizeSpec? = null
    var layers: pbandk.ListWithSize.Builder<bilibili.dagw.component.avatar.v1.LayerGroup>? = null
    var fallbackLayers: bilibili.dagw.component.avatar.v1.LayerGroup? = null
    var mid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> containerSize = _fieldValue as bilibili.dagw.component.avatar.common.SizeSpec
            2 -> layers = (layers ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dagw.component.avatar.v1.LayerGroup> }
            3 -> fallbackLayers = _fieldValue as bilibili.dagw.component.avatar.v1.LayerGroup
            4 -> mid = _fieldValue as Long
        }
    }

    return AvatarItem(containerSize, pbandk.ListWithSize.Builder.fixed(layers), fallbackLayers, mid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBasicLayerResource")
public fun BasicLayerResource?.orDefault(): bilibili.dagw.component.avatar.v1.BasicLayerResource = this ?: BasicLayerResource.defaultInstance

private fun BasicLayerResource.protoMergeImpl(plus: pbandk.Message?): BasicLayerResource = (plus as? BasicLayerResource)?.let {
    it.copy(
        payload = when {
            payload is BasicLayerResource.Payload.ResImage && plus.payload is BasicLayerResource.Payload.ResImage ->
                BasicLayerResource.Payload.ResImage(payload.value + plus.payload.value)
            payload is BasicLayerResource.Payload.ResAnimation && plus.payload is BasicLayerResource.Payload.ResAnimation ->
                BasicLayerResource.Payload.ResAnimation(payload.value + plus.payload.value)
            payload is BasicLayerResource.Payload.ResNativeDraw && plus.payload is BasicLayerResource.Payload.ResNativeDraw ->
                BasicLayerResource.Payload.ResNativeDraw(payload.value + plus.payload.value)
            else ->
                plus.payload ?: payload
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun BasicLayerResource.Companion.decodeWithImpl(u: pbandk.MessageDecoder): BasicLayerResource {
    var resType = 0
    var payload: BasicLayerResource.Payload<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> resType = _fieldValue as Int
            2 -> payload = BasicLayerResource.Payload.ResImage(_fieldValue as bilibili.dagw.component.avatar.v1.ResImage)
            3 -> payload = BasicLayerResource.Payload.ResAnimation(_fieldValue as bilibili.dagw.component.avatar.v1.ResAnimation)
            4 -> payload = BasicLayerResource.Payload.ResNativeDraw(_fieldValue as bilibili.dagw.component.avatar.v1.ResNativeDraw)
        }
    }

    return BasicLayerResource(resType, payload, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGeneralConfig")
public fun GeneralConfig?.orDefault(): bilibili.dagw.component.avatar.v1.GeneralConfig = this ?: GeneralConfig.defaultInstance

private fun GeneralConfig.protoMergeImpl(plus: pbandk.Message?): GeneralConfig = (plus as? GeneralConfig)?.let {
    it.copy(
        webCssStyle = webCssStyle + plus.webCssStyle,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GeneralConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GeneralConfig {
    var webCssStyle: pbandk.MessageMap.Builder<String, String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> webCssStyle = (webCssStyle ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
        }
    }

    return GeneralConfig(pbandk.MessageMap.Builder.fixed(webCssStyle), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGeneralConfigWebCssStyleEntry")
public fun GeneralConfig.WebCssStyleEntry?.orDefault(): bilibili.dagw.component.avatar.v1.GeneralConfig.WebCssStyleEntry = this ?: GeneralConfig.WebCssStyleEntry.defaultInstance

private fun GeneralConfig.WebCssStyleEntry.protoMergeImpl(plus: pbandk.Message?): GeneralConfig.WebCssStyleEntry = (plus as? GeneralConfig.WebCssStyleEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GeneralConfig.WebCssStyleEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GeneralConfig.WebCssStyleEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return GeneralConfig.WebCssStyleEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLayer")
public fun Layer?.orDefault(): bilibili.dagw.component.avatar.v1.Layer = this ?: Layer.defaultInstance

private fun Layer.protoMergeImpl(plus: pbandk.Message?): Layer = (plus as? Layer)?.let {
    it.copy(
        generalSpec = generalSpec?.plus(plus.generalSpec) ?: plus.generalSpec,
        layerConfig = layerConfig?.plus(plus.layerConfig) ?: plus.layerConfig,
        resource = resource?.plus(plus.resource) ?: plus.resource,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Layer.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Layer {
    var layerId = ""
    var visible = false
    var generalSpec: bilibili.dagw.component.avatar.common.LayerGeneralSpec? = null
    var layerConfig: bilibili.dagw.component.avatar.v1.LayerConfig? = null
    var resource: bilibili.dagw.component.avatar.v1.BasicLayerResource? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> layerId = _fieldValue as String
            2 -> visible = _fieldValue as Boolean
            3 -> generalSpec = _fieldValue as bilibili.dagw.component.avatar.common.LayerGeneralSpec
            4 -> layerConfig = _fieldValue as bilibili.dagw.component.avatar.v1.LayerConfig
            5 -> resource = _fieldValue as bilibili.dagw.component.avatar.v1.BasicLayerResource
        }
    }

    return Layer(layerId, visible, generalSpec, layerConfig,
        resource, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLayerConfig")
public fun LayerConfig?.orDefault(): bilibili.dagw.component.avatar.v1.LayerConfig = this ?: LayerConfig.defaultInstance

private fun LayerConfig.protoMergeImpl(plus: pbandk.Message?): LayerConfig = (plus as? LayerConfig)?.let {
    it.copy(
        tags = tags + plus.tags,
        layerMask = layerMask?.plus(plus.layerMask) ?: plus.layerMask,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LayerConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LayerConfig {
    var tags: pbandk.MessageMap.Builder<String, bilibili.dagw.component.avatar.v1.LayerTagConfig?>? = null
    var isCritical = false
    var allowOverPaint = false
    var layerMask: bilibili.dagw.component.avatar.common.MaskProperty? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> tags = (tags ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, bilibili.dagw.component.avatar.v1.LayerTagConfig?>> }
            2 -> isCritical = _fieldValue as Boolean
            3 -> allowOverPaint = _fieldValue as Boolean
            4 -> layerMask = _fieldValue as bilibili.dagw.component.avatar.common.MaskProperty
        }
    }

    return LayerConfig(pbandk.MessageMap.Builder.fixed(tags), isCritical, allowOverPaint, layerMask, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLayerConfigTagsEntry")
public fun LayerConfig.TagsEntry?.orDefault(): bilibili.dagw.component.avatar.v1.LayerConfig.TagsEntry = this ?: LayerConfig.TagsEntry.defaultInstance

private fun LayerConfig.TagsEntry.protoMergeImpl(plus: pbandk.Message?): LayerConfig.TagsEntry = (plus as? LayerConfig.TagsEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LayerConfig.TagsEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LayerConfig.TagsEntry {
    var key = ""
    var value: bilibili.dagw.component.avatar.v1.LayerTagConfig? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as bilibili.dagw.component.avatar.v1.LayerTagConfig
        }
    }

    return LayerConfig.TagsEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLayerGroup")
public fun LayerGroup?.orDefault(): bilibili.dagw.component.avatar.v1.LayerGroup = this ?: LayerGroup.defaultInstance

private fun LayerGroup.protoMergeImpl(plus: pbandk.Message?): LayerGroup = (plus as? LayerGroup)?.let {
    it.copy(
        layers = layers + plus.layers,
        groupMask = groupMask?.plus(plus.groupMask) ?: plus.groupMask,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LayerGroup.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LayerGroup {
    var groupId = ""
    var layers: pbandk.ListWithSize.Builder<bilibili.dagw.component.avatar.v1.Layer>? = null
    var groupMask: bilibili.dagw.component.avatar.common.MaskProperty? = null
    var isCriticalGroup = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> groupId = _fieldValue as String
            2 -> layers = (layers ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dagw.component.avatar.v1.Layer> }
            3 -> groupMask = _fieldValue as bilibili.dagw.component.avatar.common.MaskProperty
            4 -> isCriticalGroup = _fieldValue as Boolean
        }
    }

    return LayerGroup(groupId, pbandk.ListWithSize.Builder.fixed(layers), groupMask, isCriticalGroup, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLayerTagConfig")
public fun LayerTagConfig?.orDefault(): bilibili.dagw.component.avatar.v1.LayerTagConfig = this ?: LayerTagConfig.defaultInstance

private fun LayerTagConfig.protoMergeImpl(plus: pbandk.Message?): LayerTagConfig = (plus as? LayerTagConfig)?.let {
    it.copy(
        config = when {
            config is LayerTagConfig.Config.GeneralConfig && plus.config is LayerTagConfig.Config.GeneralConfig ->
                LayerTagConfig.Config.GeneralConfig(config.value + plus.config.value)
            config is LayerTagConfig.Config.GyroConfig && plus.config is LayerTagConfig.Config.GyroConfig ->
                LayerTagConfig.Config.GyroConfig(config.value + plus.config.value)
            config is LayerTagConfig.Config.CommentDoubleClickConfig && plus.config is LayerTagConfig.Config.CommentDoubleClickConfig ->
                LayerTagConfig.Config.CommentDoubleClickConfig(config.value + plus.config.value)
            config is LayerTagConfig.Config.LiveAnimeConfig && plus.config is LayerTagConfig.Config.LiveAnimeConfig ->
                LayerTagConfig.Config.LiveAnimeConfig(config.value + plus.config.value)
            else ->
                plus.config ?: config
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LayerTagConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LayerTagConfig {
    var configType = 0
    var config: LayerTagConfig.Config<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> configType = _fieldValue as Int
            2 -> config = LayerTagConfig.Config.GeneralConfig(_fieldValue as bilibili.dagw.component.avatar.v1.GeneralConfig)
            3 -> config = LayerTagConfig.Config.GyroConfig(_fieldValue as bilibili.dagw.component.avatar.v1.plugin.GyroConfig)
            4 -> config = LayerTagConfig.Config.CommentDoubleClickConfig(_fieldValue as bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig)
            5 -> config = LayerTagConfig.Config.LiveAnimeConfig(_fieldValue as bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig)
        }
    }

    return LayerTagConfig(configType, config, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForResAnimation")
public fun ResAnimation?.orDefault(): bilibili.dagw.component.avatar.v1.ResAnimation = this ?: ResAnimation.defaultInstance

private fun ResAnimation.protoMergeImpl(plus: pbandk.Message?): ResAnimation = (plus as? ResAnimation)?.let {
    it.copy(
        webpSrc = webpSrc?.plus(plus.webpSrc) ?: plus.webpSrc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ResAnimation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ResAnimation {
    var webpSrc: bilibili.dagw.component.avatar.common.ResourceSource? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> webpSrc = _fieldValue as bilibili.dagw.component.avatar.common.ResourceSource
        }
    }

    return ResAnimation(webpSrc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForResImage")
public fun ResImage?.orDefault(): bilibili.dagw.component.avatar.v1.ResImage = this ?: ResImage.defaultInstance

private fun ResImage.protoMergeImpl(plus: pbandk.Message?): ResImage = (plus as? ResImage)?.let {
    it.copy(
        imageSrc = imageSrc?.plus(plus.imageSrc) ?: plus.imageSrc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ResImage.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ResImage {
    var imageSrc: bilibili.dagw.component.avatar.common.ResourceSource? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> imageSrc = _fieldValue as bilibili.dagw.component.avatar.common.ResourceSource
        }
    }

    return ResImage(imageSrc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForResNativeDraw")
public fun ResNativeDraw?.orDefault(): bilibili.dagw.component.avatar.v1.ResNativeDraw = this ?: ResNativeDraw.defaultInstance

private fun ResNativeDraw.protoMergeImpl(plus: pbandk.Message?): ResNativeDraw = (plus as? ResNativeDraw)?.let {
    it.copy(
        drawSrc = drawSrc?.plus(plus.drawSrc) ?: plus.drawSrc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ResNativeDraw.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ResNativeDraw {
    var drawSrc: bilibili.dagw.component.avatar.common.ResourceSource? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> drawSrc = _fieldValue as bilibili.dagw.component.avatar.common.ResourceSource
        }
    }

    return ResNativeDraw(drawSrc, unknownFields)
}
