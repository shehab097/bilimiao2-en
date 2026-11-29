@file:OptIn(pbandk.PublicForGeneratedCode::class)

package bilibili.app.card.v1

@pbandk.Export
public data class Card(
    val item: Item<*>? = null,
    override val unknownFields: Map<Int, pbandk.UnknownField> = emptyMap()
) : pbandk.Message {
    public sealed class Item<V>(value: V) : pbandk.Message.OneOf<V>(value) {
        public class SmallCoverV5(smallCoverV5: bilibili.app.card.v1.SmallCoverV5) : Item<bilibili.app.card.v1.SmallCoverV5>(smallCoverV5)
        public class LargeCoverV1(largeCoverV1: bilibili.app.card.v1.LargeCoverV1) : Item<bilibili.app.card.v1.LargeCoverV1>(largeCoverV1)
        public class ThreeItemAllV2(threeItemAllV2: bilibili.app.card.v1.ThreeItemAllV2) : Item<bilibili.app.card.v1.ThreeItemAllV2>(threeItemAllV2)
        public class ThreeItemV1(threeItemV1: bilibili.app.card.v1.ThreeItemV1) : Item<bilibili.app.card.v1.ThreeItemV1>(threeItemV1)
        public class HotTopic(hotTopic: bilibili.app.card.v1.HotTopic) : Item<bilibili.app.card.v1.HotTopic>(hotTopic)
        public class ThreeItemHV5(threeItemHV5: bilibili.app.card.v1.DynamicHot) : Item<bilibili.app.card.v1.DynamicHot>(threeItemHV5)
        public class MiddleCoverV3(middleCoverV3: bilibili.app.card.v1.MiddleCoverV3) : Item<bilibili.app.card.v1.MiddleCoverV3>(middleCoverV3)
        public class LargeCoverV4(largeCoverV4: bilibili.app.card.v1.LargeCoverV4) : Item<bilibili.app.card.v1.LargeCoverV4>(largeCoverV4)
        public class PopularTopEntrance(popularTopEntrance: bilibili.app.card.v1.PopularTopEntrance) : Item<bilibili.app.card.v1.PopularTopEntrance>(popularTopEntrance)
        public class RcmdOneItem(rcmdOneItem: bilibili.app.card.v1.RcmdOneItem) : Item<bilibili.app.card.v1.RcmdOneItem>(rcmdOneItem)
        public class SmallCoverV5Ad(smallCoverV5Ad: bilibili.app.card.v1.SmallCoverV5Ad) : Item<bilibili.app.card.v1.SmallCoverV5Ad>(smallCoverV5Ad)
    }

    val smallCoverV5: bilibili.app.card.v1.SmallCoverV5?
        get() = (item as? Item.SmallCoverV5)?.value
    val largeCoverV1: bilibili.app.card.v1.LargeCoverV1?
        get() = (item as? Item.LargeCoverV1)?.value
    val threeItemAllV2: bilibili.app.card.v1.ThreeItemAllV2?
        get() = (item as? Item.ThreeItemAllV2)?.value
    val threeItemV1: bilibili.app.card.v1.ThreeItemV1?
        get() = (item as? Item.ThreeItemV1)?.value
    val hotTopic: bilibili.app.card.v1.HotTopic?
        get() = (item as? Item.HotTopic)?.value
    val threeItemHV5: bilibili.app.card.v1.DynamicHot?
        get() = (item as? Item.ThreeItemHV5)?.value
    val middleCoverV3: bilibili.app.card.v1.MiddleCoverV3?
        get() = (item as? Item.MiddleCoverV3)?.value
    val largeCoverV4: bilibili.app.card.v1.LargeCoverV4?
        get() = (item as? Item.LargeCoverV4)?.value
    val popularTopEntrance: bilibili.app.card.v1.PopularTopEntrance?
        get() = (item as? Item.PopularTopEntrance)?.value
    val rcmdOneItem: bilibili.app.card.v1.RcmdOneItem?
        get() = (item as? Item.RcmdOneItem)?.value
    val smallCoverV5Ad: bilibili.app.card.v1.SmallCoverV5Ad?
        get() = (item as? Item.SmallCoverV5Ad)?.value

    override operator fun plus(other: pbandk.Message?): bilibili.app.card.v1.Card = protoMergeImpl(other)
    override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Card> get() = Companion.descriptor
    override val protoSize: Int by lazy { super.protoSize }
    public companion object : pbandk.Message.Companion<bilibili.app.card.v1.Card> {
        public val defaultInstance: bilibili.app.card.v1.Card by lazy { bilibili.app.card.v1.Card() }
        override fun decodeWith(u: pbandk.MessageDecoder): bilibili.app.card.v1.Card = bilibili.app.card.v1.Card.decodeWithImpl(u)

        override val descriptor: pbandk.MessageDescriptor<bilibili.app.card.v1.Card> = pbandk.MessageDescriptor(
            fullName = "bilibili.app.card.v1.Card",
            messageClass = bilibili.app.card.v1.Card::class,
            messageCompanion = this,
            fields = buildList(11) {
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "small_cover_v5",
                        number = 1,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.SmallCoverV5.Companion),
                        oneofMember = true,
                        jsonName = "smallCoverV5",
                        value = bilibili.app.card.v1.Card::smallCoverV5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "large_cover_v1",
                        number = 2,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.LargeCoverV1.Companion),
                        oneofMember = true,
                        jsonName = "largeCoverV1",
                        value = bilibili.app.card.v1.Card::largeCoverV1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "three_item_all_v2",
                        number = 3,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ThreeItemAllV2.Companion),
                        oneofMember = true,
                        jsonName = "threeItemAllV2",
                        value = bilibili.app.card.v1.Card::threeItemAllV2
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "three_item_v1",
                        number = 4,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.ThreeItemV1.Companion),
                        oneofMember = true,
                        jsonName = "threeItemV1",
                        value = bilibili.app.card.v1.Card::threeItemV1
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "hot_topic",
                        number = 5,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.HotTopic.Companion),
                        oneofMember = true,
                        jsonName = "hotTopic",
                        value = bilibili.app.card.v1.Card::hotTopic
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "three_item_h_v5",
                        number = 6,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.DynamicHot.Companion),
                        oneofMember = true,
                        jsonName = "threeItemHV5",
                        value = bilibili.app.card.v1.Card::threeItemHV5
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "middle_cover_v3",
                        number = 7,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.MiddleCoverV3.Companion),
                        oneofMember = true,
                        jsonName = "middleCoverV3",
                        value = bilibili.app.card.v1.Card::middleCoverV3
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "large_cover_v4",
                        number = 8,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.LargeCoverV4.Companion),
                        oneofMember = true,
                        jsonName = "largeCoverV4",
                        value = bilibili.app.card.v1.Card::largeCoverV4
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "popular_top_entrance",
                        number = 9,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.PopularTopEntrance.Companion),
                        oneofMember = true,
                        jsonName = "popularTopEntrance",
                        value = bilibili.app.card.v1.Card::popularTopEntrance
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "rcmd_one_item",
                        number = 10,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.RcmdOneItem.Companion),
                        oneofMember = true,
                        jsonName = "rcmdOneItem",
                        value = bilibili.app.card.v1.Card::rcmdOneItem
                    )
                )
                add(
                    pbandk.FieldDescriptor(
                        messageDescriptor = this@Companion::descriptor,
                        name = "small_cover_v5_ad",
                        number = 11,
                        type = pbandk.FieldDescriptor.Type.Message(messageCompanion = bilibili.app.card.v1.SmallCoverV5Ad.Companion),
                        oneofMember = true,
                        jsonName = "smallCoverV5Ad",
                        value = bilibili.app.card.v1.Card::smallCoverV5Ad
                    )
                )
            }
        )
    }
}

