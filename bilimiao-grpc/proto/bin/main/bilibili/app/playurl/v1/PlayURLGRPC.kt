package bilibili.app.playurl.v1

import bilibili.grpc.GRPCMethod

object PlayURLGRPC {
@JvmStatic
fun playURL(
    req: bilibili.app.playurl.v1.PlayURLReq,
) = GRPCMethod<
    bilibili.app.playurl.v1.PlayURLReq, 
    bilibili.app.playurl.v1.PlayURLReply
>(
    "bilibili.app.playurl.v1.PlayURL/PlayURL",
    req,
    bilibili.app.playurl.v1.PlayURLReply.Companion
)

@JvmStatic
fun project(
    req: bilibili.app.playurl.v1.ProjectReq,
) = GRPCMethod<
    bilibili.app.playurl.v1.ProjectReq, 
    bilibili.app.playurl.v1.ProjectReply
>(
    "bilibili.app.playurl.v1.PlayURL/Project",
    req,
    bilibili.app.playurl.v1.ProjectReply.Companion
)

@JvmStatic
fun playView(
    req: bilibili.app.playurl.v1.PlayViewReq,
) = GRPCMethod<
    bilibili.app.playurl.v1.PlayViewReq, 
    bilibili.app.playurl.v1.PlayViewReply
>(
    "bilibili.app.playurl.v1.PlayURL/PlayView",
    req,
    bilibili.app.playurl.v1.PlayViewReply.Companion
)

@JvmStatic
fun playConfEdit(
    req: bilibili.app.playurl.v1.PlayConfEditReq,
) = GRPCMethod<
    bilibili.app.playurl.v1.PlayConfEditReq, 
    bilibili.app.playurl.v1.PlayConfEditReply
>(
    "bilibili.app.playurl.v1.PlayURL/PlayConfEdit",
    req,
    bilibili.app.playurl.v1.PlayConfEditReply.Companion
)

@JvmStatic
fun playConf(
    req: bilibili.app.playurl.v1.PlayConfReq,
) = GRPCMethod<
    bilibili.app.playurl.v1.PlayConfReq, 
    bilibili.app.playurl.v1.PlayConfReply
>(
    "bilibili.app.playurl.v1.PlayURL/PlayConf",
    req,
    bilibili.app.playurl.v1.PlayConfReply.Companion
)
}