package bilibili.app.interfaces.v1

import bilibili.grpc.GRPCMethod

object MediaGRPC {
@JvmStatic
fun mediaComment(
    req: bilibili.app.interfaces.v1.MediaCommentReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.MediaCommentReq, 
    bilibili.app.interfaces.v1.MediaCommentReply
>(
    "bilibili.app.interface.v1.Media/MediaComment",
    req,
    bilibili.app.interfaces.v1.MediaCommentReply.Companion
)

@JvmStatic
fun mediaDetail(
    req: bilibili.app.interfaces.v1.MediaDetailReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.MediaDetailReq, 
    bilibili.app.interfaces.v1.MediaDetailReply
>(
    "bilibili.app.interface.v1.Media/MediaDetail",
    req,
    bilibili.app.interfaces.v1.MediaDetailReply.Companion
)

@JvmStatic
fun mediaFollow(
    req: bilibili.app.interfaces.v1.MediaFollowReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.MediaFollowReq, 
    bilibili.app.interfaces.v1.MediaFollowReply
>(
    "bilibili.app.interface.v1.Media/MediaFollow",
    req,
    bilibili.app.interfaces.v1.MediaFollowReply.Companion
)

@JvmStatic
fun mediaRelation(
    req: bilibili.app.interfaces.v1.MediaRelationReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.MediaRelationReq, 
    bilibili.app.interfaces.v1.MediaRelationReply
>(
    "bilibili.app.interface.v1.Media/MediaRelation",
    req,
    bilibili.app.interfaces.v1.MediaRelationReply.Companion
)

@JvmStatic
fun mediaTab(
    req: bilibili.app.interfaces.v1.MediaTabReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.MediaTabReq, 
    bilibili.app.interfaces.v1.MediaTabReply
>(
    "bilibili.app.interface.v1.Media/MediaTab",
    req,
    bilibili.app.interfaces.v1.MediaTabReply.Companion
)

@JvmStatic
fun mediaVideo(
    req: bilibili.app.interfaces.v1.MediaVideoReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.MediaVideoReq, 
    bilibili.app.interfaces.v1.MediaVideoReply
>(
    "bilibili.app.interface.v1.Media/MediaVideo",
    req,
    bilibili.app.interfaces.v1.MediaVideoReply.Companion
)
}