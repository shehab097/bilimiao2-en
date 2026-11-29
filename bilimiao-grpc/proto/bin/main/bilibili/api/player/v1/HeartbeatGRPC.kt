package bilibili.api.player.v1

import bilibili.grpc.GRPCMethod

object HeartbeatGRPC {
@JvmStatic
fun mobile(
    req: bilibili.api.player.v1.HeartbeatReq,
) = GRPCMethod<
    bilibili.api.player.v1.HeartbeatReq, 
    bilibili.api.player.v1.HeartbeatReply
>(
    "bilibili.api.player.v1.Heartbeat/Mobile",
    req,
    bilibili.api.player.v1.HeartbeatReply.Companion
)
}