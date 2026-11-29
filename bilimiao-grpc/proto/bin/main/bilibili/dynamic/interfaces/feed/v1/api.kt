@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.dynamic.interfaces.feed.v1

@pbandk.Export
public sealed class ConfigABEntry(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.interfaces.feed.v1.ConfigABEntry && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ConfigABEntry.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object CONFIG_AB_ENTRY_NONE : ConfigABEntry(0, "CONFIG_AB_ENTRY_NONE")
    public object CONFIG_AB_ENTRY_PUB_PAGE_TITLE : ConfigABEntry(1, "CONFIG_AB_ENTRY_PUB_PAGE_TITLE")
    public object CONFIG_AB_ENTRY_SELECT_PIC_PANEL : ConfigABEntry(2, "CONFIG_AB_ENTRY_SELECT_PIC_PANEL")
    public class UNRECOGNIZED(value: Int) : ConfigABEntry(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.interfaces.feed.v1.ConfigABEntry> {
        public val values: List<bilibili.dynamic.interfaces.feed.v1.ConfigABEntry> by lazy { listOf(CONFIG_AB_ENTRY_NONE, CONFIG_AB_ENTRY_PUB_PAGE_TITLE, CONFIG_AB_ENTRY_SELECT_PIC_PANEL) }
        override fun fromValue(value: Int): bilibili.dynamic.interfaces.feed.v1.ConfigABEntry = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.interfaces.feed.v1.ConfigABEntry = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ConfigABEntry with name: $name")
    }
}

@pbandk.Export
public sealed class DynamicButtonClickBizType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "DynamicButtonClickBizType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : DynamicButtonClickBizType(0, "DYNAMIC_BUTTON_CLICK_BIZ_TYPE_NONE")
    public object LIVE : DynamicButtonClickBizType(1, "DYNAMIC_BUTTON_CLICK_BIZ_TYPE_LIVE")
    public object DYN_UP : DynamicButtonClickBizType(2, "DYNAMIC_BUTTON_CLICK_BIZ_TYPE_DYN_UP")
    public class UNRECOGNIZED(value: Int) : DynamicButtonClickBizType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType> {
        public val values: List<bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType> by lazy { listOf(NONE, LIVE, DYN_UP) }
        override fun fromValue(value: Int): bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No DynamicButtonClickBizType with name: $name")
    }
}

