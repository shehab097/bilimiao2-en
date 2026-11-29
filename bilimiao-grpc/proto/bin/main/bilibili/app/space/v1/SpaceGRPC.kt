package bilibili.app.space.v1

import bilibili.grpc.GRPCMethod

object SpaceGRPC {
@JvmStatic
fun archive(
    req: bilibili.app.space.v1.ArchiveReq,
) = GRPCMethod<
    bilibili.app.space.v1.ArchiveReq, 
    bilibili.app.space.v1.ArchiveReply
>(
    "bilibili.app.space.v1.Space/Archive",
    req,
    bilibili.app.space.v1.ArchiveReply.Companion
)
}