@pbandk.Export
@pbandk.JsName("orDefaultForCard")
public fun Card?.orDefault(): bilibili.app.card.v1.Card = this ?: Card.defaultInstance

private fun Card.protoMergeImpl(plus: pbandk.Message?): Card = (plus as? Card)?.let {
    it.copy(
        item = when {
            item is Card.Item.SmallCoverV5 && plus.item is Card.Item.SmallCoverV5 ->
                Card.Item.SmallCoverV5(item.value + plus.item.value)
            item is Card.Item.LargeCoverV1 && plus.item is Card.Item.LargeCoverV1 ->
                Card.Item.LargeCoverV1(item.value + plus.item.value)
            item is Card.Item.ThreeItemAllV2 && plus.item is Card.Item.ThreeItemAllV2 ->
                Card.Item.ThreeItemAllV2(item.value + plus.item.value)
            item is Card.Item.ThreeItemV1 && plus.item is Card.Item.ThreeItemV1 ->
                Card.Item.ThreeItemV1(item.value + plus.item.value)
            item is Card.Item.HotTopic && plus.item is Card.Item.HotTopic ->
                Card.Item.HotTopic(item.value + plus.item.value)
            item is Card.Item.ThreeItemHV5 && plus.item is Card.Item.ThreeItemHV5 ->
                Card.Item.ThreeItemHV5(item.value + plus.item.value)
            item is Card.Item.MiddleCoverV3 && plus.item is Card.Item.MiddleCoverV3 ->
                Card.Item.MiddleCoverV3(item.value + plus.item.value)
            item is Card.Item.LargeCoverV4 && plus.item is Card.Item.LargeCoverV4 ->
                Card.Item.LargeCoverV4(item.value + plus.item.value)
            item is Card.Item.PopularTopEntrance && plus.item is Card.Item.PopularTopEntrance ->
                Card.Item.PopularTopEntrance(item.value + plus.item.value)
            item is Card.Item.RcmdOneItem && plus.item is Card.Item.RcmdOneItem ->
                Card.Item.RcmdOneItem(item.value + plus.item.value)
            item is Card.Item.SmallCoverV5Ad && plus.item is Card.Item.SmallCoverV5Ad ->
                Card.Item.SmallCoverV5Ad(item.value + plus.item.value)
            else ->
                plus.item ?: item
        },
        unknownFields = unknownFields + plus.unknownFields
    )
} ?: this

