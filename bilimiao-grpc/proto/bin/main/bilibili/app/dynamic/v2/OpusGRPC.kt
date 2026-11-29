package bilibili.app.dynamic.v2

import bilibili.grpc.GRPCMethod

object OpusGRPC {
@JvmStatic
fun listFav(
    req: bilibili.app.dynamic.v2.ListFavReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.ListFavReq, 
    bilibili.app.dynamic.v2.ListFavResp
>(
    "bilibili.app.dynamic.v2.Opus/ListFav",
    req,
    bilibili.app.dynamic.v2.ListFavResp.Companion
)

@JvmStatic
fun opusDetail(
    req: bilibili.app.dynamic.v2.OpusDetailReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.OpusDetailReq, 
    bilibili.app.dynamic.v2.OpusDetailResp
>(
    "bilibili.app.dynamic.v2.Opus/OpusDetail",
    req,
    bilibili.app.dynamic.v2.OpusDetailResp.Companion
)
}