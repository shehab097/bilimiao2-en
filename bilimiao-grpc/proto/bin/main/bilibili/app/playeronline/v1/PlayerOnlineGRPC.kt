package bilibili.app.playeronline.v1

import bilibili.grpc.GRPCMethod

object PlayerOnlineGRPC {
@JvmStatic
fun playerOnline(
    req: bilibili.app.playeronline.v1.PlayerOnlineReq,
) = GRPCMethod<
    bilibili.app.playeronline.v1.PlayerOnlineReq, 
    bilibili.app.playeronline.v1.PlayerOnlineReply
>(
    "bilibili.app.playeronline.v1.PlayerOnline/PlayerOnline",
    req,
    bilibili.app.playeronline.v1.PlayerOnlineReply.Companion
)

@JvmStatic
fun premiereInfo(
    req: bilibili.app.playeronline.v1.PremiereInfoReq,
) = GRPCMethod<
    bilibili.app.playeronline.v1.PremiereInfoReq, 
    bilibili.app.playeronline.v1.PremiereInfoReply
>(
    "bilibili.app.playeronline.v1.PlayerOnline/PremiereInfo",
    req,
    bilibili.app.playeronline.v1.PremiereInfoReply.Companion
)

@JvmStatic
fun reportWatch(
    req: bilibili.app.playeronline.v1.ReportWatchReq,
) = GRPCMethod<
    bilibili.app.playeronline.v1.ReportWatchReq, 
    bilibili.app.playeronline.v1.NoReply
>(
    "bilibili.app.playeronline.v1.PlayerOnline/ReportWatch",
    req,
    bilibili.app.playeronline.v1.NoReply.Companion
)
}