@Suppress("UNCHECKED_CAST")
private fun Card.Companion.decodeWithImpl(u: pbandk.MessageDecoder): Card {
    var item: Card.Item<*>? = null

    val unknownFields = u.readMessage(this) { _fieldNumber, _fieldValue ->
        when (_fieldNumber) {
            1 -> item = Card.Item.SmallCoverV5(_fieldValue as bilibili.app.card.v1.SmallCoverV5)
            2 -> item = Card.Item.LargeCoverV1(_fieldValue as bilibili.app.card.v1.LargeCoverV1)
            3 -> item = Card.Item.ThreeItemAllV2(_fieldValue as bilibili.app.card.v1.ThreeItemAllV2)
            4 -> item = Card.Item.ThreeItemV1(_fieldValue as bilibili.app.card.v1.ThreeItemV1)
            5 -> item = Card.Item.HotTopic(_fieldValue as bilibili.app.card.v1.HotTopic)
            6 -> item = Card.Item.ThreeItemHV5(_fieldValue as bilibili.app.card.v1.DynamicHot)
            7 -> item = Card.Item.MiddleCoverV3(_fieldValue as bilibili.app.card.v1.MiddleCoverV3)
            8 -> item = Card.Item.LargeCoverV4(_fieldValue as bilibili.app.card.v1.LargeCoverV4)
            9 -> item = Card.Item.PopularTopEntrance(_fieldValue as bilibili.app.card.v1.PopularTopEntrance)
            10 -> item = Card.Item.RcmdOneItem(_fieldValue as bilibili.app.card.v1.RcmdOneItem)
            11 -> item = Card.Item.SmallCoverV5Ad(_fieldValue as bilibili.app.card.v1.SmallCoverV5Ad)
        }
    }

    return Card(item, unknownFields)
}
