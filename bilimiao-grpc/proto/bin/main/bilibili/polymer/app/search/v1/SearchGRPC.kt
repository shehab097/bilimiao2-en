package bilibili.polymer.app.search.v1

import bilibili.grpc.GRPCMethod

object SearchGRPC {
@JvmStatic
fun searchAll(
    req: bilibili.polymer.app.search.v1.SearchAllRequest,
) = GRPCMethod<
    bilibili.polymer.app.search.v1.SearchAllRequest, 
    bilibili.polymer.app.search.v1.SearchAllResponse
>(
    "bilibili.polymer.app.search.v1.Search/SearchAll",
    req,
    bilibili.polymer.app.search.v1.SearchAllResponse.Companion
)

@JvmStatic
fun searchByType(
    req: bilibili.polymer.app.search.v1.SearchByTypeRequest,
) = GRPCMethod<
    bilibili.polymer.app.search.v1.SearchByTypeRequest, 
    bilibili.polymer.app.search.v1.SearchByTypeResponse
>(
    "bilibili.polymer.app.search.v1.Search/SearchByType",
    req,
    bilibili.polymer.app.search.v1.SearchByTypeResponse.Companion
)

@JvmStatic
fun searchComic(
    req: bilibili.polymer.app.search.v1.SearchComicRequest,
) = GRPCMethod<
    bilibili.polymer.app.search.v1.SearchComicRequest, 
    bilibili.polymer.app.search.v1.SearchComicResponse
>(
    "bilibili.polymer.app.search.v1.Search/SearchComic",
    req,
    bilibili.polymer.app.search.v1.SearchComicResponse.Companion
)
}