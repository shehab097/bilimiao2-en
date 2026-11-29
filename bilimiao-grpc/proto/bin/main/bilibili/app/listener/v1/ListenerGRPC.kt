package bilibili.app.listener.v1

import bilibili.grpc.GRPCMethod

object ListenerGRPC {
@JvmStatic
fun bkarcDetails(
    req: bilibili.app.listener.v1.BKArcDetailsReq,
) = GRPCMethod<
    bilibili.app.listener.v1.BKArcDetailsReq, 
    bilibili.app.listener.v1.BKArcDetailsResp
>(
    "bilibili.app.listener.v1.Listener/BkarcDetails",
    req,
    bilibili.app.listener.v1.BKArcDetailsResp.Companion
)

@JvmStatic
fun coinAdd(
    req: bilibili.app.listener.v1.CoinAddReq,
) = GRPCMethod<
    bilibili.app.listener.v1.CoinAddReq, 
    bilibili.app.listener.v1.CoinAddResp
>(
    "bilibili.app.listener.v1.Listener/CoinAdd",
    req,
    bilibili.app.listener.v1.CoinAddResp.Companion
)

@JvmStatic
fun event(
    req: bilibili.app.listener.v1.EventReq,
) = GRPCMethod<
    bilibili.app.listener.v1.EventReq, 
    bilibili.app.listener.v1.EventResp
>(
    "bilibili.app.listener.v1.Listener/Event",
    req,
    bilibili.app.listener.v1.EventResp.Companion
)

@JvmStatic
fun favFolderCreate(
    req: bilibili.app.listener.v1.FavFolderCreateReq,
) = GRPCMethod<
    bilibili.app.listener.v1.FavFolderCreateReq, 
    bilibili.app.listener.v1.FavFolderCreateResp
>(
    "bilibili.app.listener.v1.Listener/FavFolderCreate",
    req,
    bilibili.app.listener.v1.FavFolderCreateResp.Companion
)

@JvmStatic
fun favFolderDelete(
    req: bilibili.app.listener.v1.FavFolderDeleteReq,
) = GRPCMethod<
    bilibili.app.listener.v1.FavFolderDeleteReq, 
    bilibili.app.listener.v1.FavFolderDeleteResp
>(
    "bilibili.app.listener.v1.Listener/FavFolderDelete",
    req,
    bilibili.app.listener.v1.FavFolderDeleteResp.Companion
)

@JvmStatic
fun favFolderDetail(
    req: bilibili.app.listener.v1.FavFolderDetailReq,
) = GRPCMethod<
    bilibili.app.listener.v1.FavFolderDetailReq, 
    bilibili.app.listener.v1.FavFolderDetailResp
>(
    "bilibili.app.listener.v1.Listener/FavFolderDetail",
    req,
    bilibili.app.listener.v1.FavFolderDetailResp.Companion
)

@JvmStatic
fun favFolderList(
    req: bilibili.app.listener.v1.FavFolderListReq,
) = GRPCMethod<
    bilibili.app.listener.v1.FavFolderListReq, 
    bilibili.app.listener.v1.FavFolderListResp
>(
    "bilibili.app.listener.v1.Listener/FavFolderList",
    req,
    bilibili.app.listener.v1.FavFolderListResp.Companion
)

@JvmStatic
fun favItemAdd(
    req: bilibili.app.listener.v1.FavItemAddReq,
) = GRPCMethod<
    bilibili.app.listener.v1.FavItemAddReq, 
    bilibili.app.listener.v1.FavItemAddResp
>(
    "bilibili.app.listener.v1.Listener/FavItemAdd",
    req,
    bilibili.app.listener.v1.FavItemAddResp.Companion
)

@JvmStatic
fun favItemBatch(
    req: bilibili.app.listener.v1.FavItemBatchReq,
) = GRPCMethod<
    bilibili.app.listener.v1.FavItemBatchReq, 
    bilibili.app.listener.v1.FavItemBatchResp
>(
    "bilibili.app.listener.v1.Listener/FavItemBatch",
    req,
    bilibili.app.listener.v1.FavItemBatchResp.Companion
)

@JvmStatic
fun favItemDel(
    req: bilibili.app.listener.v1.FavItemDelReq,
) = GRPCMethod<
    bilibili.app.listener.v1.FavItemDelReq, 
    bilibili.app.listener.v1.FavItemDelResp
>(
    "bilibili.app.listener.v1.Listener/FavItemDel",
    req,
    bilibili.app.listener.v1.FavItemDelResp.Companion
)

@JvmStatic
fun favoredInAnyFolders(
    req: bilibili.app.listener.v1.FavoredInAnyFoldersReq,
) = GRPCMethod<
    bilibili.app.listener.v1.FavoredInAnyFoldersReq, 
    bilibili.app.listener.v1.FavoredInAnyFoldersResp
>(
    "bilibili.app.listener.v1.Listener/FavoredInAnyFolders",
    req,
    bilibili.app.listener.v1.FavoredInAnyFoldersResp.Companion
)

@JvmStatic
fun medialist(
    req: bilibili.app.listener.v1.MedialistReq,
) = GRPCMethod<
    bilibili.app.listener.v1.MedialistReq, 
    bilibili.app.listener.v1.MedialistResp
>(
    "bilibili.app.listener.v1.Listener/Medialist",
    req,
    bilibili.app.listener.v1.MedialistResp.Companion
)

@JvmStatic
fun pickCardDetail(
    req: bilibili.app.listener.v1.PickCardDetailReq,
) = GRPCMethod<
    bilibili.app.listener.v1.PickCardDetailReq, 
    bilibili.app.listener.v1.PickCardDetailResp
>(
    "bilibili.app.listener.v1.Listener/PickCardDetail",
    req,
    bilibili.app.listener.v1.PickCardDetailResp.Companion
)

@JvmStatic
fun pickFeed(
    req: bilibili.app.listener.v1.PickFeedReq,
) = GRPCMethod<
    bilibili.app.listener.v1.PickFeedReq, 
    bilibili.app.listener.v1.PickFeedResp
>(
    "bilibili.app.listener.v1.Listener/PickFeed",
    req,
    bilibili.app.listener.v1.PickFeedResp.Companion
)

@JvmStatic
fun ping(
    req: com.google.protobuf.Empty,
) = GRPCMethod<
    com.google.protobuf.Empty, 
    com.google.protobuf.Empty
>(
    "bilibili.app.listener.v1.Listener/Ping",
    req,
    com.google.protobuf.Empty.Companion
)

@JvmStatic
fun playActionReport(
    req: bilibili.app.listener.v1.PlayActionReportReq,
) = GRPCMethod<
    bilibili.app.listener.v1.PlayActionReportReq, 
    com.google.protobuf.Empty
>(
    "bilibili.app.listener.v1.Listener/PlayActionReport",
    req,
    com.google.protobuf.Empty.Companion
)

@JvmStatic
fun playHistory(
    req: bilibili.app.listener.v1.PlayHistoryReq,
) = GRPCMethod<
    bilibili.app.listener.v1.PlayHistoryReq, 
    bilibili.app.listener.v1.PlayHistoryResp
>(
    "bilibili.app.listener.v1.Listener/PlayHistory",
    req,
    bilibili.app.listener.v1.PlayHistoryResp.Companion
)

@JvmStatic
fun playHistoryAdd(
    req: bilibili.app.listener.v1.PlayHistoryAddReq,
) = GRPCMethod<
    bilibili.app.listener.v1.PlayHistoryAddReq, 
    com.google.protobuf.Empty
>(
    "bilibili.app.listener.v1.Listener/PlayHistoryAdd",
    req,
    com.google.protobuf.Empty.Companion
)

@JvmStatic
fun playHistoryDel(
    req: bilibili.app.listener.v1.PlayHistoryDelReq,
) = GRPCMethod<
    bilibili.app.listener.v1.PlayHistoryDelReq, 
    com.google.protobuf.Empty
>(
    "bilibili.app.listener.v1.Listener/PlayHistoryDel",
    req,
    com.google.protobuf.Empty.Companion
)

@JvmStatic
fun playUrl(
    req: bilibili.app.listener.v1.PlayURLReq,
) = GRPCMethod<
    bilibili.app.listener.v1.PlayURLReq, 
    bilibili.app.listener.v1.PlayURLResp
>(
    "bilibili.app.listener.v1.Listener/PlayUrl",
    req,
    bilibili.app.listener.v1.PlayURLResp.Companion
)

@JvmStatic
fun playlist(
    req: bilibili.app.listener.v1.PlaylistReq,
) = GRPCMethod<
    bilibili.app.listener.v1.PlaylistReq, 
    bilibili.app.listener.v1.PlaylistResp
>(
    "bilibili.app.listener.v1.Listener/Playlist",
    req,
    bilibili.app.listener.v1.PlaylistResp.Companion
)

@JvmStatic
fun playlistAdd(
    req: bilibili.app.listener.v1.PlaylistAddReq,
) = GRPCMethod<
    bilibili.app.listener.v1.PlaylistAddReq, 
    com.google.protobuf.Empty
>(
    "bilibili.app.listener.v1.Listener/PlaylistAdd",
    req,
    com.google.protobuf.Empty.Companion
)

@JvmStatic
fun playlistDel(
    req: bilibili.app.listener.v1.PlaylistDelReq,
) = GRPCMethod<
    bilibili.app.listener.v1.PlaylistDelReq, 
    com.google.protobuf.Empty
>(
    "bilibili.app.listener.v1.Listener/PlaylistDel",
    req,
    com.google.protobuf.Empty.Companion
)

@JvmStatic
fun rcmdPlaylist(
    req: bilibili.app.listener.v1.RcmdPlaylistReq,
) = GRPCMethod<
    bilibili.app.listener.v1.RcmdPlaylistReq, 
    bilibili.app.listener.v1.RcmdPlaylistResp
>(
    "bilibili.app.listener.v1.Listener/RcmdPlaylist",
    req,
    bilibili.app.listener.v1.RcmdPlaylistResp.Companion
)

@JvmStatic
fun thumbUp(
    req: bilibili.app.listener.v1.ThumbUpReq,
) = GRPCMethod<
    bilibili.app.listener.v1.ThumbUpReq, 
    bilibili.app.listener.v1.ThumbUpResp
>(
    "bilibili.app.listener.v1.Listener/ThumbUp",
    req,
    bilibili.app.listener.v1.ThumbUpResp.Companion
)

@JvmStatic
fun tripleLike(
    req: bilibili.app.listener.v1.TripleLikeReq,
) = GRPCMethod<
    bilibili.app.listener.v1.TripleLikeReq, 
    bilibili.app.listener.v1.TripleLikeResp
>(
    "bilibili.app.listener.v1.Listener/TripleLike",
    req,
    bilibili.app.listener.v1.TripleLikeResp.Companion
)
}