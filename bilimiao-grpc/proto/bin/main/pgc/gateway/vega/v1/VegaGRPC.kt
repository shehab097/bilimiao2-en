package pgc.gateway.vega.v1

import bilibili.grpc.GRPCMethod

object VegaGRPC {
@JvmStatic
fun createTunnel(
    req: pgc.gateway.vega.v1.VegaFrame,
) = GRPCMethod<
    pgc.gateway.vega.v1.VegaFrame, 
    pgc.gateway.vega.v1.VegaFrame
>(
    "pgc.gateway.vega.v1.Vega/CreateTunnel",
    req,
    pgc.gateway.vega.v1.VegaFrame.Companion
)
}