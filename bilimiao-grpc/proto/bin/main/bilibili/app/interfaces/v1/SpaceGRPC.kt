package bilibili.app.interfaces.v1

import bilibili.grpc.GRPCMethod

object SpaceGRPC {
@JvmStatic
fun searchTab(
    req: bilibili.app.interfaces.v1.SearchTabReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.SearchTabReq, 
    bilibili.app.interfaces.v1.SearchTabReply
>(
    "bilibili.app.interface.v1.Space/SearchTab",
    req,
    bilibili.app.interfaces.v1.SearchTabReply.Companion
)

@JvmStatic
fun searchArchive(
    req: bilibili.app.interfaces.v1.SearchArchiveReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.SearchArchiveReq, 
    bilibili.app.interfaces.v1.SearchArchiveReply
>(
    "bilibili.app.interface.v1.Space/SearchArchive",
    req,
    bilibili.app.interfaces.v1.SearchArchiveReply.Companion
)

@JvmStatic
fun searchDynamic(
    req: bilibili.app.interfaces.v1.SearchDynamicReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.SearchDynamicReq, 
    bilibili.app.interfaces.v1.SearchDynamicReply
>(
    "bilibili.app.interface.v1.Space/SearchDynamic",
    req,
    bilibili.app.interfaces.v1.SearchDynamicReply.Companion
)
}