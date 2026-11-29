package bilibili.pgc.service.premiere.v1

import bilibili.grpc.GRPCMethod

object PremiereGRPC {
@JvmStatic
fun status(
    req: bilibili.pgc.service.premiere.v1.PremiereStatusReq,
) = GRPCMethod<
    bilibili.pgc.service.premiere.v1.PremiereStatusReq, 
    bilibili.pgc.service.premiere.v1.PremiereStatusReply
>(
    "bilibili.pgc.service.premiere.v1.Premiere/Status",
    req,
    bilibili.pgc.service.premiere.v1.PremiereStatusReply.Companion
)
}