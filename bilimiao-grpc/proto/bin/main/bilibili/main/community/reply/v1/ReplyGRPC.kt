package bilibili.main.community.reply.v1

import bilibili.grpc.GRPCMethod

object ReplyGRPC {
@JvmStatic
fun mainList(
    req: bilibili.main.community.reply.v1.MainListReq,
) = GRPCMethod<
    bilibili.main.community.reply.v1.MainListReq, 
    bilibili.main.community.reply.v1.MainListReply
>(
    "bilibili.main.community.reply.v1.Reply/MainList",
    req,
    bilibili.main.community.reply.v1.MainListReply.Companion
)

@JvmStatic
fun detailList(
    req: bilibili.main.community.reply.v1.DetailListReq,
) = GRPCMethod<
    bilibili.main.community.reply.v1.DetailListReq, 
    bilibili.main.community.reply.v1.DetailListReply
>(
    "bilibili.main.community.reply.v1.Reply/DetailList",
    req,
    bilibili.main.community.reply.v1.DetailListReply.Companion
)

@JvmStatic
fun dialogList(
    req: bilibili.main.community.reply.v1.DialogListReq,
) = GRPCMethod<
    bilibili.main.community.reply.v1.DialogListReq, 
    bilibili.main.community.reply.v1.DialogListReply
>(
    "bilibili.main.community.reply.v1.Reply/DialogList",
    req,
    bilibili.main.community.reply.v1.DialogListReply.Companion
)

@JvmStatic
fun previewList(
    req: bilibili.main.community.reply.v1.PreviewListReq,
) = GRPCMethod<
    bilibili.main.community.reply.v1.PreviewListReq, 
    bilibili.main.community.reply.v1.PreviewListReply
>(
    "bilibili.main.community.reply.v1.Reply/PreviewList",
    req,
    bilibili.main.community.reply.v1.PreviewListReply.Companion
)

@JvmStatic
fun searchItemPreHook(
    req: bilibili.main.community.reply.v1.SearchItemPreHookReq,
) = GRPCMethod<
    bilibili.main.community.reply.v1.SearchItemPreHookReq, 
    bilibili.main.community.reply.v1.SearchItemPreHookReply
>(
    "bilibili.main.community.reply.v1.Reply/SearchItemPreHook",
    req,
    bilibili.main.community.reply.v1.SearchItemPreHookReply.Companion
)

@JvmStatic
fun searchItem(
    req: bilibili.main.community.reply.v1.SearchItemReq,
) = GRPCMethod<
    bilibili.main.community.reply.v1.SearchItemReq, 
    bilibili.main.community.reply.v1.SearchItemReply
>(
    "bilibili.main.community.reply.v1.Reply/SearchItem",
    req,
    bilibili.main.community.reply.v1.SearchItemReply.Companion
)

@JvmStatic
fun atSearch(
    req: bilibili.main.community.reply.v1.AtSearchReq,
) = GRPCMethod<
    bilibili.main.community.reply.v1.AtSearchReq, 
    bilibili.main.community.reply.v1.AtSearchReply
>(
    "bilibili.main.community.reply.v1.Reply/AtSearch",
    req,
    bilibili.main.community.reply.v1.AtSearchReply.Companion
)

@JvmStatic
fun replyInfo(
    req: bilibili.main.community.reply.v1.ReplyInfoReq,
) = GRPCMethod<
    bilibili.main.community.reply.v1.ReplyInfoReq, 
    bilibili.main.community.reply.v1.ReplyInfoReply
>(
    "bilibili.main.community.reply.v1.Reply/ReplyInfo",
    req,
    bilibili.main.community.reply.v1.ReplyInfoReply.Companion
)

@JvmStatic
fun userCallback(
    req: bilibili.main.community.reply.v1.UserCallbackReq,
) = GRPCMethod<
    bilibili.main.community.reply.v1.UserCallbackReq, 
    bilibili.main.community.reply.v1.UserCallbackReply
>(
    "bilibili.main.community.reply.v1.Reply/UserCallback",
    req,
    bilibili.main.community.reply.v1.UserCallbackReply.Companion
)

@JvmStatic
fun shareRepliesInfo(
    req: bilibili.main.community.reply.v1.ShareRepliesInfoReq,
) = GRPCMethod<
    bilibili.main.community.reply.v1.ShareRepliesInfoReq, 
    bilibili.main.community.reply.v1.ShareRepliesInfoResp
>(
    "bilibili.main.community.reply.v1.Reply/ShareRepliesInfo",
    req,
    bilibili.main.community.reply.v1.ShareRepliesInfoResp.Companion
)

@JvmStatic
fun suggestEmotes(
    req: bilibili.main.community.reply.v1.SuggestEmotesReq,
) = GRPCMethod<
    bilibili.main.community.reply.v1.SuggestEmotesReq, 
    bilibili.main.community.reply.v1.SuggestEmotesResp
>(
    "bilibili.main.community.reply.v1.Reply/SuggestEmotes",
    req,
    bilibili.main.community.reply.v1.SuggestEmotesResp.Companion
)
}