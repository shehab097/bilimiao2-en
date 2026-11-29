package pgc.gateway.vega.v1

import bilibili.grpc.GRPCMethod

object VegaFrameDocGRPC {
@JvmStatic
fun auth(
    req: pgc.gateway.vega.v1.AuthReq,
) = GRPCMethod<
    pgc.gateway.vega.v1.AuthReq, 
    pgc.gateway.vega.v1.AuthResp
>(
    "pgc.gateway.vega.v1.VegaFrameDoc/Auth",
    req,
    pgc.gateway.vega.v1.AuthResp.Companion
)

@JvmStatic
fun heartbeat(
    req: pgc.gateway.vega.v1.HeartbeatReq,
) = GRPCMethod<
    pgc.gateway.vega.v1.HeartbeatReq, 
    pgc.gateway.vega.v1.HeartbeatResp
>(
    "pgc.gateway.vega.v1.VegaFrameDoc/Heartbeat",
    req,
    pgc.gateway.vega.v1.HeartbeatResp.Companion
)

@JvmStatic
fun messageAck(
    req: pgc.gateway.vega.v1.MessageAckReq,
) = GRPCMethod<
    pgc.gateway.vega.v1.MessageAckReq, 
    com.google.protobuf.Empty
>(
    "pgc.gateway.vega.v1.VegaFrameDoc/MessageAck",
    req,
    com.google.protobuf.Empty.Companion
)

@JvmStatic
fun subscribe(
    req: pgc.gateway.vega.v1.SubscribeReq,
) = GRPCMethod<
    pgc.gateway.vega.v1.SubscribeReq, 
    com.google.protobuf.Empty
>(
    "pgc.gateway.vega.v1.VegaFrameDoc/Subscribe",
    req,
    com.google.protobuf.Empty.Companion
)
}