@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.dagw.component.avatar.v1.plugin

@pbandk.Export
public data class CommentDoubleClickConfig(
    val interaction: bilibili.dagw.component.avatar.v1.plugin.Interaction? = null,
    val animationScale: Double = 0.0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig by lazy { bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig = bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig",
            messageClass = bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "interaction",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.plugin.Interaction.Companion),
                        jsonName = "interaction",
                        value = bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig::interaction
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "animation_scale",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "animationScale",
                        value = bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig::animationScale
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GyroConfig(
    val gyroscope: bilibili.dagw.component.avatar.v1.plugin.NFTImageV2? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.plugin.GyroConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.GyroConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.plugin.GyroConfig> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.plugin.GyroConfig by lazy { bilibili.dagw.component.avatar.v1.plugin.GyroConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.plugin.GyroConfig = bilibili.dagw.component.avatar.v1.plugin.GyroConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.GyroConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.plugin.GyroConfig",
            messageClass = bilibili.dagw.component.avatar.v1.plugin.GyroConfig::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "gyroscope",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.plugin.NFTImageV2.Companion),
                        jsonName = "gyroscope",
                        value = bilibili.dagw.component.avatar.v1.plugin.GyroConfig::gyroscope
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GyroscopeContentV2(
    val fileUrl: String = "",
    val scale: Float = 0.0F,
    val physicalOrientation: List<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2 by lazy { bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2 = bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2",
            messageClass = bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "file_url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fileUrl",
                        value = bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2::fileUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scale",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "scale",
                        value = bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2::scale
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "physical_orientation",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2.Companion)),
                        jsonName = "physicalOrientation",
                        value = bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2::physicalOrientation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GyroscopeEntityV2(
    val displayType: String = "",
    val contents: List<bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2 by lazy { bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2 = bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2",
            messageClass = bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "display_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "displayType",
                        value = bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2::displayType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "contents",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2.Companion)),
                        jsonName = "contents",
                        value = bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2::contents
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Interaction(
    val nftId: String = "",
    val enabled: Boolean = false,
    val itype: String = "",
    val metadataUrl: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.plugin.Interaction = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.Interaction> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.plugin.Interaction> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.plugin.Interaction by lazy { bilibili.dagw.component.avatar.v1.plugin.Interaction() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.plugin.Interaction = bilibili.dagw.component.avatar.v1.plugin.Interaction.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.Interaction> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.plugin.Interaction",
            messageClass = bilibili.dagw.component.avatar.v1.plugin.Interaction::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nft_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "nftId",
                        value = bilibili.dagw.component.avatar.v1.plugin.Interaction::nftId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "enabled",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "enabled",
                        value = bilibili.dagw.component.avatar.v1.plugin.Interaction::enabled
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "itype",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "itype",
                        value = bilibili.dagw.component.avatar.v1.plugin.Interaction::itype
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "metadata_url",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "metadataUrl",
                        value = bilibili.dagw.component.avatar.v1.plugin.Interaction::metadataUrl
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LiveAnimeConfig(
    val isLive: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig by lazy { bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig = bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig",
            messageClass = bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_live",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isLive",
                        value = bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig::isLive
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LiveAnimeItem(
    val color: bilibili.dagw.component.avatar.common.ColorConfig? = null,
    val startRatio: Double = 0.0,
    val endRatio: Double = 0.0,
    val startStroke: Double = 0.0,
    val startOpacity: Double = 0.0,
    val phase: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem by lazy { bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem = bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem",
            messageClass = bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "color",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.common.ColorConfig.Companion),
                        jsonName = "color",
                        value = bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem::color
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start_ratio",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "startRatio",
                        value = bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem::startRatio
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_ratio",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "endRatio",
                        value = bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem::endRatio
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start_stroke",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "startStroke",
                        value = bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem::startStroke
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "start_opacity",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "startOpacity",
                        value = bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem::startOpacity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "phase",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "phase",
                        value = bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem::phase
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class NFTImageV2(
    val gyroscope: List<bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.plugin.NFTImageV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.NFTImageV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.plugin.NFTImageV2> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.plugin.NFTImageV2 by lazy { bilibili.dagw.component.avatar.v1.plugin.NFTImageV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.plugin.NFTImageV2 = bilibili.dagw.component.avatar.v1.plugin.NFTImageV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.NFTImageV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.plugin.NFTImageV2",
            messageClass = bilibili.dagw.component.avatar.v1.plugin.NFTImageV2::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "gyroscope",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2.Companion)),
                        jsonName = "gyroscope",
                        value = bilibili.dagw.component.avatar.v1.plugin.NFTImageV2::gyroscope
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PhysicalOrientationAnimation(
    val type: String = "",
    val bezier: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation by lazy { bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation = bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation",
            messageClass = bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bezier",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bezier",
                        value = bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation::bezier
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PhysicalOrientationV2(
    val type: String = "",
    val animations: List<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2> {
        public val defaultInstance: bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2 by lazy { bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2 = bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2",
            messageClass = bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "animations",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation.Companion)),
                        jsonName = "animations",
                        value = bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2::animations
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForCommentDoubleClickConfig")
public fun CommentDoubleClickConfig?.orDefault(): bilibili.dagw.component.avatar.v1.plugin.CommentDoubleClickConfig = this ?: CommentDoubleClickConfig.defaultInstance

private fun CommentDoubleClickConfig.protoMergeImpl(plus: pbandk.Message?): CommentDoubleClickConfig = (plus as? CommentDoubleClickConfig)?.let {
    it.copy(
        interaction = interaction?.plus(plus.interaction) ?: plus.interaction,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CommentDoubleClickConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CommentDoubleClickConfig {
    var interaction: bilibili.dagw.component.avatar.v1.plugin.Interaction? = null
    var animationScale = 0.0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> interaction = _fieldValue as bilibili.dagw.component.avatar.v1.plugin.Interaction
            2 -> animationScale = _fieldValue as Double
        }
    }

    return CommentDoubleClickConfig(interaction, animationScale, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGyroConfig")
public fun GyroConfig?.orDefault(): bilibili.dagw.component.avatar.v1.plugin.GyroConfig = this ?: GyroConfig.defaultInstance

private fun GyroConfig.protoMergeImpl(plus: pbandk.Message?): GyroConfig = (plus as? GyroConfig)?.let {
    it.copy(
        gyroscope = gyroscope?.plus(plus.gyroscope) ?: plus.gyroscope,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GyroConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GyroConfig {
    var gyroscope: bilibili.dagw.component.avatar.v1.plugin.NFTImageV2? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> gyroscope = _fieldValue as bilibili.dagw.component.avatar.v1.plugin.NFTImageV2
        }
    }

    return GyroConfig(gyroscope, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGyroscopeContentV2")
public fun GyroscopeContentV2?.orDefault(): bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2 = this ?: GyroscopeContentV2.defaultInstance

private fun GyroscopeContentV2.protoMergeImpl(plus: pbandk.Message?): GyroscopeContentV2 = (plus as? GyroscopeContentV2)?.let {
    it.copy(
        physicalOrientation = physicalOrientation + plus.physicalOrientation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GyroscopeContentV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GyroscopeContentV2 {
    var fileUrl = ""
    var scale = 0.0F
    var physicalOrientation: pbandk.ListWithSize.Builder<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> fileUrl = _fieldValue as String
            2 -> scale = _fieldValue as Float
            3 -> physicalOrientation = (physicalOrientation ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2> }
        }
    }

    return GyroscopeContentV2(fileUrl, scale, pbandk.ListWithSize.Builder.fixed(physicalOrientation), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGyroscopeEntityV2")
public fun GyroscopeEntityV2?.orDefault(): bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2 = this ?: GyroscopeEntityV2.defaultInstance

private fun GyroscopeEntityV2.protoMergeImpl(plus: pbandk.Message?): GyroscopeEntityV2 = (plus as? GyroscopeEntityV2)?.let {
    it.copy(
        contents = contents + plus.contents,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GyroscopeEntityV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GyroscopeEntityV2 {
    var displayType = ""
    var contents: pbandk.ListWithSize.Builder<bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> displayType = _fieldValue as String
            2 -> contents = (contents ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dagw.component.avatar.v1.plugin.GyroscopeContentV2> }
        }
    }

    return GyroscopeEntityV2(displayType, pbandk.ListWithSize.Builder.fixed(contents), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForInteraction")
public fun Interaction?.orDefault(): bilibili.dagw.component.avatar.v1.plugin.Interaction = this ?: Interaction.defaultInstance

private fun Interaction.protoMergeImpl(plus: pbandk.Message?): Interaction = (plus as? Interaction)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Interaction.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Interaction {
    var nftId = ""
    var enabled = false
    var itype = ""
    var metadataUrl = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> nftId = _fieldValue as String
            2 -> enabled = _fieldValue as Boolean
            3 -> itype = _fieldValue as String
            4 -> metadataUrl = _fieldValue as String
        }
    }

    return Interaction(nftId, enabled, itype, metadataUrl, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLiveAnimeConfig")
public fun LiveAnimeConfig?.orDefault(): bilibili.dagw.component.avatar.v1.plugin.LiveAnimeConfig = this ?: LiveAnimeConfig.defaultInstance

private fun LiveAnimeConfig.protoMergeImpl(plus: pbandk.Message?): LiveAnimeConfig = (plus as? LiveAnimeConfig)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LiveAnimeConfig.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LiveAnimeConfig {
    var isLive = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isLive = _fieldValue as Boolean
        }
    }

    return LiveAnimeConfig(isLive, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLiveAnimeItem")
public fun LiveAnimeItem?.orDefault(): bilibili.dagw.component.avatar.v1.plugin.LiveAnimeItem = this ?: LiveAnimeItem.defaultInstance

private fun LiveAnimeItem.protoMergeImpl(plus: pbandk.Message?): LiveAnimeItem = (plus as? LiveAnimeItem)?.let {
    it.copy(
        color = color?.plus(plus.color) ?: plus.color,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LiveAnimeItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LiveAnimeItem {
    var color: bilibili.dagw.component.avatar.common.ColorConfig? = null
    var startRatio = 0.0
    var endRatio = 0.0
    var startStroke = 0.0
    var startOpacity = 0.0
    var phase = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> color = _fieldValue as bilibili.dagw.component.avatar.common.ColorConfig
            2 -> startRatio = _fieldValue as Double
            3 -> endRatio = _fieldValue as Double
            4 -> startStroke = _fieldValue as Double
            5 -> startOpacity = _fieldValue as Double
            6 -> phase = _fieldValue as Long
        }
    }

    return LiveAnimeItem(color, startRatio, endRatio, startStroke,
        startOpacity, phase, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNFTImageV2")
public fun NFTImageV2?.orDefault(): bilibili.dagw.component.avatar.v1.plugin.NFTImageV2 = this ?: NFTImageV2.defaultInstance

private fun NFTImageV2.protoMergeImpl(plus: pbandk.Message?): NFTImageV2 = (plus as? NFTImageV2)?.let {
    it.copy(
        gyroscope = gyroscope + plus.gyroscope,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NFTImageV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NFTImageV2 {
    var gyroscope: pbandk.ListWithSize.Builder<bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> gyroscope = (gyroscope ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dagw.component.avatar.v1.plugin.GyroscopeEntityV2> }
        }
    }

    return NFTImageV2(pbandk.ListWithSize.Builder.fixed(gyroscope), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPhysicalOrientationAnimation")
public fun PhysicalOrientationAnimation?.orDefault(): bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation = this ?: PhysicalOrientationAnimation.defaultInstance

private fun PhysicalOrientationAnimation.protoMergeImpl(plus: pbandk.Message?): PhysicalOrientationAnimation = (plus as? PhysicalOrientationAnimation)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PhysicalOrientationAnimation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PhysicalOrientationAnimation {
    var type = ""
    var bezier = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as String
            3 -> bezier = _fieldValue as String
        }
    }

    return PhysicalOrientationAnimation(type, bezier, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPhysicalOrientationV2")
public fun PhysicalOrientationV2?.orDefault(): bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationV2 = this ?: PhysicalOrientationV2.defaultInstance

private fun PhysicalOrientationV2.protoMergeImpl(plus: pbandk.Message?): PhysicalOrientationV2 = (plus as? PhysicalOrientationV2)?.let {
    it.copy(
        animations = animations + plus.animations,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PhysicalOrientationV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PhysicalOrientationV2 {
    var type = ""
    var animations: pbandk.ListWithSize.Builder<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as String
            3 -> animations = (animations ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dagw.component.avatar.v1.plugin.PhysicalOrientationAnimation> }
        }
    }

    return PhysicalOrientationV2(type, pbandk.ListWithSize.Builder.fixed(animations), unknownFields)
}
