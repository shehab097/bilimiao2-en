package bilibili.app.show.v1

import bilibili.grpc.GRPCMethod

object PopularGRPC {
@JvmStatic
fun index(
    req: bilibili.app.show.v1.PopularResultReq,
) = GRPCMethod<
    bilibili.app.show.v1.PopularResultReq, 
    bilibili.app.show.v1.PopularReply
>(
    "bilibili.app.show.v1.Popular/Index",
    req,
    bilibili.app.show.v1.PopularReply.Companion
)
}