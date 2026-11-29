package bilibili.app.show.v1

import bilibili.grpc.GRPCMethod

object RankGRPC {
@JvmStatic
fun rankAll(
    req: bilibili.app.show.v1.RankAllResultReq,
) = GRPCMethod<
    bilibili.app.show.v1.RankAllResultReq, 
    bilibili.app.show.v1.RankListReply
>(
    "bilibili.app.show.v1.Rank/RankAll",
    req,
    bilibili.app.show.v1.RankListReply.Companion
)

@JvmStatic
fun rankRegion(
    req: bilibili.app.show.v1.RankRegionResultReq,
) = GRPCMethod<
    bilibili.app.show.v1.RankRegionResultReq, 
    bilibili.app.show.v1.RankListReply
>(
    "bilibili.app.show.v1.Rank/RankRegion",
    req,
    bilibili.app.show.v1.RankListReply.Companion
)
}