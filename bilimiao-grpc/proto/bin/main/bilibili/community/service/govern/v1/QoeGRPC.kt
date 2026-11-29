package bilibili.community.service.govern.v1

import bilibili.grpc.GRPCMethod

object QoeGRPC {
@JvmStatic
fun qoeReport(
    req: bilibili.community.service.govern.v1.QoeReportReq,
) = GRPCMethod<
    bilibili.community.service.govern.v1.QoeReportReq, 
    com.google.protobuf.Empty
>(
    "bilibili.community.service.govern.v1.Qoe/QoeReport",
    req,
    com.google.protobuf.Empty.Companion
)
}