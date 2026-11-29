package bilibili.dynamic.interfaces.feed.v1

import bilibili.grpc.GRPCMethod

object FeedGRPC {
@JvmStatic
fun addDynamicReport(
    req: bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.AddDynamicReportReq, 
    bilibili.dynamic.interfaces.feed.v1.AddDynamicReportRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/AddDynamicReport",
    req,
    bilibili.dynamic.interfaces.feed.v1.AddDynamicReportRsp.Companion
)

@JvmStatic
fun atList(
    req: bilibili.dynamic.common.AtListReq,
) = GRPCMethod<
    bilibili.dynamic.common.AtListReq, 
    bilibili.dynamic.common.AtListRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/AtList",
    req,
    bilibili.dynamic.common.AtListRsp.Companion
)

@JvmStatic
fun atSearch(
    req: bilibili.dynamic.common.AtSearchReq,
) = GRPCMethod<
    bilibili.dynamic.common.AtSearchReq, 
    bilibili.dynamic.common.AtListRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/AtSearch",
    req,
    bilibili.dynamic.common.AtListRsp.Companion
)

@JvmStatic
fun attachCardButton(
    req: bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.AttachCardButtonReq, 
    bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/AttachCardButton",
    req,
    bilibili.dynamic.interfaces.feed.v1.AttachCardButtonRsp.Companion
)

@JvmStatic
fun config(
    req: bilibili.dynamic.interfaces.feed.v1.ConfigReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.ConfigReq, 
    bilibili.dynamic.interfaces.feed.v1.ConfigRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/Config",
    req,
    bilibili.dynamic.interfaces.feed.v1.ConfigRsp.Companion
)

@JvmStatic
fun createDyn(
    req: bilibili.dynamic.interfaces.feed.v1.CreateDynReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.CreateDynReq, 
    bilibili.dynamic.common.CreateResp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/CreateDyn",
    req,
    bilibili.dynamic.common.CreateResp.Companion
)

@JvmStatic
fun createInitCheck(
    req: bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.CreateInitCheckReq, 
    bilibili.dynamic.common.CreateCheckResp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/CreateInitCheck",
    req,
    bilibili.dynamic.common.CreateCheckResp.Companion
)

@JvmStatic
fun createPageInfos(
    req: bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.CreatePageInfosReq, 
    bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/CreatePageInfos",
    req,
    bilibili.dynamic.interfaces.feed.v1.CreatePageInfosRsp.Companion
)

@JvmStatic
fun createPermissionButtonClick(
    req: bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickReq, 
    bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/CreatePermissionButtonClick",
    req,
    bilibili.dynamic.interfaces.feed.v1.CreatePermissionButtonClickRsp.Companion
)

@JvmStatic
fun createPlusButtonClick(
    req: bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickReq, 
    bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/CreatePlusButtonClick",
    req,
    bilibili.dynamic.interfaces.feed.v1.CreatePlusButtonClickRsp.Companion
)

@JvmStatic
fun dynamicButtonClick(
    req: bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickReq, 
    bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/DynamicButtonClick",
    req,
    bilibili.dynamic.interfaces.feed.v1.DynamicButtonClickRsp.Companion
)

@JvmStatic
fun dynamicRepost(
    req: bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.DynamicRepostReq, 
    bilibili.dynamic.common.CreateResp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/DynamicRepost",
    req,
    bilibili.dynamic.common.CreateResp.Companion
)

@JvmStatic
fun dynamicThumb(
    req: bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.DynamicThumbReq, 
    bilibili.dynamic.interfaces.feed.v1.DynamicThumbRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/DynamicThumb",
    req,
    bilibili.dynamic.interfaces.feed.v1.DynamicThumbRsp.Companion
)

@JvmStatic
fun editDyn(
    req: bilibili.dynamic.interfaces.feed.v1.EditDynReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.EditDynReq, 
    bilibili.dynamic.interfaces.feed.v1.EditDynRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/EditDyn",
    req,
    bilibili.dynamic.interfaces.feed.v1.EditDynRsp.Companion
)

