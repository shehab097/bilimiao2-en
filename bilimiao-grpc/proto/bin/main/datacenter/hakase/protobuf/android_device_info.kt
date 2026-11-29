@file:OptIn(pbandk.PublicForGeneratedCode::class)

package datacenter.hakase.protobuf

@pbandk.Export
public data class AndroidDeviceInfo(
    val sdkver: String = "",
    val appId: String = "",
    val appVersion: String = "",
    val appVersionCode: String = "",
    val mid: String = "",
    val chid: String = "",
    val fts: Long = 0L,
    val buvidLocal: String = "",
    val first: Int = 0,
    val proc: String = "",
    val net: String = "",
    val band: String = "",
    val osver: String = "",
    val t: Long = 0L,
    val cpuCount: Int = 0,
    val model: String = "",
    val brand: String = "",
    val screen: String = "",
    val cpuModel: String = "",
    val btmac: String = "",
    val boot: Long = 0L,
    val emu: String = "",
    val oid: String = "",
    val network: String = "",
    val mem: Long = 0L,
    val sensor: String = "",
    val cpuFreq: Long = 0L,
    val cpuVendor: String = "",
    val sim: String = "",
    val brightness: Int = 0,
    val props: Map<String, String> = emptyMap(),
    val sys: Map<String, String> = emptyMap(),
    val wifimac: String = "",
    val adid: String = "",
    val os: String = "",
    val imei: String = "",
    val cell: String = "",
    val imsi: String = "",
    val iccid: String = "",
    val camcnt: Int = 0,
    val campx: String = "",
    val totalSpace: Long = 0L,
    val axposed: String = "",
    val maps: String = "",
    val files: String = "",
    val virtual: String = "",
    val virtualproc: String = "",
    val gadid: String = "",
    val glimit: String = "",
    val apps: String = "",
    val guid: String = "",
    val uid: String = "",
    val root: Int = 0,
    val camzoom: String = "",
    val camlight: String = "",
    val oaid: String = "",
    val udid: String = "",
    val vaid: String = "",
    val aaid: String = "",
    val androidapp20: String = "",
    val androidappcnt: Int = 0,
    val androidsysapp20: String = "",
    val battery: Int = 0,
    val batteryState: String = "",
    val bssid: String = "",
    val buildId: String = "",
    val countryIso: String = "",
    val freeMemory: Long = 0L,
    val fstorage: String = "",
    val kernelVersion: String = "",
    val languages: String = "",
    val mac: String = "",
    val ssid: String = "",
    val systemvolume: Int = 0,
    val wifimaclist: String = "",
    val memory: Long = 0L,
    val strBattery: String = "",
    val isRoot: Boolean = false,
    val strBrightness: String = "",
    val strAppId: String = "",
    val ip: String = "",
    val userAgent: String = "",
    val lightIntensity: String = "",
    val deviceAngle: List<Float> = emptyList(),
    val gpsSensor: Long = 0L,
    val speedSensor: Long = 0L,
    val linearSpeedSensor: Long = 0L,
    val gyroscopeSensor: Long = 0L,
    val biometric: Long = 0L,
    val biometrics: List<String> = emptyList(),
    val lastDumpTs: Long = 0L,
    val location: String = "",
    val country: String = "",
    val city: String = "",
    val dataActivityState: Int = 0,
    val dataConnectState: Int = 0,
    val dataNetworkType: Int = 0,
    val voiceNetworkType: Int = 0,
    val voiceServiceState: Int = 0,
    val usbConnected: Int = 0,
    val adbEnabled: Int = 0,
    val uiVersion: String = "",
    val accessibilityService: List<String> = emptyList(),
    val sensorsInfo: List<datacenter.hakase.protobuf.SensorInfo> = emptyList(),
    val drmid: String = "",
    val batteryPresent: Boolean = false,
    val batteryTechnology: String = "",
    val batteryTemperature: Int = 0,
    val batteryVoltage: Int = 0,
    val batteryPlugged: Int = 0,
    val batteryHealth: Int = 0,
    val cpuAbiList: List<String> = emptyList(),
    val cpuAbiLibc: String = "",
    val cpuAbiLibc64: String = "",
    val cpuProcessor: String = "",
    val cpuModelName: String = "",
    val cpuHardware: String = "",
    val cpuFeatures: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): datacenter.hakase.protobuf.AndroidDeviceInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<datacenter.hakase.protobuf.AndroidDeviceInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<datacenter.hakase.protobuf.AndroidDeviceInfo> {
        public val defaultInstance: datacenter.hakase.protobuf.AndroidDeviceInfo by lazy { datacenter.hakase.protobuf.AndroidDeviceInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): datacenter.hakase.protobuf.AndroidDeviceInfo = datacenter.hakase.protobuf.AndroidDeviceInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<datacenter.hakase.protobuf.AndroidDeviceInfo> = pbandk.MessageDescriptor(
            fullName = "datacenter.hakase.protobuf.AndroidDeviceInfo",
            messageClass = datacenter.hakase.protobuf.AndroidDeviceInfo::class,
            messageCompanion = this,
            fields = buildList(118) {
                addFields0()
                addFields1()
            }
        )

        private fun MutableList<pbandk.FieldDescriptor<datacenter.hakase.protobuf.AndroidDeviceInfo, *>>.addFields0() {
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "sdkver",
                    number = 1,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "sdkver",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::sdkver
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "app_id",
                    number = 2,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "appId",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::appId
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "app_version",
                    number = 3,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "appVersion",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::appVersion
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "app_version_code",
                    number = 4,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "appVersionCode",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::appVersionCode
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "mid",
                    number = 5,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "mid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::mid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "chid",
                    number = 6,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "chid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::chid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "fts",
                    number = 7,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "fts",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::fts
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "buvid_local",
                    number = 8,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "buvidLocal",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::buvidLocal
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "first",
                    number = 9,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "first",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::first
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "proc",
                    number = 10,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "proc",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::proc
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "net",
                    number = 11,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "net",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::net
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "band",
                    number = 12,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "band",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::band
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "osver",
                    number = 13,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "osver",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::osver
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "t",
                    number = 14,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "t",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::t
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "cpu_count",
                    number = 15,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "cpuCount",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::cpuCount
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "model",
                    number = 16,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "model",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::model
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "brand",
                    number = 17,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "brand",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::brand
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "screen",
                    number = 18,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "screen",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::screen
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "cpu_model",
                    number = 19,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "cpuModel",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::cpuModel
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "btmac",
                    number = 20,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "btmac",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::btmac
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "boot",
                    number = 21,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "boot",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::boot
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "emu",
                    number = 22,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "emu",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::emu
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "oid",
                    number = 23,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "oid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::oid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "network",
                    number = 24,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "network",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::network
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "mem",
                    number = 25,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "mem",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::mem
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "sensor",
                    number = 26,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "sensor",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::sensor
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "cpu_freq",
                    number = 27,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "cpuFreq",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::cpuFreq
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "cpu_vendor",
                    number = 28,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "cpuVendor",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::cpuVendor
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "sim",
                    number = 29,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "sim",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::sim
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "brightness",
                    number = 30,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "brightness",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::brightness
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "props",
                    number = 31,
                    type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                    jsonName = "props",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::props
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "sys",
                    number = 32,
                    type = pbandk.FieldDescriptor.Type.Map<String, String>(keyType = pbandk.FieldDescriptor.Type.Primitive.String(), valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                    jsonName = "sys",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::sys
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "wifimac",
                    number = 33,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "wifimac",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::wifimac
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "adid",
                    number = 34,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "adid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::adid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "os",
                    number = 35,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "os",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::os
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "imei",
                    number = 36,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "imei",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::imei
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "cell",
                    number = 37,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "cell",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::cell
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "imsi",
                    number = 38,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "imsi",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::imsi
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "iccid",
                    number = 39,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "iccid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::iccid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "camcnt",
                    number = 40,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "camcnt",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::camcnt
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "campx",
                    number = 41,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "campx",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::campx
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "total_space",
                    number = 42,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "totalSpace",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::totalSpace
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "axposed",
                    number = 43,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "axposed",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::axposed
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "maps",
                    number = 44,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "maps",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::maps
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "files",
                    number = 45,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "files",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::files
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "virtual",
                    number = 46,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "virtual",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::virtual
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "virtualproc",
                    number = 47,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "virtualproc",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::virtualproc
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "gadid",
                    number = 48,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "gadid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::gadid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "glimit",
                    number = 49,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "glimit",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::glimit
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "apps",
                    number = 50,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "apps",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::apps
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "guid",
                    number = 51,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "guid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::guid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "uid",
                    number = 52,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "uid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::uid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "root",
                    number = 53,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "root",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::root
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "camzoom",
                    number = 54,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "camzoom",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::camzoom
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "camlight",
                    number = 55,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "camlight",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::camlight
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "oaid",
                    number = 56,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "oaid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::oaid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "udid",
                    number = 57,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "udid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::udid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "vaid",
                    number = 58,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "vaid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::vaid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "aaid",
                    number = 59,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "aaid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::aaid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "androidapp20",
                    number = 60,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "androidapp20",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::androidapp20
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "androidappcnt",
                    number = 61,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "androidappcnt",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::androidappcnt
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "androidsysapp20",
                    number = 62,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "androidsysapp20",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::androidsysapp20
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "battery",
                    number = 63,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "battery",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::battery
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "battery_state",
                    number = 64,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "batteryState",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::batteryState
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "bssid",
                    number = 65,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "bssid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::bssid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "build_id",
                    number = 67,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "buildId",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::buildId
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "country_iso",
                    number = 68,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "countryIso",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::countryIso
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "free_memory",
                    number = 70,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "freeMemory",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::freeMemory
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "fstorage",
                    number = 71,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "fstorage",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::fstorage
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "kernel_version",
                    number = 74,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "kernelVersion",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::kernelVersion
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "languages",
                    number = 75,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "languages",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::languages
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "mac",
                    number = 76,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "mac",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::mac
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "ssid",
                    number = 79,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "ssid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::ssid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "systemvolume",
                    number = 80,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "systemvolume",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::systemvolume
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "wifimaclist",
                    number = 81,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "wifimaclist",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::wifimaclist
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "memory",
                    number = 82,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "memory",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::memory
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "str_battery",
                    number = 83,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "strBattery",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::strBattery
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "is_root",
                    number = 84,
                    type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                    jsonName = "isRoot",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::isRoot
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "str_brightness",
                    number = 85,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "strBrightness",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::strBrightness
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "str_app_id",
                    number = 86,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "strAppId",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::strAppId
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "ip",
                    number = 87,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "ip",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::ip
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "user_agent",
                    number = 88,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "userAgent",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::userAgent
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "light_intensity",
                    number = 89,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "lightIntensity",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::lightIntensity
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "device_angle",
                    number = 90,
                    type = pbandk.FieldDescriptor.Type.Repeated<Float>(valueType = pbandk.FieldDescriptor.Type.Primitive.Float(), packed = true),
                    jsonName = "deviceAngle",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::deviceAngle
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "gps_sensor",
                    number = 91,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "gpsSensor",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::gpsSensor
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "speed_sensor",
                    number = 92,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "speedSensor",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::speedSensor
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "linear_speed_sensor",
                    number = 93,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "linearSpeedSensor",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::linearSpeedSensor
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "gyroscope_sensor",
                    number = 94,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "gyroscopeSensor",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::gyroscopeSensor
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "biometric",
                    number = 95,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "biometric",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::biometric
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "biometrics",
                    number = 96,
                    type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                    jsonName = "biometrics",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::biometrics
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "last_dump_ts",
                    number = 97,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                    jsonName = "lastDumpTs",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::lastDumpTs
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "location",
                    number = 98,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "location",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::location
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "country",
                    number = 99,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "country",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::country
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "city",
                    number = 100,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "city",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::city
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "data_activity_state",
                    number = 101,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "dataActivityState",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::dataActivityState
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "data_connect_state",
                    number = 102,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "dataConnectState",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::dataConnectState
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "data_network_type",
                    number = 103,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "dataNetworkType",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::dataNetworkType
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "voice_network_type",
                    number = 104,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "voiceNetworkType",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::voiceNetworkType
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "voice_service_state",
                    number = 105,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "voiceServiceState",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::voiceServiceState
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "usb_connected",
                    number = 106,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "usbConnected",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::usbConnected
                )
            )
        }

        private fun MutableList<pbandk.FieldDescriptor<datacenter.hakase.protobuf.AndroidDeviceInfo, *>>.addFields1() {
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "adb_enabled",
                    number = 107,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "adbEnabled",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::adbEnabled
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "ui_version",
                    number = 108,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "uiVersion",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::uiVersion
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "accessibility_service",
                    number = 109,
                    type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                    jsonName = "accessibilityService",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::accessibilityService
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "sensors_info",
                    number = 110,
                    type = pbandk.FieldDescriptor.Type.Repeated<datacenter.hakase.protobuf.SensorInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = datacenter.hakase.protobuf.SensorInfo.Companion)),
                    jsonName = "sensorsInfo",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::sensorsInfo
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "drmid",
                    number = 111,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "drmid",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::drmid
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "battery_present",
                    number = 112,
                    type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                    jsonName = "batteryPresent",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::batteryPresent
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "battery_technology",
                    number = 113,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "batteryTechnology",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::batteryTechnology
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "battery_temperature",
                    number = 114,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "batteryTemperature",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::batteryTemperature
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "battery_voltage",
                    number = 115,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "batteryVoltage",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::batteryVoltage
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "battery_plugged",
                    number = 116,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "batteryPlugged",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::batteryPlugged
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "battery_health",
                    number = 117,
                    type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                    jsonName = "batteryHealth",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::batteryHealth
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "cpu_abi_list",
                    number = 118,
                    type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                    jsonName = "cpuAbiList",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::cpuAbiList
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "cpu_abi_libc",
                    number = 119,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "cpuAbiLibc",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::cpuAbiLibc
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "cpu_abi_libc64",
                    number = 120,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "cpuAbiLibc64",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::cpuAbiLibc64
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "cpu_processor",
                    number = 121,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "cpuProcessor",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::cpuProcessor
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "cpu_model_name",
                    number = 122,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "cpuModelName",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::cpuModelName
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "cpu_hardware",
                    number = 123,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "cpuHardware",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::cpuHardware
                )
            )
            add(
                pbandk.FieldDescriptor(
                    messageDescriptor = this@Companion::descriptor,
                    name = "cpu_features",
                    number = 124,
                    type = pbandk.FieldDescriptor.Type.Primitive.String(),
                    jsonName = "cpuFeatures",
                    value = datacenter.hakase.protobuf.AndroidDeviceInfo::cpuFeatures
                )
            )
        }
    }

    public data class PropsEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): datacenter.hakase.protobuf.AndroidDeviceInfo.PropsEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<datacenter.hakase.protobuf.AndroidDeviceInfo.PropsEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<datacenter.hakase.protobuf.AndroidDeviceInfo.PropsEntry> {
            public val defaultInstance: datacenter.hakase.protobuf.AndroidDeviceInfo.PropsEntry by lazy { datacenter.hakase.protobuf.AndroidDeviceInfo.PropsEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): datacenter.hakase.protobuf.AndroidDeviceInfo.PropsEntry = datacenter.hakase.protobuf.AndroidDeviceInfo.PropsEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<datacenter.hakase.protobuf.AndroidDeviceInfo.PropsEntry> = pbandk.MessageDescriptor(
                fullName = "datacenter.hakase.protobuf.AndroidDeviceInfo.PropsEntry",
                messageClass = datacenter.hakase.protobuf.AndroidDeviceInfo.PropsEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = datacenter.hakase.protobuf.AndroidDeviceInfo.PropsEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = datacenter.hakase.protobuf.AndroidDeviceInfo.PropsEntry::value
                        )
                    )
                }
            )
        }
    }

    public data class SysEntry(
        override val key: String = "",
        override val value: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<String, String> {
        override operator fun plus(other: pbandk.Message?): datacenter.hakase.protobuf.AndroidDeviceInfo.SysEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<datacenter.hakase.protobuf.AndroidDeviceInfo.SysEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<datacenter.hakase.protobuf.AndroidDeviceInfo.SysEntry> {
            public val defaultInstance: datacenter.hakase.protobuf.AndroidDeviceInfo.SysEntry by lazy { datacenter.hakase.protobuf.AndroidDeviceInfo.SysEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): datacenter.hakase.protobuf.AndroidDeviceInfo.SysEntry = datacenter.hakase.protobuf.AndroidDeviceInfo.SysEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<datacenter.hakase.protobuf.AndroidDeviceInfo.SysEntry> = pbandk.MessageDescriptor(
                fullName = "datacenter.hakase.protobuf.AndroidDeviceInfo.SysEntry",
                messageClass = datacenter.hakase.protobuf.AndroidDeviceInfo.SysEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "key",
                            value = datacenter.hakase.protobuf.AndroidDeviceInfo.SysEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "value",
                            value = datacenter.hakase.protobuf.AndroidDeviceInfo.SysEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class SensorInfo(
    val name: String = "",
    val vendor: String = "",
    val version: Int = 0,
    val type: Int = 0,
    val maxRange: Float = 0.0F,
    val resolution: Float = 0.0F,
    val power: Float = 0.0F,
    val minDelay: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): datacenter.hakase.protobuf.SensorInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<datacenter.hakase.protobuf.SensorInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<datacenter.hakase.protobuf.SensorInfo> {
        public val defaultInstance: datacenter.hakase.protobuf.SensorInfo by lazy { datacenter.hakase.protobuf.SensorInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): datacenter.hakase.protobuf.SensorInfo = datacenter.hakase.protobuf.SensorInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<datacenter.hakase.protobuf.SensorInfo> = pbandk.MessageDescriptor(
            fullName = "datacenter.hakase.protobuf.SensorInfo",
            messageClass = datacenter.hakase.protobuf.SensorInfo::class,
            messageCompanion = this,
            fields = buildList(8) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = datacenter.hakase.protobuf.SensorInfo::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "vendor",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "vendor",
                        value = datacenter.hakase.protobuf.SensorInfo::vendor
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "version",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "version",
                        value = datacenter.hakase.protobuf.SensorInfo::version
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = datacenter.hakase.protobuf.SensorInfo::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "max_range",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "maxRange",
                        value = datacenter.hakase.protobuf.SensorInfo::maxRange
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "resolution",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "resolution",
                        value = datacenter.hakase.protobuf.SensorInfo::resolution
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "power",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "power",
                        value = datacenter.hakase.protobuf.SensorInfo::power
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "min_delay",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "minDelay",
                        value = datacenter.hakase.protobuf.SensorInfo::minDelay
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForAndroidDeviceInfo")
public fun AndroidDeviceInfo?.orDefault(): datacenter.hakase.protobuf.AndroidDeviceInfo = this ?: AndroidDeviceInfo.defaultInstance

private fun AndroidDeviceInfo.protoMergeImpl(plus: pbandk.Message?): AndroidDeviceInfo = (plus as? AndroidDeviceInfo)?.let {
    it.copy(
        props = props + plus.props,
        sys = sys + plus.sys,
        deviceAngle = deviceAngle + plus.deviceAngle,
        biometrics = biometrics + plus.biometrics,
        accessibilityService = accessibilityService + plus.accessibilityService,
        sensorsInfo = sensorsInfo + plus.sensorsInfo,
        cpuAbiList = cpuAbiList + plus.cpuAbiList,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AndroidDeviceInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AndroidDeviceInfo {
    var sdkver = ""
    var appId = ""
    var appVersion = ""
    var appVersionCode = ""
    var mid = ""
    var chid = ""
    var fts = 0L
    var buvidLocal = ""
    var first = 0
    var proc = ""
    var net = ""
    var band = ""
    var osver = ""
    var t = 0L
    var cpuCount = 0
    var model = ""
    var brand = ""
    var screen = ""
    var cpuModel = ""
    var btmac = ""
    var boot = 0L
    var emu = ""
    var oid = ""
    var network = ""
    var mem = 0L
    var sensor = ""
    var cpuFreq = 0L
    var cpuVendor = ""
    var sim = ""
    var brightness = 0
    var props: pbandk.MessageMap.Builder<String, String>? = null
    var sys: pbandk.MessageMap.Builder<String, String>? = null
    var wifimac = ""
    var adid = ""
    var os = ""
    var imei = ""
    var cell = ""
    var imsi = ""
    var iccid = ""
    var camcnt = 0
    var campx = ""
    var totalSpace = 0L
    var axposed = ""
    var maps = ""
    var files = ""
    var virtual = ""
    var virtualproc = ""
    var gadid = ""
    var glimit = ""
    var apps = ""
    var guid = ""
    var uid = ""
    var root = 0
    var camzoom = ""
    var camlight = ""
    var oaid = ""
    var udid = ""
    var vaid = ""
    var aaid = ""
    var androidapp20 = ""
    var androidappcnt = 0
    var androidsysapp20 = ""
    var battery = 0
    var batteryState = ""
    var bssid = ""
    var buildId = ""
    var countryIso = ""
    var freeMemory = 0L
    var fstorage = ""
    var kernelVersion = ""
    var languages = ""
    var mac = ""
    var ssid = ""
    var systemvolume = 0
    var wifimaclist = ""
    var memory = 0L
    var strBattery = ""
    var isRoot = false
    var strBrightness = ""
    var strAppId = ""
    var ip = ""
    var userAgent = ""
    var lightIntensity = ""
    var deviceAngle: pbandk.ListWithSize.Builder<Float>? = null
    var gpsSensor = 0L
    var speedSensor = 0L
    var linearSpeedSensor = 0L
    var gyroscopeSensor = 0L
    var biometric = 0L
    var biometrics: pbandk.ListWithSize.Builder<String>? = null
    var lastDumpTs = 0L
    var location = ""
    var country = ""
    var city = ""
    var dataActivityState = 0
    var dataConnectState = 0
    var dataNetworkType = 0
    var voiceNetworkType = 0
    var voiceServiceState = 0
    var usbConnected = 0
    var adbEnabled = 0
    var uiVersion = ""
    var accessibilityService: pbandk.ListWithSize.Builder<String>? = null
    var sensorsInfo: pbandk.ListWithSize.Builder<datacenter.hakase.protobuf.SensorInfo>? = null
    var drmid = ""
    var batteryPresent = false
    var batteryTechnology = ""
    var batteryTemperature = 0
    var batteryVoltage = 0
    var batteryPlugged = 0
    var batteryHealth = 0
    var cpuAbiList: pbandk.ListWithSize.Builder<String>? = null
    var cpuAbiLibc = ""
    var cpuAbiLibc64 = ""
    var cpuProcessor = ""
    var cpuModelName = ""
    var cpuHardware = ""
    var cpuFeatures = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> sdkver = _fieldValue as String
            2 -> appId = _fieldValue as String
            3 -> appVersion = _fieldValue as String
            4 -> appVersionCode = _fieldValue as String
            5 -> mid = _fieldValue as String
            6 -> chid = _fieldValue as String
            7 -> fts = _fieldValue as Long
            8 -> buvidLocal = _fieldValue as String
            9 -> first = _fieldValue as Int
            10 -> proc = _fieldValue as String
            11 -> net = _fieldValue as String
            12 -> band = _fieldValue as String
            13 -> osver = _fieldValue as String
            14 -> t = _fieldValue as Long
            15 -> cpuCount = _fieldValue as Int
            16 -> model = _fieldValue as String
            17 -> brand = _fieldValue as String
            18 -> screen = _fieldValue as String
            19 -> cpuModel = _fieldValue as String
            20 -> btmac = _fieldValue as String
            21 -> boot = _fieldValue as Long
            22 -> emu = _fieldValue as String
            23 -> oid = _fieldValue as String
            24 -> network = _fieldValue as String
            25 -> mem = _fieldValue as Long
            26 -> sensor = _fieldValue as String
            27 -> cpuFreq = _fieldValue as Long
            28 -> cpuVendor = _fieldValue as String
            29 -> sim = _fieldValue as String
            30 -> brightness = _fieldValue as Int
            31 -> props = (props ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
            32 -> sys = (sys ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<String, String>> }
            33 -> wifimac = _fieldValue as String
            34 -> adid = _fieldValue as String
            35 -> os = _fieldValue as String
            36 -> imei = _fieldValue as String
            37 -> cell = _fieldValue as String
            38 -> imsi = _fieldValue as String
            39 -> iccid = _fieldValue as String
            40 -> camcnt = _fieldValue as Int
            41 -> campx = _fieldValue as String
            42 -> totalSpace = _fieldValue as Long
            43 -> axposed = _fieldValue as String
            44 -> maps = _fieldValue as String
            45 -> files = _fieldValue as String
            46 -> virtual = _fieldValue as String
            47 -> virtualproc = _fieldValue as String
            48 -> gadid = _fieldValue as String
            49 -> glimit = _fieldValue as String
            50 -> apps = _fieldValue as String
            51 -> guid = _fieldValue as String
            52 -> uid = _fieldValue as String
            53 -> root = _fieldValue as Int
            54 -> camzoom = _fieldValue as String
            55 -> camlight = _fieldValue as String
            56 -> oaid = _fieldValue as String
            57 -> udid = _fieldValue as String
            58 -> vaid = _fieldValue as String
            59 -> aaid = _fieldValue as String
            60 -> androidapp20 = _fieldValue as String
            61 -> androidappcnt = _fieldValue as Int
            62 -> androidsysapp20 = _fieldValue as String
            63 -> battery = _fieldValue as Int
            64 -> batteryState = _fieldValue as String
            65 -> bssid = _fieldValue as String
            67 -> buildId = _fieldValue as String
            68 -> countryIso = _fieldValue as String
            70 -> freeMemory = _fieldValue as Long
            71 -> fstorage = _fieldValue as String
            74 -> kernelVersion = _fieldValue as String
            75 -> languages = _fieldValue as String
            76 -> mac = _fieldValue as String
            79 -> ssid = _fieldValue as String
            80 -> systemvolume = _fieldValue as Int
            81 -> wifimaclist = _fieldValue as String
            82 -> memory = _fieldValue as Long
            83 -> strBattery = _fieldValue as String
            84 -> isRoot = _fieldValue as Boolean
            85 -> strBrightness = _fieldValue as String
            86 -> strAppId = _fieldValue as String
            87 -> ip = _fieldValue as String
            88 -> userAgent = _fieldValue as String
            89 -> lightIntensity = _fieldValue as String
            90 -> deviceAngle = (deviceAngle ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Float> }
            91 -> gpsSensor = _fieldValue as Long
            92 -> speedSensor = _fieldValue as Long
            93 -> linearSpeedSensor = _fieldValue as Long
            94 -> gyroscopeSensor = _fieldValue as Long
            95 -> biometric = _fieldValue as Long
            96 -> biometrics = (biometrics ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            97 -> lastDumpTs = _fieldValue as Long
            98 -> location = _fieldValue as String
            99 -> country = _fieldValue as String
            100 -> city = _fieldValue as String
            101 -> dataActivityState = _fieldValue as Int
            102 -> dataConnectState = _fieldValue as Int
            103 -> dataNetworkType = _fieldValue as Int
            104 -> voiceNetworkType = _fieldValue as Int
            105 -> voiceServiceState = _fieldValue as Int
            106 -> usbConnected = _fieldValue as Int
            107 -> adbEnabled = _fieldValue as Int
            108 -> uiVersion = _fieldValue as String
            109 -> accessibilityService = (accessibilityService ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            110 -> sensorsInfo = (sensorsInfo ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<datacenter.hakase.protobuf.SensorInfo> }
            111 -> drmid = _fieldValue as String
            112 -> batteryPresent = _fieldValue as Boolean
            113 -> batteryTechnology = _fieldValue as String
            114 -> batteryTemperature = _fieldValue as Int
            115 -> batteryVoltage = _fieldValue as Int
            116 -> batteryPlugged = _fieldValue as Int
            117 -> batteryHealth = _fieldValue as Int
            118 -> cpuAbiList = (cpuAbiList ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            119 -> cpuAbiLibc = _fieldValue as String
            120 -> cpuAbiLibc64 = _fieldValue as String
            121 -> cpuProcessor = _fieldValue as String
            122 -> cpuModelName = _fieldValue as String
            123 -> cpuHardware = _fieldValue as String
            124 -> cpuFeatures = _fieldValue as String
        }
    }

    return AndroidDeviceInfo(sdkver, appId, appVersion, appVersionCode,
        mid, chid, fts, buvidLocal,
        first, proc, net, band,
        osver, t, cpuCount, model,
        brand, screen, cpuModel, btmac,
        boot, emu, oid, network,
        mem, sensor, cpuFreq, cpuVendor,
        sim, brightness, pbandk.MessageMap.Builder.fixed(props), pbandk.MessageMap.Builder.fixed(sys),
        wifimac, adid, os, imei,
        cell, imsi, iccid, camcnt,
        campx, totalSpace, axposed, maps,
        files, virtual, virtualproc, gadid,
        glimit, apps, guid, uid,
        root, camzoom, camlight, oaid,
        udid, vaid, aaid, androidapp20,
        androidappcnt, androidsysapp20, battery, batteryState,
        bssid, buildId, countryIso, freeMemory,
        fstorage, kernelVersion, languages, mac,
        ssid, systemvolume, wifimaclist, memory,
        strBattery, isRoot, strBrightness, strAppId,
        ip, userAgent, lightIntensity, pbandk.ListWithSize.Builder.fixed(deviceAngle),
        gpsSensor, speedSensor, linearSpeedSensor, gyroscopeSensor,
        biometric, pbandk.ListWithSize.Builder.fixed(biometrics), lastDumpTs, location,
        country, city, dataActivityState, dataConnectState,
        dataNetworkType, voiceNetworkType, voiceServiceState, usbConnected,
        adbEnabled, uiVersion, pbandk.ListWithSize.Builder.fixed(accessibilityService), pbandk.ListWithSize.Builder.fixed(sensorsInfo),
        drmid, batteryPresent, batteryTechnology, batteryTemperature,
        batteryVoltage, batteryPlugged, batteryHealth, pbandk.ListWithSize.Builder.fixed(cpuAbiList),
        cpuAbiLibc, cpuAbiLibc64, cpuProcessor, cpuModelName,
        cpuHardware, cpuFeatures, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAndroidDeviceInfoPropsEntry")
public fun AndroidDeviceInfo.PropsEntry?.orDefault(): datacenter.hakase.protobuf.AndroidDeviceInfo.PropsEntry = this ?: AndroidDeviceInfo.PropsEntry.defaultInstance

private fun AndroidDeviceInfo.PropsEntry.protoMergeImpl(plus: pbandk.Message?): AndroidDeviceInfo.PropsEntry = (plus as? AndroidDeviceInfo.PropsEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AndroidDeviceInfo.PropsEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AndroidDeviceInfo.PropsEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return AndroidDeviceInfo.PropsEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAndroidDeviceInfoSysEntry")
public fun AndroidDeviceInfo.SysEntry?.orDefault(): datacenter.hakase.protobuf.AndroidDeviceInfo.SysEntry = this ?: AndroidDeviceInfo.SysEntry.defaultInstance

private fun AndroidDeviceInfo.SysEntry.protoMergeImpl(plus: pbandk.Message?): AndroidDeviceInfo.SysEntry = (plus as? AndroidDeviceInfo.SysEntry)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AndroidDeviceInfo.SysEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AndroidDeviceInfo.SysEntry {
    var key = ""
    var value = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as String
            2 -> value = _fieldValue as String
        }
    }

    return AndroidDeviceInfo.SysEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSensorInfo")
public fun SensorInfo?.orDefault(): datacenter.hakase.protobuf.SensorInfo = this ?: SensorInfo.defaultInstance

private fun SensorInfo.protoMergeImpl(plus: pbandk.Message?): SensorInfo = (plus as? SensorInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SensorInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SensorInfo {
    var name = ""
    var vendor = ""
    var version = 0
    var type = 0
    var maxRange = 0.0F
    var resolution = 0.0F
    var power = 0.0F
    var minDelay = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> name = _fieldValue as String
            2 -> vendor = _fieldValue as String
            3 -> version = _fieldValue as Int
            4 -> type = _fieldValue as Int
            5 -> maxRange = _fieldValue as Float
            6 -> resolution = _fieldValue as Float
            7 -> power = _fieldValue as Float
            8 -> minDelay = _fieldValue as Int
        }
    }

    return SensorInfo(name, vendor, version, type,
        maxRange, resolution, power, minDelay, unknownFields)
}
