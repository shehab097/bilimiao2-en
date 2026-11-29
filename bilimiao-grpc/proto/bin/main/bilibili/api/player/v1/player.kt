@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.api.player.v1

@pbandk.Export
public data class HeartbeatReply(
    val ts: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.api.player.v1.HeartbeatReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.api.player.v1.HeartbeatReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.api.player.v1.HeartbeatReply> {
        public val defaultInstance: bilibili.api.player.v1.HeartbeatReply by lazy { bilibili.api.player.v1.HeartbeatReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.api.player.v1.HeartbeatReply = bilibili.api.player.v1.HeartbeatReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.api.player.v1.HeartbeatReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.api.player.v1.HeartbeatReply",
            messageClass = bilibili.api.player.v1.HeartbeatReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ts",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "ts",
                        value = bilibili.api.player.v1.HeartbeatReply::ts
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HeartbeatReq(
    val serverTime: Long = 0L,
    val session: String = "",
    val mid: Long = 0L,
    val aid: Long = 0L,
    val cid: Long = 0L,
    val sid: String = "",
    val epid: Long = 0L,
    val type: String = "",
    val subType: Int = 0,
    val quality: Int = 0,
    val totalTime: Long = 0L,
    val pausedTime: Long = 0L,
    val playedTime: Long = 0L,
    val videoDuration: Long = 0L,
    val playType: String = "",
    val networkType: Int = 0,
    val lastPlayProgressTime: Long = 0L,
    val maxPlayProgressTime: Long = 0L,
    val from: Int = 0,
    val fromSpmid: String = "",
    val spmid: String = "",
    val epidStatus: String = "",
    val playStatus: String = "",
    val userStatus: String = "",
    val actualPlayedTime: Long = 0L,
    val autoPlay: Int = 0,
    val listPlayTime: Long = 0L,
    val detailPlayTime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.api.player.v1.HeartbeatReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.api.player.v1.HeartbeatReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.api.player.v1.HeartbeatReq> {
        public val defaultInstance: bilibili.api.player.v1.HeartbeatReq by lazy { bilibili.api.player.v1.HeartbeatReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.api.player.v1.HeartbeatReq = bilibili.api.player.v1.HeartbeatReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.api.player.v1.HeartbeatReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.api.player.v1.HeartbeatReq",
            messageClass = bilibili.api.player.v1.HeartbeatReq::class,
            messageCompanion = this,
            fields = buildList(28) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "server_time",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "serverTime",
                        value = bilibili.api.player.v1.HeartbeatReq::serverTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "session",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "session",
                        value = bilibili.api.player.v1.HeartbeatReq::session
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.api.player.v1.HeartbeatReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.api.player.v1.HeartbeatReq::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cid",
                        value = bilibili.api.player.v1.HeartbeatReq::cid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sid",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "sid",
                        value = bilibili.api.player.v1.HeartbeatReq::sid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "epid",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "epid",
                        value = bilibili.api.player.v1.HeartbeatReq::epid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "type",
                        value = bilibili.api.player.v1.HeartbeatReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_type",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "subType",
                        value = bilibili.api.player.v1.HeartbeatReq::subType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "quality",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "quality",
                        value = bilibili.api.player.v1.HeartbeatReq::quality
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "total_time",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "totalTime",
                        value = bilibili.api.player.v1.HeartbeatReq::totalTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "paused_time",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "pausedTime",
                        value = bilibili.api.player.v1.HeartbeatReq::pausedTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "played_time",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "playedTime",
                        value = bilibili.api.player.v1.HeartbeatReq::playedTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_duration",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "videoDuration",
                        value = bilibili.api.player.v1.HeartbeatReq::videoDuration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_type",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playType",
                        value = bilibili.api.player.v1.HeartbeatReq::playType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "network_type",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "networkType",
                        value = bilibili.api.player.v1.HeartbeatReq::networkType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "last_play_progress_time",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "lastPlayProgressTime",
                        value = bilibili.api.player.v1.HeartbeatReq::lastPlayProgressTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "max_play_progress_time",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "maxPlayProgressTime",
                        value = bilibili.api.player.v1.HeartbeatReq::maxPlayProgressTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "from",
                        value = bilibili.api.player.v1.HeartbeatReq::from
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from_spmid",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fromSpmid",
                        value = bilibili.api.player.v1.HeartbeatReq::fromSpmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.api.player.v1.HeartbeatReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "epid_status",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "epidStatus",
                        value = bilibili.api.player.v1.HeartbeatReq::epidStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "play_status",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "playStatus",
                        value = bilibili.api.player.v1.HeartbeatReq::playStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_status",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "userStatus",
                        value = bilibili.api.player.v1.HeartbeatReq::userStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "actual_played_time",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "actualPlayedTime",
                        value = bilibili.api.player.v1.HeartbeatReq::actualPlayedTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "auto_play",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "autoPlay",
                        value = bilibili.api.player.v1.HeartbeatReq::autoPlay
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list_play_time",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "listPlayTime",
                        value = bilibili.api.player.v1.HeartbeatReq::listPlayTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "detail_play_time",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "detailPlayTime",
                        value = bilibili.api.player.v1.HeartbeatReq::detailPlayTime
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForHeartbeatReply")
public fun HeartbeatReply?.orDefault(): bilibili.api.player.v1.HeartbeatReply = this ?: HeartbeatReply.defaultInstance

private fun HeartbeatReply.protoMergeImpl(plus: pbandk.Message?): HeartbeatReply = (plus as? HeartbeatReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HeartbeatReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HeartbeatReply {
    var ts = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> ts = _fieldValue as Long
        }
    }

    return HeartbeatReply(ts, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHeartbeatReq")
public fun HeartbeatReq?.orDefault(): bilibili.api.player.v1.HeartbeatReq = this ?: HeartbeatReq.defaultInstance

private fun HeartbeatReq.protoMergeImpl(plus: pbandk.Message?): HeartbeatReq = (plus as? HeartbeatReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HeartbeatReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HeartbeatReq {
    var serverTime = 0L
    var session = ""
    var mid = 0L
    var aid = 0L
    var cid = 0L
    var sid = ""
    var epid = 0L
    var type = ""
    var subType = 0
    var quality = 0
    var totalTime = 0L
    var pausedTime = 0L
    var playedTime = 0L
    var videoDuration = 0L
    var playType = ""
    var networkType = 0
    var lastPlayProgressTime = 0L
    var maxPlayProgressTime = 0L
    var from = 0
    var fromSpmid = ""
    var spmid = ""
    var epidStatus = ""
    var playStatus = ""
    var userStatus = ""
    var actualPlayedTime = 0L
    var autoPlay = 0
    var listPlayTime = 0L
    var detailPlayTime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> serverTime = _fieldValue as Long
            2 -> session = _fieldValue as String
            3 -> mid = _fieldValue as Long
            4 -> aid = _fieldValue as Long
            5 -> cid = _fieldValue as Long
            6 -> sid = _fieldValue as String
            7 -> epid = _fieldValue as Long
            8 -> type = _fieldValue as String
            9 -> subType = _fieldValue as Int
            10 -> quality = _fieldValue as Int
            11 -> totalTime = _fieldValue as Long
            12 -> pausedTime = _fieldValue as Long
            13 -> playedTime = _fieldValue as Long
            14 -> videoDuration = _fieldValue as Long
            15 -> playType = _fieldValue as String
            16 -> networkType = _fieldValue as Int
            17 -> lastPlayProgressTime = _fieldValue as Long
            18 -> maxPlayProgressTime = _fieldValue as Long
            19 -> from = _fieldValue as Int
            20 -> fromSpmid = _fieldValue as String
            21 -> spmid = _fieldValue as String
            22 -> epidStatus = _fieldValue as String
            23 -> playStatus = _fieldValue as String
            24 -> userStatus = _fieldValue as String
            25 -> actualPlayedTime = _fieldValue as Long
            26 -> autoPlay = _fieldValue as Int
            27 -> listPlayTime = _fieldValue as Long
            28 -> detailPlayTime = _fieldValue as Long
        }
    }

    return HeartbeatReq(serverTime, session, mid, aid,
        cid, sid, epid, type,
        subType, quality, totalTime, pausedTime,
        playedTime, videoDuration, playType, networkType,
        lastPlayProgressTime, maxPlayProgressTime, from, fromSpmid,
        spmid, epidStatus, playStatus, userStatus,
        actualPlayedTime, autoPlay, listPlayTime, detailPlayTime, unknownFields)
}
