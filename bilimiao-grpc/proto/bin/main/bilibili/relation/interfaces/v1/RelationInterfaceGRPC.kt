package bilibili.relation.interfaces.v1

import bilibili.grpc.GRPCMethod

object RelationInterfaceGRPC {
@JvmStatic
fun atSearch(
    req: bilibili.relation.interfaces.v1.AtSearchReq,
) = GRPCMethod<
    bilibili.relation.interfaces.v1.AtSearchReq, 
    bilibili.relation.interfaces.v1.AtSearchReply
>(
    "bilibili.relation.interface.v1.RelationInterface/AtSearch",
    req,
    bilibili.relation.interfaces.v1.AtSearchReply.Companion
)
}