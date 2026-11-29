@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.card.v1

@pbandk.Export
public data class Args(
    val type: Int = 0,
    val upId: Long = 0L,
    val upName: String = "",
    val rid: Int = 0,
    val rname: String = "",
    val tid: Long = 0L,
    val tname: String = "",
    val trackId: String = "",
    val state: String = "",
    val convergeType: Int = 0,
    val aid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.Args = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Args> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.Args> {
        public val defaultInstance: bilibili.app.card.v1.Args by lazy { bilibili.app.card.v1.Args() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.Args = bilibili.app.card.v1.Args.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Args> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.Args",
            messageClass = bilibili.app.card.v1.Args::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.card.v1.Args::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upId",
                        value = bilibili.app.card.v1.Args::upId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_name",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "upName",
                        value = bilibili.app.card.v1.Args::upName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rid",
                        value = bilibili.app.card.v1.Args::rid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rname",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rname",
                        value = bilibili.app.card.v1.Args::rname
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "tid",
                        value = bilibili.app.card.v1.Args::tid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tname",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tname",
                        value = bilibili.app.card.v1.Args::tname
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "track_id",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackId",
                        value = bilibili.app.card.v1.Args::trackId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "state",
                        value = bilibili.app.card.v1.Args::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "converge_type",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "convergeType",
                        value = bilibili.app.card.v1.Args::convergeType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.card.v1.Args::aid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Avatar(
    val cover: String = "",
    val text: String = "",
    val uri: String = "",
    val type: Int = 0,
    val event: String = "",
    val eventV2: String = "",
    val defalutCover: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.Avatar = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Avatar> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.Avatar> {
        public val defaultInstance: bilibili.app.card.v1.Avatar by lazy { bilibili.app.card.v1.Avatar() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.Avatar = bilibili.app.card.v1.Avatar.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Avatar> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.Avatar",
            messageClass = bilibili.app.card.v1.Avatar::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.card.v1.Avatar::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.card.v1.Avatar::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.card.v1.Avatar::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.card.v1.Avatar::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "event",
                        value = bilibili.app.card.v1.Avatar::event
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event_v2",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "eventV2",
                        value = bilibili.app.card.v1.Avatar::eventV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "defalut_cover",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "defalutCover",
                        value = bilibili.app.card.v1.Avatar::defalutCover
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Base(
    val cardType: String = "",
    val cardGoto: String = "",
    val goto: String = "",
    val param: String = "",
    val cover: String = "",
    val title: String = "",
    val uri: String = "",
    val threePoint: bilibili.app.card.v1.ThreePoint? = null,
    val args: bilibili.app.card.v1.Args? = null,
    val playerArgs: bilibili.app.card.v1.PlayerArgs? = null,
    val idx: Long = 0L,
    val mask: bilibili.app.card.v1.Mask? = null,
    val fromType: String = "",
    val threePointV2: List<bilibili.app.card.v1.ThreePointV2> = emptyList(),
    val threePointV3: List<bilibili.app.card.v1.ThreePointV3> = emptyList(),
    val descButton: bilibili.app.card.v1.Button? = null,
    val threePointV4: bilibili.app.card.v1.ThreePointV4? = null,
    val upArgs: bilibili.app.card.v1.UpArgs? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.Base = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Base> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.Base> {
        public val defaultInstance: bilibili.app.card.v1.Base by lazy { bilibili.app.card.v1.Base() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.Base = bilibili.app.card.v1.Base.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Base> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.Base",
            messageClass = bilibili.app.card.v1.Base::class,
            messageCompanion = this,
            fields = buildList(18) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardType",
                        value = bilibili.app.card.v1.Base::cardType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_goto",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardGoto",
                        value = bilibili.app.card.v1.Base::cardGoto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goto",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "goto",
                        value = bilibili.app.card.v1.Base::goto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.app.card.v1.Base::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.card.v1.Base::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.card.v1.Base::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.card.v1.Base::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "three_point",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ThreePoint.Companion),
                        jsonName = "threePoint",
                        value = bilibili.app.card.v1.Base::threePoint
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "args",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Args.Companion),
                        jsonName = "args",
                        value = bilibili.app.card.v1.Base::args
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "player_args",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.PlayerArgs.Companion),
                        jsonName = "playerArgs",
                        value = bilibili.app.card.v1.Base::playerArgs
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "idx",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "idx",
                        value = bilibili.app.card.v1.Base::idx
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mask",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Mask.Companion),
                        jsonName = "mask",
                        value = bilibili.app.card.v1.Base::mask
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_type",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromType",
                        value = bilibili.app.card.v1.Base::fromType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "three_point_v2",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.ThreePointV2>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ThreePointV2.Companion)),
                        jsonName = "threePointV2",
                        value = bilibili.app.card.v1.Base::threePointV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "three_point_v3",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.ThreePointV3>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ThreePointV3.Companion)),
                        jsonName = "threePointV3",
                        value = bilibili.app.card.v1.Base::threePointV3
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_button",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Button.Companion),
                        jsonName = "descButton",
                        value = bilibili.app.card.v1.Base::descButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "three_point_v4",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ThreePointV4.Companion),
                        jsonName = "threePointV4",
                        value = bilibili.app.card.v1.Base::threePointV4
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_args",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.UpArgs.Companion),
                        jsonName = "upArgs",
                        value = bilibili.app.card.v1.Base::upArgs
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Button(
    val text: String = "",
    val param: String = "",
    val uri: String = "",
    val event: String = "",
    val selected: Int = 0,
    val type: Int = 0,
    val eventV2: String = "",
    val relation: bilibili.app.card.v1.Relation? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.Button = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Button> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.Button> {
        public val defaultInstance: bilibili.app.card.v1.Button by lazy { bilibili.app.card.v1.Button() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.Button = bilibili.app.card.v1.Button.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Button> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.Button",
            messageClass = bilibili.app.card.v1.Button::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.card.v1.Button::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "param",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "param",
                        value = bilibili.app.card.v1.Button::param
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.card.v1.Button::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "event",
                        value = bilibili.app.card.v1.Button::event
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "selected",
                        value = bilibili.app.card.v1.Button::selected
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.card.v1.Button::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event_v2",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "eventV2",
                        value = bilibili.app.card.v1.Button::eventV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "relation",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Relation.Companion),
                        jsonName = "relation",
                        value = bilibili.app.card.v1.Button::relation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DislikeReason(
    val id: Long = 0L,
    val name: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.DislikeReason = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.DislikeReason> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.DislikeReason> {
        public val defaultInstance: bilibili.app.card.v1.DislikeReason by lazy { bilibili.app.card.v1.DislikeReason() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.DislikeReason = bilibili.app.card.v1.DislikeReason.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.DislikeReason> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.DislikeReason",
            messageClass = bilibili.app.card.v1.DislikeReason::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.card.v1.DislikeReason::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.card.v1.DislikeReason::name
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LikeButton(
    val aid: Long = 0L,
    val count: Int = 0,
    val showCount: Boolean = false,
    val event: String = "",
    val selected: Int = 0,
    val eventV2: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.LikeButton = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.LikeButton> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.LikeButton> {
        public val defaultInstance: bilibili.app.card.v1.LikeButton by lazy { bilibili.app.card.v1.LikeButton() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.LikeButton = bilibili.app.card.v1.LikeButton.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.LikeButton> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.LikeButton",
            messageClass = bilibili.app.card.v1.LikeButton::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "Aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "Aid",
                        value = bilibili.app.card.v1.LikeButton::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "count",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "count",
                        value = bilibili.app.card.v1.LikeButton::count
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_count",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "showCount",
                        value = bilibili.app.card.v1.LikeButton::showCount
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "event",
                        value = bilibili.app.card.v1.LikeButton::event
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "selected",
                        value = bilibili.app.card.v1.LikeButton::selected
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event_v2",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "eventV2",
                        value = bilibili.app.card.v1.LikeButton::eventV2
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Mask(
    val avatar: bilibili.app.card.v1.Avatar? = null,
    val button: bilibili.app.card.v1.Button? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.Mask = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Mask> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.Mask> {
        public val defaultInstance: bilibili.app.card.v1.Mask by lazy { bilibili.app.card.v1.Mask() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.Mask = bilibili.app.card.v1.Mask.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Mask> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.Mask",
            messageClass = bilibili.app.card.v1.Mask::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Avatar.Companion),
                        jsonName = "avatar",
                        value = bilibili.app.card.v1.Mask::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Button.Companion),
                        jsonName = "button",
                        value = bilibili.app.card.v1.Mask::button
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerArgs(
    val isLive: Int = 0,
    val aid: Long = 0L,
    val cid: Long = 0L,
    val subType: Int = 0,
    val roomId: Long = 0L,
    val epId: Long = 0L,
    val isPreview: Int = 0,
    val type: String = "",
    val duration: Long = 0L,
    val seasonId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.PlayerArgs = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.PlayerArgs> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.PlayerArgs> {
        public val defaultInstance: bilibili.app.card.v1.PlayerArgs by lazy { bilibili.app.card.v1.PlayerArgs() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.PlayerArgs = bilibili.app.card.v1.PlayerArgs.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.PlayerArgs> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.PlayerArgs",
            messageClass = bilibili.app.card.v1.PlayerArgs::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_live",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isLive",
                        value = bilibili.app.card.v1.PlayerArgs::isLive
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.card.v1.PlayerArgs::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.card.v1.PlayerArgs::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "subType",
                        value = bilibili.app.card.v1.PlayerArgs::subType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "room_id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "roomId",
                        value = bilibili.app.card.v1.PlayerArgs::roomId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ep_id",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epId",
                        value = bilibili.app.card.v1.PlayerArgs::epId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_preview",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isPreview",
                        value = bilibili.app.card.v1.PlayerArgs::isPreview
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.app.card.v1.PlayerArgs::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "duration",
                        value = bilibili.app.card.v1.PlayerArgs::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "season_id",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "seasonId",
                        value = bilibili.app.card.v1.PlayerArgs::seasonId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReasonStyle(
    val text: String = "",
    val textColor: String = "",
    val bgColor: String = "",
    val borderColor: String = "",
    val iconUrl: String = "",
    val textColorNight: String = "",
    val bgColorNight: String = "",
    val borderColorNight: String = "",
    val iconNightUrl: String = "",
    val bgStyle: Int = 0,
    val uri: String = "",
    val iconBgUrl: String = "",
    val event: String = "",
    val eventV2: String = "",
    val rightIconType: Int = 0,
    val leftIconType: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.ReasonStyle = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ReasonStyle> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.ReasonStyle> {
        public val defaultInstance: bilibili.app.card.v1.ReasonStyle by lazy { bilibili.app.card.v1.ReasonStyle() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.ReasonStyle = bilibili.app.card.v1.ReasonStyle.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ReasonStyle> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.ReasonStyle",
            messageClass = bilibili.app.card.v1.ReasonStyle::class,
            messageCompanion = this,
            fields = buildList(16) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "text",
                        value = bilibili.app.card.v1.ReasonStyle::text
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColor",
                        value = bilibili.app.card.v1.ReasonStyle::textColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColor",
                        value = bilibili.app.card.v1.ReasonStyle::bgColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColor",
                        value = bilibili.app.card.v1.ReasonStyle::borderColor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_url",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconUrl",
                        value = bilibili.app.card.v1.ReasonStyle::iconUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "text_color_night",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "textColorNight",
                        value = bilibili.app.card.v1.ReasonStyle::textColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_color_night",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bgColorNight",
                        value = bilibili.app.card.v1.ReasonStyle::bgColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "border_color_night",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "borderColorNight",
                        value = bilibili.app.card.v1.ReasonStyle::borderColorNight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_night_url",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconNightUrl",
                        value = bilibili.app.card.v1.ReasonStyle::iconNightUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bg_style",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "bgStyle",
                        value = bilibili.app.card.v1.ReasonStyle::bgStyle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.card.v1.ReasonStyle::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_bg_url",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconBgUrl",
                        value = bilibili.app.card.v1.ReasonStyle::iconBgUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "event",
                        value = bilibili.app.card.v1.ReasonStyle::event
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "event_v2",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "eventV2",
                        value = bilibili.app.card.v1.ReasonStyle::eventV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "right_icon_type",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "rightIconType",
                        value = bilibili.app.card.v1.ReasonStyle::rightIconType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "left_icon_type",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "leftIconType",
                        value = bilibili.app.card.v1.ReasonStyle::leftIconType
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
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.Relation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Relation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.Relation> {
        public val defaultInstance: bilibili.app.card.v1.Relation by lazy { bilibili.app.card.v1.Relation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.Relation = bilibili.app.card.v1.Relation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Relation> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.Relation",
            messageClass = bilibili.app.card.v1.Relation::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "status",
                        value = bilibili.app.card.v1.Relation::status
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_follow",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isFollow",
                        value = bilibili.app.card.v1.Relation::isFollow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_followed",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isFollowed",
                        value = bilibili.app.card.v1.Relation::isFollowed
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SharePlane(
    val title: String = "",
    val shareSubtitle: String = "",
    val desc: String = "",
    val cover: String = "",
    val aid: Long = 0L,
    val bvid: String = "",
    val shareTo: Map<String, Boolean> = emptyMap(),
    val author: String = "",
    val authorId: Long = 0L,
    val shortLink: String = "",
    val playNumber: String = "",
    val firstCid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.SharePlane = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SharePlane> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.SharePlane> {
        public val defaultInstance: bilibili.app.card.v1.SharePlane by lazy { bilibili.app.card.v1.SharePlane() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.SharePlane = bilibili.app.card.v1.SharePlane.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SharePlane> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.SharePlane",
            messageClass = bilibili.app.card.v1.SharePlane::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.card.v1.SharePlane::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_subtitle",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shareSubtitle",
                        value = bilibili.app.card.v1.SharePlane::shareSubtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.card.v1.SharePlane::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cover",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cover",
                        value = bilibili.app.card.v1.SharePlane::cover
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.card.v1.SharePlane::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.card.v1.SharePlane::bvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_to",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Map<String, Boolean>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.Bool()),
                        jsonName = "shareTo",
                        value = bilibili.app.card.v1.SharePlane::shareTo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "author",
                        value = bilibili.app.card.v1.SharePlane::author
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "author_id",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "authorId",
                        value = bilibili.app.card.v1.SharePlane::authorId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "short_link",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "shortLink",
                        value = bilibili.app.card.v1.SharePlane::shortLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_number",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playNumber",
                        value = bilibili.app.card.v1.SharePlane::playNumber
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "first_cid",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "firstCid",
                        value = bilibili.app.card.v1.SharePlane::firstCid
                    )
                )
            }
        )
    }

    public data class ShareToEntry(
        override val key: String = "",
        override val value: Boolean = false,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, Boolean> {
        override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.SharePlane.ShareToEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SharePlane.ShareToEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.app.card.v1.SharePlane.ShareToEntry> {
            public val defaultInstance: bilibili.app.card.v1.SharePlane.ShareToEntry by lazy { bilibili.app.card.v1.SharePlane.ShareToEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.SharePlane.ShareToEntry = bilibili.app.card.v1.SharePlane.ShareToEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.SharePlane.ShareToEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.app.card.v1.SharePlane.ShareToEntry",
                messageClass = bilibili.app.card.v1.SharePlane.ShareToEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.app.card.v1.SharePlane.ShareToEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                            jsonName = "value",
                            value = bilibili.app.card.v1.SharePlane.ShareToEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class ThreePoint(
    val dislikeReasons: List<bilibili.app.card.v1.DislikeReason> = emptyList(),
    val feedbacks: List<bilibili.app.card.v1.DislikeReason> = emptyList(),
    val watchLater: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.ThreePoint = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreePoint> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.ThreePoint> {
        public val defaultInstance: bilibili.app.card.v1.ThreePoint by lazy { bilibili.app.card.v1.ThreePoint() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.ThreePoint = bilibili.app.card.v1.ThreePoint.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreePoint> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.ThreePoint",
            messageClass = bilibili.app.card.v1.ThreePoint::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dislike_reasons",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.DislikeReason>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.DislikeReason.Companion)),
                        jsonName = "dislikeReasons",
                        value = bilibili.app.card.v1.ThreePoint::dislikeReasons
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "feedbacks",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.DislikeReason>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.DislikeReason.Companion)),
                        jsonName = "feedbacks",
                        value = bilibili.app.card.v1.ThreePoint::feedbacks
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "watch_later",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "watchLater",
                        value = bilibili.app.card.v1.ThreePoint::watchLater
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointV2(
    val title: String = "",
    val subtitle: String = "",
    val reasons: List<bilibili.app.card.v1.DislikeReason> = emptyList(),
    val type: String = "",
    val id: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.ThreePointV2 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreePointV2> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.ThreePointV2> {
        public val defaultInstance: bilibili.app.card.v1.ThreePointV2 by lazy { bilibili.app.card.v1.ThreePointV2() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.ThreePointV2 = bilibili.app.card.v1.ThreePointV2.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreePointV2> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.ThreePointV2",
            messageClass = bilibili.app.card.v1.ThreePointV2::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.card.v1.ThreePointV2::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.app.card.v1.ThreePointV2::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reasons",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.DislikeReason>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.DislikeReason.Companion)),
                        jsonName = "reasons",
                        value = bilibili.app.card.v1.ThreePointV2::reasons
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.app.card.v1.ThreePointV2::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.card.v1.ThreePointV2::id
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointV3(
    val title: String = "",
    val selectedTitle: String = "",
    val subtitle: String = "",
    val reasons: List<bilibili.app.card.v1.DislikeReason> = emptyList(),
    val type: String = "",
    val id: Long = 0L,
    val selected: Int = 0,
    val icon: String = "",
    val selectedIcon: String = "",
    val url: String = "",
    val defaultId: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.ThreePointV3 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreePointV3> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.ThreePointV3> {
        public val defaultInstance: bilibili.app.card.v1.ThreePointV3 by lazy { bilibili.app.card.v1.ThreePointV3() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.ThreePointV3 = bilibili.app.card.v1.ThreePointV3.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreePointV3> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.ThreePointV3",
            messageClass = bilibili.app.card.v1.ThreePointV3::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.card.v1.ThreePointV3::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected_title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "selectedTitle",
                        value = bilibili.app.card.v1.ThreePointV3::selectedTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "subtitle",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subtitle",
                        value = bilibili.app.card.v1.ThreePointV3::subtitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reasons",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.card.v1.DislikeReason>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.DislikeReason.Companion)),
                        jsonName = "reasons",
                        value = bilibili.app.card.v1.ThreePointV3::reasons
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.app.card.v1.ThreePointV3::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.card.v1.ThreePointV3::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "selected",
                        value = bilibili.app.card.v1.ThreePointV3::selected
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.app.card.v1.ThreePointV3::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected_icon",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "selectedIcon",
                        value = bilibili.app.card.v1.ThreePointV3::selectedIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "url",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "url",
                        value = bilibili.app.card.v1.ThreePointV3::url
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "default_id",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "defaultId",
                        value = bilibili.app.card.v1.ThreePointV3::defaultId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ThreePointV4(
    val sharePlane: bilibili.app.card.v1.SharePlane? = null,
    val watchLater: bilibili.app.card.v1.WatchLater? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.ThreePointV4 = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreePointV4> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.ThreePointV4> {
        public val defaultInstance: bilibili.app.card.v1.ThreePointV4 by lazy { bilibili.app.card.v1.ThreePointV4() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.ThreePointV4 = bilibili.app.card.v1.ThreePointV4.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.ThreePointV4> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.ThreePointV4",
            messageClass = bilibili.app.card.v1.ThreePointV4::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_plane",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.SharePlane.Companion),
                        jsonName = "sharePlane",
                        value = bilibili.app.card.v1.ThreePointV4::sharePlane
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "watch_later",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.WatchLater.Companion),
                        jsonName = "watchLater",
                        value = bilibili.app.card.v1.ThreePointV4::watchLater
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class Up(
    val id: Long = 0L,
    val name: String = "",
    val desc: String = "",
    val avatar: bilibili.app.card.v1.Avatar? = null,
    val officialIcon: Int = 0,
    val descButton: bilibili.app.card.v1.Button? = null,
    val cooperation: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.Up = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Up> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.Up> {
        public val defaultInstance: bilibili.app.card.v1.Up by lazy { bilibili.app.card.v1.Up() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.Up = bilibili.app.card.v1.Up.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Up> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.Up",
            messageClass = bilibili.app.card.v1.Up::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.app.card.v1.Up::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.app.card.v1.Up::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.app.card.v1.Up::desc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "avatar",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Avatar.Companion),
                        jsonName = "avatar",
                        value = bilibili.app.card.v1.Up::avatar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "official_icon",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "officialIcon",
                        value = bilibili.app.card.v1.Up::officialIcon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_button",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.Button.Companion),
                        jsonName = "descButton",
                        value = bilibili.app.card.v1.Up::descButton
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cooperation",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cooperation",
                        value = bilibili.app.card.v1.Up::cooperation
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpArgs(
    val upId: Long = 0L,
    val upName: String = "",
    val upFace: String = "",
    val selected: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.UpArgs = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.UpArgs> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.UpArgs> {
        public val defaultInstance: bilibili.app.card.v1.UpArgs by lazy { bilibili.app.card.v1.UpArgs() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.UpArgs = bilibili.app.card.v1.UpArgs.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.UpArgs> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.UpArgs",
            messageClass = bilibili.app.card.v1.UpArgs::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "upId",
                        value = bilibili.app.card.v1.UpArgs::upId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "upName",
                        value = bilibili.app.card.v1.UpArgs::upName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_face",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "upFace",
                        value = bilibili.app.card.v1.UpArgs::upFace
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "selected",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "selected",
                        value = bilibili.app.card.v1.UpArgs::selected
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WatchLater(
    val aid: Long = 0L,
    val bvid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.WatchLater = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.WatchLater> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.WatchLater> {
        public val defaultInstance: bilibili.app.card.v1.WatchLater by lazy { bilibili.app.card.v1.WatchLater() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.WatchLater = bilibili.app.card.v1.WatchLater.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.WatchLater> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.WatchLater",
            messageClass = bilibili.app.card.v1.WatchLater::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.card.v1.WatchLater::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bvid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bvid",
                        value = bilibili.app.card.v1.WatchLater::bvid
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForArgs")
public fun Args?.orDefault(): bilibili.app.card.v1.Args = this ?: Args.defaultInstance

private fun Args.protoMergeImpl(plus: pbandk.Message?): Args = (plus as? Args)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Args.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Args {
    var type = 0
    var upId = 0L
    var upName = ""
    var rid = 0
    var rname = ""
    var tid = 0L
    var tname = ""
    var trackId = ""
    var state = ""
    var convergeType = 0
    var aid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as Int
            2 -> upId = _fieldValue as Long
            3 -> upName = _fieldValue as String
            4 -> rid = _fieldValue as Int
            5 -> rname = _fieldValue as String
            6 -> tid = _fieldValue as Long
            7 -> tname = _fieldValue as String
            8 -> trackId = _fieldValue as String
            9 -> state = _fieldValue as String
            10 -> convergeType = _fieldValue as Int
            11 -> aid = _fieldValue as Long
        }
    }

    return Args(type, upId, upName, rid,
        rname, tid, tname, trackId,
        state, convergeType, aid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAvatar")
public fun Avatar?.orDefault(): bilibili.app.card.v1.Avatar = this ?: Avatar.defaultInstance

private fun Avatar.protoMergeImpl(plus: pbandk.Message?): Avatar = (plus as? Avatar)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Avatar.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Avatar {
    var cover = ""
    var text = ""
    var uri = ""
    var type = 0
    var event = ""
    var eventV2 = ""
    var defalutCover = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cover = _fieldValue as String
            2 -> text = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> type = _fieldValue as Int
            5 -> event = _fieldValue as String
            6 -> eventV2 = _fieldValue as String
            7 -> defalutCover = _fieldValue as Int
        }
    }

    return Avatar(cover, text, uri, type,
        event, eventV2, defalutCover, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForBase")
public fun Base?.orDefault(): bilibili.app.card.v1.Base = this ?: Base.defaultInstance

private fun Base.protoMergeImpl(plus: pbandk.Message?): Base = (plus as? Base)?.let {
    it.copy(
        threePoint = threePoint?.plus(plus.threePoint) ?: plus.threePoint,
        args = args?.plus(plus.args) ?: plus.args,
        playerArgs = playerArgs?.plus(plus.playerArgs) ?: plus.playerArgs,
        mask = mask?.plus(plus.mask) ?: plus.mask,
        threePointV2 = threePointV2 + plus.threePointV2,
        threePointV3 = threePointV3 + plus.threePointV3,
        descButton = descButton?.plus(plus.descButton) ?: plus.descButton,
        threePointV4 = threePointV4?.plus(plus.threePointV4) ?: plus.threePointV4,
        upArgs = upArgs?.plus(plus.upArgs) ?: plus.upArgs,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Base.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Base {
    var cardType = ""
    var cardGoto = ""
    var goto = ""
    var param = ""
    var cover = ""
    var title = ""
    var uri = ""
    var threePoint: bilibili.app.card.v1.ThreePoint? = null
    var args: bilibili.app.card.v1.Args? = null
    var playerArgs: bilibili.app.card.v1.PlayerArgs? = null
    var idx = 0L
    var mask: bilibili.app.card.v1.Mask? = null
    var fromType = ""
    var threePointV2: pbandk.ListWithSize.Builder<bilibili.app.card.v1.ThreePointV2>? = null
    var threePointV3: pbandk.ListWithSize.Builder<bilibili.app.card.v1.ThreePointV3>? = null
    var descButton: bilibili.app.card.v1.Button? = null
    var threePointV4: bilibili.app.card.v1.ThreePointV4? = null
    var upArgs: bilibili.app.card.v1.UpArgs? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> cardType = _fieldValue as String
            2 -> cardGoto = _fieldValue as String
            3 -> goto = _fieldValue as String
            4 -> param = _fieldValue as String
            5 -> cover = _fieldValue as String
            6 -> title = _fieldValue as String
            7 -> uri = _fieldValue as String
            8 -> threePoint = _fieldValue as bilibili.app.card.v1.ThreePoint
            9 -> args = _fieldValue as bilibili.app.card.v1.Args
            10 -> playerArgs = _fieldValue as bilibili.app.card.v1.PlayerArgs
            11 -> idx = _fieldValue as Long
            13 -> mask = _fieldValue as bilibili.app.card.v1.Mask
            14 -> fromType = _fieldValue as String
            15 -> threePointV2 = (threePointV2 ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.ThreePointV2> }
            16 -> threePointV3 = (threePointV3 ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.ThreePointV3> }
            17 -> descButton = _fieldValue as bilibili.app.card.v1.Button
            18 -> threePointV4 = _fieldValue as bilibili.app.card.v1.ThreePointV4
            19 -> upArgs = _fieldValue as bilibili.app.card.v1.UpArgs
        }
    }

    return Base(cardType, cardGoto, goto, param,
        cover, title, uri, threePoint,
        args, playerArgs, idx, mask,
        fromType, pbandk.ListWithSize.Builder.fixed(threePointV2), pbandk.ListWithSize.Builder.fixed(threePointV3), descButton,
        threePointV4, upArgs, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForButton")
public fun Button?.orDefault(): bilibili.app.card.v1.Button = this ?: Button.defaultInstance

private fun Button.protoMergeImpl(plus: pbandk.Message?): Button = (plus as? Button)?.let {
    it.copy(
        relation = relation?.plus(plus.relation) ?: plus.relation,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Button.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Button {
    var text = ""
    var param = ""
    var uri = ""
    var event = ""
    var selected = 0
    var type = 0
    var eventV2 = ""
    var relation: bilibili.app.card.v1.Relation? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> param = _fieldValue as String
            3 -> uri = _fieldValue as String
            4 -> event = _fieldValue as String
            5 -> selected = _fieldValue as Int
            6 -> type = _fieldValue as Int
            7 -> eventV2 = _fieldValue as String
            8 -> relation = _fieldValue as bilibili.app.card.v1.Relation
        }
    }

    return Button(text, param, uri, event,
        selected, type, eventV2, relation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDislikeReason")
public fun DislikeReason?.orDefault(): bilibili.app.card.v1.DislikeReason = this ?: DislikeReason.defaultInstance

private fun DislikeReason.protoMergeImpl(plus: pbandk.Message?): DislikeReason = (plus as? DislikeReason)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DislikeReason.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DislikeReason {
    var id = 0L
    var name = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> name = _fieldValue as String
        }
    }

    return DislikeReason(id, name, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLikeButton")
public fun LikeButton?.orDefault(): bilibili.app.card.v1.LikeButton = this ?: LikeButton.defaultInstance

private fun LikeButton.protoMergeImpl(plus: pbandk.Message?): LikeButton = (plus as? LikeButton)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LikeButton.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LikeButton {
    var aid = 0L
    var count = 0
    var showCount = false
    var event = ""
    var selected = 0
    var eventV2 = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> count = _fieldValue as Int
            3 -> showCount = _fieldValue as Boolean
            4 -> event = _fieldValue as String
            5 -> selected = _fieldValue as Int
            6 -> eventV2 = _fieldValue as String
        }
    }

    return LikeButton(aid, count, showCount, event,
        selected, eventV2, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForMask")
public fun Mask?.orDefault(): bilibili.app.card.v1.Mask = this ?: Mask.defaultInstance

private fun Mask.protoMergeImpl(plus: pbandk.Message?): Mask = (plus as? Mask)?.let {
    it.copy(
        avatar = avatar?.plus(plus.avatar) ?: plus.avatar,
        button = button?.plus(plus.button) ?: plus.button,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Mask.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Mask {
    var avatar: bilibili.app.card.v1.Avatar? = null
    var button: bilibili.app.card.v1.Button? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> avatar = _fieldValue as bilibili.app.card.v1.Avatar
            2 -> button = _fieldValue as bilibili.app.card.v1.Button
        }
    }

    return Mask(avatar, button, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerArgs")
public fun PlayerArgs?.orDefault(): bilibili.app.card.v1.PlayerArgs = this ?: PlayerArgs.defaultInstance

private fun PlayerArgs.protoMergeImpl(plus: pbandk.Message?): PlayerArgs = (plus as? PlayerArgs)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerArgs.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerArgs {
    var isLive = 0
    var aid = 0L
    var cid = 0L
    var subType = 0
    var roomId = 0L
    var epId = 0L
    var isPreview = 0
    var type = ""
    var duration = 0L
    var seasonId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isLive = _fieldValue as Int
            2 -> aid = _fieldValue as Long
            3 -> cid = _fieldValue as Long
            4 -> subType = _fieldValue as Int
            5 -> roomId = _fieldValue as Long
            7 -> epId = _fieldValue as Long
            8 -> isPreview = _fieldValue as Int
            9 -> type = _fieldValue as String
            10 -> duration = _fieldValue as Long
            11 -> seasonId = _fieldValue as Long
        }
    }

    return PlayerArgs(isLive, aid, cid, subType,
        roomId, epId, isPreview, type,
        duration, seasonId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReasonStyle")
public fun ReasonStyle?.orDefault(): bilibili.app.card.v1.ReasonStyle = this ?: ReasonStyle.defaultInstance

private fun ReasonStyle.protoMergeImpl(plus: pbandk.Message?): ReasonStyle = (plus as? ReasonStyle)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReasonStyle.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReasonStyle {
    var text = ""
    var textColor = ""
    var bgColor = ""
    var borderColor = ""
    var iconUrl = ""
    var textColorNight = ""
    var bgColorNight = ""
    var borderColorNight = ""
    var iconNightUrl = ""
    var bgStyle = 0
    var uri = ""
    var iconBgUrl = ""
    var event = ""
    var eventV2 = ""
    var rightIconType = 0
    var leftIconType = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> text = _fieldValue as String
            2 -> textColor = _fieldValue as String
            3 -> bgColor = _fieldValue as String
            4 -> borderColor = _fieldValue as String
            5 -> iconUrl = _fieldValue as String
            6 -> textColorNight = _fieldValue as String
            7 -> bgColorNight = _fieldValue as String
            8 -> borderColorNight = _fieldValue as String
            9 -> iconNightUrl = _fieldValue as String
            10 -> bgStyle = _fieldValue as Int
            11 -> uri = _fieldValue as String
            12 -> iconBgUrl = _fieldValue as String
            13 -> event = _fieldValue as String
            14 -> eventV2 = _fieldValue as String
            15 -> rightIconType = _fieldValue as Int
            16 -> leftIconType = _fieldValue as String
        }
    }

    return ReasonStyle(text, textColor, bgColor, borderColor,
        iconUrl, textColorNight, bgColorNight, borderColorNight,
        iconNightUrl, bgStyle, uri, iconBgUrl,
        event, eventV2, rightIconType, leftIconType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRelation")
public fun Relation?.orDefault(): bilibili.app.card.v1.Relation = this ?: Relation.defaultInstance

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
@pbandk.JsName("orDefaultForSharePlane")
public fun SharePlane?.orDefault(): bilibili.app.card.v1.SharePlane = this ?: SharePlane.defaultInstance

private fun SharePlane.protoMergeImpl(plus: pbandk.Message?): SharePlane = (plus as? SharePlane)?.let {
    it.copy(
        shareTo = shareTo + plus.shareTo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SharePlane.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SharePlane {
    var title = ""
    var shareSubtitle = ""
    var desc = ""
    var cover = ""
    var aid = 0L
    var bvid = ""
    var shareTo: pbandk.MessageMap.Builder<String, Boolean>? = null
    var author = ""
    var authorId = 0L
    var shortLink = ""
    var playNumber = ""
    var firstCid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> shareSubtitle = _fieldValue as String
            3 -> desc = _fieldValue as String
            4 -> cover = _fieldValue as String
            5 -> aid = _fieldValue as Long
            6 -> bvid = _fieldValue as String
            7 -> shareTo = (shareTo ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, Boolean>> }
            8 -> author = _fieldValue as String
            9 -> authorId = _fieldValue as Long
            10 -> shortLink = _fieldValue as String
            11 -> playNumber = _fieldValue as String
            12 -> firstCid = _fieldValue as Long
        }
    }

    return SharePlane(title, shareSubtitle, desc, cover,
        aid, bvid, pbandk.MessageMap.Builder.fixed(shareTo), author,
        authorId, shortLink, playNumber, firstCid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSharePlaneShareToEntry")
public fun SharePlane.ShareToEntry?.orDefault(): bilibili.app.card.v1.SharePlane.ShareToEntry = this ?: SharePlane.ShareToEntry.defaultInstance

private fun SharePlane.ShareToEntry.protoMergeImpl(plus: pbandk.Message?): SharePlane.ShareToEntry = (plus as? SharePlane.ShareToEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SharePlane.ShareToEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SharePlane.ShareToEntry {
    var key = ""
    var value = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as Boolean
        }
    }

    return SharePlane.ShareToEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePoint")
public fun ThreePoint?.orDefault(): bilibili.app.card.v1.ThreePoint = this ?: ThreePoint.defaultInstance

private fun ThreePoint.protoMergeImpl(plus: pbandk.Message?): ThreePoint = (plus as? ThreePoint)?.let {
    it.copy(
        dislikeReasons = dislikeReasons + plus.dislikeReasons,
        feedbacks = feedbacks + plus.feedbacks,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePoint.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePoint {
    var dislikeReasons: pbandk.ListWithSize.Builder<bilibili.app.card.v1.DislikeReason>? = null
    var feedbacks: pbandk.ListWithSize.Builder<bilibili.app.card.v1.DislikeReason>? = null
    var watchLater = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dislikeReasons = (dislikeReasons ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.DislikeReason> }
            2 -> feedbacks = (feedbacks ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.DislikeReason> }
            3 -> watchLater = _fieldValue as Int
        }
    }

    return ThreePoint(pbandk.ListWithSize.Builder.fixed(dislikeReasons), pbandk.ListWithSize.Builder.fixed(feedbacks), watchLater, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointV2")
public fun ThreePointV2?.orDefault(): bilibili.app.card.v1.ThreePointV2 = this ?: ThreePointV2.defaultInstance

private fun ThreePointV2.protoMergeImpl(plus: pbandk.Message?): ThreePointV2 = (plus as? ThreePointV2)?.let {
    it.copy(
        reasons = reasons + plus.reasons,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointV2.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointV2 {
    var title = ""
    var subtitle = ""
    var reasons: pbandk.ListWithSize.Builder<bilibili.app.card.v1.DislikeReason>? = null
    var type = ""
    var id = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> subtitle = _fieldValue as String
            3 -> reasons = (reasons ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.DislikeReason> }
            4 -> type = _fieldValue as String
            5 -> id = _fieldValue as Long
        }
    }

    return ThreePointV2(title, subtitle, pbandk.ListWithSize.Builder.fixed(reasons), type,
        id, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointV3")
public fun ThreePointV3?.orDefault(): bilibili.app.card.v1.ThreePointV3 = this ?: ThreePointV3.defaultInstance

private fun ThreePointV3.protoMergeImpl(plus: pbandk.Message?): ThreePointV3 = (plus as? ThreePointV3)?.let {
    it.copy(
        reasons = reasons + plus.reasons,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointV3.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointV3 {
    var title = ""
    var selectedTitle = ""
    var subtitle = ""
    var reasons: pbandk.ListWithSize.Builder<bilibili.app.card.v1.DislikeReason>? = null
    var type = ""
    var id = 0L
    var selected = 0
    var icon = ""
    var selectedIcon = ""
    var url = ""
    var defaultId = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> selectedTitle = _fieldValue as String
            3 -> subtitle = _fieldValue as String
            4 -> reasons = (reasons ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.card.v1.DislikeReason> }
            5 -> type = _fieldValue as String
            6 -> id = _fieldValue as Long
            7 -> selected = _fieldValue as Int
            8 -> icon = _fieldValue as String
            9 -> selectedIcon = _fieldValue as String
            10 -> url = _fieldValue as String
            11 -> defaultId = _fieldValue as Int
        }
    }

    return ThreePointV3(title, selectedTitle, subtitle, pbandk.ListWithSize.Builder.fixed(reasons),
        type, id, selected, icon,
        selectedIcon, url, defaultId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForThreePointV4")
public fun ThreePointV4?.orDefault(): bilibili.app.card.v1.ThreePointV4 = this ?: ThreePointV4.defaultInstance

private fun ThreePointV4.protoMergeImpl(plus: pbandk.Message?): ThreePointV4 = (plus as? ThreePointV4)?.let {
    it.copy(
        sharePlane = sharePlane?.plus(plus.sharePlane) ?: plus.sharePlane,
        watchLater = watchLater?.plus(plus.watchLater) ?: plus.watchLater,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ThreePointV4.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ThreePointV4 {
    var sharePlane: bilibili.app.card.v1.SharePlane? = null
    var watchLater: bilibili.app.card.v1.WatchLater? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sharePlane = _fieldValue as bilibili.app.card.v1.SharePlane
            2 -> watchLater = _fieldValue as bilibili.app.card.v1.WatchLater
        }
    }

    return ThreePointV4(sharePlane, watchLater, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUp")
public fun Up?.orDefault(): bilibili.app.card.v1.Up = this ?: Up.defaultInstance

private fun Up.protoMergeImpl(plus: pbandk.Message?): Up = (plus as? Up)?.let {
    it.copy(
        avatar = avatar?.plus(plus.avatar) ?: plus.avatar,
        descButton = descButton?.plus(plus.descButton) ?: plus.descButton,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Up.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Up {
    var id = 0L
    var name = ""
    var desc = ""
    var avatar: bilibili.app.card.v1.Avatar? = null
    var officialIcon = 0
    var descButton: bilibili.app.card.v1.Button? = null
    var cooperation = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> desc = _fieldValue as String
            4 -> avatar = _fieldValue as bilibili.app.card.v1.Avatar
            5 -> officialIcon = _fieldValue as Int
            6 -> descButton = _fieldValue as bilibili.app.card.v1.Button
            7 -> cooperation = _fieldValue as String
        }
    }

    return Up(id, name, desc, avatar,
        officialIcon, descButton, cooperation, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpArgs")
public fun UpArgs?.orDefault(): bilibili.app.card.v1.UpArgs = this ?: UpArgs.defaultInstance

private fun UpArgs.protoMergeImpl(plus: pbandk.Message?): UpArgs = (plus as? UpArgs)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpArgs.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpArgs {
    var upId = 0L
    var upName = ""
    var upFace = ""
    var selected = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> upId = _fieldValue as Long
            2 -> upName = _fieldValue as String
            3 -> upFace = _fieldValue as String
            4 -> selected = _fieldValue as Long
        }
    }

    return UpArgs(upId, upName, upFace, selected, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWatchLater")
public fun WatchLater?.orDefault(): bilibili.app.card.v1.WatchLater = this ?: WatchLater.defaultInstance

private fun WatchLater.protoMergeImpl(plus: pbandk.Message?): WatchLater = (plus as? WatchLater)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WatchLater.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WatchLater {
    var aid = 0L
    var bvid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> bvid = _fieldValue as String
        }
    }

    return WatchLater(aid, bvid, unknownFields)
}
