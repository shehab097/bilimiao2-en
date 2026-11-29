package bilibili.app.mine.v1

import bilibili.grpc.GRPCMethod

object MineGRPC {
@JvmStatic
fun pubModule(
    req: bilibili.app.mine.v1.PubModuleReq,
) = GRPCMethod<
    bilibili.app.mine.v1.PubModuleReq, 
    bilibili.app.mine.v1.PubModuleResp
>(
    "bilibili.app.mine.v1.Mine/PubModule",
    req,
    bilibili.app.mine.v1.PubModuleResp.Companion
)
}