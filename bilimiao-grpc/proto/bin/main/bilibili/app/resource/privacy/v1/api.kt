@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.resource.privacy.v1

@pbandk.Export
public sealed class PrivacyConfigState(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.resource.privacy.v1.PrivacyConfigState && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "PrivacyConfigState.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object CLOSE : PrivacyConfigState(0, "close")
    public object OPEN : PrivacyConfigState(1, "open")
    public class UNRECOGNIZED(value: Int) : PrivacyConfigState(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.resource.privacy.v1.PrivacyConfigState> {
        public val values: List<bilibili.app.resource.privacy.v1.PrivacyConfigState> by lazy { listOf(CLOSE, OPEN) }
        override fun fromValue(value: Int): bilibili.app.resource.privacy.v1.PrivacyConfigState = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.resource.privacy.v1.PrivacyConfigState = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No PrivacyConfigState with name: $name")
    }
}

@pbandk.Export
public sealed class PrivacyConfigType(override val value: Int, override val name: String? = null) : pbandk.Message.Enum {
    override fun equals(other: kotlin.Any?): Boolean = other is bilibili.app.resource.privacy.v1.PrivacyConfigType && other.value == value
    override fun hashCode(): Int = value.hashCode()
    override fun toString(): String = "PrivacyConfigType.${name ?: "UNRECOGNIZED"}(value=$value)"

    public object NONE : PrivacyConfigType(0, "none")
    public object DYNAMIC_CITY : PrivacyConfigType(1, "dynamic_city")
    public class UNRECOGNIZED(value: Int) : PrivacyConfigType(value)

    public companion object : pbandk.Message.Enum.Companion<bilibili.app.resource.privacy.v1.PrivacyConfigType> {
        public val values: List<bilibili.app.resource.privacy.v1.PrivacyConfigType> by lazy { listOf(NONE, DYNAMIC_CITY) }
        override fun fromValue(value: Int): bilibili.app.resource.privacy.v1.PrivacyConfigType = values.firstOrNull { it.value == value } ?: UNRECOGNIZED(value)
        override fun fromName(name: String): bilibili.app.resource.privacy.v1.PrivacyConfigType = values.firstOrNull { it.name == name } ?: throw IllegalArgumentException("No PrivacyConfigType with name: $name")
    }
}

@pbandk.Export
public data class NoArgRequest(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.resource.privacy.v1.NoArgRequest = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.resource.privacy.v1.NoArgRequest> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.resource.privacy.v1.NoArgRequest> {
        public val defaultInstance: bilibili.app.resource.privacy.v1.NoArgRequest by lazy { bilibili.app.resource.privacy.v1.NoArgRequest() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.resource.privacy.v1.NoArgRequest = bilibili.app.resource.privacy.v1.NoArgRequest.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.resource.privacy.v1.NoArgRequest> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.resource.privacy.v1.NoArgRequest",
            messageClass = bilibili.app.resource.privacy.v1.NoArgRequest::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class NoReply(
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.resource.privacy.v1.NoReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.resource.privacy.v1.NoReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.resource.privacy.v1.NoReply> {
        public val defaultInstance: bilibili.app.resource.privacy.v1.NoReply by lazy { bilibili.app.resource.privacy.v1.NoReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.resource.privacy.v1.NoReply = bilibili.app.resource.privacy.v1.NoReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.resource.privacy.v1.NoReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.resource.privacy.v1.NoReply",
            messageClass = bilibili.app.resource.privacy.v1.NoReply::class,
            messageCompanion = this,
            fields = buildList(0) {
            }
        )
    }
}

@pbandk.Export
public data class PrivacyConfigItem(
    val privacyConfigType: bilibili.app.resource.privacy.v1.PrivacyConfigType = bilibili.app.resource.privacy.v1.PrivacyConfigType.fromValue(0),
    val title: String = "",
    val state: bilibili.app.resource.privacy.v1.PrivacyConfigState = bilibili.app.resource.privacy.v1.PrivacyConfigState.fromValue(0),
    val subTitle: String = "",
    val subTitleUri: String = "",
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.resource.privacy.v1.PrivacyConfigItem = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.resource.privacy.v1.PrivacyConfigItem> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.resource.privacy.v1.PrivacyConfigItem> {
        public val defaultInstance: bilibili.app.resource.privacy.v1.PrivacyConfigItem by lazy { bilibili.app.resource.privacy.v1.PrivacyConfigItem() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.resource.privacy.v1.PrivacyConfigItem = bilibili.app.resource.privacy.v1.PrivacyConfigItem.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.resource.privacy.v1.PrivacyConfigItem> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.resource.privacy.v1.PrivacyConfigItem",
            messageClass = bilibili.app.resource.privacy.v1.PrivacyConfigItem::class,
            messageCompanion = this,
            fields = buildList(5) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "privacy_config_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.resource.privacy.v1.PrivacyConfigType.Companion),
                        jsonName = "privacyConfigType",
                        value = bilibili.app.resource.privacy.v1.PrivacyConfigItem::privacyConfigType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "title",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "title",
                        value = bilibili.app.resource.privacy.v1.PrivacyConfigItem::title
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.resource.privacy.v1.PrivacyConfigState.Companion),
                        jsonName = "state",
                        value = bilibili.app.resource.privacy.v1.PrivacyConfigItem::state
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subTitle",
                        value = bilibili.app.resource.privacy.v1.PrivacyConfigItem::subTitle
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "sub_title_uri",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Primitive.String(),
                        jsonName = "subTitleUri",
                        value = bilibili.app.resource.privacy.v1.PrivacyConfigItem::subTitleUri
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class PrivacyConfigReply(
    val privacyConfigItem: bilibili.app.resource.privacy.v1.PrivacyConfigItem? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.resource.privacy.v1.PrivacyConfigReply = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.resource.privacy.v1.PrivacyConfigReply> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.resource.privacy.v1.PrivacyConfigReply> {
        public val defaultInstance: bilibili.app.resource.privacy.v1.PrivacyConfigReply by lazy { bilibili.app.resource.privacy.v1.PrivacyConfigReply() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.resource.privacy.v1.PrivacyConfigReply = bilibili.app.resource.privacy.v1.PrivacyConfigReply.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.resource.privacy.v1.PrivacyConfigReply> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.resource.privacy.v1.PrivacyConfigReply",
            messageClass = bilibili.app.resource.privacy.v1.PrivacyConfigReply::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "privacy_config_item",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.resource.privacy.v1.PrivacyConfigItem.Companion),
                        jsonName = "privacyConfigItem",
                        value = bilibili.app.resource.privacy.v1.PrivacyConfigReply::privacyConfigItem
                    )
                )
            }
        )
    }
}

@pbandk.Export
public data class SetPrivacyConfigRequest(
    val privacyConfigType: bilibili.app.resource.privacy.v1.PrivacyConfigType = bilibili.app.resource.privacy.v1.PrivacyConfigType.fromValue(0),
    val state: bilibili.app.resource.privacy.v1.PrivacyConfigState = bilibili.app.resource.privacy.v1.PrivacyConfigState.fromValue(0),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest> {
        public val defaultInstance: bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest by lazy { bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest = bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest",
            messageClass = bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest::class,
            messageCompanion = this,
            fields = buildList(2) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "privacy_config_type",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.resource.privacy.v1.PrivacyConfigType.Companion),
                        jsonName = "privacyConfigType",
                        value = bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest::privacyConfigType
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "state",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Enum(enumCompanion = bilibili.app.resource.privacy.v1.PrivacyConfigState.Companion),
                        jsonName = "state",
                        value = bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest::state
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForNoArgRequest")
public fun NoArgRequest?.orDefault(): bilibili.app.resource.privacy.v1.NoArgRequest = this ?: NoArgRequest.defaultInstance

private fun NoArgRequest.protoMergeImpl(plus: pbandk.Message?): NoArgRequest = (plus as? NoArgRequest)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun NoArgRequest.Companion.decodeWithImpl(u: pbandk.MessageDecoder): NoArgRequest {

    val unknownFields = u.readMessage(this) { _, _ -> }

    return NoArgRequest(unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForNoReply")
public fun NoReply?.orDefault(): bilibili.app.resource.privacy.v1.NoReply = this ?: NoReply.defaultInstance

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
@pbandk.JsName("orDefaultForPrivacyConfigItem")
public fun PrivacyConfigItem?.orDefault(): bilibili.app.resource.privacy.v1.PrivacyConfigItem = this ?: PrivacyConfigItem.defaultInstance

private fun PrivacyConfigItem.protoMergeImpl(plus: pbandk.Message?): PrivacyConfigItem = (plus as? PrivacyConfigItem)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PrivacyConfigItem.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PrivacyConfigItem {
    var privacyConfigType: bilibili.app.resource.privacy.v1.PrivacyConfigType = bilibili.app.resource.privacy.v1.PrivacyConfigType.fromValue(0)
    var title = ""
    var state: bilibili.app.resource.privacy.v1.PrivacyConfigState = bilibili.app.resource.privacy.v1.PrivacyConfigState.fromValue(0)
    var subTitle = ""
    var subTitleUri = ""

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> privacyConfigType = _fieldValue as bilibili.app.resource.privacy.v1.PrivacyConfigType
            2 -> title = _fieldValue as String
            3 -> state = _fieldValue as bilibili.app.resource.privacy.v1.PrivacyConfigState
            4 -> subTitle = _fieldValue as String
            5 -> subTitleUri = _fieldValue as String
        }
    }

    return PrivacyConfigItem(privacyConfigType, title, state, subTitle,
        subTitleUri, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForPrivacyConfigReply")
public fun PrivacyConfigReply?.orDefault(): bilibili.app.resource.privacy.v1.PrivacyConfigReply = this ?: PrivacyConfigReply.defaultInstance

private fun PrivacyConfigReply.protoMergeImpl(plus: pbandk.Message?): PrivacyConfigReply = (plus as? PrivacyConfigReply)?.let {
    it.copy(
        privacyConfigItem = privacyConfigItem?.plus(plus.privacyConfigItem) ?: plus.privacyConfigItem,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun PrivacyConfigReply.Companion.decodeWithImpl(u: pbandk.MessageDecoder): PrivacyConfigReply {
    var privacyConfigItem: bilibili.app.resource.privacy.v1.PrivacyConfigItem? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> privacyConfigItem = _fieldValue as bilibili.app.resource.privacy.v1.PrivacyConfigItem
        }
    }

    return PrivacyConfigReply(privacyConfigItem, unknownFields)
}

@pbandk.Export
@pbandk.JsName("orDefaultForSetPrivacyConfigRequest")
public fun SetPrivacyConfigRequest?.orDefault(): bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest = this ?: SetPrivacyConfigRequest.defaultInstance

private fun SetPrivacyConfigRequest.protoMergeImpl(plus: pbandk.Message?): SetPrivacyConfigRequest = (plus as? SetPrivacyConfigRequest)?.let {
    it.copy(
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun SetPrivacyConfigRequest.Companion.decodeWithImpl(u: pbandk.MessageDecoder): SetPrivacyConfigRequest {
    var privacyConfigType: bilibili.app.resource.privacy.v1.PrivacyConfigType = bilibili.app.resource.privacy.v1.PrivacyConfigType.fromValue(0)
    var state: bilibili.app.resource.privacy.v1.PrivacyConfigState = bilibili.app.resource.privacy.v1.PrivacyConfigState.fromValue(0)

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> privacyConfigType = _fieldValue as bilibili.app.resource.privacy.v1.PrivacyConfigType
            2 -> state = _fieldValue as bilibili.app.resource.privacy.v1.PrivacyConfigState
        }
    }

    return SetPrivacyConfigRequest(privacyConfigType, state, unknownFields)
}
