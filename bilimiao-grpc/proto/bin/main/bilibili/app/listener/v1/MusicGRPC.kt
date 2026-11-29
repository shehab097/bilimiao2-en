package bilibili.app.listener.v1

import bilibili.grpc.GRPCMethod

object MusicGRPC {
@JvmStatic
fun click(
    req: bilibili.app.listener.v1.ClickReq,
) = GRPCMethod<
    bilibili.app.listener.v1.ClickReq, 
    bilibili.app.listener.v1.ClickResp
>(
    "bilibili.app.listener.v1.Music/Click",
    req,
    bilibili.app.listener.v1.ClickResp.Companion
)

@JvmStatic
fun favTabShow(
    req: bilibili.app.listener.v1.FavTabShowReq,
) = GRPCMethod<
    bilibili.app.listener.v1.FavTabShowReq, 
    bilibili.app.listener.v1.FavTabShowResp
>(
    "bilibili.app.listener.v1.Music/FavTabShow",
    req,
    bilibili.app.listener.v1.FavTabShowResp.Companion
)

@JvmStatic
fun mainFavMusicMenuList(
    req: bilibili.app.listener.v1.MainFavMusicMenuListReq,
) = GRPCMethod<
    bilibili.app.listener.v1.MainFavMusicMenuListReq, 
    bilibili.app.listener.v1.MainFavMusicMenuListResp
>(
    "bilibili.app.listener.v1.Music/MainFavMusicMenuList",
    req,
    bilibili.app.listener.v1.MainFavMusicMenuListResp.Companion
)

@JvmStatic
fun mainFavMusicSubTabList(
    req: bilibili.app.listener.v1.MainFavMusicSubTabListReq,
) = GRPCMethod<
    bilibili.app.listener.v1.MainFavMusicSubTabListReq, 
    bilibili.app.listener.v1.MainFavMusicSubTabListResp
>(
    "bilibili.app.listener.v1.Music/MainFavMusicSubTabList",
    req,
    bilibili.app.listener.v1.MainFavMusicSubTabListResp.Companion
)

@JvmStatic
fun menuDelete(
    req: bilibili.app.listener.v1.MenuDeleteReq,
) = GRPCMethod<
    bilibili.app.listener.v1.MenuDeleteReq, 
    bilibili.app.listener.v1.MenuDeleteResp
>(
    "bilibili.app.listener.v1.Music/MenuDelete",
    req,
    bilibili.app.listener.v1.MenuDeleteResp.Companion
)

@JvmStatic
fun menuEdit(
    req: bilibili.app.listener.v1.MenuEditReq,
) = GRPCMethod<
    bilibili.app.listener.v1.MenuEditReq, 
    bilibili.app.listener.v1.MenuEditResp
>(
    "bilibili.app.listener.v1.Music/MenuEdit",
    req,
    bilibili.app.listener.v1.MenuEditResp.Companion
)

@JvmStatic
fun menuSubscribe(
    req: bilibili.app.listener.v1.MenuSubscribeReq,
) = GRPCMethod<
    bilibili.app.listener.v1.MenuSubscribeReq, 
    bilibili.app.listener.v1.MenuSubscribeResp
>(
    "bilibili.app.listener.v1.Music/MenuSubscribe",
    req,
    bilibili.app.listener.v1.MenuSubscribeResp.Companion
)
}