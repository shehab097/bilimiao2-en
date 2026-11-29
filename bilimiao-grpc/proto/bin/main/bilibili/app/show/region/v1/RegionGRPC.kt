package bilibili.app.show.region.v1

import bilibili.grpc.GRPCMethod

object RegionGRPC {
@JvmStatic
fun region(
    req: bilibili.app.show.region.v1.RegionReq,
) = GRPCMethod<
    bilibili.app.show.region.v1.RegionReq, 
    bilibili.app.show.region.v1.RegionReply
>(
    "bilibili.app.show.region.v1.Region/Region",
    req,
    bilibili.app.show.region.v1.RegionReply.Companion
)
}