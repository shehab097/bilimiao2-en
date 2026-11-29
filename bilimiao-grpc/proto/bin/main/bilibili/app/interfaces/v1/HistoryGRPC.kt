package bilibili.app.interfaces.v1

import bilibili.grpc.GRPCMethod

object HistoryGRPC {
@JvmStatic
fun historyTab(
    req: bilibili.app.interfaces.v1.HistoryTabReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.HistoryTabReq, 
    bilibili.app.interfaces.v1.HistoryTabReply
>(
    "bilibili.app.interface.v1.History/HistoryTab",
    req,
    bilibili.app.interfaces.v1.HistoryTabReply.Companion
)

@JvmStatic
fun historyTabV2(
    req: bilibili.app.interfaces.v1.HistoryTabReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.HistoryTabReq, 
    bilibili.app.interfaces.v1.HistoryTabReply
>(
    "bilibili.app.interface.v1.History/HistoryTabV2",
    req,
    bilibili.app.interfaces.v1.HistoryTabReply.Companion
)

@JvmStatic
fun cursor(
    req: bilibili.app.interfaces.v1.CursorReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.CursorReq, 
    bilibili.app.interfaces.v1.CursorReply
>(
    "bilibili.app.interface.v1.History/Cursor",
    req,
    bilibili.app.interfaces.v1.CursorReply.Companion
)

@JvmStatic
fun cursorV2(
    req: bilibili.app.interfaces.v1.CursorV2Req,
) = GRPCMethod<
    bilibili.app.interfaces.v1.CursorV2Req, 
    bilibili.app.interfaces.v1.CursorV2Reply
>(
    "bilibili.app.interface.v1.History/CursorV2",
    req,
    bilibili.app.interfaces.v1.CursorV2Reply.Companion
)

@JvmStatic
fun delete(
    req: bilibili.app.interfaces.v1.DeleteReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.DeleteReq, 
    bilibili.app.interfaces.v1.NoReply
>(
    "bilibili.app.interface.v1.History/Delete",
    req,
    bilibili.app.interfaces.v1.NoReply.Companion
)

@JvmStatic
fun search(
    req: bilibili.app.interfaces.v1.SearchReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.SearchReq, 
    bilibili.app.interfaces.v1.SearchReply
>(
    "bilibili.app.interface.v1.History/Search",
    req,
    bilibili.app.interfaces.v1.SearchReply.Companion
)

@JvmStatic
fun clear(
    req: bilibili.app.interfaces.v1.ClearReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.ClearReq, 
    bilibili.app.interfaces.v1.NoReply
>(
    "bilibili.app.interface.v1.History/Clear",
    req,
    bilibili.app.interfaces.v1.NoReply.Companion
)

@JvmStatic
fun latestHistory(
    req: bilibili.app.interfaces.v1.LatestHistoryReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.LatestHistoryReq, 
    bilibili.app.interfaces.v1.LatestHistoryReply
>(
    "bilibili.app.interface.v1.History/LatestHistory",
    req,
    bilibili.app.interfaces.v1.LatestHistoryReply.Companion
)
}