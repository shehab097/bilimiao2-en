package bilibili.app.view.v1

import bilibili.grpc.GRPCMethod

object ViewGRPC {
@JvmStatic
fun view(
    req: bilibili.app.view.v1.ViewReq,
) = GRPCMethod<
    bilibili.app.view.v1.ViewReq, 
    bilibili.app.view.v1.ViewReply
>(
    "bilibili.app.view.v1.View/View",
    req,
    bilibili.app.view.v1.ViewReply.Companion
)

@JvmStatic
fun viewTag(
    req: bilibili.app.view.v1.ViewTagReq,
) = GRPCMethod<
    bilibili.app.view.v1.ViewTagReq, 
    bilibili.app.view.v1.ViewTagReply
>(
    "bilibili.app.view.v1.View/ViewTag",
    req,
    bilibili.app.view.v1.ViewTagReply.Companion
)

@JvmStatic
fun viewMaterial(
    req: bilibili.app.view.v1.ViewMaterialReq,
) = GRPCMethod<
    bilibili.app.view.v1.ViewMaterialReq, 
    bilibili.app.view.v1.ViewMaterialReply
>(
    "bilibili.app.view.v1.View/ViewMaterial",
    req,
    bilibili.app.view.v1.ViewMaterialReply.Companion
)

@JvmStatic
fun viewProgress(
    req: bilibili.app.view.v1.ViewProgressReq,
) = GRPCMethod<
    bilibili.app.view.v1.ViewProgressReq, 
    bilibili.app.view.v1.ViewProgressReply
>(
    "bilibili.app.view.v1.View/ViewProgress",
    req,
    bilibili.app.view.v1.ViewProgressReply.Companion
)

@JvmStatic
fun shortFormVideoDownload(
    req: bilibili.app.view.v1.ShortFormVideoDownloadReq,
) = GRPCMethod<
    bilibili.app.view.v1.ShortFormVideoDownloadReq, 
    bilibili.app.view.v1.ShortFormVideoDownloadReply
>(
    "bilibili.app.view.v1.View/ShortFormVideoDownload",
    req,
    bilibili.app.view.v1.ShortFormVideoDownloadReply.Companion
)

@JvmStatic
fun clickPlayerCard(
    req: bilibili.app.view.v1.ClickPlayerCardReq,
) = GRPCMethod<
    bilibili.app.view.v1.ClickPlayerCardReq, 
    bilibili.app.view.v1.NoReply
>(
    "bilibili.app.view.v1.View/ClickPlayerCard",
    req,
    bilibili.app.view.v1.NoReply.Companion
)

@JvmStatic
fun clickActivitySeason(
    req: bilibili.app.view.v1.ClickActivitySeasonReq,
) = GRPCMethod<
    bilibili.app.view.v1.ClickActivitySeasonReq, 
    bilibili.app.view.v1.NoReply
>(
    "bilibili.app.view.v1.View/ClickActivitySeason",
    req,
    bilibili.app.view.v1.NoReply.Companion
)

@JvmStatic
fun season(
    req: bilibili.app.view.v1.SeasonReq,
) = GRPCMethod<
    bilibili.app.view.v1.SeasonReq, 
    bilibili.app.view.v1.SeasonReply
>(
    "bilibili.app.view.v1.View/Season",
    req,
    bilibili.app.view.v1.SeasonReply.Companion
)

@JvmStatic
fun exposePlayerCard(
    req: bilibili.app.view.v1.ExposePlayerCardReq,
) = GRPCMethod<
    bilibili.app.view.v1.ExposePlayerCardReq, 
    bilibili.app.view.v1.NoReply
>(
    "bilibili.app.view.v1.View/ExposePlayerCard",
    req,
    bilibili.app.view.v1.NoReply.Companion
)

@JvmStatic
fun addContract(
    req: bilibili.app.view.v1.AddContractReq,
) = GRPCMethod<
    bilibili.app.view.v1.AddContractReq, 
    bilibili.app.view.v1.NoReply
>(
    "bilibili.app.view.v1.View/AddContract",
    req,
    bilibili.app.view.v1.NoReply.Companion
)

@JvmStatic
fun chronosPkg(
    req: bilibili.app.view.v1.ChronosPkgReq,
) = GRPCMethod<
    bilibili.app.view.v1.ChronosPkgReq, 
    bilibili.app.view.v1.Chronos
>(
    "bilibili.app.view.v1.View/ChronosPkg",
    req,
    bilibili.app.view.v1.Chronos.Companion
)

@JvmStatic
fun cacheView(
    req: bilibili.app.view.v1.CacheViewReq,
) = GRPCMethod<
    bilibili.app.view.v1.CacheViewReq, 
    bilibili.app.view.v1.CacheViewReply
>(
    "bilibili.app.view.v1.View/CacheView",
    req,
    bilibili.app.view.v1.CacheViewReply.Companion
)

@JvmStatic
fun continuousPlay(
    req: bilibili.app.view.v1.ContinuousPlayReq,
) = GRPCMethod<
    bilibili.app.view.v1.ContinuousPlayReq, 
    bilibili.app.view.v1.ContinuousPlayReply
>(
    "bilibili.app.view.v1.View/ContinuousPlay",
    req,
    bilibili.app.view.v1.ContinuousPlayReply.Companion
)

@JvmStatic
fun relatesFeed(
    req: bilibili.app.view.v1.RelatesFeedReq,
) = GRPCMethod<
    bilibili.app.view.v1.RelatesFeedReq, 
    bilibili.app.view.v1.RelatesFeedReply
>(
    "bilibili.app.view.v1.View/RelatesFeed",
    req,
    bilibili.app.view.v1.RelatesFeedReply.Companion
)

@JvmStatic
fun premiereArchive(
    req: bilibili.app.view.v1.PremiereArchiveReq,
) = GRPCMethod<
    bilibili.app.view.v1.PremiereArchiveReq, 
    bilibili.app.view.v1.PremiereArchiveReply
>(
    "bilibili.app.view.v1.View/PremiereArchive",
    req,
    bilibili.app.view.v1.PremiereArchiveReply.Companion
)

@JvmStatic
fun reserve(
    req: bilibili.app.view.v1.ReserveReq,
) = GRPCMethod<
    bilibili.app.view.v1.ReserveReq, 
    bilibili.app.view.v1.ReserveReply
>(
    "bilibili.app.view.v1.View/Reserve",
    req,
    bilibili.app.view.v1.ReserveReply.Companion
)

@JvmStatic
fun playerRelates(
    req: bilibili.app.view.v1.PlayerRelatesReq,
) = GRPCMethod<
    bilibili.app.view.v1.PlayerRelatesReq, 
    bilibili.app.view.v1.PlayerRelatesReply
>(
    "bilibili.app.view.v1.View/PlayerRelates",
    req,
    bilibili.app.view.v1.PlayerRelatesReply.Companion
)

@JvmStatic
fun seasonActivityRecord(
    req: bilibili.app.view.v1.SeasonActivityRecordReq,
) = GRPCMethod<
    bilibili.app.view.v1.SeasonActivityRecordReq, 
    bilibili.app.view.v1.SeasonActivityRecordReply
>(
    "bilibili.app.view.v1.View/SeasonActivityRecord",
    req,
    bilibili.app.view.v1.SeasonActivityRecordReply.Companion
)

@JvmStatic
fun seasonWidgetExpose(
    req: bilibili.app.view.v1.SeasonWidgetExposeReq,
) = GRPCMethod<
    bilibili.app.view.v1.SeasonWidgetExposeReq, 
    bilibili.app.view.v1.SeasonWidgetExposeReply
>(
    "bilibili.app.view.v1.View/SeasonWidgetExpose",
    req,
    bilibili.app.view.v1.SeasonWidgetExposeReply.Companion
)

@JvmStatic
fun getArcsPlayer(
    req: bilibili.app.view.v1.GetArcsPlayerReq,
) = GRPCMethod<
    bilibili.app.view.v1.GetArcsPlayerReq, 
    bilibili.app.view.v1.GetArcsPlayerReply
>(
    "bilibili.app.view.v1.View/GetArcsPlayer",
    req,
    bilibili.app.view.v1.GetArcsPlayerReply.Companion
)

@JvmStatic
fun getUser(
    req: bilibili.app.view.v1.GetUserReq,
) = GRPCMethod<
    bilibili.app.view.v1.GetUserReq, 
    bilibili.app.view.v1.GetUserReply
>(
    "bilibili.app.view.v1.View/GetUser",
    req,
    bilibili.app.view.v1.GetUserReply.Companion
)
}