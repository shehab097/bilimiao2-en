package bilibili.app.interfaces.v1

import bilibili.grpc.GRPCMethod

object SearchGRPC {
@JvmStatic
fun suggest3(
    req: bilibili.app.interfaces.v1.SuggestionResult3Req,
) = GRPCMethod<
    bilibili.app.interfaces.v1.SuggestionResult3Req, 
    bilibili.app.interfaces.v1.SuggestionResult3Reply
>(
    "bilibili.app.interface.v1.Search/Suggest3",
    req,
    bilibili.app.interfaces.v1.SuggestionResult3Reply.Companion
)

@JvmStatic
fun defaultWords(
    req: bilibili.app.interfaces.v1.DefaultWordsReq,
) = GRPCMethod<
    bilibili.app.interfaces.v1.DefaultWordsReq, 
    bilibili.app.interfaces.v1.DefaultWordsReply
>(
    "bilibili.app.interface.v1.Search/DefaultWords",
    req,
    bilibili.app.interfaces.v1.DefaultWordsReply.Companion
)
}