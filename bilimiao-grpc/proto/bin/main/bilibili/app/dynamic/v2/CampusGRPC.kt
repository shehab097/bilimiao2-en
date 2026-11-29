package bilibili.app.dynamic.v2

import bilibili.grpc.GRPCMethod

object CampusGRPC {
@JvmStatic
fun waterFlowRcmd(
    req: bilibili.app.dynamic.v2.WaterFlowRcmdReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.WaterFlowRcmdReq, 
    bilibili.app.dynamic.v2.WaterFlowRcmdResp
>(
    "bilibili.app.dynamic.v2.Campus/WaterFlowRcmd",
    req,
    bilibili.app.dynamic.v2.WaterFlowRcmdResp.Companion
)
}