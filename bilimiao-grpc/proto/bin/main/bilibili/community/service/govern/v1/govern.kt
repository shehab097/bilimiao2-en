@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.community.service.govern.v1

@pbandk.Export
public data class QoeReportReq(
    val id: Long = 0L,
    val scene: Long = 0L,
    val type: Int = 0,
    val cancel: Boolean = false,
    val businessType: String = "",
    val oid: Long = 0L,
    val scoreResult: bilibili.community.service.govern.v1.QoeScoreResult? = null,
    val businessData: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.govern.v1.QoeReportReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.govern.v1.QoeReportReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.govern.v1.QoeReportReq> {
        public val defaultInstance: bilibili.community.service.govern.v1.QoeReportReq by lazy { bilibili.community.service.govern.v1.QoeReportReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.govern.v1.QoeReportReq = bilibili.community.service.govern.v1.QoeReportReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.govern.v1.QoeReportReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.govern.v1.QoeReportReq",
            messageClass = bilibili.community.service.govern.v1.QoeReportReq::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.community.service.govern.v1.QoeReportReq::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "scene",
                        value = bilibili.community.service.govern.v1.QoeReportReq::scene
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.community.service.govern.v1.QoeReportReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cancel",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "cancel",
                        value = bilibili.community.service.govern.v1.QoeReportReq::cancel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "businessType",
                        value = bilibili.community.service.govern.v1.QoeReportReq::businessType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "oid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "oid",
                        value = bilibili.community.service.govern.v1.QoeReportReq::oid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "score_result",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.community.service.govern.v1.QoeScoreResult.Companion),
                        jsonName = "scoreResult",
                        value = bilibili.community.service.govern.v1.QoeReportReq::scoreResult
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "business_data",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "businessData",
                        value = bilibili.community.service.govern.v1.QoeReportReq::businessData
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class QoeScoreResult(
    val score: Float = 0.0F,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.community.service.govern.v1.QoeScoreResult = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.govern.v1.QoeScoreResult> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.community.service.govern.v1.QoeScoreResult> {
        public val defaultInstance: bilibili.community.service.govern.v1.QoeScoreResult by lazy { bilibili.community.service.govern.v1.QoeScoreResult() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.community.service.govern.v1.QoeScoreResult = bilibili.community.service.govern.v1.QoeScoreResult.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.community.service.govern.v1.QoeScoreResult> = pbandk.MessageDescriptor(
            fullName = "bilibili.community.service.govern.v1.QoeScoreResult",
            messageClass = bilibili.community.service.govern.v1.QoeScoreResult::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "score",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "score",
                        value = bilibili.community.service.govern.v1.QoeScoreResult::score
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForQoeReportReq")
public fun QoeReportReq?.orDefault(): bilibili.community.service.govern.v1.QoeReportReq = this ?: QoeReportReq.defaultInstance

private fun QoeReportReq.protoMergeImpl(plus: pbandk.Message?): QoeReportReq = (plus as? QoeReportReq)?.let {
    it.copy(
        scoreResult = scoreResult?.plus(plus.scoreResult) ?: plus.scoreResult,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun QoeReportReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): QoeReportReq {
    var id = 0L
    var scene = 0L
    var type = 0
    var cancel = false
    var businessType = ""
    var oid = 0L
    var scoreResult: bilibili.community.service.govern.v1.QoeScoreResult? = null
    var businessData = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> scene = _fieldValue as Long
            3 -> type = _fieldValue as Int
            4 -> cancel = _fieldValue as Boolean
            5 -> businessType = _fieldValue as String
            6 -> oid = _fieldValue as Long
            7 -> scoreResult = _fieldValue as bilibili.community.service.govern.v1.QoeScoreResult
            8 -> businessData = _fieldValue as String
        }
    }

    return QoeReportReq(id, scene, type, cancel,
        businessType, oid, scoreResult, businessData, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForQoeScoreResult")
public fun QoeScoreResult?.orDefault(): bilibili.community.service.govern.v1.QoeScoreResult = this ?: QoeScoreResult.defaultInstance

private fun QoeScoreResult.protoMergeImpl(plus: pbandk.Message?): QoeScoreResult = (plus as? QoeScoreResult)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun QoeScoreResult.Companion.decodeWithImpl(u: pbandk.MessageDecoder): QoeScoreResult {
    var score = 0.0F

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> score = _fieldValue as Float
        }
    }

    return QoeScoreResult(score, unknownFields)
}
