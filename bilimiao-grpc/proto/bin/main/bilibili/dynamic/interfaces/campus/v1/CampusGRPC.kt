package bilibili.dynamic.interfaces.campus.v1

import bilibili.grpc.GRPCMethod

object CampusGRPC {
@JvmStatic
fun actionReport(
    req: bilibili.dynamic.interfaces.campus.v1.ActionReportReq,
) = GRPCMethod<
    bilibili.dynamic.interfaces.campus.v1.ActionReportReq, 
    bilibili.dynamic.interfaces.campus.v1.ActionReportReply
>(
    "bilibili.dynamic.interfaces.campus.v1.Campus/ActionReport",
    req,
    bilibili.dynamic.interfaces.campus.v1.ActionReportReply.Companion
)
}