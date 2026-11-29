@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.playeronline.v1

@pbandk.Export
public data class NoReply(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playeronline.v1.NoReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playeronline.v1.NoReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playeronline.v1.NoReply> {
        public val defaultInstance: bilibili.app.playeronline.v1.NoReply by lazy { bilibili.app.playeronline.v1.NoReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playeronline.v1.NoReply = bilibili.app.playeronline.v1.NoReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playeronline.v1.NoReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playeronline.v1.NoReply",
            messageClass = bilibili.app.playeronline.v1.NoReply::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class PlayerOnlineReply(
    val totalText: String = "",
    val secNext: Long = 0L,
    val bottomShow: Boolean = false,
    val sdmShow: Boolean = false,
    val sdmText: String = "",
    val totalNumber: Long = 0L,
    val totalNumberText: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playeronline.v1.PlayerOnlineReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playeronline.v1.PlayerOnlineReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playeronline.v1.PlayerOnlineReply> {
        public val defaultInstance: bilibili.app.playeronline.v1.PlayerOnlineReply by lazy { bilibili.app.playeronline.v1.PlayerOnlineReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playeronline.v1.PlayerOnlineReply = bilibili.app.playeronline.v1.PlayerOnlineReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playeronline.v1.PlayerOnlineReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playeronline.v1.PlayerOnlineReply",
            messageClass = bilibili.app.playeronline.v1.PlayerOnlineReply::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "totalText",
                        value = bilibili.app.playeronline.v1.PlayerOnlineReply::totalText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sec_next",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "secNext",
                        value = bilibili.app.playeronline.v1.PlayerOnlineReply::secNext
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bottom_show",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "bottomShow",
                        value = bilibili.app.playeronline.v1.PlayerOnlineReply::bottomShow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sdm_show",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "sdmShow",
                        value = bilibili.app.playeronline.v1.PlayerOnlineReply::sdmShow
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sdm_text",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sdmText",
                        value = bilibili.app.playeronline.v1.PlayerOnlineReply::sdmText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total_number",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "totalNumber",
                        value = bilibili.app.playeronline.v1.PlayerOnlineReply::totalNumber
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total_number_text",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "totalNumberText",
                        value = bilibili.app.playeronline.v1.PlayerOnlineReply::totalNumberText
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PlayerOnlineReq(
    val aid: Long = 0L,
    val cid: Long = 0L,
    val playOpen: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playeronline.v1.PlayerOnlineReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playeronline.v1.PlayerOnlineReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playeronline.v1.PlayerOnlineReq> {
        public val defaultInstance: bilibili.app.playeronline.v1.PlayerOnlineReq by lazy { bilibili.app.playeronline.v1.PlayerOnlineReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playeronline.v1.PlayerOnlineReq = bilibili.app.playeronline.v1.PlayerOnlineReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playeronline.v1.PlayerOnlineReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playeronline.v1.PlayerOnlineReq",
            messageClass = bilibili.app.playeronline.v1.PlayerOnlineReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.playeronline.v1.PlayerOnlineReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.app.playeronline.v1.PlayerOnlineReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_open",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "playOpen",
                        value = bilibili.app.playeronline.v1.PlayerOnlineReq::playOpen
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PremiereInfoReply(
    val premiereOverText: String = "",
    val participant: Long = 0L,
    val interaction: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playeronline.v1.PremiereInfoReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playeronline.v1.PremiereInfoReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playeronline.v1.PremiereInfoReply> {
        public val defaultInstance: bilibili.app.playeronline.v1.PremiereInfoReply by lazy { bilibili.app.playeronline.v1.PremiereInfoReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playeronline.v1.PremiereInfoReply = bilibili.app.playeronline.v1.PremiereInfoReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playeronline.v1.PremiereInfoReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playeronline.v1.PremiereInfoReply",
            messageClass = bilibili.app.playeronline.v1.PremiereInfoReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "premiere_over_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "premiereOverText",
                        value = bilibili.app.playeronline.v1.PremiereInfoReply::premiereOverText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "participant",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "participant",
                        value = bilibili.app.playeronline.v1.PremiereInfoReply::participant
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "interaction",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "interaction",
                        value = bilibili.app.playeronline.v1.PremiereInfoReply::interaction
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PremiereInfoReq(
    val aid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playeronline.v1.PremiereInfoReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playeronline.v1.PremiereInfoReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playeronline.v1.PremiereInfoReq> {
        public val defaultInstance: bilibili.app.playeronline.v1.PremiereInfoReq by lazy { bilibili.app.playeronline.v1.PremiereInfoReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playeronline.v1.PremiereInfoReq = bilibili.app.playeronline.v1.PremiereInfoReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playeronline.v1.PremiereInfoReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playeronline.v1.PremiereInfoReq",
            messageClass = bilibili.app.playeronline.v1.PremiereInfoReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.playeronline.v1.PremiereInfoReq::aid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReportWatchReq(
    val aid: Long = 0L,
    val biz: String = "",
    val buvid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.playeronline.v1.ReportWatchReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.playeronline.v1.ReportWatchReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.playeronline.v1.ReportWatchReq> {
        public val defaultInstance: bilibili.app.playeronline.v1.ReportWatchReq by lazy { bilibili.app.playeronline.v1.ReportWatchReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.playeronline.v1.ReportWatchReq = bilibili.app.playeronline.v1.ReportWatchReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.playeronline.v1.ReportWatchReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.playeronline.v1.ReportWatchReq",
            messageClass = bilibili.app.playeronline.v1.ReportWatchReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.app.playeronline.v1.ReportWatchReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "biz",
                        value = bilibili.app.playeronline.v1.ReportWatchReq::biz
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "buvid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buvid",
                        value = bilibili.app.playeronline.v1.ReportWatchReq::buvid
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForNoReply")
public fun NoReply?.orDefault(): bilibili.app.playeronline.v1.NoReply = this ?: NoReply.defaultInstance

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
@pbandk.JsName("orDefaultForPlayerOnlineReply")
public fun PlayerOnlineReply?.orDefault(): bilibili.app.playeronline.v1.PlayerOnlineReply = this ?: PlayerOnlineReply.defaultInstance

private fun PlayerOnlineReply.protoMergeImpl(plus: pbandk.Message?): PlayerOnlineReply = (plus as? PlayerOnlineReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerOnlineReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerOnlineReply {
    var totalText = ""
    var secNext = 0L
    var bottomShow = false
    var sdmShow = false
    var sdmText = ""
    var totalNumber = 0L
    var totalNumberText = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> totalText = _fieldValue as String
            2 -> secNext = _fieldValue as Long
            3 -> bottomShow = _fieldValue as Boolean
            4 -> sdmShow = _fieldValue as Boolean
            5 -> sdmText = _fieldValue as String
            6 -> totalNumber = _fieldValue as Long
            7 -> totalNumberText = _fieldValue as String
        }
    }

    return PlayerOnlineReply(totalText, secNext, bottomShow, sdmShow,
        sdmText, totalNumber, totalNumberText, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPlayerOnlineReq")
public fun PlayerOnlineReq?.orDefault(): bilibili.app.playeronline.v1.PlayerOnlineReq = this ?: PlayerOnlineReq.defaultInstance

private fun PlayerOnlineReq.protoMergeImpl(plus: pbandk.Message?): PlayerOnlineReq = (plus as? PlayerOnlineReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PlayerOnlineReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PlayerOnlineReq {
    var aid = 0L
    var cid = 0L
    var playOpen = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> cid = _fieldValue as Long
            3 -> playOpen = _fieldValue as Boolean
        }
    }

    return PlayerOnlineReq(aid, cid, playOpen, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPremiereInfoReply")
public fun PremiereInfoReply?.orDefault(): bilibili.app.playeronline.v1.PremiereInfoReply = this ?: PremiereInfoReply.defaultInstance

private fun PremiereInfoReply.protoMergeImpl(plus: pbandk.Message?): PremiereInfoReply = (plus as? PremiereInfoReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PremiereInfoReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PremiereInfoReply {
    var premiereOverText = ""
    var participant = 0L
    var interaction = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> premiereOverText = _fieldValue as String
            2 -> participant = _fieldValue as Long
            3 -> interaction = _fieldValue as Long
        }
    }

    return PremiereInfoReply(premiereOverText, participant, interaction, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPremiereInfoReq")
public fun PremiereInfoReq?.orDefault(): bilibili.app.playeronline.v1.PremiereInfoReq = this ?: PremiereInfoReq.defaultInstance

private fun PremiereInfoReq.protoMergeImpl(plus: pbandk.Message?): PremiereInfoReq = (plus as? PremiereInfoReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PremiereInfoReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PremiereInfoReq {
    var aid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
        }
    }

    return PremiereInfoReq(aid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReportWatchReq")
public fun ReportWatchReq?.orDefault(): bilibili.app.playeronline.v1.ReportWatchReq = this ?: ReportWatchReq.defaultInstance

private fun ReportWatchReq.protoMergeImpl(plus: pbandk.Message?): ReportWatchReq = (plus as? ReportWatchReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReportWatchReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReportWatchReq {
    var aid = 0L
    var biz = ""
    var buvid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> aid = _fieldValue as Long
            2 -> biz = _fieldValue as String
            3 -> buvid = _fieldValue as String
        }
    }

    return ReportWatchReq(aid, biz, buvid, unknownFields)
}
