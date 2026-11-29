@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.metadata.device

@pbandk.Export
public data class Device(
    val appId: Int = 0,
    val build: Int = 0,
    val buvid: String = "",
    val mobiApp: String = "",
    val platform: String = "",
    val device: String = "",
    val channel: String = "",
    val brand: String = "",
    val model: String = "",
    val osver: String = "",
    val fpLocal: String = "",
    val fpRemote: String = "",
    val versionName: String = "",
    val fp: String = "",
    val fts: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.metadata.device.Device = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.device.Device> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.metadata.device.Device> {
        public val defaultInstance: bilibili.metadata.device.Device by lazy { bilibili.metadata.device.Device() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.metadata.device.Device = bilibili.metadata.device.Device.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.metadata.device.Device> = pbandk.MessageDescriptor(
            fullName = "bilibili.metadata.device.Device",
            messageClass = bilibili.metadata.device.Device::class,
            messageCompanion = this,
            fields = buildList(15) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "app_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "appId",
                        value = bilibili.metadata.device.Device::appId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "build",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "build",
                        value = bilibili.metadata.device.Device::build
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "buvid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "buvid",
                        value = bilibili.metadata.device.Device::buvid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mobi_app",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "mobiApp",
                        value = bilibili.metadata.device.Device::mobiApp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "platform",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "platform",
                        value = bilibili.metadata.device.Device::platform
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "device",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "device",
                        value = bilibili.metadata.device.Device::device
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "channel",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "channel",
                        value = bilibili.metadata.device.Device::channel
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "brand",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "brand",
                        value = bilibili.metadata.device.Device::brand
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "model",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "model",
                        value = bilibili.metadata.device.Device::model
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "osver",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "osver",
                        value = bilibili.metadata.device.Device::osver
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fp_local",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fpLocal",
                        value = bilibili.metadata.device.Device::fpLocal
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fp_remote",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fpRemote",
                        value = bilibili.metadata.device.Device::fpRemote
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "version_name",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "versionName",
                        value = bilibili.metadata.device.Device::versionName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fp",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "fp",
                        value = bilibili.metadata.device.Device::fp
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "fts",
                        number = 15,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "fts",
                        value = bilibili.metadata.device.Device::fts
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForDevice")
public fun Device?.orDefault(): bilibili.metadata.device.Device = this ?: Device.defaultInstance

private fun Device.protoMergeImpl(plus: pbandk.Message?): Device = (plus as? Device)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Device.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Device {
    var appId = 0
    var build = 0
    var buvid = ""
    var mobiApp = ""
    var platform = ""
    var device = ""
    var channel = ""
    var brand = ""
    var model = ""
    var osver = ""
    var fpLocal = ""
    var fpRemote = ""
    var versionName = ""
    var fp = ""
    var fts = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> appId = _fieldValue as Int
            2 -> build = _fieldValue as Int
            3 -> buvid = _fieldValue as String
            4 -> mobiApp = _fieldValue as String
            5 -> platform = _fieldValue as String
            6 -> device = _fieldValue as String
            7 -> channel = _fieldValue as String
            8 -> brand = _fieldValue as String
            9 -> model = _fieldValue as String
            10 -> osver = _fieldValue as String
            11 -> fpLocal = _fieldValue as String
            12 -> fpRemote = _fieldValue as String
            13 -> versionName = _fieldValue as String
            14 -> fp = _fieldValue as String
            15 -> fts = _fieldValue as Long
        }
    }

    return Device(appId, build, buvid, mobiApp,
        platform, device, channel, brand,
        model, osver, fpLocal, fpRemote,
        versionName, fp, fts, unknownFields)
}
