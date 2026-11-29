package bilibili.vega.deneb.v1

import bilibili.grpc.GRPCMethod

object VegaDenebRPCGRPC {
@JvmStatic
fun messagePulls(
    req: bilibili.vega.deneb.v1.MessagePullsReq,
) = GRPCMethod<
    bilibili.vega.deneb.v1.MessagePullsReq, 
    bilibili.vega.deneb.v1.MessagePullsReply
>(
    "bilibili.vega.deneb.v1.VegaDenebRPC/MessagePulls",
    req,
    bilibili.vega.deneb.v1.MessagePullsReply.Companion
)
}