@JvmStatic
fun getEditDynInfo(
    req: bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoReq, 
    bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/GetEditDynInfo",
    req,
    bilibili.dynamic.interfaces.feed.v1.GetEditDynInfoRsp.Companion
)

@JvmStatic
fun getUidByName(
    req: bilibili.dynamic.common.GetUidByNameReq,
) = GRPCMethod<
    bilibili.dynamic.common.GetUidByNameReq, 
    bilibili.dynamic.common.GetUidByNameRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/GetUidByName",
    req,
    bilibili.dynamic.common.GetUidByNameRsp.Companion
)

@JvmStatic
fun goodsAttachCardPreview(
    req: bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewReq, 
    bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/GoodsAttachCardPreview",
    req,
    bilibili.dynamic.interfaces.feed.v1.GoodsAttachCardPreviewRsp.Companion
)

@JvmStatic
fun homeBubbleReport(
    req: bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportReq, 
    bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/HomeBubbleReport",
    req,
    bilibili.dynamic.interfaces.feed.v1.HomeBubbleReportRsp.Companion
)

@JvmStatic
fun hotSearch(
    req: bilibili.dynamic.interfaces.feed.v1.HotSearchReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.HotSearchReq, 
    bilibili.dynamic.interfaces.feed.v1.HotSearchRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/HotSearch",
    req,
    bilibili.dynamic.interfaces.feed.v1.HotSearchRsp.Companion
)

@JvmStatic
fun iCreateGoodsReplySync(
    req: bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.ICreateGoodsReplySyncReq, 
    bilibili.dynamic.interfaces.feed.v1.ICreateResp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/ICreateGoodsReplySync",
    req,
    bilibili.dynamic.interfaces.feed.v1.ICreateResp.Companion
)

@JvmStatic
fun nearbyPoiList(
    req: bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.NearbyPoiListReq, 
    bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/NearbyPoiList",
    req,
    bilibili.dynamic.interfaces.feed.v1.NearbyPoiListRsp.Companion
)

@JvmStatic
fun reserveButtonClick(
    req: bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickReq, 
    bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/ReserveButtonClick",
    req,
    bilibili.dynamic.interfaces.feed.v1.ReserveButtonClickResp.Companion
)

@JvmStatic
fun rmDyn(
    req: bilibili.dynamic.interfaces.feed.v1.RmDynReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.RmDynReq, 
    bilibili.dynamic.interfaces.feed.v1.RmDynRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/RmDyn",
    req,
    bilibili.dynamic.interfaces.feed.v1.RmDynRsp.Companion
)

@JvmStatic
fun rmSpaceTop(
    req: bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.RmSpaceTopReq, 
    bilibili.dynamic.interfaces.feed.v1.RmSpaceTopRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/RmSpaceTop",
    req,
    bilibili.dynamic.interfaces.feed.v1.RmSpaceTopRsp.Companion
)

@JvmStatic
fun searchPoiList(
    req: bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.SearchPoiListReq, 
    bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/SearchPoiList",
    req,
    bilibili.dynamic.interfaces.feed.v1.SearchPoiListRsp.Companion
)

@JvmStatic
fun setSpaceTop(
    req: bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.SetSpaceTopReq, 
    bilibili.dynamic.interfaces.feed.v1.SetSpaceTopRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/SetSpaceTop",
    req,
    bilibili.dynamic.interfaces.feed.v1.SetSpaceTopRsp.Companion
)

@JvmStatic
fun submitCheck(
    req: bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.SubmitCheckReq, 
    bilibili.dynamic.interfaces.feed.v1.SubmitCheckRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/SubmitCheck",
    req,
    bilibili.dynamic.interfaces.feed.v1.SubmitCheckRsp.Companion
)

@JvmStatic
fun suggest(
    req: bilibili.dynamic.interfaces.feed.v1.SuggestReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.feed.v1.SuggestReq, 
    bilibili.dynamic.interfaces.feed.v1.SuggestRsp
>(
    "bilibili.dynamic.interfaces.feed.v1.Feed/Suggest",
    req,
    bilibili.dynamic.interfaces.feed.v1.SuggestRsp.Companion
)
}