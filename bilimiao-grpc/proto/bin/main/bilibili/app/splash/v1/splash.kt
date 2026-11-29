@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.splash.v1

@pbandk.Export
public data class ShowStrategy(
    val id: Int = 0,
    val stime: Long = 0L,
    val etime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.splash.v1.ShowStrategy = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.splash.v1.ShowStrategy> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.splash.v1.ShowStrategy> {
        public val defaultInstance: bilibili.app.splash.v1.ShowStrategy by lazy { bilibili.app.splash.v1.ShowStrategy() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.splash.v1.ShowStrategy = bilibili.app.splash.v1.ShowStrategy.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.splash.v1.ShowStrategy> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.splash.v1.ShowStrategy",
            messageClass = bilibili.app.splash.v1.ShowStrategy::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "id",
                        value = bilibili.app.splash.v1.ShowStrategy::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stime",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "stime",
                        value = bilibili.app.splash.v1.ShowStrategy::stime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "etime",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "etime",
                        value = bilibili.app.splash.v1.ShowStrategy::etime
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SplashItem(
    val id: Int = 0,
    val type: Int = 0,
    val cardType: Int = 0,
    val duration: Int = 0,
    val beginTime: Long = 0L,
    val endTime: Long = 0L,
    val thumb: String = "",
    val hash: String = "",
    val logoUrl: String = "",
    val logoHash: String = "",
    val videoUrl: String = "",
    val videoHash: String = "",
    val videoWidth: Int = 0,
    val videoHeight: Int = 0,
    val schema: String = "",
    val schemaTitle: String = "",
    val schemaPackageName: String = "",
    val schemaCallupWhiteList: List<String> = emptyList(),
    val skip: Int = 0,
    val uri: String = "",
    val uriTitle: String = "",
    val source: Int = 0,
    val cmMark: Int = 0,
    val adCb: String = "",
    val resourceId: Long = 0L,
    val requestId: String = "",
    val clientIp: String = "",
    val isAd: Boolean = false,
    val isAdLoc: Boolean = false,
    val extra: com.google.protobuf.Any? = null,
    val cardIndex: Long = 0L,
    val serverType: Long = 0L,
    val index: Long = 0L,
    val clickUrl: String = "",
    val showUrl: String = "",
    val timeTarget: Int = 0,
    val encryption: Int = 0,
    val enablePreDownload: Boolean = false,
    val enableBackgroundDownload: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.splash.v1.SplashItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.splash.v1.SplashItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.splash.v1.SplashItem> {
        public val defaultInstance: bilibili.app.splash.v1.SplashItem by lazy { bilibili.app.splash.v1.SplashItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.splash.v1.SplashItem = bilibili.app.splash.v1.SplashItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.splash.v1.SplashItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.splash.v1.SplashItem",
            messageClass = bilibili.app.splash.v1.SplashItem::class,
            messageCompanion = this,
            fields = buildList(39) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "id",
                        value = bilibili.app.splash.v1.SplashItem::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.app.splash.v1.SplashItem::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "cardType",
                        value = bilibili.app.splash.v1.SplashItem::cardType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "duration",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "duration",
                        value = bilibili.app.splash.v1.SplashItem::duration
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "begin_time",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "beginTime",
                        value = bilibili.app.splash.v1.SplashItem::beginTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "end_time",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "endTime",
                        value = bilibili.app.splash.v1.SplashItem::endTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "thumb",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "thumb",
                        value = bilibili.app.splash.v1.SplashItem::thumb
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hash",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "hash",
                        value = bilibili.app.splash.v1.SplashItem::hash
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "logo_url",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "logoUrl",
                        value = bilibili.app.splash.v1.SplashItem::logoUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "logo_hash",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "logoHash",
                        value = bilibili.app.splash.v1.SplashItem::logoHash
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_url",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "videoUrl",
                        value = bilibili.app.splash.v1.SplashItem::videoUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_hash",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "videoHash",
                        value = bilibili.app.splash.v1.SplashItem::videoHash
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_width",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "videoWidth",
                        value = bilibili.app.splash.v1.SplashItem::videoWidth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video_height",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "videoHeight",
                        value = bilibili.app.splash.v1.SplashItem::videoHeight
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "schema",
                        value = bilibili.app.splash.v1.SplashItem::schema
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema_title",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "schemaTitle",
                        value = bilibili.app.splash.v1.SplashItem::schemaTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema_package_name",
                        number = 17,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "schemaPackageName",
                        value = bilibili.app.splash.v1.SplashItem::schemaPackageName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "schema_callup_whiteList",
                        number = 18,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "schemaCallupWhiteList",
                        value = bilibili.app.splash.v1.SplashItem::schemaCallupWhiteList
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "skip",
                        number = 19,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "skip",
                        value = bilibili.app.splash.v1.SplashItem::skip
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri",
                        number = 20,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uri",
                        value = bilibili.app.splash.v1.SplashItem::uri
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uri_title",
                        number = 21,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uriTitle",
                        value = bilibili.app.splash.v1.SplashItem::uriTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "source",
                        number = 22,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "source",
                        value = bilibili.app.splash.v1.SplashItem::source
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cm_mark",
                        number = 23,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "cmMark",
                        value = bilibili.app.splash.v1.SplashItem::cmMark
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_cb",
                        number = 24,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "adCb",
                        value = bilibili.app.splash.v1.SplashItem::adCb
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "resource_id",
                        number = 25,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "resourceId",
                        value = bilibili.app.splash.v1.SplashItem::resourceId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "request_id",
                        number = 26,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "requestId",
                        value = bilibili.app.splash.v1.SplashItem::requestId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "client_ip",
                        number = 27,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "clientIp",
                        value = bilibili.app.splash.v1.SplashItem::clientIp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_ad",
                        number = 28,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isAd",
                        value = bilibili.app.splash.v1.SplashItem::isAd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_ad_loc",
                        number = 29,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isAdLoc",
                        value = bilibili.app.splash.v1.SplashItem::isAdLoc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "extra",
                        number = 30,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = com.google.protobuf.Any.Companion),
                        jsonName = "extra",
                        value = bilibili.app.splash.v1.SplashItem::extra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_index",
                        number = 31,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "cardIndex",
                        value = bilibili.app.splash.v1.SplashItem::cardIndex
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "server_type",
                        number = 32,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "serverType",
                        value = bilibili.app.splash.v1.SplashItem::serverType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "index",
                        number = 33,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "index",
                        value = bilibili.app.splash.v1.SplashItem::index
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "click_url",
                        number = 34,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "clickUrl",
                        value = bilibili.app.splash.v1.SplashItem::clickUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_url",
                        number = 35,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showUrl",
                        value = bilibili.app.splash.v1.SplashItem::showUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "time_target",
                        number = 36,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "timeTarget",
                        value = bilibili.app.splash.v1.SplashItem::timeTarget
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "encryption",
                        number = 37,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "encryption",
                        value = bilibili.app.splash.v1.SplashItem::encryption
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "enable_pre_download",
                        number = 38,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "enablePreDownload",
                        value = bilibili.app.splash.v1.SplashItem::enablePreDownload
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "enable_background_download",
                        number = 39,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "enableBackgroundDownload",
                        value = bilibili.app.splash.v1.SplashItem::enableBackgroundDownload
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SplashReply(
    val maxTime: Int = 0,
    val minInterval: Int = 0,
    val pullInterval: Int = 0,
    val list: List<bilibili.app.splash.v1.SplashItem> = emptyList(),
    val show: List<bilibili.app.splash.v1.ShowStrategy> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.splash.v1.SplashReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.splash.v1.SplashReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.splash.v1.SplashReply> {
        public val defaultInstance: bilibili.app.splash.v1.SplashReply by lazy { bilibili.app.splash.v1.SplashReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.splash.v1.SplashReply = bilibili.app.splash.v1.SplashReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.splash.v1.SplashReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.splash.v1.SplashReply",
            messageClass = bilibili.app.splash.v1.SplashReply::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "max_time",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "maxTime",
                        value = bilibili.app.splash.v1.SplashReply::maxTime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "min_interval",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "minInterval",
                        value = bilibili.app.splash.v1.SplashReply::minInterval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pull_interval",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pullInterval",
                        value = bilibili.app.splash.v1.SplashReply::pullInterval
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.splash.v1.SplashItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.splash.v1.SplashItem.Companion)),
                        jsonName = "list",
                        value = bilibili.app.splash.v1.SplashReply::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.app.splash.v1.ShowStrategy>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.splash.v1.ShowStrategy.Companion)),
                        jsonName = "show",
                        value = bilibili.app.splash.v1.SplashReply::show
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SplashReq(
    val width: Int = 0,
    val height: Int = 0,
    val birth: String = "",
    val adExtra: String = "",
    val network: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.splash.v1.SplashReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.splash.v1.SplashReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.splash.v1.SplashReq> {
        public val defaultInstance: bilibili.app.splash.v1.SplashReq by lazy { bilibili.app.splash.v1.SplashReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.splash.v1.SplashReq = bilibili.app.splash.v1.SplashReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.splash.v1.SplashReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.splash.v1.SplashReq",
            messageClass = bilibili.app.splash.v1.SplashReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "width",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "width",
                        value = bilibili.app.splash.v1.SplashReq::width
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "height",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "height",
                        value = bilibili.app.splash.v1.SplashReq::height
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "birth",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "birth",
                        value = bilibili.app.splash.v1.SplashReq::birth
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_extra",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "adExtra",
                        value = bilibili.app.splash.v1.SplashReq::adExtra
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "network",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "network",
                        value = bilibili.app.splash.v1.SplashReq::network
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForShowStrategy")
public fun ShowStrategy?.orDefault(): bilibili.app.splash.v1.ShowStrategy = this ?: ShowStrategy.defaultInstance

private fun ShowStrategy.protoMergeImpl(plus: pbandk.Message?): ShowStrategy = (plus as? ShowStrategy)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ShowStrategy.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ShowStrategy {
    var id = 0
    var stime = 0L
    var etime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Int
            2 -> stime = _fieldValue as Long
            3 -> etime = _fieldValue as Long
        }
    }

    return ShowStrategy(id, stime, etime, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSplashItem")
public fun SplashItem?.orDefault(): bilibili.app.splash.v1.SplashItem = this ?: SplashItem.defaultInstance

private fun SplashItem.protoMergeImpl(plus: pbandk.Message?): SplashItem = (plus as? SplashItem)?.let {
    it.copy(
        schemaCallupWhiteList = schemaCallupWhiteList + plus.schemaCallupWhiteList,
        extra = extra?.plus(plus.extra) ?: plus.extra,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SplashItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SplashItem {
    var id = 0
    var type = 0
    var cardType = 0
    var duration = 0
    var beginTime = 0L
    var endTime = 0L
    var thumb = ""
    var hash = ""
    var logoUrl = ""
    var logoHash = ""
    var videoUrl = ""
    var videoHash = ""
    var videoWidth = 0
    var videoHeight = 0
    var schema = ""
    var schemaTitle = ""
    var schemaPackageName = ""
    var schemaCallupWhiteList: pbandk.ListWithSize.Builder<String>? = null
    var skip = 0
    var uri = ""
    var uriTitle = ""
    var source = 0
    var cmMark = 0
    var adCb = ""
    var resourceId = 0L
    var requestId = ""
    var clientIp = ""
    var isAd = false
    var isAdLoc = false
    var extra: com.google.protobuf.Any? = null
    var cardIndex = 0L
    var serverType = 0L
    var index = 0L
    var clickUrl = ""
    var showUrl = ""
    var timeTarget = 0
    var encryption = 0
    var enablePreDownload = false
    var enableBackgroundDownload = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Int
            2 -> type = _fieldValue as Int
            3 -> cardType = _fieldValue as Int
            4 -> duration = _fieldValue as Int
            5 -> beginTime = _fieldValue as Long
            6 -> endTime = _fieldValue as Long
            7 -> thumb = _fieldValue as String
            8 -> hash = _fieldValue as String
            9 -> logoUrl = _fieldValue as String
            10 -> logoHash = _fieldValue as String
            11 -> videoUrl = _fieldValue as String
            12 -> videoHash = _fieldValue as String
            13 -> videoWidth = _fieldValue as Int
            14 -> videoHeight = _fieldValue as Int
            15 -> schema = _fieldValue as String
            16 -> schemaTitle = _fieldValue as String
            17 -> schemaPackageName = _fieldValue as String
            18 -> schemaCallupWhiteList = (schemaCallupWhiteList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            19 -> skip = _fieldValue as Int
            20 -> uri = _fieldValue as String
            21 -> uriTitle = _fieldValue as String
            22 -> source = _fieldValue as Int
            23 -> cmMark = _fieldValue as Int
            24 -> adCb = _fieldValue as String
            25 -> resourceId = _fieldValue as Long
            26 -> requestId = _fieldValue as String
            27 -> clientIp = _fieldValue as String
            28 -> isAd = _fieldValue as Boolean
            29 -> isAdLoc = _fieldValue as Boolean
            30 -> extra = _fieldValue as com.google.protobuf.Any
            31 -> cardIndex = _fieldValue as Long
            32 -> serverType = _fieldValue as Long
            33 -> index = _fieldValue as Long
            34 -> clickUrl = _fieldValue as String
            35 -> showUrl = _fieldValue as String
            36 -> timeTarget = _fieldValue as Int
            37 -> encryption = _fieldValue as Int
            38 -> enablePreDownload = _fieldValue as Boolean
            39 -> enableBackgroundDownload = _fieldValue as Boolean
        }
    }

    return SplashItem(id, type, cardType, duration,
        beginTime, endTime, thumb, hash,
        logoUrl, logoHash, videoUrl, videoHash,
        videoWidth, videoHeight, schema, schemaTitle,
        schemaPackageName, pbandk.ListWithSize.Builder.fixed(schemaCallupWhiteList), skip, uri,
        uriTitle, source, cmMark, adCb,
        resourceId, requestId, clientIp, isAd,
        isAdLoc, extra, cardIndex, serverType,
        index, clickUrl, showUrl, timeTarget,
        encryption, enablePreDownload, enableBackgroundDownload, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSplashReply")
public fun SplashReply?.orDefault(): bilibili.app.splash.v1.SplashReply = this ?: SplashReply.defaultInstance

private fun SplashReply.protoMergeImpl(plus: pbandk.Message?): SplashReply = (plus as? SplashReply)?.let {
    it.copy(
        list = list + plus.list,
        show = show + plus.show,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SplashReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SplashReply {
    var maxTime = 0
    var minInterval = 0
    var pullInterval = 0
    var list: pbandk.ListWithSize.Builder<bilibili.app.splash.v1.SplashItem>? = null
    var show: pbandk.ListWithSize.Builder<bilibili.app.splash.v1.ShowStrategy>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> maxTime = _fieldValue as Int
            2 -> minInterval = _fieldValue as Int
            3 -> pullInterval = _fieldValue as Int
            4 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.splash.v1.SplashItem> }
            5 -> show = (show ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.app.splash.v1.ShowStrategy> }
        }
    }

    return SplashReply(maxTime, minInterval, pullInterval, pbandk.ListWithSize.Builder.fixed(list),
        pbandk.ListWithSize.Builder.fixed(show), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSplashReq")
public fun SplashReq?.orDefault(): bilibili.app.splash.v1.SplashReq = this ?: SplashReq.defaultInstance

private fun SplashReq.protoMergeImpl(plus: pbandk.Message?): SplashReq = (plus as? SplashReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SplashReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SplashReq {
    var width = 0
    var height = 0
    var birth = ""
    var adExtra = ""
    var network = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> width = _fieldValue as Int
            2 -> height = _fieldValue as Int
            3 -> birth = _fieldValue as String
            4 -> adExtra = _fieldValue as String
            5 -> network = _fieldValue as String
        }
    }

    return SplashReq(width, height, birth, adExtra,
        network, unknownFields)
}
