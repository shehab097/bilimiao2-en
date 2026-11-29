@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.web.space.v1

@pbandk.Export
public sealed class TopPhotoType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.web.space.v1.TopPhotoType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "TopPhotoType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object UNKNOWN : TopPhotoType(0, "UNKNOWN")
    public object PIC : TopPhotoType(1, "PIC")
    public object ARCHIVE : TopPhotoType(2, "ARCHIVE")
    public class UNRECOGNIZED(value: Int) : TopPhotoType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.web.space.v1.TopPhotoType> {
        public val values: List<bilibili.web.space.v1.TopPhotoType> by lazy { listOf(UNKNOWN, PIC, ARCHIVE) }
        override fun fromValue(value: Int): bilibili.web.space.v1.TopPhotoType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.web.space.v1.TopPhotoType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No TopPhotoType with name: $name")
    }
}

@pbandk.Export
public data class NoReply(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.NoReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.NoReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.NoReply> {
        public val defaultInstance: bilibili.web.space.v1.NoReply by lazy { bilibili.web.space.v1.NoReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.NoReply = bilibili.web.space.v1.NoReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.NoReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.NoReply",
            messageClass = bilibili.web.space.v1.NoReply::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class OfficialReply(
    val id: Long = 0L,
    val uid: Long = 0L,
    val name: String = "",
    val icon: String = "",
    val scheme: String = "",
    val rcmd: String = "",
    val iosUrl: String = "",
    val androidUrl: String = "",
    val button: String = "",
    val deleted: String = "",
    val mtime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.OfficialReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.OfficialReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.OfficialReply> {
        public val defaultInstance: bilibili.web.space.v1.OfficialReply by lazy { bilibili.web.space.v1.OfficialReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.OfficialReply = bilibili.web.space.v1.OfficialReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.OfficialReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.OfficialReply",
            messageClass = bilibili.web.space.v1.OfficialReply::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.web.space.v1.OfficialReply::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.web.space.v1.OfficialReply::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.web.space.v1.OfficialReply::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "icon",
                        value = bilibili.web.space.v1.OfficialReply::icon
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scheme",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "scheme",
                        value = bilibili.web.space.v1.OfficialReply::scheme
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "rcmd",
                        value = bilibili.web.space.v1.OfficialReply::rcmd
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ios_url",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iosUrl",
                        value = bilibili.web.space.v1.OfficialReply::iosUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "android_url",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "androidUrl",
                        value = bilibili.web.space.v1.OfficialReply::androidUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "button",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "button",
                        value = bilibili.web.space.v1.OfficialReply::button
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "deleted",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "deleted",
                        value = bilibili.web.space.v1.OfficialReply::deleted
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mtime",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mtime",
                        value = bilibili.web.space.v1.OfficialReply::mtime
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class OfficialRequest(
    val mid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.OfficialRequest = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.OfficialRequest> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.OfficialRequest> {
        public val defaultInstance: bilibili.web.space.v1.OfficialRequest by lazy { bilibili.web.space.v1.OfficialRequest() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.OfficialRequest = bilibili.web.space.v1.OfficialRequest.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.OfficialRequest> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.OfficialRequest",
            messageClass = bilibili.web.space.v1.OfficialRequest::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.space.v1.OfficialRequest::mid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PhotoMall(
    val id: Long = 0L,
    val name: String = "",
    val img: String = "",
    val nightImg: String = "",
    val isActivated: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.PhotoMall = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.PhotoMall> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.PhotoMall> {
        public val defaultInstance: bilibili.web.space.v1.PhotoMall by lazy { bilibili.web.space.v1.PhotoMall() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.PhotoMall = bilibili.web.space.v1.PhotoMall.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.PhotoMall> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.PhotoMall",
            messageClass = bilibili.web.space.v1.PhotoMall::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "id",
                        value = bilibili.web.space.v1.PhotoMall::id
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.web.space.v1.PhotoMall::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "img",
                        value = bilibili.web.space.v1.PhotoMall::img
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "night_img",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "nightImg",
                        value = bilibili.web.space.v1.PhotoMall::nightImg
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_activated",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "isActivated",
                        value = bilibili.web.space.v1.PhotoMall::isActivated
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PhotoMallListReply(
    val list: List<bilibili.web.space.v1.PhotoMall> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.PhotoMallListReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.PhotoMallListReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.PhotoMallListReply> {
        public val defaultInstance: bilibili.web.space.v1.PhotoMallListReply by lazy { bilibili.web.space.v1.PhotoMallListReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.PhotoMallListReply = bilibili.web.space.v1.PhotoMallListReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.PhotoMallListReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.PhotoMallListReply",
            messageClass = bilibili.web.space.v1.PhotoMallListReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.web.space.v1.PhotoMall>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.space.v1.PhotoMall.Companion)),
                        jsonName = "list",
                        value = bilibili.web.space.v1.PhotoMallListReply::list
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PhotoMallListReq(
    val mobiapp: String = "",
    val mid: Long = 0L,
    val device: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.PhotoMallListReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.PhotoMallListReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.PhotoMallListReq> {
        public val defaultInstance: bilibili.web.space.v1.PhotoMallListReq by lazy { bilibili.web.space.v1.PhotoMallListReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.PhotoMallListReq = bilibili.web.space.v1.PhotoMallListReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.PhotoMallListReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.PhotoMallListReq",
            messageClass = bilibili.web.space.v1.PhotoMallListReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mobiapp",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mobiapp",
                        value = bilibili.web.space.v1.PhotoMallListReq::mobiapp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.space.v1.PhotoMallListReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "device",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "device",
                        value = bilibili.web.space.v1.PhotoMallListReq::device
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PrivacyReply(
    val privacy: Map<String, Long> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.PrivacyReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.PrivacyReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.PrivacyReply> {
        public val defaultInstance: bilibili.web.space.v1.PrivacyReply by lazy { bilibili.web.space.v1.PrivacyReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.PrivacyReply = bilibili.web.space.v1.PrivacyReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.PrivacyReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.PrivacyReply",
            messageClass = bilibili.web.space.v1.PrivacyReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "privacy",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Map<String, Long>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.Int64()),
                        jsonName = "privacy",
                        value = bilibili.web.space.v1.PrivacyReply::privacy
                    )
                )
            }
        )
    }

    public data class PrivacyEntry(
        override val key: String = "",
        override val value: Long = 0L,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, Long> {
        override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.PrivacyReply.PrivacyEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.PrivacyReply.PrivacyEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.web.space.v1.PrivacyReply.PrivacyEntry> {
            public val defaultInstance: bilibili.web.space.v1.PrivacyReply.PrivacyEntry by lazy { bilibili.web.space.v1.PrivacyReply.PrivacyEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.PrivacyReply.PrivacyEntry = bilibili.web.space.v1.PrivacyReply.PrivacyEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.PrivacyReply.PrivacyEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.web.space.v1.PrivacyReply.PrivacyEntry",
                messageClass = bilibili.web.space.v1.PrivacyReply.PrivacyEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = bilibili.web.space.v1.PrivacyReply.PrivacyEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "value",
                            value = bilibili.web.space.v1.PrivacyReply.PrivacyEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class PrivacyRequest(
    val mid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.PrivacyRequest = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.PrivacyRequest> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.PrivacyRequest> {
        public val defaultInstance: bilibili.web.space.v1.PrivacyRequest by lazy { bilibili.web.space.v1.PrivacyRequest() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.PrivacyRequest = bilibili.web.space.v1.PrivacyRequest.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.PrivacyRequest> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.PrivacyRequest",
            messageClass = bilibili.web.space.v1.PrivacyRequest::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.space.v1.PrivacyRequest::mid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SetTopPhotoReq(
    val mobiapp: String = "",
    val iD: Long = 0L,
    val mid: Long = 0L,
    val type: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.SetTopPhotoReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.SetTopPhotoReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.SetTopPhotoReq> {
        public val defaultInstance: bilibili.web.space.v1.SetTopPhotoReq by lazy { bilibili.web.space.v1.SetTopPhotoReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.SetTopPhotoReq = bilibili.web.space.v1.SetTopPhotoReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.SetTopPhotoReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.SetTopPhotoReq",
            messageClass = bilibili.web.space.v1.SetTopPhotoReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mobiapp",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mobiapp",
                        value = bilibili.web.space.v1.SetTopPhotoReq::mobiapp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "i_d",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "iD",
                        value = bilibili.web.space.v1.SetTopPhotoReq::iD
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.space.v1.SetTopPhotoReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.web.space.v1.SetTopPhotoReq::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SpaceSettingReply(
    val channel: Long = 0L,
    val favVideo: Long = 0L,
    val coinsVideo: Long = 0L,
    val likesVideo: Long = 0L,
    val bangumi: Long = 0L,
    val playedGame: Long = 0L,
    val groups: Long = 0L,
    val comic: Long = 0L,
    val bBq: Long = 0L,
    val dressUp: Long = 0L,
    val disableFollowing: Long = 0L,
    val livePlayback: Long = 0L,
    val closeSpaceMedal: Long = 0L,
    val onlyShowWearing: Long = 0L,
    val disableShowSchool: Long = 0L,
    val disableShowNft: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.SpaceSettingReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.SpaceSettingReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.SpaceSettingReply> {
        public val defaultInstance: bilibili.web.space.v1.SpaceSettingReply by lazy { bilibili.web.space.v1.SpaceSettingReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.SpaceSettingReply = bilibili.web.space.v1.SpaceSettingReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.SpaceSettingReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.SpaceSettingReply",
            messageClass = bilibili.web.space.v1.SpaceSettingReply::class,
            messageCompanion = this,
            fields = buildList(16) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "channel",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "channel",
                        value = bilibili.web.space.v1.SpaceSettingReply::channel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fav_video",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "favVideo",
                        value = bilibili.web.space.v1.SpaceSettingReply::favVideo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "coins_video",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "coinsVideo",
                        value = bilibili.web.space.v1.SpaceSettingReply::coinsVideo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "likes_video",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "likesVideo",
                        value = bilibili.web.space.v1.SpaceSettingReply::likesVideo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bangumi",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bangumi",
                        value = bilibili.web.space.v1.SpaceSettingReply::bangumi
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "played_game",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "playedGame",
                        value = bilibili.web.space.v1.SpaceSettingReply::playedGame
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "groups",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "groups",
                        value = bilibili.web.space.v1.SpaceSettingReply::groups
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "comic",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "comic",
                        value = bilibili.web.space.v1.SpaceSettingReply::comic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "b_bq",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "bBq",
                        value = bilibili.web.space.v1.SpaceSettingReply::bBq
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dress_up",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dressUp",
                        value = bilibili.web.space.v1.SpaceSettingReply::dressUp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disable_following",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "disableFollowing",
                        value = bilibili.web.space.v1.SpaceSettingReply::disableFollowing
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "live_playback",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "livePlayback",
                        value = bilibili.web.space.v1.SpaceSettingReply::livePlayback
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "close_space_medal",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "closeSpaceMedal",
                        value = bilibili.web.space.v1.SpaceSettingReply::closeSpaceMedal
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "only_show_wearing",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "onlyShowWearing",
                        value = bilibili.web.space.v1.SpaceSettingReply::onlyShowWearing
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disable_show_school",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "disableShowSchool",
                        value = bilibili.web.space.v1.SpaceSettingReply::disableShowSchool
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "disable_show_nft",
                        number = 16,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "disableShowNft",
                        value = bilibili.web.space.v1.SpaceSettingReply::disableShowNft
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SpaceSettingReq(
    val mid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.SpaceSettingReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.SpaceSettingReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.SpaceSettingReq> {
        public val defaultInstance: bilibili.web.space.v1.SpaceSettingReq by lazy { bilibili.web.space.v1.SpaceSettingReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.SpaceSettingReq = bilibili.web.space.v1.SpaceSettingReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.SpaceSettingReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.SpaceSettingReq",
            messageClass = bilibili.web.space.v1.SpaceSettingReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.space.v1.SpaceSettingReq::mid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TopPhoto(
    val imgUrl: String = "",
    val nightImgUrl: String = "",
    val sid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.TopPhoto = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.TopPhoto> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.TopPhoto> {
        public val defaultInstance: bilibili.web.space.v1.TopPhoto by lazy { bilibili.web.space.v1.TopPhoto() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.TopPhoto = bilibili.web.space.v1.TopPhoto.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.TopPhoto> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.TopPhoto",
            messageClass = bilibili.web.space.v1.TopPhoto::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img_url",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "imgUrl",
                        value = bilibili.web.space.v1.TopPhoto::imgUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "night_img_url",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "nightImgUrl",
                        value = bilibili.web.space.v1.TopPhoto::nightImgUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "sid",
                        value = bilibili.web.space.v1.TopPhoto::sid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TopPhotoArc(
    val show: Boolean = false,
    val aid: Long = 0L,
    val pic: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.TopPhotoArc = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.TopPhotoArc> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.TopPhotoArc> {
        public val defaultInstance: bilibili.web.space.v1.TopPhotoArc by lazy { bilibili.web.space.v1.TopPhotoArc() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.TopPhotoArc = bilibili.web.space.v1.TopPhotoArc.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.TopPhotoArc> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.TopPhotoArc",
            messageClass = bilibili.web.space.v1.TopPhotoArc::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "show",
                        value = bilibili.web.space.v1.TopPhotoArc::show
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "aid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "aid",
                        value = bilibili.web.space.v1.TopPhotoArc::aid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pic",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "pic",
                        value = bilibili.web.space.v1.TopPhotoArc::pic
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TopPhotoArcCancelReq(
    val mid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.TopPhotoArcCancelReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.TopPhotoArcCancelReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.TopPhotoArcCancelReq> {
        public val defaultInstance: bilibili.web.space.v1.TopPhotoArcCancelReq by lazy { bilibili.web.space.v1.TopPhotoArcCancelReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.TopPhotoArcCancelReq = bilibili.web.space.v1.TopPhotoArcCancelReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.TopPhotoArcCancelReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.TopPhotoArcCancelReq",
            messageClass = bilibili.web.space.v1.TopPhotoArcCancelReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.space.v1.TopPhotoArcCancelReq::mid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TopPhotoReply(
    val topPhoto: bilibili.web.space.v1.TopPhoto? = null,
    val topPhotoArc: bilibili.web.space.v1.TopPhotoArc? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.TopPhotoReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.TopPhotoReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.TopPhotoReply> {
        public val defaultInstance: bilibili.web.space.v1.TopPhotoReply by lazy { bilibili.web.space.v1.TopPhotoReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.TopPhotoReply = bilibili.web.space.v1.TopPhotoReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.TopPhotoReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.TopPhotoReply",
            messageClass = bilibili.web.space.v1.TopPhotoReply::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_photo",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.space.v1.TopPhoto.Companion),
                        jsonName = "topPhoto",
                        value = bilibili.web.space.v1.TopPhotoReply::topPhoto
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "top_photo_arc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.web.space.v1.TopPhotoArc.Companion),
                        jsonName = "topPhotoArc",
                        value = bilibili.web.space.v1.TopPhotoReply::topPhotoArc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class TopPhotoReq(
    val mobiapp: String = "",
    val mid: Long = 0L,
    val build: Int = 0,
    val device: String = "",
    val loginMid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.TopPhotoReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.TopPhotoReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.TopPhotoReq> {
        public val defaultInstance: bilibili.web.space.v1.TopPhotoReq by lazy { bilibili.web.space.v1.TopPhotoReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.TopPhotoReq = bilibili.web.space.v1.TopPhotoReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.TopPhotoReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.TopPhotoReq",
            messageClass = bilibili.web.space.v1.TopPhotoReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mobiapp",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mobiapp",
                        value = bilibili.web.space.v1.TopPhotoReq::mobiapp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.space.v1.TopPhotoReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "build",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "build",
                        value = bilibili.web.space.v1.TopPhotoReq::build
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "device",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "device",
                        value = bilibili.web.space.v1.TopPhotoReq::device
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "login_mid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "loginMid",
                        value = bilibili.web.space.v1.TopPhotoReq::loginMid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpActivityTabReq(
    val mid: Long = 0L,
    val state: Int = 0,
    val tabCont: Long = 0L,
    val tabName: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.UpActivityTabReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.UpActivityTabReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.UpActivityTabReq> {
        public val defaultInstance: bilibili.web.space.v1.UpActivityTabReq by lazy { bilibili.web.space.v1.UpActivityTabReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.UpActivityTabReq = bilibili.web.space.v1.UpActivityTabReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.UpActivityTabReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.UpActivityTabReq",
            messageClass = bilibili.web.space.v1.UpActivityTabReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.space.v1.UpActivityTabReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "state",
                        value = bilibili.web.space.v1.UpActivityTabReq::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab_cont",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "tabCont",
                        value = bilibili.web.space.v1.UpActivityTabReq::tabCont
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab_name",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tabName",
                        value = bilibili.web.space.v1.UpActivityTabReq::tabName
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpActivityTabResp(
    val success: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.UpActivityTabResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.UpActivityTabResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.UpActivityTabResp> {
        public val defaultInstance: bilibili.web.space.v1.UpActivityTabResp by lazy { bilibili.web.space.v1.UpActivityTabResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.UpActivityTabResp = bilibili.web.space.v1.UpActivityTabResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.UpActivityTabResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.UpActivityTabResp",
            messageClass = bilibili.web.space.v1.UpActivityTabResp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "success",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "success",
                        value = bilibili.web.space.v1.UpActivityTabResp::success
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UpRcmdBlackListReply(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.UpRcmdBlackListReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.UpRcmdBlackListReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.UpRcmdBlackListReply> {
        public val defaultInstance: bilibili.web.space.v1.UpRcmdBlackListReply by lazy { bilibili.web.space.v1.UpRcmdBlackListReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.UpRcmdBlackListReply = bilibili.web.space.v1.UpRcmdBlackListReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.UpRcmdBlackListReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.UpRcmdBlackListReply",
            messageClass = bilibili.web.space.v1.UpRcmdBlackListReply::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class UserTabReply(
    val tabType: Int = 0,
    val mid: Long = 0L,
    val tabName: String = "",
    val tabOrder: Int = 0,
    val tabCont: Long = 0L,
    val isDefault: Int = 0,
    val h5Link: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.UserTabReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.UserTabReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.UserTabReply> {
        public val defaultInstance: bilibili.web.space.v1.UserTabReply by lazy { bilibili.web.space.v1.UserTabReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.UserTabReply = bilibili.web.space.v1.UserTabReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.UserTabReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.UserTabReply",
            messageClass = bilibili.web.space.v1.UserTabReply::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "tabType",
                        value = bilibili.web.space.v1.UserTabReply::tabType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.space.v1.UserTabReply::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab_name",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "tabName",
                        value = bilibili.web.space.v1.UserTabReply::tabName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab_order",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "tabOrder",
                        value = bilibili.web.space.v1.UserTabReply::tabOrder
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "tab_cont",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "tabCont",
                        value = bilibili.web.space.v1.UserTabReply::tabCont
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_default",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "isDefault",
                        value = bilibili.web.space.v1.UserTabReply::isDefault
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "h5_link",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "h5Link",
                        value = bilibili.web.space.v1.UserTabReply::h5Link
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class UserTabReq(
    val mid: Long = 0L,
    val plat: Int = 0,
    val build: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.UserTabReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.UserTabReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.UserTabReq> {
        public val defaultInstance: bilibili.web.space.v1.UserTabReq by lazy { bilibili.web.space.v1.UserTabReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.UserTabReq = bilibili.web.space.v1.UserTabReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.UserTabReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.UserTabReq",
            messageClass = bilibili.web.space.v1.UserTabReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.space.v1.UserTabReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "plat",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "plat",
                        value = bilibili.web.space.v1.UserTabReq::plat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "build",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "build",
                        value = bilibili.web.space.v1.UserTabReq::build
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WhitelistAddReply(
    val addOk: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.WhitelistAddReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.WhitelistAddReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.WhitelistAddReply> {
        public val defaultInstance: bilibili.web.space.v1.WhitelistAddReply by lazy { bilibili.web.space.v1.WhitelistAddReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.WhitelistAddReply = bilibili.web.space.v1.WhitelistAddReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.WhitelistAddReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.WhitelistAddReply",
            messageClass = bilibili.web.space.v1.WhitelistAddReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "add_ok",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "addOk",
                        value = bilibili.web.space.v1.WhitelistAddReply::addOk
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WhitelistAddReq(
    val mid: Long = 0L,
    val stime: Long = 0L,
    val etime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.WhitelistAddReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.WhitelistAddReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.WhitelistAddReq> {
        public val defaultInstance: bilibili.web.space.v1.WhitelistAddReq by lazy { bilibili.web.space.v1.WhitelistAddReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.WhitelistAddReq = bilibili.web.space.v1.WhitelistAddReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.WhitelistAddReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.WhitelistAddReq",
            messageClass = bilibili.web.space.v1.WhitelistAddReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.space.v1.WhitelistAddReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stime",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "stime",
                        value = bilibili.web.space.v1.WhitelistAddReq::stime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "etime",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "etime",
                        value = bilibili.web.space.v1.WhitelistAddReq::etime
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WhitelistReply(
    val isWhite: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.WhitelistReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.WhitelistReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.WhitelistReply> {
        public val defaultInstance: bilibili.web.space.v1.WhitelistReply by lazy { bilibili.web.space.v1.WhitelistReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.WhitelistReply = bilibili.web.space.v1.WhitelistReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.WhitelistReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.WhitelistReply",
            messageClass = bilibili.web.space.v1.WhitelistReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_white",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isWhite",
                        value = bilibili.web.space.v1.WhitelistReply::isWhite
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WhitelistReq(
    val mid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.WhitelistReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.WhitelistReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.WhitelistReq> {
        public val defaultInstance: bilibili.web.space.v1.WhitelistReq by lazy { bilibili.web.space.v1.WhitelistReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.WhitelistReq = bilibili.web.space.v1.WhitelistReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.WhitelistReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.WhitelistReq",
            messageClass = bilibili.web.space.v1.WhitelistReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.web.space.v1.WhitelistReq::mid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WhitelistUpReply(
    val upOk: Boolean = false,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.WhitelistUpReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.WhitelistUpReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.WhitelistUpReply> {
        public val defaultInstance: bilibili.web.space.v1.WhitelistUpReply by lazy { bilibili.web.space.v1.WhitelistUpReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.WhitelistUpReply = bilibili.web.space.v1.WhitelistUpReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.WhitelistUpReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.WhitelistUpReply",
            messageClass = bilibili.web.space.v1.WhitelistUpReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up_ok",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "upOk",
                        value = bilibili.web.space.v1.WhitelistUpReply::upOk
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class WhitelistValidTimeReply(
    val isWhite: Boolean = false,
    val stime: Long = 0L,
    val etime: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.web.space.v1.WhitelistValidTimeReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.WhitelistValidTimeReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.web.space.v1.WhitelistValidTimeReply> {
        public val defaultInstance: bilibili.web.space.v1.WhitelistValidTimeReply by lazy { bilibili.web.space.v1.WhitelistValidTimeReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.web.space.v1.WhitelistValidTimeReply = bilibili.web.space.v1.WhitelistValidTimeReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.web.space.v1.WhitelistValidTimeReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.web.space.v1.WhitelistValidTimeReply",
            messageClass = bilibili.web.space.v1.WhitelistValidTimeReply::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "is_white",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "isWhite",
                        value = bilibili.web.space.v1.WhitelistValidTimeReply::isWhite
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "stime",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "stime",
                        value = bilibili.web.space.v1.WhitelistValidTimeReply::stime
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "etime",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "etime",
                        value = bilibili.web.space.v1.WhitelistValidTimeReply::etime
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForNoReply")
public fun NoReply?.orDefault(): bilibili.web.space.v1.NoReply = this ?: NoReply.defaultInstance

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
@pbandk.JsName("orDefaultForOfficialReply")
public fun OfficialReply?.orDefault(): bilibili.web.space.v1.OfficialReply = this ?: OfficialReply.defaultInstance

private fun OfficialReply.protoMergeImpl(plus: pbandk.Message?): OfficialReply = (plus as? OfficialReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OfficialReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OfficialReply {
    var id = 0L
    var uid = 0L
    var name = ""
    var icon = ""
    var scheme = ""
    var rcmd = ""
    var iosUrl = ""
    var androidUrl = ""
    var button = ""
    var deleted = ""
    var mtime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> uid = _fieldValue as Long
            3 -> name = _fieldValue as String
            4 -> icon = _fieldValue as String
            5 -> scheme = _fieldValue as String
            6 -> rcmd = _fieldValue as String
            7 -> iosUrl = _fieldValue as String
            8 -> androidUrl = _fieldValue as String
            9 -> button = _fieldValue as String
            10 -> deleted = _fieldValue as String
            11 -> mtime = _fieldValue as Long
        }
    }

    return OfficialReply(id, uid, name, icon,
        scheme, rcmd, iosUrl, androidUrl,
        button, deleted, mtime, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForOfficialRequest")
public fun OfficialRequest?.orDefault(): bilibili.web.space.v1.OfficialRequest = this ?: OfficialRequest.defaultInstance

private fun OfficialRequest.protoMergeImpl(plus: pbandk.Message?): OfficialRequest = (plus as? OfficialRequest)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun OfficialRequest.Companion.decodeWithImpl(u: pbandk.MessageDecoder): OfficialRequest {
    var mid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
        }
    }

    return OfficialRequest(mid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPhotoMall")
public fun PhotoMall?.orDefault(): bilibili.web.space.v1.PhotoMall = this ?: PhotoMall.defaultInstance

private fun PhotoMall.protoMergeImpl(plus: pbandk.Message?): PhotoMall = (plus as? PhotoMall)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PhotoMall.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PhotoMall {
    var id = 0L
    var name = ""
    var img = ""
    var nightImg = ""
    var isActivated = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> id = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> img = _fieldValue as String
            4 -> nightImg = _fieldValue as String
            5 -> isActivated = _fieldValue as Long
        }
    }

    return PhotoMall(id, name, img, nightImg,
        isActivated, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPhotoMallListReply")
public fun PhotoMallListReply?.orDefault(): bilibili.web.space.v1.PhotoMallListReply = this ?: PhotoMallListReply.defaultInstance

private fun PhotoMallListReply.protoMergeImpl(plus: pbandk.Message?): PhotoMallListReply = (plus as? PhotoMallListReply)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PhotoMallListReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PhotoMallListReply {
    var list: pbandk.ListWithSize.Builder<bilibili.web.space.v1.PhotoMall>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.web.space.v1.PhotoMall> }
        }
    }

    return PhotoMallListReply(pbandk.ListWithSize.Builder.fixed(list), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPhotoMallListReq")
public fun PhotoMallListReq?.orDefault(): bilibili.web.space.v1.PhotoMallListReq = this ?: PhotoMallListReq.defaultInstance

private fun PhotoMallListReq.protoMergeImpl(plus: pbandk.Message?): PhotoMallListReq = (plus as? PhotoMallListReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PhotoMallListReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PhotoMallListReq {
    var mobiapp = ""
    var mid = 0L
    var device = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mobiapp = _fieldValue as String
            2 -> mid = _fieldValue as Long
            3 -> device = _fieldValue as String
        }
    }

    return PhotoMallListReq(mobiapp, mid, device, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPrivacyReply")
public fun PrivacyReply?.orDefault(): bilibili.web.space.v1.PrivacyReply = this ?: PrivacyReply.defaultInstance

private fun PrivacyReply.protoMergeImpl(plus: pbandk.Message?): PrivacyReply = (plus as? PrivacyReply)?.let {
    it.copy(
        privacy = privacy + plus.privacy,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PrivacyReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PrivacyReply {
    var privacy: pbandk.MessageMap.Builder<String, Long>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> privacy = (privacy ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, Long>> }
        }
    }

    return PrivacyReply(pbandk.MessageMap.Builder.fixed(privacy), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPrivacyReplyPrivacyEntry")
public fun PrivacyReply.PrivacyEntry?.orDefault(): bilibili.web.space.v1.PrivacyReply.PrivacyEntry = this ?: PrivacyReply.PrivacyEntry.defaultInstance

private fun PrivacyReply.PrivacyEntry.protoMergeImpl(plus: pbandk.Message?): PrivacyReply.PrivacyEntry = (plus as? PrivacyReply.PrivacyEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PrivacyReply.PrivacyEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PrivacyReply.PrivacyEntry {
    var key = ""
    var value = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as Long
        }
    }

    return PrivacyReply.PrivacyEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPrivacyRequest")
public fun PrivacyRequest?.orDefault(): bilibili.web.space.v1.PrivacyRequest = this ?: PrivacyRequest.defaultInstance

private fun PrivacyRequest.protoMergeImpl(plus: pbandk.Message?): PrivacyRequest = (plus as? PrivacyRequest)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PrivacyRequest.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PrivacyRequest {
    var mid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
        }
    }

    return PrivacyRequest(mid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSetTopPhotoReq")
public fun SetTopPhotoReq?.orDefault(): bilibili.web.space.v1.SetTopPhotoReq = this ?: SetTopPhotoReq.defaultInstance

private fun SetTopPhotoReq.protoMergeImpl(plus: pbandk.Message?): SetTopPhotoReq = (plus as? SetTopPhotoReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SetTopPhotoReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SetTopPhotoReq {
    var mobiapp = ""
    var iD = 0L
    var mid = 0L
    var type = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mobiapp = _fieldValue as String
            2 -> iD = _fieldValue as Long
            3 -> mid = _fieldValue as Long
            4 -> type = _fieldValue as Int
        }
    }

    return SetTopPhotoReq(mobiapp, iD, mid, type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSpaceSettingReply")
public fun SpaceSettingReply?.orDefault(): bilibili.web.space.v1.SpaceSettingReply = this ?: SpaceSettingReply.defaultInstance

private fun SpaceSettingReply.protoMergeImpl(plus: pbandk.Message?): SpaceSettingReply = (plus as? SpaceSettingReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SpaceSettingReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SpaceSettingReply {
    var channel = 0L
    var favVideo = 0L
    var coinsVideo = 0L
    var likesVideo = 0L
    var bangumi = 0L
    var playedGame = 0L
    var groups = 0L
    var comic = 0L
    var bBq = 0L
    var dressUp = 0L
    var disableFollowing = 0L
    var livePlayback = 0L
    var closeSpaceMedal = 0L
    var onlyShowWearing = 0L
    var disableShowSchool = 0L
    var disableShowNft = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> channel = _fieldValue as Long
            2 -> favVideo = _fieldValue as Long
            3 -> coinsVideo = _fieldValue as Long
            4 -> likesVideo = _fieldValue as Long
            5 -> bangumi = _fieldValue as Long
            6 -> playedGame = _fieldValue as Long
            7 -> groups = _fieldValue as Long
            8 -> comic = _fieldValue as Long
            9 -> bBq = _fieldValue as Long
            10 -> dressUp = _fieldValue as Long
            11 -> disableFollowing = _fieldValue as Long
            12 -> livePlayback = _fieldValue as Long
            13 -> closeSpaceMedal = _fieldValue as Long
            14 -> onlyShowWearing = _fieldValue as Long
            15 -> disableShowSchool = _fieldValue as Long
            16 -> disableShowNft = _fieldValue as Long
        }
    }

    return SpaceSettingReply(channel, favVideo, coinsVideo, likesVideo,
        bangumi, playedGame, groups, comic,
        bBq, dressUp, disableFollowing, livePlayback,
        closeSpaceMedal, onlyShowWearing, disableShowSchool, disableShowNft, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSpaceSettingReq")
public fun SpaceSettingReq?.orDefault(): bilibili.web.space.v1.SpaceSettingReq = this ?: SpaceSettingReq.defaultInstance

private fun SpaceSettingReq.protoMergeImpl(plus: pbandk.Message?): SpaceSettingReq = (plus as? SpaceSettingReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SpaceSettingReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SpaceSettingReq {
    var mid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
        }
    }

    return SpaceSettingReq(mid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTopPhoto")
public fun TopPhoto?.orDefault(): bilibili.web.space.v1.TopPhoto = this ?: TopPhoto.defaultInstance

private fun TopPhoto.protoMergeImpl(plus: pbandk.Message?): TopPhoto = (plus as? TopPhoto)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TopPhoto.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TopPhoto {
    var imgUrl = ""
    var nightImgUrl = ""
    var sid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> imgUrl = _fieldValue as String
            2 -> nightImgUrl = _fieldValue as String
            3 -> sid = _fieldValue as Long
        }
    }

    return TopPhoto(imgUrl, nightImgUrl, sid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTopPhotoArc")
public fun TopPhotoArc?.orDefault(): bilibili.web.space.v1.TopPhotoArc = this ?: TopPhotoArc.defaultInstance

private fun TopPhotoArc.protoMergeImpl(plus: pbandk.Message?): TopPhotoArc = (plus as? TopPhotoArc)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TopPhotoArc.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TopPhotoArc {
    var show = false
    var aid = 0L
    var pic = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> show = _fieldValue as Boolean
            2 -> aid = _fieldValue as Long
            3 -> pic = _fieldValue as String
        }
    }

    return TopPhotoArc(show, aid, pic, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTopPhotoArcCancelReq")
public fun TopPhotoArcCancelReq?.orDefault(): bilibili.web.space.v1.TopPhotoArcCancelReq = this ?: TopPhotoArcCancelReq.defaultInstance

private fun TopPhotoArcCancelReq.protoMergeImpl(plus: pbandk.Message?): TopPhotoArcCancelReq = (plus as? TopPhotoArcCancelReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TopPhotoArcCancelReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TopPhotoArcCancelReq {
    var mid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
        }
    }

    return TopPhotoArcCancelReq(mid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTopPhotoReply")
public fun TopPhotoReply?.orDefault(): bilibili.web.space.v1.TopPhotoReply = this ?: TopPhotoReply.defaultInstance

private fun TopPhotoReply.protoMergeImpl(plus: pbandk.Message?): TopPhotoReply = (plus as? TopPhotoReply)?.let {
    it.copy(
        topPhoto = topPhoto?.plus(plus.topPhoto) ?: plus.topPhoto,
        topPhotoArc = topPhotoArc?.plus(plus.topPhotoArc) ?: plus.topPhotoArc,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TopPhotoReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TopPhotoReply {
    var topPhoto: bilibili.web.space.v1.TopPhoto? = null
    var topPhotoArc: bilibili.web.space.v1.TopPhotoArc? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> topPhoto = _fieldValue as bilibili.web.space.v1.TopPhoto
            2 -> topPhotoArc = _fieldValue as bilibili.web.space.v1.TopPhotoArc
        }
    }

    return TopPhotoReply(topPhoto, topPhotoArc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForTopPhotoReq")
public fun TopPhotoReq?.orDefault(): bilibili.web.space.v1.TopPhotoReq = this ?: TopPhotoReq.defaultInstance

private fun TopPhotoReq.protoMergeImpl(plus: pbandk.Message?): TopPhotoReq = (plus as? TopPhotoReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun TopPhotoReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): TopPhotoReq {
    var mobiapp = ""
    var mid = 0L
    var build = 0
    var device = ""
    var loginMid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mobiapp = _fieldValue as String
            2 -> mid = _fieldValue as Long
            3 -> build = _fieldValue as Int
            4 -> device = _fieldValue as String
            5 -> loginMid = _fieldValue as Long
        }
    }

    return TopPhotoReq(mobiapp, mid, build, device,
        loginMid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpActivityTabReq")
public fun UpActivityTabReq?.orDefault(): bilibili.web.space.v1.UpActivityTabReq = this ?: UpActivityTabReq.defaultInstance

private fun UpActivityTabReq.protoMergeImpl(plus: pbandk.Message?): UpActivityTabReq = (plus as? UpActivityTabReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpActivityTabReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpActivityTabReq {
    var mid = 0L
    var state = 0
    var tabCont = 0L
    var tabName = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> state = _fieldValue as Int
            3 -> tabCont = _fieldValue as Long
            4 -> tabName = _fieldValue as String
        }
    }

    return UpActivityTabReq(mid, state, tabCont, tabName, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpActivityTabResp")
public fun UpActivityTabResp?.orDefault(): bilibili.web.space.v1.UpActivityTabResp = this ?: UpActivityTabResp.defaultInstance

private fun UpActivityTabResp.protoMergeImpl(plus: pbandk.Message?): UpActivityTabResp = (plus as? UpActivityTabResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpActivityTabResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpActivityTabResp {
    var success = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> success = _fieldValue as Boolean
        }
    }

    return UpActivityTabResp(success, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUpRcmdBlackListReply")
public fun UpRcmdBlackListReply?.orDefault(): bilibili.web.space.v1.UpRcmdBlackListReply = this ?: UpRcmdBlackListReply.defaultInstance

private fun UpRcmdBlackListReply.protoMergeImpl(plus: pbandk.Message?): UpRcmdBlackListReply = (plus as? UpRcmdBlackListReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UpRcmdBlackListReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UpRcmdBlackListReply {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return UpRcmdBlackListReply(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserTabReply")
public fun UserTabReply?.orDefault(): bilibili.web.space.v1.UserTabReply = this ?: UserTabReply.defaultInstance

private fun UserTabReply.protoMergeImpl(plus: pbandk.Message?): UserTabReply = (plus as? UserTabReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserTabReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserTabReply {
    var tabType = 0
    var mid = 0L
    var tabName = ""
    var tabOrder = 0
    var tabCont = 0L
    var isDefault = 0
    var h5Link = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> tabType = _fieldValue as Int
            2 -> mid = _fieldValue as Long
            3 -> tabName = _fieldValue as String
            4 -> tabOrder = _fieldValue as Int
            5 -> tabCont = _fieldValue as Long
            6 -> isDefault = _fieldValue as Int
            7 -> h5Link = _fieldValue as String
        }
    }

    return UserTabReply(tabType, mid, tabName, tabOrder,
        tabCont, isDefault, h5Link, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForUserTabReq")
public fun UserTabReq?.orDefault(): bilibili.web.space.v1.UserTabReq = this ?: UserTabReq.defaultInstance

private fun UserTabReq.protoMergeImpl(plus: pbandk.Message?): UserTabReq = (plus as? UserTabReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun UserTabReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): UserTabReq {
    var mid = 0L
    var plat = 0
    var build = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> plat = _fieldValue as Int
            3 -> build = _fieldValue as Int
        }
    }

    return UserTabReq(mid, plat, build, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWhitelistAddReply")
public fun WhitelistAddReply?.orDefault(): bilibili.web.space.v1.WhitelistAddReply = this ?: WhitelistAddReply.defaultInstance

private fun WhitelistAddReply.protoMergeImpl(plus: pbandk.Message?): WhitelistAddReply = (plus as? WhitelistAddReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WhitelistAddReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WhitelistAddReply {
    var addOk = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> addOk = _fieldValue as Boolean
        }
    }

    return WhitelistAddReply(addOk, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWhitelistAddReq")
public fun WhitelistAddReq?.orDefault(): bilibili.web.space.v1.WhitelistAddReq = this ?: WhitelistAddReq.defaultInstance

private fun WhitelistAddReq.protoMergeImpl(plus: pbandk.Message?): WhitelistAddReq = (plus as? WhitelistAddReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WhitelistAddReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WhitelistAddReq {
    var mid = 0L
    var stime = 0L
    var etime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
            2 -> stime = _fieldValue as Long
            3 -> etime = _fieldValue as Long
        }
    }

    return WhitelistAddReq(mid, stime, etime, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWhitelistReply")
public fun WhitelistReply?.orDefault(): bilibili.web.space.v1.WhitelistReply = this ?: WhitelistReply.defaultInstance

private fun WhitelistReply.protoMergeImpl(plus: pbandk.Message?): WhitelistReply = (plus as? WhitelistReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WhitelistReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WhitelistReply {
    var isWhite = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isWhite = _fieldValue as Boolean
        }
    }

    return WhitelistReply(isWhite, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWhitelistReq")
public fun WhitelistReq?.orDefault(): bilibili.web.space.v1.WhitelistReq = this ?: WhitelistReq.defaultInstance

private fun WhitelistReq.protoMergeImpl(plus: pbandk.Message?): WhitelistReq = (plus as? WhitelistReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WhitelistReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WhitelistReq {
    var mid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> mid = _fieldValue as Long
        }
    }

    return WhitelistReq(mid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWhitelistUpReply")
public fun WhitelistUpReply?.orDefault(): bilibili.web.space.v1.WhitelistUpReply = this ?: WhitelistUpReply.defaultInstance

private fun WhitelistUpReply.protoMergeImpl(plus: pbandk.Message?): WhitelistUpReply = (plus as? WhitelistUpReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WhitelistUpReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WhitelistUpReply {
    var upOk = false

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> upOk = _fieldValue as Boolean
        }
    }

    return WhitelistUpReply(upOk, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForWhitelistValidTimeReply")
public fun WhitelistValidTimeReply?.orDefault(): bilibili.web.space.v1.WhitelistValidTimeReply = this ?: WhitelistValidTimeReply.defaultInstance

private fun WhitelistValidTimeReply.protoMergeImpl(plus: pbandk.Message?): WhitelistValidTimeReply = (plus as? WhitelistValidTimeReply)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun WhitelistValidTimeReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): WhitelistValidTimeReply {
    var isWhite = false
    var stime = 0L
    var etime = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> isWhite = _fieldValue as Boolean
            2 -> stime = _fieldValue as Long
            3 -> etime = _fieldValue as Long
        }
    }

    return WhitelistValidTimeReply(isWhite, stime, etime, unknownFields)
}