@pbandk.Export
public sealed class POITYPE(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.interfaces.feed.v1.POITYPE && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "POITYPE.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object TENCENT : POITYPE(0, "TENCENT")
    public object CITY : POITYPE(1, "CITY")
    public object NATION : POITYPE(2, "NATION")
    public object BILI : POITYPE(3, "BILI")
    public class UNRECOGNIZED(value: Int) : POITYPE(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.interfaces.feed.v1.POITYPE> {
        public val values: List<bilibili.dynamic.interfaces.feed.v1.POITYPE> by lazy { listOf(TENCENT, CITY, NATION, BILI) }
        override fun fromValue(value: Int): bilibili.dynamic.interfaces.feed.v1.POITYPE = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.interfaces.feed.v1.POITYPE = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No POITYPE with name: $name")
    }
}

@pbandk.Export
public sealed class ReserveButtonMode(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.interfaces.feed.v1.ReserveButtonMode && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ReserveButtonMode.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : ReserveButtonMode(0, "RESERVE_BUTTON_MODE_NONE")
    public object RESERVE : ReserveButtonMode(1, "RESERVE_BUTTON_MODE_RESERVE")
    public object UP_CANCEL : ReserveButtonMode(2, "RESERVE_BUTTON_MODE_UP_CANCEL")
    public class UNRECOGNIZED(value: Int) : ReserveButtonMode(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.interfaces.feed.v1.ReserveButtonMode> {
        public val values: List<bilibili.dynamic.interfaces.feed.v1.ReserveButtonMode> by lazy { listOf(NONE, RESERVE, UP_CANCEL) }
        override fun fromValue(value: Int): bilibili.dynamic.interfaces.feed.v1.ReserveButtonMode = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.interfaces.feed.v1.ReserveButtonMode = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ReserveButtonMode with name: $name")
    }
}

@pbandk.Export
public sealed class ReserveButtonStatus(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.dynamic.interfaces.feed.v1.ReserveButtonStatus && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "ReserveButtonStatus.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : ReserveButtonStatus(0, "RESERVE_BUTTON_STATUS_NONE")
    public object UNCHECK : ReserveButtonStatus(1, "RESERVE_BUTTON_STATUS_UNCHECK")
    public object CHECK : ReserveButtonStatus(2, "RESERVE_BUTTON_STATUS_CHECK")
    public class UNRECOGNIZED(value: Int) : ReserveButtonStatus(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.dynamic.interfaces.feed.v1.ReserveButtonStatus> {
        public val values: List<bilibili.dynamic.interfaces.feed.v1.ReserveButtonStatus> by lazy { listOf(NONE, UNCHECK, CHECK) }
        override fun fromValue(value: Int): bilibili.dynamic.interfaces.feed.v1.ReserveButtonStatus = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.dynamic.interfaces.feed.v1.ReserveButtonStatus = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No ReserveButtonStatus with name: $name")
    }
}

@pbandk.Export
public data class AddDynamicReportReq(
    val accusedUid: Long = 0L,
    val dynamicId: String = "",
    val reasonType: Long = 0L,
    val reasonDesc: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq by lazy { bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq = bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "accused_uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "accusedUid",
                        value = bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq::accusedUid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynamicId",
                        value = bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq::dynamicId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reason_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reasonType",
                        value = bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq::reasonType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reason_desc",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "reasonDesc",
                        value = bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq::reasonDesc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AddDynamicReportRsp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.AddDynamicReportRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.AddDynamicReportRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.AddDynamicReportRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.AddDynamicReportRsp by lazy { bilibili.dynamic.interfaces.feed.v1.AddDynamicReportRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.AddDynamicReportRsp = bilibili.dynamic.interfaces.feed.v1.AddDynamicReportRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.AddDynamicReportRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.AddDynamicReportRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.AddDynamicReportRsp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class AdInfoDetail(
    val nation: String = "",
    val province: String = "",
    val city: String = "",
    val district: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.AdInfoDetail = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.AdInfoDetail> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.AdInfoDetail> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.AdInfoDetail by lazy { bilibili.dynamic.interfaces.feed.v1.AdInfoDetail() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.AdInfoDetail = bilibili.dynamic.interfaces.feed.v1.AdInfoDetail.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.AdInfoDetail> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.AdInfoDetail",
            messageClass = bilibili.dynamic.interfaces.feed.v1.AdInfoDetail::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "nation",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "nation",
                        value = bilibili.dynamic.interfaces.feed.v1.AdInfoDetail::nation
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "province",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "province",
                        value = bilibili.dynamic.interfaces.feed.v1.AdInfoDetail::province
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "city",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "city",
                        value = bilibili.dynamic.interfaces.feed.v1.AdInfoDetail::city
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "district",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "district",
                        value = bilibili.dynamic.interfaces.feed.v1.AdInfoDetail::district
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AttachCardButtonReq(
    val curBtnStatus: Int = 0,
    val dynamicId: Long = 0L,
    val attachCardType: bilibili.dynamic.common.AttachCardType = bilibili.dynamic.common.AttachCardType.fromValue(0),
    val spmId: String = "",
    val reserveTotal: Long = 0L,
    val dynamicIdStr: String = "",
    val cardType: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq by lazy { bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cur_btn_status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "curBtnStatus",
                        value = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq::curBtnStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynamicId",
                        value = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq::dynamicId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attach_card_type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.AttachCardType.Companion),
                        jsonName = "attachCardType",
                        value = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq::attachCardType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spm_id",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmId",
                        value = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq::spmId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_total",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reserveTotal",
                        value = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq::reserveTotal
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dynamic_id_str",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynamicIdStr",
                        value = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq::dynamicIdStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "card_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "cardType",
                        value = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq::cardType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class AttachCardButtonRsp(
    val finalBtnStatus: Int = 0,
    val toast: String = "",
    val descUpdate: String = "",
    val reserveUpdate: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp by lazy { bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "final_btn_status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "finalBtnStatus",
                        value = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp::finalBtnStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "toast",
                        value = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp::toast
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_update",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descUpdate",
                        value = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp::descUpdate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_update",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reserveUpdate",
                        value = bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp::reserveUpdate
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ConfigAB(
    val entry: bilibili.dynamic.interfaces.feed.v1.ConfigABEntry = bilibili.dynamic.interfaces.feed.v1.ConfigABEntry.fromValue(0),
    val value: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.ConfigAB = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ConfigAB> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.ConfigAB> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.ConfigAB by lazy { bilibili.dynamic.interfaces.feed.v1.ConfigAB() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.ConfigAB = bilibili.dynamic.interfaces.feed.v1.ConfigAB.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ConfigAB> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.ConfigAB",
            messageClass = bilibili.dynamic.interfaces.feed.v1.ConfigAB::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "entry",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.interfaces.feed.v1.ConfigABEntry.Companion),
                        jsonName = "entry",
                        value = bilibili.dynamic.interfaces.feed.v1.ConfigAB::entry
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "value",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "value",
                        value = bilibili.dynamic.interfaces.feed.v1.ConfigAB::value
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ConfigReq(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.ConfigReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ConfigReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.ConfigReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.ConfigReq by lazy { bilibili.dynamic.interfaces.feed.v1.ConfigReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.ConfigReq = bilibili.dynamic.interfaces.feed.v1.ConfigReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ConfigReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.ConfigReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.ConfigReq::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class ConfigRsp(
    val abEntries: List<bilibili.dynamic.interfaces.feed.v1.ConfigAB> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.ConfigRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ConfigRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.ConfigRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.ConfigRsp by lazy { bilibili.dynamic.interfaces.feed.v1.ConfigRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.ConfigRsp = bilibili.dynamic.interfaces.feed.v1.ConfigRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ConfigRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.ConfigRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.ConfigRsp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ab_entries",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.interfaces.feed.v1.ConfigAB>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.ConfigAB.Companion)),
                        jsonName = "abEntries",
                        value = bilibili.dynamic.interfaces.feed.v1.ConfigRsp::abEntries
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateDynReq(
    val meta: bilibili.dynamic.common.UserCreateMeta? = null,
    val content: bilibili.dynamic.common.CreateContent? = null,
    val scene: bilibili.dynamic.common.CreateScene = bilibili.dynamic.common.CreateScene.fromValue(0),
    val pics: List<bilibili.dynamic.common.CreatePic> = emptyList(),
    val repostSrc: bilibili.dynamic.common.DynIdentity? = null,
    val video: bilibili.dynamic.common.CreateDynVideo? = null,
    val sketchType: Long = 0L,
    val sketch: bilibili.dynamic.common.Sketch? = null,
    val program: bilibili.dynamic.common.Program? = null,
    val dynTag: bilibili.dynamic.common.CreateTag? = null,
    val attachCard: bilibili.dynamic.common.CreateAttachCard? = null,
    val option: bilibili.dynamic.common.CreateOption? = null,
    val topic: bilibili.dynamic.common.CreateTopic? = null,
    val uploadId: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.CreateDynReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreateDynReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.CreateDynReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.CreateDynReq by lazy { bilibili.dynamic.interfaces.feed.v1.CreateDynReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.CreateDynReq = bilibili.dynamic.interfaces.feed.v1.CreateDynReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreateDynReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.CreateDynReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::class,
            messageCompanion = this,
            fields = buildList(14) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "meta",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.UserCreateMeta.Companion),
                        jsonName = "meta",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::meta
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateContent.Companion),
                        jsonName = "content",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.CreateScene.Companion),
                        jsonName = "scene",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::scene
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pics",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.CreatePic>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreatePic.Companion)),
                        jsonName = "pics",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::pics
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "repost_src",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.DynIdentity.Companion),
                        jsonName = "repostSrc",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::repostSrc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "video",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateDynVideo.Companion),
                        jsonName = "video",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::video
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sketch_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "sketchType",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::sketchType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sketch",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.Sketch.Companion),
                        jsonName = "sketch",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::sketch
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "program",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.Program.Companion),
                        jsonName = "program",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::program
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_tag",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateTag.Companion),
                        jsonName = "dynTag",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::dynTag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attach_card",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateAttachCard.Companion),
                        jsonName = "attachCard",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::attachCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "option",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateOption.Companion),
                        jsonName = "option",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::option
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic",
                        number = 13,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateTopic.Companion),
                        jsonName = "topic",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::topic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "upload_id",
                        number = 14,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uploadId",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateDynReq::uploadId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreateInitCheckReq(
    val scene: bilibili.dynamic.common.CreateInitCheckScene = bilibili.dynamic.common.CreateInitCheckScene.fromValue(0),
    val meta: bilibili.dynamic.common.MetaDataCtrl? = null,
    val repost: bilibili.dynamic.common.RepostInitCheck? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq by lazy { bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq = bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.CreateInitCheckScene.Companion),
                        jsonName = "scene",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq::scene
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "meta",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.MetaDataCtrl.Companion),
                        jsonName = "meta",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq::meta
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "repost",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.RepostInitCheck.Companion),
                        jsonName = "repost",
                        value = bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq::repost
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreatePageCommercialInfo(
    val labelText: String = "",
    val desc: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo by lazy { bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo = bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo",
            messageClass = bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "label_text",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "labelText",
                        value = bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo::labelText
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "desc",
                        value = bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo::desc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreatePageInfosReq(
    val topicId: Long = 0L,
    val commercialEntityType: Long = 0L,
    val commercialEntityId: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq by lazy { bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq = bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "topicId",
                        value = bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq::topicId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "commercial_entity_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "commercialEntityType",
                        value = bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq::commercialEntityType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "commercial_entity_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "commercialEntityId",
                        value = bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq::commercialEntityId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreatePageInfosRsp(
    val topic: bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo? = null,
    val commercial: bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp by lazy { bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp = bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo.Companion),
                        jsonName = "topic",
                        value = bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp::topic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "commercial",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo.Companion),
                        jsonName = "commercial",
                        value = bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp::commercial
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreatePageTopicInfo(
    val topicId: Long = 0L,
    val topicName: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo by lazy { bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo = bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo",
            messageClass = bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "topicId",
                        value = bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo::topicId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic_name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "topicName",
                        value = bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo::topicName
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreatePermissionButtonClickReq(
    val type: bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType = bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq by lazy { bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq = bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class CreatePermissionButtonClickRsp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickRsp by lazy { bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickRsp = bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickRsp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class CreatePlusButtonClickReq(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickReq by lazy { bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickReq = bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickReq::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class CreatePlusButtonClickRsp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickRsp by lazy { bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickRsp = bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickRsp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class DynamicButtonClickReq(
    val bizType: List<bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq by lazy { bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq = bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "biz_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType>(valueType = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType.Companion), packed = true),
                        jsonName = "bizType",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq::bizType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynamicButtonClickRsp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickRsp by lazy { bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickRsp = bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickRsp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class DynamicRepostReq(
    val uid: Long = 0L,
    val content: bilibili.dynamic.common.CreateContent? = null,
    val repostSrc: bilibili.dynamic.common.DynIdentity? = null,
    val option: bilibili.dynamic.common.CreateOption? = null,
    val topic: bilibili.dynamic.common.CreateTopic? = null,
    val uploadId: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq by lazy { bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq = bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateContent.Companion),
                        jsonName = "content",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "repost_src",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.DynIdentity.Companion),
                        jsonName = "repostSrc",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq::repostSrc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "option",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateOption.Companion),
                        jsonName = "option",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq::option
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateTopic.Companion),
                        jsonName = "topic",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq::topic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "upload_id",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uploadId",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq::uploadId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynamicThumbReq(
    val uid: Long = 0L,
    val dynId: Long = 0L,
    val type: Long = 0L,
    val rid: Long = 0L,
    val specType: Long = 0L,
    val up: Long = 0L,
    val from: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq by lazy { bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq = bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynId",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "type",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rid",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "rid",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq::rid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spec_type",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "specType",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq::specType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "up",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "up",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq::up
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "from",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "from",
                        value = bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq::from
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class DynamicThumbRsp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.DynamicThumbRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.DynamicThumbRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.DynamicThumbRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.DynamicThumbRsp by lazy { bilibili.dynamic.interfaces.feed.v1.DynamicThumbRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.DynamicThumbRsp = bilibili.dynamic.interfaces.feed.v1.DynamicThumbRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.DynamicThumbRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.DynamicThumbRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.DynamicThumbRsp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class EditDynReq(
    val dynId: Long = 0L,
    val scene: bilibili.dynamic.common.CreateScene = bilibili.dynamic.common.CreateScene.fromValue(0),
    val meta: bilibili.dynamic.common.UserCreateMeta? = null,
    val content: bilibili.dynamic.common.CreateContent? = null,
    val pics: List<bilibili.dynamic.common.CreatePic> = emptyList(),
    val repostSrc: bilibili.dynamic.common.DynIdentity? = null,
    val dynTag: bilibili.dynamic.common.CreateTag? = null,
    val attachCard: bilibili.dynamic.common.CreateAttachCard? = null,
    val option: bilibili.dynamic.common.CreateOption? = null,
    val topic: bilibili.dynamic.common.CreateTopic? = null,
    val uploadId: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.EditDynReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.EditDynReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.EditDynReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.EditDynReq by lazy { bilibili.dynamic.interfaces.feed.v1.EditDynReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.EditDynReq = bilibili.dynamic.interfaces.feed.v1.EditDynReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.EditDynReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.EditDynReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.EditDynReq::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynId",
                        value = bilibili.dynamic.interfaces.feed.v1.EditDynReq::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.CreateScene.Companion),
                        jsonName = "scene",
                        value = bilibili.dynamic.interfaces.feed.v1.EditDynReq::scene
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "meta",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.UserCreateMeta.Companion),
                        jsonName = "meta",
                        value = bilibili.dynamic.interfaces.feed.v1.EditDynReq::meta
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateContent.Companion),
                        jsonName = "content",
                        value = bilibili.dynamic.interfaces.feed.v1.EditDynReq::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pics",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.CreatePic>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreatePic.Companion)),
                        jsonName = "pics",
                        value = bilibili.dynamic.interfaces.feed.v1.EditDynReq::pics
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "repost_src",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.DynIdentity.Companion),
                        jsonName = "repostSrc",
                        value = bilibili.dynamic.interfaces.feed.v1.EditDynReq::repostSrc
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_tag",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateTag.Companion),
                        jsonName = "dynTag",
                        value = bilibili.dynamic.interfaces.feed.v1.EditDynReq::dynTag
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attach_card",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateAttachCard.Companion),
                        jsonName = "attachCard",
                        value = bilibili.dynamic.interfaces.feed.v1.EditDynReq::attachCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "option",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateOption.Companion),
                        jsonName = "option",
                        value = bilibili.dynamic.interfaces.feed.v1.EditDynReq::option
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateTopic.Companion),
                        jsonName = "topic",
                        value = bilibili.dynamic.interfaces.feed.v1.EditDynReq::topic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "upload_id",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "uploadId",
                        value = bilibili.dynamic.interfaces.feed.v1.EditDynReq::uploadId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class EditDynRsp(
    val state: Long = 0L,
    val totast: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.EditDynRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.EditDynRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.EditDynRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.EditDynRsp by lazy { bilibili.dynamic.interfaces.feed.v1.EditDynRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.EditDynRsp = bilibili.dynamic.interfaces.feed.v1.EditDynRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.EditDynRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.EditDynRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.EditDynRsp::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "state",
                        value = bilibili.dynamic.interfaces.feed.v1.EditDynRsp::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "totast",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "totast",
                        value = bilibili.dynamic.interfaces.feed.v1.EditDynRsp::totast
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GetEditDynInfoReq(
    val dynId: Long = 0L,
    val scene: bilibili.dynamic.common.CreateScene = bilibili.dynamic.common.CreateScene.fromValue(0),
    val meta: bilibili.dynamic.common.MetaDataCtrl? = null,
    val repost: bilibili.dynamic.common.RepostInitCheck? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq by lazy { bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynId",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.CreateScene.Companion),
                        jsonName = "scene",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq::scene
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "meta",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.MetaDataCtrl.Companion),
                        jsonName = "meta",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq::meta
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "repost",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.RepostInitCheck.Companion),
                        jsonName = "repost",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq::repost
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GetEditDynInfoRsp(
    val pics: List<bilibili.dynamic.common.CreatePic> = emptyList(),
    val origDynId: Long = 0L,
    val preDynId: Long = 0L,
    val topicInfos: List<bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo> = emptyList(),
    val attachCard: bilibili.dynamic.common.CreateAttachCard? = null,
    val setting: bilibili.dynamic.common.PublishSetting? = null,
    val permission: bilibili.dynamic.common.UpPermission? = null,
    val shareInfo: bilibili.dynamic.common.ShareChannel? = null,
    val yellowBar: bilibili.dynamic.common.PublishYellowBar? = null,
    val plusRedDot: bilibili.dynamic.common.PlusRedDot? = null,
    val onlyFans: Long = 0L,
    val editAlertMsg: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp by lazy { bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp::class,
            messageCompanion = this,
            fields = buildList(12) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pics",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.CreatePic>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreatePic.Companion)),
                        jsonName = "pics",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp::pics
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "orig_dyn_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "origDynId",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp::origDynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pre_dyn_id",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "preDynId",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp::preDynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "topic_infos",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo.Companion)),
                        jsonName = "topicInfos",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp::topicInfos
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attach_card",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateAttachCard.Companion),
                        jsonName = "attachCard",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp::attachCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "setting",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.PublishSetting.Companion),
                        jsonName = "setting",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp::setting
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "permission",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.UpPermission.Companion),
                        jsonName = "permission",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp::permission
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "share_info",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.ShareChannel.Companion),
                        jsonName = "shareInfo",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp::shareInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "yellow_bar",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.PublishYellowBar.Companion),
                        jsonName = "yellowBar",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp::yellowBar
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "plus_red_dot",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.PlusRedDot.Companion),
                        jsonName = "plusRedDot",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp::plusRedDot
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "only_fans",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "onlyFans",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp::onlyFans
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "edit_alert_msg",
                        number = 12,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "editAlertMsg",
                        value = bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp::editAlertMsg
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GoodsAttachCardPreviewReq(
    val itemIds: List<Long> = emptyList(),
    val dynId: Long = 0L,
    val mid: Long = 0L,
    val meta: bilibili.dynamic.common.MetaDataCtrl? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq by lazy { bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq = bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "item_ids",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<Long>(valueType = pbandk.FieldDescriptor.Type.Primitive.Int64(), packed = true),
                        jsonName = "itemIds",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq::itemIds
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynId",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "mid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "mid",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq::mid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "meta",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.MetaDataCtrl.Companion),
                        jsonName = "meta",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq::meta
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class GoodsAttachCardPreviewRsp(
    val goods: Map<Long, bilibili.dynamic.interfaces.feed.v1.GoodsItem?> = emptyMap(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp by lazy { bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp = bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goods",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Map<Long, bilibili.dynamic.interfaces.feed.v1.GoodsItem?>(keyType = pbandk.FieldDescriptor.Type.Primitive.Int64(), valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.GoodsItem.Companion)),
                        jsonName = "goods",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp::goods
                    )
                )
            }
        )
    }

    public data class GoodsEntry(
        override val key: Long = 0L,
        override val value: bilibili.dynamic.interfaces.feed.v1.GoodsItem? = null,
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message, Map.Entry<Long, bilibili.dynamic.interfaces.feed.v1.GoodsItem?> {
        override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.GoodsEntry = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.GoodsEntry> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.GoodsEntry> {
            public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.GoodsEntry by lazy { bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.GoodsEntry() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.GoodsEntry = bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.GoodsEntry.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.GoodsEntry> = pbandk.MessageDescriptor(
                fullName = "bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.GoodsEntry",
                messageClass = bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.GoodsEntry::class,
                messageCompanion = this,
                fields = buildList(2) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "key",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                            jsonName = "key",
                            value = bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.GoodsEntry::key
                        )
                    )
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "value",
                            number = 2,
                            type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.GoodsItem.Companion),
                            jsonName = "value",
                            value = bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.GoodsEntry::value
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class GoodsItem(
    val itemsId: Long = 0L,
    val name: String = "",
    val brief: String = "",
    val img: String = "",
    val price: Float = 0.0F,
    val priceStr: String = "",
    val iconName: String = "",
    val iconUrl: String = "",
    val jumpLink: String = "",
    val jumpLinkDesc: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.GoodsItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.GoodsItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.GoodsItem> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.GoodsItem by lazy { bilibili.dynamic.interfaces.feed.v1.GoodsItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.GoodsItem = bilibili.dynamic.interfaces.feed.v1.GoodsItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.GoodsItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.GoodsItem",
            messageClass = bilibili.dynamic.interfaces.feed.v1.GoodsItem::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "itemsId",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsItem::itemsId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "name",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "name",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsItem::name
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "brief",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "brief",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsItem::brief
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "img",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "img",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsItem::img
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "price",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Float(),
                        jsonName = "price",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsItem::price
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "price_str",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "priceStr",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsItem::priceStr
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_name",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconName",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsItem::iconName
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "icon_url",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "iconUrl",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsItem::iconUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_link",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpLink",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsItem::jumpLink
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "jump_link_desc",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "jumpLinkDesc",
                        value = bilibili.dynamic.interfaces.feed.v1.GoodsItem::jumpLinkDesc
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HomeBubbleReportReq(
    val trackId: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq by lazy { bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq = bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "track_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackId",
                        value = bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq::trackId
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class HomeBubbleReportRsp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportRsp by lazy { bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportRsp = bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportRsp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class HotSearchReq(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.HotSearchReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.HotSearchReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.HotSearchReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.HotSearchReq by lazy { bilibili.dynamic.interfaces.feed.v1.HotSearchReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.HotSearchReq = bilibili.dynamic.interfaces.feed.v1.HotSearchReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.HotSearchReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.HotSearchReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.HotSearchReq::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class HotSearchRsp(
    val items: List<bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item> = emptyList(),
    val version: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.HotSearchRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.HotSearchRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.HotSearchRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.HotSearchRsp by lazy { bilibili.dynamic.interfaces.feed.v1.HotSearchRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.HotSearchRsp = bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.HotSearchRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.HotSearchRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.HotSearchRsp::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "items",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item.Companion)),
                        jsonName = "items",
                        value = bilibili.dynamic.interfaces.feed.v1.HotSearchRsp::items
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "version",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "version",
                        value = bilibili.dynamic.interfaces.feed.v1.HotSearchRsp::version
                    )
                )
            }
        )
    }

    public data class Item(
        val words: String = "",
        override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
    ) : pbandk.Message {
        override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item = protoMergeImpl(other)
        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item> get() = Companion.descriptor
        override val protoSize: Int by lazy { super.protoSize }
        public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item> {
            public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item by lazy { bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item() }
            override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item = bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item.decodeWithImpl(u)

            override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item> = pbandk.MessageDescriptor(
                fullName = "bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item",
                messageClass = bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item::class,
                messageCompanion = this,
                fields = buildList(1) {
                    add(
                        pbandk.FieldDescriptor(
                            messageDescriptor = this@Companion::descriptor,
                            name = "words",
                            number = 1,
                            type = pbandk.FieldDescriptor.Type.Primitive.String(),
                            jsonName = "words",
                            value = bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item::words
                        )
                    )
                }
            )
        }
    }
}

@pbandk.Export
public data class ICreateGoodsReplySyncReq(
    val uid: Long = 0L,
    val goodsId: Long = 0L,
    val content: bilibili.dynamic.common.CreateContent? = null,
    val scene: bilibili.dynamic.common.CreateScene = bilibili.dynamic.common.CreateScene.fromValue(0),
    val pics: List<bilibili.dynamic.common.CreatePic> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq by lazy { bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq = bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "goods_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "goodsId",
                        value = bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq::goodsId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateContent.Companion),
                        jsonName = "content",
                        value = bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.CreateScene.Companion),
                        jsonName = "scene",
                        value = bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq::scene
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pics",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.CreatePic>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreatePic.Companion)),
                        jsonName = "pics",
                        value = bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq::pics
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ICreateResp(
    val dynId: Long = 0L,
    val dynType: Long = 0L,
    val dynRid: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.ICreateResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ICreateResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.ICreateResp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.ICreateResp by lazy { bilibili.dynamic.interfaces.feed.v1.ICreateResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.ICreateResp = bilibili.dynamic.interfaces.feed.v1.ICreateResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ICreateResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.ICreateResp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.ICreateResp::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynId",
                        value = bilibili.dynamic.interfaces.feed.v1.ICreateResp::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynType",
                        value = bilibili.dynamic.interfaces.feed.v1.ICreateResp::dynType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_rid",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynRid",
                        value = bilibili.dynamic.interfaces.feed.v1.ICreateResp::dynRid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class LbsLocation(
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.LbsLocation = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.LbsLocation> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.LbsLocation> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.LbsLocation by lazy { bilibili.dynamic.interfaces.feed.v1.LbsLocation() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.LbsLocation = bilibili.dynamic.interfaces.feed.v1.LbsLocation.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.LbsLocation> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.LbsLocation",
            messageClass = bilibili.dynamic.interfaces.feed.v1.LbsLocation::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lat",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "lat",
                        value = bilibili.dynamic.interfaces.feed.v1.LbsLocation::lat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lng",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "lng",
                        value = bilibili.dynamic.interfaces.feed.v1.LbsLocation::lng
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class NearbyPoiDetail(
    val location: bilibili.dynamic.interfaces.feed.v1.LbsLocation? = null,
    val type: bilibili.dynamic.interfaces.feed.v1.POITYPE = bilibili.dynamic.interfaces.feed.v1.POITYPE.fromValue(0),
    val poi: String = "",
    val address: String = "",
    val title: String = "",
    val showTitle: String = "",
    val distance: Double = 0.0,
    val showDistance: String = "",
    val adInfo: bilibili.dynamic.interfaces.feed.v1.AdInfoDetail? = null,
    val ancestors: List<bilibili.dynamic.interfaces.feed.v1.PoiId> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail by lazy { bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail = bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail",
            messageClass = bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "location",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.LbsLocation.Companion),
                        jsonName = "location",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail::location
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.interfaces.feed.v1.POITYPE.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "poi",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "poi",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail::poi
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "address",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "address",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail::address
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showTitle",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail::showTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "distance",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "distance",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail::distance
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_distance",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showDistance",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail::showDistance
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_info",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.AdInfoDetail.Companion),
                        jsonName = "adInfo",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail::adInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ancestors",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.interfaces.feed.v1.PoiId>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.PoiId.Companion)),
                        jsonName = "ancestors",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail::ancestors
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class NearbyPoiListItem(
    val poiInfo: bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail? = null,
    val userCount: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem by lazy { bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem",
            messageClass = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "poi_info",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail.Companion),
                        jsonName = "poiInfo",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem::poiInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_count",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "userCount",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem::userCount
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class NearbyPoiListReq(
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val page: Int = 0,
    val pageSize: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq by lazy { bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq::class,
            messageCompanion = this,
            fields = buildList(4) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lat",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "lat",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq::lat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lng",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "lng",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq::lng
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "page",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_size",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pageSize",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq::pageSize
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class NearbyPoiListRsp(
    val hasMore: Boolean = false,
    val pois: List<bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp by lazy { bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_more",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasMore",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp::hasMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pois",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem.Companion)),
                        jsonName = "pois",
                        value = bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp::pois
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PoiDetail(
    val location: bilibili.dynamic.interfaces.feed.v1.LbsLocation? = null,
    val type: bilibili.dynamic.interfaces.feed.v1.POITYPE = bilibili.dynamic.interfaces.feed.v1.POITYPE.fromValue(0),
    val poi: String = "",
    val address: String = "",
    val title: String = "",
    val showTitle: String = "",
    val distance: Double = 0.0,
    val showDistance: String = "",
    val adInfo: bilibili.dynamic.interfaces.feed.v1.AdInfoDetail? = null,
    val ancestors: bilibili.dynamic.interfaces.feed.v1.PoiId? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.PoiDetail = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.PoiDetail> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.PoiDetail> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.PoiDetail by lazy { bilibili.dynamic.interfaces.feed.v1.PoiDetail() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.PoiDetail = bilibili.dynamic.interfaces.feed.v1.PoiDetail.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.PoiDetail> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.PoiDetail",
            messageClass = bilibili.dynamic.interfaces.feed.v1.PoiDetail::class,
            messageCompanion = this,
            fields = buildList(10) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "location",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.LbsLocation.Companion),
                        jsonName = "location",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiDetail::location
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.interfaces.feed.v1.POITYPE.Companion),
                        jsonName = "type",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiDetail::type
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "poi",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "poi",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiDetail::poi
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "address",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "address",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiDetail::address
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiDetail::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_title",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showTitle",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiDetail::showTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "distance",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "distance",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiDetail::distance
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "show_distance",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "showDistance",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiDetail::showDistance
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ad_info",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.AdInfoDetail.Companion),
                        jsonName = "adInfo",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiDetail::adInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "ancestors",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.PoiId.Companion),
                        jsonName = "ancestors",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiDetail::ancestors
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PoiId(
    val poi: String = "",
    val type: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.PoiId = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.PoiId> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.PoiId> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.PoiId by lazy { bilibili.dynamic.interfaces.feed.v1.PoiId() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.PoiId = bilibili.dynamic.interfaces.feed.v1.PoiId.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.PoiId> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.PoiId",
            messageClass = bilibili.dynamic.interfaces.feed.v1.PoiId::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "poi",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "poi",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiId::poi
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiId::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PoiListItem(
    val poiInfo: bilibili.dynamic.interfaces.feed.v1.PoiDetail? = null,
    val userCount: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.PoiListItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.PoiListItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.PoiListItem> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.PoiListItem by lazy { bilibili.dynamic.interfaces.feed.v1.PoiListItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.PoiListItem = bilibili.dynamic.interfaces.feed.v1.PoiListItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.PoiListItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.PoiListItem",
            messageClass = bilibili.dynamic.interfaces.feed.v1.PoiListItem::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "poi_info",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.PoiDetail.Companion),
                        jsonName = "poiInfo",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiListItem::poiInfo
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "user_count",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "userCount",
                        value = bilibili.dynamic.interfaces.feed.v1.PoiListItem::userCount
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReserveButtonClickReq(
    val uid: Long = 0L,
    val reserveId: Long = 0L,
    val reserveTotal: Long = 0L,
    val curBtnStatus: Int = 0,
    val spmid: String = "",
    val dynId: Long = 0L,
    val dynType: Long = 0L,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq by lazy { bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "uid",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "uid",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq::uid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reserveId",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq::reserveId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_total",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reserveTotal",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq::reserveTotal
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "cur_btn_status",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "curBtnStatus",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq::curBtnStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "spmid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "spmid",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq::spmid
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynId",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_type",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynType",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq::dynType
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReserveButtonClickResp(
    val finalBtnStatus: bilibili.dynamic.interfaces.feed.v1.ReserveButtonStatus = bilibili.dynamic.interfaces.feed.v1.ReserveButtonStatus.fromValue(0),
    val btnMode: bilibili.dynamic.interfaces.feed.v1.ReserveButtonMode = bilibili.dynamic.interfaces.feed.v1.ReserveButtonMode.fromValue(0),
    val reserveUpdate: Long = 0L,
    val descUpdate: String = "",
    val hasActivity: Boolean = false,
    val activityUrl: String = "",
    val toast: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp by lazy { bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp::class,
            messageCompanion = this,
            fields = buildList(7) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "final_btn_status",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.interfaces.feed.v1.ReserveButtonStatus.Companion),
                        jsonName = "finalBtnStatus",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp::finalBtnStatus
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "btn_mode",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.interfaces.feed.v1.ReserveButtonMode.Companion),
                        jsonName = "btnMode",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp::btnMode
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "reserve_update",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "reserveUpdate",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp::reserveUpdate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "desc_update",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "descUpdate",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp::descUpdate
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_activity",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasActivity",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp::hasActivity
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "activity_url",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "activityUrl",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp::activityUrl
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "toast",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "toast",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp::toast
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class ReserveCalendarInfo(
    val title: String = "",
    val startts: Long = 0L,
    val endts: Long = 0L,
    val description: String = "",
    val bussinessid: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo by lazy { bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo = bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo",
            messageClass = bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "startts",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "startts",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo::startts
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "endts",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "endts",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo::endts
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "description",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "description",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo::description
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "bussinessid",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "bussinessid",
                        value = bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo::bussinessid
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RmDynReq(
    val dynId: Long = 0L,
    val dynIdStr: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.RmDynReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.RmDynReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.RmDynReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.RmDynReq by lazy { bilibili.dynamic.interfaces.feed.v1.RmDynReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.RmDynReq = bilibili.dynamic.interfaces.feed.v1.RmDynReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.RmDynReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.RmDynReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.RmDynReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynId",
                        value = bilibili.dynamic.interfaces.feed.v1.RmDynReq::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id_str",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "dynIdStr",
                        value = bilibili.dynamic.interfaces.feed.v1.RmDynReq::dynIdStr
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RmDynRsp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.RmDynRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.RmDynRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.RmDynRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.RmDynRsp by lazy { bilibili.dynamic.interfaces.feed.v1.RmDynRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.RmDynRsp = bilibili.dynamic.interfaces.feed.v1.RmDynRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.RmDynRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.RmDynRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.RmDynRsp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class RmSpaceTopReq(
    val dynId: Long = 0L,
    val teenagersMode: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq by lazy { bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq = bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynId",
                        value = bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "teenagers_mode",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "teenagersMode",
                        value = bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq::teenagersMode
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class RmSpaceTopRsp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.RmSpaceTopRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.RmSpaceTopRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.RmSpaceTopRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.RmSpaceTopRsp by lazy { bilibili.dynamic.interfaces.feed.v1.RmSpaceTopRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.RmSpaceTopRsp = bilibili.dynamic.interfaces.feed.v1.RmSpaceTopRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.RmSpaceTopRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.RmSpaceTopRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.RmSpaceTopRsp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class SearchPoiListReq(
    val lat: Double = 0.0,
    val lng: Double = 0.0,
    val page: Int = 0,
    val pageSize: Int = 0,
    val keyword: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq by lazy { bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq = bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lat",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "lat",
                        value = bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq::lat
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "lng",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Double(),
                        jsonName = "lng",
                        value = bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq::lng
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "page",
                        value = bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq::page
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "page_size",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "pageSize",
                        value = bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq::pageSize
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "keyword",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "keyword",
                        value = bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq::keyword
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SearchPoiListRsp(
    val hasMore: Boolean = false,
    val pois: List<bilibili.dynamic.interfaces.feed.v1.PoiListItem> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp by lazy { bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp = bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "has_more",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Bool(),
                        jsonName = "hasMore",
                        value = bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp::hasMore
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pois",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.interfaces.feed.v1.PoiListItem>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.interfaces.feed.v1.PoiListItem.Companion)),
                        jsonName = "pois",
                        value = bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp::pois
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SetSpaceTopReq(
    val dynId: Long = 0L,
    val teenagersMode: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq by lazy { bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq = bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "dyn_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int64(),
                        jsonName = "dynId",
                        value = bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq::dynId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "teenagers_mode",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "teenagersMode",
                        value = bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq::teenagersMode
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SetSpaceTopRsp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.SetSpaceTopRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SetSpaceTopRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.SetSpaceTopRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.SetSpaceTopRsp by lazy { bilibili.dynamic.interfaces.feed.v1.SetSpaceTopRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.SetSpaceTopRsp = bilibili.dynamic.interfaces.feed.v1.SetSpaceTopRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SetSpaceTopRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.SetSpaceTopRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.SetSpaceTopRsp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class SubmitCheckReq(
    val content: bilibili.dynamic.common.CreateContent? = null,
    val pics: List<bilibili.dynamic.common.CreatePic> = emptyList(),
    val attachCard: bilibili.dynamic.common.CreateAttachCard? = null,
    val scene: bilibili.dynamic.common.CreateScene = bilibili.dynamic.common.CreateScene.fromValue(0),
    val createOption: bilibili.dynamic.common.CreateOption? = null,
    val opus: bilibili.dynamic.common.Opus? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq by lazy { bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq = bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq::class,
            messageCompanion = this,
            fields = buildList(6) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "content",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateContent.Companion),
                        jsonName = "content",
                        value = bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq::content
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "pics",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Repeated<bilibili.dynamic.common.CreatePic>(valueType = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreatePic.Companion)),
                        jsonName = "pics",
                        value = bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq::pics
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "attach_card",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateAttachCard.Companion),
                        jsonName = "attachCard",
                        value = bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq::attachCard
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "scene",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.dynamic.common.CreateScene.Companion),
                        jsonName = "scene",
                        value = bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq::scene
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "create_option",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.CreateOption.Companion),
                        jsonName = "createOption",
                        value = bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq::createOption
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "opus",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.dynamic.common.Opus.Companion),
                        jsonName = "opus",
                        value = bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq::opus
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SubmitCheckRsp(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.SubmitCheckRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SubmitCheckRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.SubmitCheckRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.SubmitCheckRsp by lazy { bilibili.dynamic.interfaces.feed.v1.SubmitCheckRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.SubmitCheckRsp = bilibili.dynamic.interfaces.feed.v1.SubmitCheckRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SubmitCheckRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.SubmitCheckRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.SubmitCheckRsp::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class SuggestReq(
    val s: String = "",
    val type: Int = 0,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.SuggestReq = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SuggestReq> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.SuggestReq> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.SuggestReq by lazy { bilibili.dynamic.interfaces.feed.v1.SuggestReq() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.SuggestReq = bilibili.dynamic.interfaces.feed.v1.SuggestReq.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SuggestReq> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.SuggestReq",
            messageClass = bilibili.dynamic.interfaces.feed.v1.SuggestReq::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "s",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "s",
                        value = bilibili.dynamic.interfaces.feed.v1.SuggestReq::s
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "type",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.Int32(),
                        jsonName = "type",
                        value = bilibili.dynamic.interfaces.feed.v1.SuggestReq::type
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SuggestRsp(
    val list: List<String> = emptyList(),
    val trackId: String = "",
    val version: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.dynamic.interfaces.feed.v1.SuggestRsp = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SuggestRsp> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.dynamic.interfaces.feed.v1.SuggestRsp> {
        public val defaultInstance: bilibili.dynamic.interfaces.feed.v1.SuggestRsp by lazy { bilibili.dynamic.interfaces.feed.v1.SuggestRsp() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.dynamic.interfaces.feed.v1.SuggestRsp = bilibili.dynamic.interfaces.feed.v1.SuggestRsp.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.dynamic.interfaces.feed.v1.SuggestRsp> = pbandk.MessageDescriptor(
            fullName = "bilibili.dynamic.interfaces.feed.v1.SuggestRsp",
            messageClass = bilibili.dynamic.interfaces.feed.v1.SuggestRsp::class,
            messageCompanion = this,
            fields = buildList(3) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "list",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "list",
                        value = bilibili.dynamic.interfaces.feed.v1.SuggestRsp::list
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "track_id",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "trackId",
                        value = bilibili.dynamic.interfaces.feed.v1.SuggestRsp::trackId
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "version",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "version",
                        value = bilibili.dynamic.interfaces.feed.v1.SuggestRsp::version
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForAddDynamicReportReq")
public fun AddDynamicReportReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq = this ?: AddDynamicReportReq.defaultInstance

private fun AddDynamicReportReq.protoMergeImpl(plus: pbandk.Message?): AddDynamicReportReq = (plus as? AddDynamicReportReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AddDynamicReportReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AddDynamicReportReq {
    var accusedUid = 0L
    var dynamicId = ""
    var reasonType = 0L
    var reasonDesc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> accusedUid = _fieldValue as Long
            2 -> dynamicId = _fieldValue as String
            3 -> reasonType = _fieldValue as Long
            4 -> reasonDesc = _fieldValue as String
        }
    }

    return AddDynamicReportReq(accusedUid, dynamicId, reasonType, reasonDesc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAddDynamicReportRsp")
public fun AddDynamicReportRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.AddDynamicReportRsp = this ?: AddDynamicReportRsp.defaultInstance

private fun AddDynamicReportRsp.protoMergeImpl(plus: pbandk.Message?): AddDynamicReportRsp = (plus as? AddDynamicReportRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AddDynamicReportRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AddDynamicReportRsp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return AddDynamicReportRsp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAdInfoDetail")
public fun AdInfoDetail?.orDefault(): bilibili.dynamic.interfaces.feed.v1.AdInfoDetail = this ?: AdInfoDetail.defaultInstance

private fun AdInfoDetail.protoMergeImpl(plus: pbandk.Message?): AdInfoDetail = (plus as? AdInfoDetail)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AdInfoDetail.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AdInfoDetail {
    var nation = ""
    var province = ""
    var city = ""
    var district = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> nation = _fieldValue as String
            2 -> province = _fieldValue as String
            3 -> city = _fieldValue as String
            4 -> district = _fieldValue as String
        }
    }

    return AdInfoDetail(nation, province, city, district, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAttachCardButtonReq")
public fun AttachCardButtonReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq = this ?: AttachCardButtonReq.defaultInstance

private fun AttachCardButtonReq.protoMergeImpl(plus: pbandk.Message?): AttachCardButtonReq = (plus as? AttachCardButtonReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AttachCardButtonReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AttachCardButtonReq {
    var curBtnStatus = 0
    var dynamicId = 0L
    var attachCardType: bilibili.dynamic.common.AttachCardType = bilibili.dynamic.common.AttachCardType.fromValue(0)
    var spmId = ""
    var reserveTotal = 0L
    var dynamicIdStr = ""
    var cardType = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> curBtnStatus = _fieldValue as Int
            2 -> dynamicId = _fieldValue as Long
            3 -> attachCardType = _fieldValue as bilibili.dynamic.common.AttachCardType
            4 -> spmId = _fieldValue as String
            5 -> reserveTotal = _fieldValue as Long
            6 -> dynamicIdStr = _fieldValue as String
            7 -> cardType = _fieldValue as String
        }
    }

    return AttachCardButtonReq(curBtnStatus, dynamicId, attachCardType, spmId,
        reserveTotal, dynamicIdStr, cardType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForAttachCardButtonRsp")
public fun AttachCardButtonRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp = this ?: AttachCardButtonRsp.defaultInstance

private fun AttachCardButtonRsp.protoMergeImpl(plus: pbandk.Message?): AttachCardButtonRsp = (plus as? AttachCardButtonRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun AttachCardButtonRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): AttachCardButtonRsp {
    var finalBtnStatus = 0
    var toast = ""
    var descUpdate = ""
    var reserveUpdate = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> finalBtnStatus = _fieldValue as Int
            2 -> toast = _fieldValue as String
            3 -> descUpdate = _fieldValue as String
            4 -> reserveUpdate = _fieldValue as Long
        }
    }

    return AttachCardButtonRsp(finalBtnStatus, toast, descUpdate, reserveUpdate, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForConfigAB")
public fun ConfigAB?.orDefault(): bilibili.dynamic.interfaces.feed.v1.ConfigAB = this ?: ConfigAB.defaultInstance

private fun ConfigAB.protoMergeImpl(plus: pbandk.Message?): ConfigAB = (plus as? ConfigAB)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ConfigAB.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ConfigAB {
    var entry: bilibili.dynamic.interfaces.feed.v1.ConfigABEntry = bilibili.dynamic.interfaces.feed.v1.ConfigABEntry.fromValue(0)
    var value = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> entry = _fieldValue as bilibili.dynamic.interfaces.feed.v1.ConfigABEntry
            2 -> value = _fieldValue as Long
        }
    }

    return ConfigAB(entry, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForConfigReq")
public fun ConfigReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.ConfigReq = this ?: ConfigReq.defaultInstance

private fun ConfigReq.protoMergeImpl(plus: pbandk.Message?): ConfigReq = (plus as? ConfigReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ConfigReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ConfigReq {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return ConfigReq(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForConfigRsp")
public fun ConfigRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.ConfigRsp = this ?: ConfigRsp.defaultInstance

private fun ConfigRsp.protoMergeImpl(plus: pbandk.Message?): ConfigRsp = (plus as? ConfigRsp)?.let {
    it.copy(
        abEntries = abEntries + plus.abEntries,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ConfigRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ConfigRsp {
    var abEntries: pbandk.ListWithSize.Builder<bilibili.dynamic.interfaces.feed.v1.ConfigAB>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> abEntries = (abEntries ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.interfaces.feed.v1.ConfigAB> }
        }
    }

    return ConfigRsp(pbandk.ListWithSize.Builder.fixed(abEntries), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateDynReq")
public fun CreateDynReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.CreateDynReq = this ?: CreateDynReq.defaultInstance

private fun CreateDynReq.protoMergeImpl(plus: pbandk.Message?): CreateDynReq = (plus as? CreateDynReq)?.let {
    it.copy(
        meta = meta?.plus(plus.meta) ?: plus.meta,
        content = content?.plus(plus.content) ?: plus.content,
        pics = pics + plus.pics,
        repostSrc = repostSrc?.plus(plus.repostSrc) ?: plus.repostSrc,
        video = video?.plus(plus.video) ?: plus.video,
        sketch = sketch?.plus(plus.sketch) ?: plus.sketch,
        program = program?.plus(plus.program) ?: plus.program,
        dynTag = dynTag?.plus(plus.dynTag) ?: plus.dynTag,
        attachCard = attachCard?.plus(plus.attachCard) ?: plus.attachCard,
        option = option?.plus(plus.option) ?: plus.option,
        topic = topic?.plus(plus.topic) ?: plus.topic,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateDynReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateDynReq {
    var meta: bilibili.dynamic.common.UserCreateMeta? = null
    var content: bilibili.dynamic.common.CreateContent? = null
    var scene: bilibili.dynamic.common.CreateScene = bilibili.dynamic.common.CreateScene.fromValue(0)
    var pics: pbandk.ListWithSize.Builder<bilibili.dynamic.common.CreatePic>? = null
    var repostSrc: bilibili.dynamic.common.DynIdentity? = null
    var video: bilibili.dynamic.common.CreateDynVideo? = null
    var sketchType = 0L
    var sketch: bilibili.dynamic.common.Sketch? = null
    var program: bilibili.dynamic.common.Program? = null
    var dynTag: bilibili.dynamic.common.CreateTag? = null
    var attachCard: bilibili.dynamic.common.CreateAttachCard? = null
    var option: bilibili.dynamic.common.CreateOption? = null
    var topic: bilibili.dynamic.common.CreateTopic? = null
    var uploadId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> meta = _fieldValue as bilibili.dynamic.common.UserCreateMeta
            2 -> content = _fieldValue as bilibili.dynamic.common.CreateContent
            3 -> scene = _fieldValue as bilibili.dynamic.common.CreateScene
            4 -> pics = (pics ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.CreatePic> }
            5 -> repostSrc = _fieldValue as bilibili.dynamic.common.DynIdentity
            6 -> video = _fieldValue as bilibili.dynamic.common.CreateDynVideo
            7 -> sketchType = _fieldValue as Long
            8 -> sketch = _fieldValue as bilibili.dynamic.common.Sketch
            9 -> program = _fieldValue as bilibili.dynamic.common.Program
            10 -> dynTag = _fieldValue as bilibili.dynamic.common.CreateTag
            11 -> attachCard = _fieldValue as bilibili.dynamic.common.CreateAttachCard
            12 -> option = _fieldValue as bilibili.dynamic.common.CreateOption
            13 -> topic = _fieldValue as bilibili.dynamic.common.CreateTopic
            14 -> uploadId = _fieldValue as String
        }
    }

    return CreateDynReq(meta, content, scene, pbandk.ListWithSize.Builder.fixed(pics),
        repostSrc, video, sketchType, sketch,
        program, dynTag, attachCard, option,
        topic, uploadId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreateInitCheckReq")
public fun CreateInitCheckReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq = this ?: CreateInitCheckReq.defaultInstance

private fun CreateInitCheckReq.protoMergeImpl(plus: pbandk.Message?): CreateInitCheckReq = (plus as? CreateInitCheckReq)?.let {
    it.copy(
        meta = meta?.plus(plus.meta) ?: plus.meta,
        repost = repost?.plus(plus.repost) ?: plus.repost,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreateInitCheckReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreateInitCheckReq {
    var scene: bilibili.dynamic.common.CreateInitCheckScene = bilibili.dynamic.common.CreateInitCheckScene.fromValue(0)
    var meta: bilibili.dynamic.common.MetaDataCtrl? = null
    var repost: bilibili.dynamic.common.RepostInitCheck? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> scene = _fieldValue as bilibili.dynamic.common.CreateInitCheckScene
            2 -> meta = _fieldValue as bilibili.dynamic.common.MetaDataCtrl
            3 -> repost = _fieldValue as bilibili.dynamic.common.RepostInitCheck
        }
    }

    return CreateInitCheckReq(scene, meta, repost, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreatePageCommercialInfo")
public fun CreatePageCommercialInfo?.orDefault(): bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo = this ?: CreatePageCommercialInfo.defaultInstance

private fun CreatePageCommercialInfo.protoMergeImpl(plus: pbandk.Message?): CreatePageCommercialInfo = (plus as? CreatePageCommercialInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreatePageCommercialInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreatePageCommercialInfo {
    var labelText = ""
    var desc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> labelText = _fieldValue as String
            2 -> desc = _fieldValue as String
        }
    }

    return CreatePageCommercialInfo(labelText, desc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreatePageInfosReq")
public fun CreatePageInfosReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq = this ?: CreatePageInfosReq.defaultInstance

private fun CreatePageInfosReq.protoMergeImpl(plus: pbandk.Message?): CreatePageInfosReq = (plus as? CreatePageInfosReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreatePageInfosReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreatePageInfosReq {
    var topicId = 0L
    var commercialEntityType = 0L
    var commercialEntityId = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> topicId = _fieldValue as Long
            2 -> commercialEntityType = _fieldValue as Long
            3 -> commercialEntityId = _fieldValue as Long
        }
    }

    return CreatePageInfosReq(topicId, commercialEntityType, commercialEntityId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreatePageInfosRsp")
public fun CreatePageInfosRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp = this ?: CreatePageInfosRsp.defaultInstance

private fun CreatePageInfosRsp.protoMergeImpl(plus: pbandk.Message?): CreatePageInfosRsp = (plus as? CreatePageInfosRsp)?.let {
    it.copy(
        topic = topic?.plus(plus.topic) ?: plus.topic,
        commercial = commercial?.plus(plus.commercial) ?: plus.commercial,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreatePageInfosRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreatePageInfosRsp {
    var topic: bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo? = null
    var commercial: bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> topic = _fieldValue as bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo
            2 -> commercial = _fieldValue as bilibili.dynamic.interfaces.feed.v1.CreatePageCommercialInfo
        }
    }

    return CreatePageInfosRsp(topic, commercial, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreatePageTopicInfo")
public fun CreatePageTopicInfo?.orDefault(): bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo = this ?: CreatePageTopicInfo.defaultInstance

private fun CreatePageTopicInfo.protoMergeImpl(plus: pbandk.Message?): CreatePageTopicInfo = (plus as? CreatePageTopicInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreatePageTopicInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreatePageTopicInfo {
    var topicId = 0L
    var topicName = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> topicId = _fieldValue as Long
            2 -> topicName = _fieldValue as String
        }
    }

    return CreatePageTopicInfo(topicId, topicName, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreatePermissionButtonClickReq")
public fun CreatePermissionButtonClickReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq = this ?: CreatePermissionButtonClickReq.defaultInstance

private fun CreatePermissionButtonClickReq.protoMergeImpl(plus: pbandk.Message?): CreatePermissionButtonClickReq = (plus as? CreatePermissionButtonClickReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreatePermissionButtonClickReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreatePermissionButtonClickReq {
    var type: bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType = bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> type = _fieldValue as bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType
        }
    }

    return CreatePermissionButtonClickReq(type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreatePermissionButtonClickRsp")
public fun CreatePermissionButtonClickRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickRsp = this ?: CreatePermissionButtonClickRsp.defaultInstance

private fun CreatePermissionButtonClickRsp.protoMergeImpl(plus: pbandk.Message?): CreatePermissionButtonClickRsp = (plus as? CreatePermissionButtonClickRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreatePermissionButtonClickRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreatePermissionButtonClickRsp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return CreatePermissionButtonClickRsp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreatePlusButtonClickReq")
public fun CreatePlusButtonClickReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickReq = this ?: CreatePlusButtonClickReq.defaultInstance

private fun CreatePlusButtonClickReq.protoMergeImpl(plus: pbandk.Message?): CreatePlusButtonClickReq = (plus as? CreatePlusButtonClickReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreatePlusButtonClickReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreatePlusButtonClickReq {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return CreatePlusButtonClickReq(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForCreatePlusButtonClickRsp")
public fun CreatePlusButtonClickRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickRsp = this ?: CreatePlusButtonClickRsp.defaultInstance

private fun CreatePlusButtonClickRsp.protoMergeImpl(plus: pbandk.Message?): CreatePlusButtonClickRsp = (plus as? CreatePlusButtonClickRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun CreatePlusButtonClickRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): CreatePlusButtonClickRsp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return CreatePlusButtonClickRsp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynamicButtonClickReq")
public fun DynamicButtonClickReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq = this ?: DynamicButtonClickReq.defaultInstance

private fun DynamicButtonClickReq.protoMergeImpl(plus: pbandk.Message?): DynamicButtonClickReq = (plus as? DynamicButtonClickReq)?.let {
    it.copy(
        bizType = bizType + plus.bizType,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynamicButtonClickReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynamicButtonClickReq {
    var bizType: pbandk.ListWithSize.Builder<bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> bizType = (bizType ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickBizType> }
        }
    }

    return DynamicButtonClickReq(pbandk.ListWithSize.Builder.fixed(bizType), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynamicButtonClickRsp")
public fun DynamicButtonClickRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickRsp = this ?: DynamicButtonClickRsp.defaultInstance

private fun DynamicButtonClickRsp.protoMergeImpl(plus: pbandk.Message?): DynamicButtonClickRsp = (plus as? DynamicButtonClickRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynamicButtonClickRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynamicButtonClickRsp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return DynamicButtonClickRsp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynamicRepostReq")
public fun DynamicRepostReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq = this ?: DynamicRepostReq.defaultInstance

private fun DynamicRepostReq.protoMergeImpl(plus: pbandk.Message?): DynamicRepostReq = (plus as? DynamicRepostReq)?.let {
    it.copy(
        content = content?.plus(plus.content) ?: plus.content,
        repostSrc = repostSrc?.plus(plus.repostSrc) ?: plus.repostSrc,
        option = option?.plus(plus.option) ?: plus.option,
        topic = topic?.plus(plus.topic) ?: plus.topic,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynamicRepostReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynamicRepostReq {
    var uid = 0L
    var content: bilibili.dynamic.common.CreateContent? = null
    var repostSrc: bilibili.dynamic.common.DynIdentity? = null
    var option: bilibili.dynamic.common.CreateOption? = null
    var topic: bilibili.dynamic.common.CreateTopic? = null
    var uploadId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> content = _fieldValue as bilibili.dynamic.common.CreateContent
            3 -> repostSrc = _fieldValue as bilibili.dynamic.common.DynIdentity
            4 -> option = _fieldValue as bilibili.dynamic.common.CreateOption
            5 -> topic = _fieldValue as bilibili.dynamic.common.CreateTopic
            6 -> uploadId = _fieldValue as String
        }
    }

    return DynamicRepostReq(uid, content, repostSrc, option,
        topic, uploadId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynamicThumbReq")
public fun DynamicThumbReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq = this ?: DynamicThumbReq.defaultInstance

private fun DynamicThumbReq.protoMergeImpl(plus: pbandk.Message?): DynamicThumbReq = (plus as? DynamicThumbReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynamicThumbReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynamicThumbReq {
    var uid = 0L
    var dynId = 0L
    var type = 0L
    var rid = 0L
    var specType = 0L
    var up = 0L
    var from = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> dynId = _fieldValue as Long
            3 -> type = _fieldValue as Long
            4 -> rid = _fieldValue as Long
            5 -> specType = _fieldValue as Long
            6 -> up = _fieldValue as Long
            7 -> from = _fieldValue as String
        }
    }

    return DynamicThumbReq(uid, dynId, type, rid,
        specType, up, from, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForDynamicThumbRsp")
public fun DynamicThumbRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.DynamicThumbRsp = this ?: DynamicThumbRsp.defaultInstance

private fun DynamicThumbRsp.protoMergeImpl(plus: pbandk.Message?): DynamicThumbRsp = (plus as? DynamicThumbRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun DynamicThumbRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): DynamicThumbRsp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return DynamicThumbRsp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEditDynReq")
public fun EditDynReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.EditDynReq = this ?: EditDynReq.defaultInstance

private fun EditDynReq.protoMergeImpl(plus: pbandk.Message?): EditDynReq = (plus as? EditDynReq)?.let {
    it.copy(
        meta = meta?.plus(plus.meta) ?: plus.meta,
        content = content?.plus(plus.content) ?: plus.content,
        pics = pics + plus.pics,
        repostSrc = repostSrc?.plus(plus.repostSrc) ?: plus.repostSrc,
        dynTag = dynTag?.plus(plus.dynTag) ?: plus.dynTag,
        attachCard = attachCard?.plus(plus.attachCard) ?: plus.attachCard,
        option = option?.plus(plus.option) ?: plus.option,
        topic = topic?.plus(plus.topic) ?: plus.topic,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EditDynReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EditDynReq {
    var dynId = 0L
    var scene: bilibili.dynamic.common.CreateScene = bilibili.dynamic.common.CreateScene.fromValue(0)
    var meta: bilibili.dynamic.common.UserCreateMeta? = null
    var content: bilibili.dynamic.common.CreateContent? = null
    var pics: pbandk.ListWithSize.Builder<bilibili.dynamic.common.CreatePic>? = null
    var repostSrc: bilibili.dynamic.common.DynIdentity? = null
    var dynTag: bilibili.dynamic.common.CreateTag? = null
    var attachCard: bilibili.dynamic.common.CreateAttachCard? = null
    var option: bilibili.dynamic.common.CreateOption? = null
    var topic: bilibili.dynamic.common.CreateTopic? = null
    var uploadId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynId = _fieldValue as Long
            2 -> scene = _fieldValue as bilibili.dynamic.common.CreateScene
            3 -> meta = _fieldValue as bilibili.dynamic.common.UserCreateMeta
            4 -> content = _fieldValue as bilibili.dynamic.common.CreateContent
            5 -> pics = (pics ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.CreatePic> }
            6 -> repostSrc = _fieldValue as bilibili.dynamic.common.DynIdentity
            7 -> dynTag = _fieldValue as bilibili.dynamic.common.CreateTag
            8 -> attachCard = _fieldValue as bilibili.dynamic.common.CreateAttachCard
            9 -> option = _fieldValue as bilibili.dynamic.common.CreateOption
            10 -> topic = _fieldValue as bilibili.dynamic.common.CreateTopic
            11 -> uploadId = _fieldValue as String
        }
    }

    return EditDynReq(dynId, scene, meta, content,
        pbandk.ListWithSize.Builder.fixed(pics), repostSrc, dynTag, attachCard,
        option, topic, uploadId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForEditDynRsp")
public fun EditDynRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.EditDynRsp = this ?: EditDynRsp.defaultInstance

private fun EditDynRsp.protoMergeImpl(plus: pbandk.Message?): EditDynRsp = (plus as? EditDynRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun EditDynRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): EditDynRsp {
    var state = 0L
    var totast = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> state = _fieldValue as Long
            2 -> totast = _fieldValue as String
        }
    }

    return EditDynRsp(state, totast, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetEditDynInfoReq")
public fun GetEditDynInfoReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq = this ?: GetEditDynInfoReq.defaultInstance

private fun GetEditDynInfoReq.protoMergeImpl(plus: pbandk.Message?): GetEditDynInfoReq = (plus as? GetEditDynInfoReq)?.let {
    it.copy(
        meta = meta?.plus(plus.meta) ?: plus.meta,
        repost = repost?.plus(plus.repost) ?: plus.repost,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetEditDynInfoReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetEditDynInfoReq {
    var dynId = 0L
    var scene: bilibili.dynamic.common.CreateScene = bilibili.dynamic.common.CreateScene.fromValue(0)
    var meta: bilibili.dynamic.common.MetaDataCtrl? = null
    var repost: bilibili.dynamic.common.RepostInitCheck? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynId = _fieldValue as Long
            2 -> scene = _fieldValue as bilibili.dynamic.common.CreateScene
            3 -> meta = _fieldValue as bilibili.dynamic.common.MetaDataCtrl
            4 -> repost = _fieldValue as bilibili.dynamic.common.RepostInitCheck
        }
    }

    return GetEditDynInfoReq(dynId, scene, meta, repost, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGetEditDynInfoRsp")
public fun GetEditDynInfoRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp = this ?: GetEditDynInfoRsp.defaultInstance

private fun GetEditDynInfoRsp.protoMergeImpl(plus: pbandk.Message?): GetEditDynInfoRsp = (plus as? GetEditDynInfoRsp)?.let {
    it.copy(
        pics = pics + plus.pics,
        topicInfos = topicInfos + plus.topicInfos,
        attachCard = attachCard?.plus(plus.attachCard) ?: plus.attachCard,
        setting = setting?.plus(plus.setting) ?: plus.setting,
        permission = permission?.plus(plus.permission) ?: plus.permission,
        shareInfo = shareInfo?.plus(plus.shareInfo) ?: plus.shareInfo,
        yellowBar = yellowBar?.plus(plus.yellowBar) ?: plus.yellowBar,
        plusRedDot = plusRedDot?.plus(plus.plusRedDot) ?: plus.plusRedDot,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GetEditDynInfoRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GetEditDynInfoRsp {
    var pics: pbandk.ListWithSize.Builder<bilibili.dynamic.common.CreatePic>? = null
    var origDynId = 0L
    var preDynId = 0L
    var topicInfos: pbandk.ListWithSize.Builder<bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo>? = null
    var attachCard: bilibili.dynamic.common.CreateAttachCard? = null
    var setting: bilibili.dynamic.common.PublishSetting? = null
    var permission: bilibili.dynamic.common.UpPermission? = null
    var shareInfo: bilibili.dynamic.common.ShareChannel? = null
    var yellowBar: bilibili.dynamic.common.PublishYellowBar? = null
    var plusRedDot: bilibili.dynamic.common.PlusRedDot? = null
    var onlyFans = 0L
    var editAlertMsg = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> pics = (pics ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.CreatePic> }
            2 -> origDynId = _fieldValue as Long
            3 -> preDynId = _fieldValue as Long
            4 -> topicInfos = (topicInfos ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.interfaces.feed.v1.CreatePageTopicInfo> }
            5 -> attachCard = _fieldValue as bilibili.dynamic.common.CreateAttachCard
            6 -> setting = _fieldValue as bilibili.dynamic.common.PublishSetting
            7 -> permission = _fieldValue as bilibili.dynamic.common.UpPermission
            8 -> shareInfo = _fieldValue as bilibili.dynamic.common.ShareChannel
            9 -> yellowBar = _fieldValue as bilibili.dynamic.common.PublishYellowBar
            10 -> plusRedDot = _fieldValue as bilibili.dynamic.common.PlusRedDot
            11 -> onlyFans = _fieldValue as Long
            12 -> editAlertMsg = _fieldValue as String
        }
    }

    return GetEditDynInfoRsp(pbandk.ListWithSize.Builder.fixed(pics), origDynId, preDynId, pbandk.ListWithSize.Builder.fixed(topicInfos),
        attachCard, setting, permission, shareInfo,
        yellowBar, plusRedDot, onlyFans, editAlertMsg, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGoodsAttachCardPreviewReq")
public fun GoodsAttachCardPreviewReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq = this ?: GoodsAttachCardPreviewReq.defaultInstance

private fun GoodsAttachCardPreviewReq.protoMergeImpl(plus: pbandk.Message?): GoodsAttachCardPreviewReq = (plus as? GoodsAttachCardPreviewReq)?.let {
    it.copy(
        itemIds = itemIds + plus.itemIds,
        meta = meta?.plus(plus.meta) ?: plus.meta,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GoodsAttachCardPreviewReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GoodsAttachCardPreviewReq {
    var itemIds: pbandk.ListWithSize.Builder<Long>? = null
    var dynId = 0L
    var mid = 0L
    var meta: bilibili.dynamic.common.MetaDataCtrl? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> itemIds = (itemIds ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<Long> }
            2 -> dynId = _fieldValue as Long
            3 -> mid = _fieldValue as Long
            4 -> meta = _fieldValue as bilibili.dynamic.common.MetaDataCtrl
        }
    }

    return GoodsAttachCardPreviewReq(pbandk.ListWithSize.Builder.fixed(itemIds), dynId, mid, meta, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGoodsAttachCardPreviewRsp")
public fun GoodsAttachCardPreviewRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp = this ?: GoodsAttachCardPreviewRsp.defaultInstance

private fun GoodsAttachCardPreviewRsp.protoMergeImpl(plus: pbandk.Message?): GoodsAttachCardPreviewRsp = (plus as? GoodsAttachCardPreviewRsp)?.let {
    it.copy(
        goods = goods + plus.goods,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GoodsAttachCardPreviewRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GoodsAttachCardPreviewRsp {
    var goods: pbandk.MessageMap.Builder<Long, bilibili.dynamic.interfaces.feed.v1.GoodsItem?>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> goods = (goods ?: pbandk.MessageMap.Builder()).apply { this.entries += _fieldValue as kotlin.sequences.Sequence<pbandk.MessageMap.Entry<Long, bilibili.dynamic.interfaces.feed.v1.GoodsItem?>> }
        }
    }

    return GoodsAttachCardPreviewRsp(pbandk.MessageMap.Builder.fixed(goods), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGoodsAttachCardPreviewRspGoodsEntry")
public fun GoodsAttachCardPreviewRsp.GoodsEntry?.orDefault(): bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.GoodsEntry = this ?: GoodsAttachCardPreviewRsp.GoodsEntry.defaultInstance

private fun GoodsAttachCardPreviewRsp.GoodsEntry.protoMergeImpl(plus: pbandk.Message?): GoodsAttachCardPreviewRsp.GoodsEntry = (plus as? GoodsAttachCardPreviewRsp.GoodsEntry)?.let {
    it.copy(
        value = value?.plus(plus.value) ?: plus.value,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GoodsAttachCardPreviewRsp.GoodsEntry.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GoodsAttachCardPreviewRsp.GoodsEntry {
    var key = 0L
    var value: bilibili.dynamic.interfaces.feed.v1.GoodsItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> key = _fieldValue as Long
            2 -> value = _fieldValue as bilibili.dynamic.interfaces.feed.v1.GoodsItem
        }
    }

    return GoodsAttachCardPreviewRsp.GoodsEntry(key, value, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForGoodsItem")
public fun GoodsItem?.orDefault(): bilibili.dynamic.interfaces.feed.v1.GoodsItem = this ?: GoodsItem.defaultInstance

private fun GoodsItem.protoMergeImpl(plus: pbandk.Message?): GoodsItem = (plus as? GoodsItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun GoodsItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): GoodsItem {
    var itemsId = 0L
    var name = ""
    var brief = ""
    var img = ""
    var price = 0.0F
    var priceStr = ""
    var iconName = ""
    var iconUrl = ""
    var jumpLink = ""
    var jumpLinkDesc = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> itemsId = _fieldValue as Long
            2 -> name = _fieldValue as String
            3 -> brief = _fieldValue as String
            4 -> img = _fieldValue as String
            5 -> price = _fieldValue as Float
            6 -> priceStr = _fieldValue as String
            7 -> iconName = _fieldValue as String
            8 -> iconUrl = _fieldValue as String
            9 -> jumpLink = _fieldValue as String
            10 -> jumpLinkDesc = _fieldValue as String
        }
    }

    return GoodsItem(itemsId, name, brief, img,
        price, priceStr, iconName, iconUrl,
        jumpLink, jumpLinkDesc, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHomeBubbleReportReq")
public fun HomeBubbleReportReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq = this ?: HomeBubbleReportReq.defaultInstance

private fun HomeBubbleReportReq.protoMergeImpl(plus: pbandk.Message?): HomeBubbleReportReq = (plus as? HomeBubbleReportReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HomeBubbleReportReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HomeBubbleReportReq {
    var trackId = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> trackId = _fieldValue as String
        }
    }

    return HomeBubbleReportReq(trackId, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHomeBubbleReportRsp")
public fun HomeBubbleReportRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportRsp = this ?: HomeBubbleReportRsp.defaultInstance

private fun HomeBubbleReportRsp.protoMergeImpl(plus: pbandk.Message?): HomeBubbleReportRsp = (plus as? HomeBubbleReportRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HomeBubbleReportRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HomeBubbleReportRsp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return HomeBubbleReportRsp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHotSearchReq")
public fun HotSearchReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.HotSearchReq = this ?: HotSearchReq.defaultInstance

private fun HotSearchReq.protoMergeImpl(plus: pbandk.Message?): HotSearchReq = (plus as? HotSearchReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HotSearchReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HotSearchReq {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return HotSearchReq(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHotSearchRsp")
public fun HotSearchRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.HotSearchRsp = this ?: HotSearchRsp.defaultInstance

private fun HotSearchRsp.protoMergeImpl(plus: pbandk.Message?): HotSearchRsp = (plus as? HotSearchRsp)?.let {
    it.copy(
        items = items + plus.items,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HotSearchRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HotSearchRsp {
    var items: pbandk.ListWithSize.Builder<bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item>? = null
    var version = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> items = (items ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item> }
            2 -> version = _fieldValue as String
        }
    }

    return HotSearchRsp(pbandk.ListWithSize.Builder.fixed(items), version, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForHotSearchRspItem")
public fun HotSearchRsp.Item?.orDefault(): bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Item = this ?: HotSearchRsp.Item.defaultInstance

private fun HotSearchRsp.Item.protoMergeImpl(plus: pbandk.Message?): HotSearchRsp.Item = (plus as? HotSearchRsp.Item)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun HotSearchRsp.Item.Companion.decodeWithImpl(u: pbandk.MessageDecoder): HotSearchRsp.Item {
    var words = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> words = _fieldValue as String
        }
    }

    return HotSearchRsp.Item(words, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForICreateGoodsReplySyncReq")
public fun ICreateGoodsReplySyncReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq = this ?: ICreateGoodsReplySyncReq.defaultInstance

private fun ICreateGoodsReplySyncReq.protoMergeImpl(plus: pbandk.Message?): ICreateGoodsReplySyncReq = (plus as? ICreateGoodsReplySyncReq)?.let {
    it.copy(
        content = content?.plus(plus.content) ?: plus.content,
        pics = pics + plus.pics,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ICreateGoodsReplySyncReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ICreateGoodsReplySyncReq {
    var uid = 0L
    var goodsId = 0L
    var content: bilibili.dynamic.common.CreateContent? = null
    var scene: bilibili.dynamic.common.CreateScene = bilibili.dynamic.common.CreateScene.fromValue(0)
    var pics: pbandk.ListWithSize.Builder<bilibili.dynamic.common.CreatePic>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> goodsId = _fieldValue as Long
            3 -> content = _fieldValue as bilibili.dynamic.common.CreateContent
            4 -> scene = _fieldValue as bilibili.dynamic.common.CreateScene
            5 -> pics = (pics ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.CreatePic> }
        }
    }

    return ICreateGoodsReplySyncReq(uid, goodsId, content, scene,
        pbandk.ListWithSize.Builder.fixed(pics), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForICreateResp")
public fun ICreateResp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.ICreateResp = this ?: ICreateResp.defaultInstance

private fun ICreateResp.protoMergeImpl(plus: pbandk.Message?): ICreateResp = (plus as? ICreateResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ICreateResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ICreateResp {
    var dynId = 0L
    var dynType = 0L
    var dynRid = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynId = _fieldValue as Long
            2 -> dynType = _fieldValue as Long
            3 -> dynRid = _fieldValue as Long
        }
    }

    return ICreateResp(dynId, dynType, dynRid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForLbsLocation")
public fun LbsLocation?.orDefault(): bilibili.dynamic.interfaces.feed.v1.LbsLocation = this ?: LbsLocation.defaultInstance

private fun LbsLocation.protoMergeImpl(plus: pbandk.Message?): LbsLocation = (plus as? LbsLocation)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun LbsLocation.Companion.decodeWithImpl(u: pbandk.MessageDecoder): LbsLocation {
    var lat = 0.0
    var lng = 0.0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> lat = _fieldValue as Double
            2 -> lng = _fieldValue as Double
        }
    }

    return LbsLocation(lat, lng, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNearbyPoiDetail")
public fun NearbyPoiDetail?.orDefault(): bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail = this ?: NearbyPoiDetail.defaultInstance

private fun NearbyPoiDetail.protoMergeImpl(plus: pbandk.Message?): NearbyPoiDetail = (plus as? NearbyPoiDetail)?.let {
    it.copy(
        location = location?.plus(plus.location) ?: plus.location,
        adInfo = adInfo?.plus(plus.adInfo) ?: plus.adInfo,
        ancestors = ancestors + plus.ancestors,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NearbyPoiDetail.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NearbyPoiDetail {
    var location: bilibili.dynamic.interfaces.feed.v1.LbsLocation? = null
    var type: bilibili.dynamic.interfaces.feed.v1.POITYPE = bilibili.dynamic.interfaces.feed.v1.POITYPE.fromValue(0)
    var poi = ""
    var address = ""
    var title = ""
    var showTitle = ""
    var distance = 0.0
    var showDistance = ""
    var adInfo: bilibili.dynamic.interfaces.feed.v1.AdInfoDetail? = null
    var ancestors: pbandk.ListWithSize.Builder<bilibili.dynamic.interfaces.feed.v1.PoiId>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> location = _fieldValue as bilibili.dynamic.interfaces.feed.v1.LbsLocation
            2 -> type = _fieldValue as bilibili.dynamic.interfaces.feed.v1.POITYPE
            3 -> poi = _fieldValue as String
            4 -> address = _fieldValue as String
            5 -> title = _fieldValue as String
            6 -> showTitle = _fieldValue as String
            7 -> distance = _fieldValue as Double
            8 -> showDistance = _fieldValue as String
            9 -> adInfo = _fieldValue as bilibili.dynamic.interfaces.feed.v1.AdInfoDetail
            10 -> ancestors = (ancestors ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.interfaces.feed.v1.PoiId> }
        }
    }

    return NearbyPoiDetail(location, type, poi, address,
        title, showTitle, distance, showDistance,
        adInfo, pbandk.ListWithSize.Builder.fixed(ancestors), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNearbyPoiListItem")
public fun NearbyPoiListItem?.orDefault(): bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem = this ?: NearbyPoiListItem.defaultInstance

private fun NearbyPoiListItem.protoMergeImpl(plus: pbandk.Message?): NearbyPoiListItem = (plus as? NearbyPoiListItem)?.let {
    it.copy(
        poiInfo = poiInfo?.plus(plus.poiInfo) ?: plus.poiInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NearbyPoiListItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NearbyPoiListItem {
    var poiInfo: bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail? = null
    var userCount = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> poiInfo = _fieldValue as bilibili.dynamic.interfaces.feed.v1.NearbyPoiDetail
            2 -> userCount = _fieldValue as Int
        }
    }

    return NearbyPoiListItem(poiInfo, userCount, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNearbyPoiListReq")
public fun NearbyPoiListReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq = this ?: NearbyPoiListReq.defaultInstance

private fun NearbyPoiListReq.protoMergeImpl(plus: pbandk.Message?): NearbyPoiListReq = (plus as? NearbyPoiListReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NearbyPoiListReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NearbyPoiListReq {
    var lat = 0.0
    var lng = 0.0
    var page = 0
    var pageSize = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> lat = _fieldValue as Double
            2 -> lng = _fieldValue as Double
            3 -> page = _fieldValue as Int
            4 -> pageSize = _fieldValue as Int
        }
    }

    return NearbyPoiListReq(lat, lng, page, pageSize, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNearbyPoiListRsp")
public fun NearbyPoiListRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp = this ?: NearbyPoiListRsp.defaultInstance

private fun NearbyPoiListRsp.protoMergeImpl(plus: pbandk.Message?): NearbyPoiListRsp = (plus as? NearbyPoiListRsp)?.let {
    it.copy(
        pois = pois + plus.pois,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NearbyPoiListRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NearbyPoiListRsp {
    var hasMore = false
    var pois: pbandk.ListWithSize.Builder<bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hasMore = _fieldValue as Boolean
            2 -> pois = (pois ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.interfaces.feed.v1.NearbyPoiListItem> }
        }
    }

    return NearbyPoiListRsp(hasMore, pbandk.ListWithSize.Builder.fixed(pois), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPoiDetail")
public fun PoiDetail?.orDefault(): bilibili.dynamic.interfaces.feed.v1.PoiDetail = this ?: PoiDetail.defaultInstance

private fun PoiDetail.protoMergeImpl(plus: pbandk.Message?): PoiDetail = (plus as? PoiDetail)?.let {
    it.copy(
        location = location?.plus(plus.location) ?: plus.location,
        adInfo = adInfo?.plus(plus.adInfo) ?: plus.adInfo,
        ancestors = ancestors?.plus(plus.ancestors) ?: plus.ancestors,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PoiDetail.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PoiDetail {
    var location: bilibili.dynamic.interfaces.feed.v1.LbsLocation? = null
    var type: bilibili.dynamic.interfaces.feed.v1.POITYPE = bilibili.dynamic.interfaces.feed.v1.POITYPE.fromValue(0)
    var poi = ""
    var address = ""
    var title = ""
    var showTitle = ""
    var distance = 0.0
    var showDistance = ""
    var adInfo: bilibili.dynamic.interfaces.feed.v1.AdInfoDetail? = null
    var ancestors: bilibili.dynamic.interfaces.feed.v1.PoiId? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> location = _fieldValue as bilibili.dynamic.interfaces.feed.v1.LbsLocation
            2 -> type = _fieldValue as bilibili.dynamic.interfaces.feed.v1.POITYPE
            3 -> poi = _fieldValue as String
            4 -> address = _fieldValue as String
            5 -> title = _fieldValue as String
            6 -> showTitle = _fieldValue as String
            7 -> distance = _fieldValue as Double
            8 -> showDistance = _fieldValue as String
            9 -> adInfo = _fieldValue as bilibili.dynamic.interfaces.feed.v1.AdInfoDetail
            10 -> ancestors = _fieldValue as bilibili.dynamic.interfaces.feed.v1.PoiId
        }
    }

    return PoiDetail(location, type, poi, address,
        title, showTitle, distance, showDistance,
        adInfo, ancestors, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPoiId")
public fun PoiId?.orDefault(): bilibili.dynamic.interfaces.feed.v1.PoiId = this ?: PoiId.defaultInstance

private fun PoiId.protoMergeImpl(plus: pbandk.Message?): PoiId = (plus as? PoiId)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PoiId.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PoiId {
    var poi = ""
    var type = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> poi = _fieldValue as String
            2 -> type = _fieldValue as Int
        }
    }

    return PoiId(poi, type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPoiListItem")
public fun PoiListItem?.orDefault(): bilibili.dynamic.interfaces.feed.v1.PoiListItem = this ?: PoiListItem.defaultInstance

private fun PoiListItem.protoMergeImpl(plus: pbandk.Message?): PoiListItem = (plus as? PoiListItem)?.let {
    it.copy(
        poiInfo = poiInfo?.plus(plus.poiInfo) ?: plus.poiInfo,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PoiListItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PoiListItem {
    var poiInfo: bilibili.dynamic.interfaces.feed.v1.PoiDetail? = null
    var userCount = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> poiInfo = _fieldValue as bilibili.dynamic.interfaces.feed.v1.PoiDetail
            2 -> userCount = _fieldValue as Int
        }
    }

    return PoiListItem(poiInfo, userCount, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReserveButtonClickReq")
public fun ReserveButtonClickReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq = this ?: ReserveButtonClickReq.defaultInstance

private fun ReserveButtonClickReq.protoMergeImpl(plus: pbandk.Message?): ReserveButtonClickReq = (plus as? ReserveButtonClickReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReserveButtonClickReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReserveButtonClickReq {
    var uid = 0L
    var reserveId = 0L
    var reserveTotal = 0L
    var curBtnStatus = 0
    var spmid = ""
    var dynId = 0L
    var dynType = 0L

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> uid = _fieldValue as Long
            2 -> reserveId = _fieldValue as Long
            3 -> reserveTotal = _fieldValue as Long
            4 -> curBtnStatus = _fieldValue as Int
            5 -> spmid = _fieldValue as String
            6 -> dynId = _fieldValue as Long
            7 -> dynType = _fieldValue as Long
        }
    }

    return ReserveButtonClickReq(uid, reserveId, reserveTotal, curBtnStatus,
        spmid, dynId, dynType, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReserveButtonClickResp")
public fun ReserveButtonClickResp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp = this ?: ReserveButtonClickResp.defaultInstance

private fun ReserveButtonClickResp.protoMergeImpl(plus: pbandk.Message?): ReserveButtonClickResp = (plus as? ReserveButtonClickResp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReserveButtonClickResp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReserveButtonClickResp {
    var finalBtnStatus: bilibili.dynamic.interfaces.feed.v1.ReserveButtonStatus = bilibili.dynamic.interfaces.feed.v1.ReserveButtonStatus.fromValue(0)
    var btnMode: bilibili.dynamic.interfaces.feed.v1.ReserveButtonMode = bilibili.dynamic.interfaces.feed.v1.ReserveButtonMode.fromValue(0)
    var reserveUpdate = 0L
    var descUpdate = ""
    var hasActivity = false
    var activityUrl = ""
    var toast = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> finalBtnStatus = _fieldValue as bilibili.dynamic.interfaces.feed.v1.ReserveButtonStatus
            2 -> btnMode = _fieldValue as bilibili.dynamic.interfaces.feed.v1.ReserveButtonMode
            3 -> reserveUpdate = _fieldValue as Long
            4 -> descUpdate = _fieldValue as String
            5 -> hasActivity = _fieldValue as Boolean
            6 -> activityUrl = _fieldValue as String
            7 -> toast = _fieldValue as String
        }
    }

    return ReserveButtonClickResp(finalBtnStatus, btnMode, reserveUpdate, descUpdate,
        hasActivity, activityUrl, toast, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForReserveCalendarInfo")
public fun ReserveCalendarInfo?.orDefault(): bilibili.dynamic.interfaces.feed.v1.ReserveCalendarInfo = this ?: ReserveCalendarInfo.defaultInstance

private fun ReserveCalendarInfo.protoMergeImpl(plus: pbandk.Message?): ReserveCalendarInfo = (plus as? ReserveCalendarInfo)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun ReserveCalendarInfo.Companion.decodeWithImpl(u: pbandk.MessageDecoder): ReserveCalendarInfo {
    var title = ""
    var startts = 0L
    var endts = 0L
    var description = ""
    var bussinessid = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> title = _fieldValue as String
            2 -> startts = _fieldValue as Long
            3 -> endts = _fieldValue as Long
            4 -> description = _fieldValue as String
            5 -> bussinessid = _fieldValue as String
        }
    }

    return ReserveCalendarInfo(title, startts, endts, description,
        bussinessid, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRmDynReq")
public fun RmDynReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.RmDynReq = this ?: RmDynReq.defaultInstance

private fun RmDynReq.protoMergeImpl(plus: pbandk.Message?): RmDynReq = (plus as? RmDynReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RmDynReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RmDynReq {
    var dynId = 0L
    var dynIdStr = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynId = _fieldValue as Long
            2 -> dynIdStr = _fieldValue as String
        }
    }

    return RmDynReq(dynId, dynIdStr, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRmDynRsp")
public fun RmDynRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.RmDynRsp = this ?: RmDynRsp.defaultInstance

private fun RmDynRsp.protoMergeImpl(plus: pbandk.Message?): RmDynRsp = (plus as? RmDynRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RmDynRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RmDynRsp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return RmDynRsp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRmSpaceTopReq")
public fun RmSpaceTopReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq = this ?: RmSpaceTopReq.defaultInstance

private fun RmSpaceTopReq.protoMergeImpl(plus: pbandk.Message?): RmSpaceTopReq = (plus as? RmSpaceTopReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RmSpaceTopReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RmSpaceTopReq {
    var dynId = 0L
    var teenagersMode = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynId = _fieldValue as Long
            2 -> teenagersMode = _fieldValue as Int
        }
    }

    return RmSpaceTopReq(dynId, teenagersMode, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForRmSpaceTopRsp")
public fun RmSpaceTopRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.RmSpaceTopRsp = this ?: RmSpaceTopRsp.defaultInstance

private fun RmSpaceTopRsp.protoMergeImpl(plus: pbandk.Message?): RmSpaceTopRsp = (plus as? RmSpaceTopRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RmSpaceTopRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RmSpaceTopRsp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return RmSpaceTopRsp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchPoiListReq")
public fun SearchPoiListReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq = this ?: SearchPoiListReq.defaultInstance

private fun SearchPoiListReq.protoMergeImpl(plus: pbandk.Message?): SearchPoiListReq = (plus as? SearchPoiListReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchPoiListReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchPoiListReq {
    var lat = 0.0
    var lng = 0.0
    var page = 0
    var pageSize = 0
    var keyword = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> lat = _fieldValue as Double
            2 -> lng = _fieldValue as Double
            3 -> page = _fieldValue as Int
            4 -> pageSize = _fieldValue as Int
            5 -> keyword = _fieldValue as String
        }
    }

    return SearchPoiListReq(lat, lng, page, pageSize,
        keyword, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSearchPoiListRsp")
public fun SearchPoiListRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp = this ?: SearchPoiListRsp.defaultInstance

private fun SearchPoiListRsp.protoMergeImpl(plus: pbandk.Message?): SearchPoiListRsp = (plus as? SearchPoiListRsp)?.let {
    it.copy(
        pois = pois + plus.pois,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SearchPoiListRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SearchPoiListRsp {
    var hasMore = false
    var pois: pbandk.ListWithSize.Builder<bilibili.dynamic.interfaces.feed.v1.PoiListItem>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> hasMore = _fieldValue as Boolean
            2 -> pois = (pois ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.interfaces.feed.v1.PoiListItem> }
        }
    }

    return SearchPoiListRsp(hasMore, pbandk.ListWithSize.Builder.fixed(pois), unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSetSpaceTopReq")
public fun SetSpaceTopReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq = this ?: SetSpaceTopReq.defaultInstance

private fun SetSpaceTopReq.protoMergeImpl(plus: pbandk.Message?): SetSpaceTopReq = (plus as? SetSpaceTopReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SetSpaceTopReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SetSpaceTopReq {
    var dynId = 0L
    var teenagersMode = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> dynId = _fieldValue as Long
            2 -> teenagersMode = _fieldValue as Int
        }
    }

    return SetSpaceTopReq(dynId, teenagersMode, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSetSpaceTopRsp")
public fun SetSpaceTopRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.SetSpaceTopRsp = this ?: SetSpaceTopRsp.defaultInstance

private fun SetSpaceTopRsp.protoMergeImpl(plus: pbandk.Message?): SetSpaceTopRsp = (plus as? SetSpaceTopRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SetSpaceTopRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SetSpaceTopRsp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return SetSpaceTopRsp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSubmitCheckReq")
public fun SubmitCheckReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq = this ?: SubmitCheckReq.defaultInstance

private fun SubmitCheckReq.protoMergeImpl(plus: pbandk.Message?): SubmitCheckReq = (plus as? SubmitCheckReq)?.let {
    it.copy(
        content = content?.plus(plus.content) ?: plus.content,
        pics = pics + plus.pics,
        attachCard = attachCard?.plus(plus.attachCard) ?: plus.attachCard,
        createOption = createOption?.plus(plus.createOption) ?: plus.createOption,
        opus = opus?.plus(plus.opus) ?: plus.opus,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SubmitCheckReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SubmitCheckReq {
    var content: bilibili.dynamic.common.CreateContent? = null
    var pics: pbandk.ListWithSize.Builder<bilibili.dynamic.common.CreatePic>? = null
    var attachCard: bilibili.dynamic.common.CreateAttachCard? = null
    var scene: bilibili.dynamic.common.CreateScene = bilibili.dynamic.common.CreateScene.fromValue(0)
    var createOption: bilibili.dynamic.common.CreateOption? = null
    var opus: bilibili.dynamic.common.Opus? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> content = _fieldValue as bilibili.dynamic.common.CreateContent
            2 -> pics = (pics ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<bilibili.dynamic.common.CreatePic> }
            3 -> attachCard = _fieldValue as bilibili.dynamic.common.CreateAttachCard
            4 -> scene = _fieldValue as bilibili.dynamic.common.CreateScene
            5 -> createOption = _fieldValue as bilibili.dynamic.common.CreateOption
            6 -> opus = _fieldValue as bilibili.dynamic.common.Opus
        }
    }

    return SubmitCheckReq(content, pbandk.ListWithSize.Builder.fixed(pics), attachCard, scene,
        createOption, opus, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSubmitCheckRsp")
public fun SubmitCheckRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.SubmitCheckRsp = this ?: SubmitCheckRsp.defaultInstance

private fun SubmitCheckRsp.protoMergeImpl(plus: pbandk.Message?): SubmitCheckRsp = (plus as? SubmitCheckRsp)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SubmitCheckRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SubmitCheckRsp {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return SubmitCheckRsp(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSuggestReq")
public fun SuggestReq?.orDefault(): bilibili.dynamic.interfaces.feed.v1.SuggestReq = this ?: SuggestReq.defaultInstance

private fun SuggestReq.protoMergeImpl(plus: pbandk.Message?): SuggestReq = (plus as? SuggestReq)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SuggestReq.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SuggestReq {
    var s = ""
    var type = 0

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> s = _fieldValue as String
            2 -> type = _fieldValue as Int
        }
    }

    return SuggestReq(s, type, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSuggestRsp")
public fun SuggestRsp?.orDefault(): bilibili.dynamic.interfaces.feed.v1.SuggestRsp = this ?: SuggestRsp.defaultInstance

private fun SuggestRsp.protoMergeImpl(plus: pbandk.Message?): SuggestRsp = (plus as? SuggestRsp)?.let {
    it.copy(
        list = list + plus.list,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SuggestRsp.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SuggestRsp {
    var list: pbandk.ListWithSize.Builder<String>? = null
    var trackId = ""
    var version = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> list = (list ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
            2 -> trackId = _fieldValue as String
            3 -> version = _fieldValue as String
        }
    }

    return SuggestRsp(pbandk.ListWithSize.Builder.fixed(list), trackId, version, unknownFields)
}
