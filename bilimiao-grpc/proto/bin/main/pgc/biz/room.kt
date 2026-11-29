@file:OptIn(pbandk.PublicForGeneratedCode::class)

package pgc.biz

@pbandk.Export
public data class RoomProto(
    val roomId: List<String> = emptyList(),
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    override operator fun plus(other: pbandk.Message?): pgc.biz.RoomProto = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<pgc.biz.RoomProto> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<pgc.biz.RoomProto> {
        public val defaultInstance: pgc.biz.RoomProto by lazy { pgc.biz.RoomProto() }
        override fun decodeWith(u: pbandk.MessageDecoder): pgc.biz.RoomProto = pgc.biz.RoomProto.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<pgc.biz.RoomProto> = pbandk.MessageDescriptor(
            fullName = "pgc.biz.RoomProto",
            messageClass = pgc.biz.RoomProto::class,
            messageCompanion = this,
            fields = buildList(1) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "room_id",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Repeated<String>(valueType = pbandk.FieldDescriptor.Type.Primitive.String()),
                        jsonName = "roomId",
                        value = pgc.biz.RoomProto::roomId
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForRoomProto")
public fun RoomProto?.orDefault(): pgc.biz.RoomProto = this ?: RoomProto.defaultInstance

private fun RoomProto.protoMergeImpl(plus: pbandk.Message?): RoomProto = (plus as? RoomProto)?.let {
    it.copy(
        roomId = roomId + plus.roomId,
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun RoomProto.Companion.decodeWithImpl(u: pbandk.MessageDecoder): RoomProto {
    var roomId: pbandk.ListWithSize.Builder<String>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> roomId = (roomId ?: pbandk.ListWithSize.Builder()).apply { this += _fieldValue as kotlin.sequences.Sequence<String> }
        }
    }

    return RoomProto(pbandk.ListWithSize.Builder.fixed(roomId), unknownFields)
}
