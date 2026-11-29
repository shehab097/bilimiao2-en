package bilibili.pgc.gateway.player.v2

import bilibili.grpc.GRPCMethod

object PlayURLGRPC {
@JvmStatic
fun playView(
    req: bilibili.pgc.gateway.player.v2.PlayViewReq,
) = GRPCMethod<
    bilibili.pgc.gateway.player.v2.PlayViewReq, 
    bilibili.pgc.gateway.player.v2.PlayViewReply
>(
    "bilibili.pgc.gateway.player.v2.PlayURL/PlayView",
    req,
    bilibili.pgc.gateway.player.v2.PlayViewReply.Companion
)

@JvmStatic
fun playViewComic(
    req: bilibili.pgc.gateway.player.v2.PlayViewReq,
) = GRPCMethod<
    bilibili.pgc.gateway.player.v2.PlayViewReq, 
    bilibili.pgc.gateway.player.v2.PlayViewReply
>(
    "bilibili.pgc.gateway.player.v2.PlayURL/PlayViewComic",
    req,
    bilibili.pgc.gateway.player.v2.PlayViewReply.Companion
)
}