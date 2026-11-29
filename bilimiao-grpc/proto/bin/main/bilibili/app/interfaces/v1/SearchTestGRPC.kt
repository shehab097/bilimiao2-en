package bilibili.app.interfaces.v1

import bilibili.grpc.GRPCMethod

object SearchTestGRPC {
@JvmStatic
fun notExist(
    req: bilibili.app.interfaces.v1.SuggestionResult3Req,
) = GRPCMethod<
    bilibili.app.interfaces.v1.SuggestionResult3Req, 
    bilibili.app.interfaces.v1.SuggestionResult3Reply
>(
    "bilibili.app.interface.v1.SearchTest/NotExist",
    req,
    bilibili.app.interfaces.v1.SuggestionResult3Reply.Companion
)
}