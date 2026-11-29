package bilibili.main.common.arch.doll.v1

import bilibili.grpc.GRPCMethod

object EchoGRPC {
@JvmStatic
fun ping(
    req: bilibili.main.common.arch.doll.v1.PingRequest,
) = GRPCMethod<
    bilibili.main.common.arch.doll.v1.PingRequest, 
    bilibili.main.common.arch.doll.v1.PingResponse
>(
    "bilibili.main.common.arch.doll.v1.Echo/Ping",
    req,
    bilibili.main.common.arch.doll.v1.PingResponse.Companion
)

@JvmStatic
fun say(
    req: bilibili.main.common.arch.doll.v1.SayRequest,
) = GRPCMethod<
    bilibili.main.common.arch.doll.v1.SayRequest, 
    bilibili.main.common.arch.doll.v1.SayResponse
>(
    "bilibili.main.common.arch.doll.v1.Echo/Say",
    req,
    bilibili.main.common.arch.doll.v1.SayResponse.Companion
)

@JvmStatic
fun error(
    req: bilibili.main.common.arch.doll.v1.ErrorRequest,
) = GRPCMethod<
    bilibili.main.common.arch.doll.v1.ErrorRequest, 
    bilibili.main.common.arch.doll.v1.ErrorResponse
>(
    "bilibili.main.common.arch.doll.v1.Echo/Error",
    req,
    bilibili.main.common.arch.doll.v1.ErrorResponse.Companion
)
}