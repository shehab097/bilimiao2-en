package bilibili.im.interfaces.v1

import bilibili.grpc.GRPCMethod

object ImInterfaceGRPC {
@JvmStatic
fun sendMsg(
    req: bilibili.im.interfaces.v1.ReqSendMsg,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqSendMsg, 
    bilibili.im.interfaces.v1.RspSendMsg
>(
    "bilibili.im.interface.v1.ImInterface/SendMsg",
    req,
    bilibili.im.interfaces.v1.RspSendMsg.Companion
)

@JvmStatic
fun syncRelation(
    req: bilibili.im.interfaces.v1.ReqRelationSync,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqRelationSync, 
    bilibili.im.interfaces.v1.RspRelationSync
>(
    "bilibili.im.interface.v1.ImInterface/SyncRelation",
    req,
    bilibili.im.interfaces.v1.RspRelationSync.Companion
)

@JvmStatic
fun syncAck(
    req: bilibili.im.interfaces.v1.ReqSyncAck,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqSyncAck, 
    bilibili.im.interfaces.v1.RspSyncAck
>(
    "bilibili.im.interface.v1.ImInterface/SyncAck",
    req,
    bilibili.im.interfaces.v1.RspSyncAck.Companion
)

@JvmStatic
fun syncFetchSessionMsgs(
    req: bilibili.im.interfaces.v1.ReqSessionMsg,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqSessionMsg, 
    bilibili.im.interfaces.v1.RspSessionMsg
>(
    "bilibili.im.interface.v1.ImInterface/SyncFetchSessionMsgs",
    req,
    bilibili.im.interfaces.v1.RspSessionMsg.Companion
)

@JvmStatic
fun getSessions(
    req: bilibili.im.interfaces.v1.ReqGetSessions,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqGetSessions, 
    bilibili.im.interfaces.v1.RspSessions
>(
    "bilibili.im.interface.v1.ImInterface/GetSessions",
    req,
    bilibili.im.interfaces.v1.RspSessions.Companion
)

@JvmStatic
fun newSessions(
    req: bilibili.im.interfaces.v1.ReqNewSessions,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqNewSessions, 
    bilibili.im.interfaces.v1.RspSessions
>(
    "bilibili.im.interface.v1.ImInterface/NewSessions",
    req,
    bilibili.im.interfaces.v1.RspSessions.Companion
)

@JvmStatic
fun ackSessions(
    req: bilibili.im.interfaces.v1.ReqAckSessions,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqAckSessions, 
    bilibili.im.interfaces.v1.RspSessions
>(
    "bilibili.im.interface.v1.ImInterface/AckSessions",
    req,
    bilibili.im.interfaces.v1.RspSessions.Companion
)

@JvmStatic
fun updateAck(
    req: bilibili.im.interfaces.v1.ReqUpdateAck,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqUpdateAck, 
    bilibili.im.interfaces.v1.DummyRsp
>(
    "bilibili.im.interface.v1.ImInterface/UpdateAck",
    req,
    bilibili.im.interfaces.v1.DummyRsp.Companion
)

@JvmStatic
fun setTop(
    req: bilibili.im.interfaces.v1.ReqSetTop,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqSetTop, 
    bilibili.im.interfaces.v1.DummyRsp
>(
    "bilibili.im.interface.v1.ImInterface/SetTop",
    req,
    bilibili.im.interfaces.v1.DummyRsp.Companion
)

@JvmStatic
fun removeSession(
    req: bilibili.im.interfaces.v1.ReqRemoveSession,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqRemoveSession, 
    bilibili.im.interfaces.v1.DummyRsp
>(
    "bilibili.im.interface.v1.ImInterface/RemoveSession",
    req,
    bilibili.im.interfaces.v1.DummyRsp.Companion
)

@JvmStatic
fun singleUnread(
    req: bilibili.im.interfaces.v1.ReqSingleUnread,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqSingleUnread, 
    bilibili.im.interfaces.v1.RspSingleUnread
>(
    "bilibili.im.interface.v1.ImInterface/SingleUnread",
    req,
    bilibili.im.interfaces.v1.RspSingleUnread.Companion
)

@JvmStatic
fun myGroupUnread(
    req: bilibili.im.interfaces.v1.DummyReq,
) = GRPCMethod<
    bilibili.im.interfaces.v1.DummyReq, 
    bilibili.im.interfaces.v1.RspMyGroupUnread
>(
    "bilibili.im.interface.v1.ImInterface/MyGroupUnread",
    req,
    bilibili.im.interfaces.v1.RspMyGroupUnread.Companion
)

@JvmStatic
fun updateUnflwRead(
    req: bilibili.im.interfaces.v1.DummyReq,
) = GRPCMethod<
    bilibili.im.interfaces.v1.DummyReq, 
    bilibili.im.interfaces.v1.DummyRsp
>(
    "bilibili.im.interface.v1.ImInterface/UpdateUnflwRead",
    req,
    bilibili.im.interfaces.v1.DummyRsp.Companion
)

@JvmStatic
fun groupAssisMsg(
    req: bilibili.im.interfaces.v1.ReqGroupAssisMsg,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqGroupAssisMsg, 
    bilibili.im.interfaces.v1.RspSessionMsg
>(
    "bilibili.im.interface.v1.ImInterface/GroupAssisMsg",
    req,
    bilibili.im.interfaces.v1.RspSessionMsg.Companion
)

@JvmStatic
fun ackAssisMsg(
    req: bilibili.im.interfaces.v1.ReqAckAssisMsg,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqAckAssisMsg, 
    bilibili.im.interfaces.v1.DummyRsp
>(
    "bilibili.im.interface.v1.ImInterface/AckAssisMsg",
    req,
    bilibili.im.interfaces.v1.DummyRsp.Companion
)

@JvmStatic
fun sessionDetail(
    req: bilibili.im.interfaces.v1.ReqSessionDetail,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqSessionDetail, 
    bilibili.im.type.SessionInfo
>(
    "bilibili.im.interface.v1.ImInterface/SessionDetail",
    req,
    bilibili.im.type.SessionInfo.Companion
)

@JvmStatic
fun batchSessDetail(
    req: bilibili.im.interfaces.v1.ReqSessionDetails,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqSessionDetails, 
    bilibili.im.interfaces.v1.RspSessionDetails
>(
    "bilibili.im.interface.v1.ImInterface/BatchSessDetail",
    req,
    bilibili.im.interfaces.v1.RspSessionDetails.Companion
)

@JvmStatic
fun batchRmSessions(
    req: bilibili.im.interfaces.v1.ReqBatRmSess,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqBatRmSess, 
    bilibili.im.interfaces.v1.DummyRsp
>(
    "bilibili.im.interface.v1.ImInterface/BatchRmSessions",
    req,
    bilibili.im.interfaces.v1.DummyRsp.Companion
)

@JvmStatic
fun shareList(
    req: bilibili.im.interfaces.v1.ReqShareList,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqShareList, 
    bilibili.im.interfaces.v1.RspShareList
>(
    "bilibili.im.interface.v1.ImInterface/ShareList",
    req,
    bilibili.im.interfaces.v1.RspShareList.Companion
)

@JvmStatic
fun specificSingleUnread(
    req: bilibili.im.interfaces.v1.ReqSpecificSingleUnread,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqSpecificSingleUnread, 
    bilibili.im.interfaces.v1.RspSpecificSingleUnread
>(
    "bilibili.im.interface.v1.ImInterface/SpecificSingleUnread",
    req,
    bilibili.im.interfaces.v1.RspSpecificSingleUnread.Companion
)

@JvmStatic
fun getSpecificSessions(
    req: bilibili.im.interfaces.v1.ReqGetSpecificSessions,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqGetSpecificSessions, 
    bilibili.im.interfaces.v1.RspSessions
>(
    "bilibili.im.interface.v1.ImInterface/GetSpecificSessions",
    req,
    bilibili.im.interfaces.v1.RspSessions.Companion
)

@JvmStatic
fun getLiveInfo(
    req: bilibili.im.interfaces.v1.ReqLiveInfo,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqLiveInfo, 
    bilibili.im.interfaces.v1.RspLiveInfo
>(
    "bilibili.im.interface.v1.ImInterface/GetLiveInfo",
    req,
    bilibili.im.interfaces.v1.RspLiveInfo.Companion
)

@JvmStatic
fun getTotalUnread(
    req: bilibili.im.interfaces.v1.ReqTotalUnread,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqTotalUnread, 
    bilibili.im.interfaces.v1.RspTotalUnread
>(
    "bilibili.im.interface.v1.ImInterface/GetTotalUnread",
    req,
    bilibili.im.interfaces.v1.RspTotalUnread.Companion
)

@JvmStatic
fun showClearUnreadUI(
    req: bilibili.im.interfaces.v1.ReqShowClearUnreadUI,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqShowClearUnreadUI, 
    bilibili.im.interfaces.v1.RspShowClearUnreadUI
>(
    "bilibili.im.interface.v1.ImInterface/ShowClearUnreadUI",
    req,
    bilibili.im.interfaces.v1.RspShowClearUnreadUI.Companion
)

@JvmStatic
fun closeClearUnreadUI(
    req: bilibili.im.interfaces.v1.ReqCloseClearUnreadUI,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqCloseClearUnreadUI, 
    bilibili.im.interfaces.v1.RspCloseClearUnreadUI
>(
    "bilibili.im.interface.v1.ImInterface/CloseClearUnreadUI",
    req,
    bilibili.im.interfaces.v1.RspCloseClearUnreadUI.Companion
)

@JvmStatic
fun updateTotalUnread(
    req: bilibili.im.interfaces.v1.ReqUpdateTotalUnread,
) = GRPCMethod<
    bilibili.im.interfaces.v1.ReqUpdateTotalUnread, 
    bilibili.im.interfaces.v1.RspUpdateTotalUnread
>(
    "bilibili.im.interface.v1.ImInterface/UpdateTotalUnread",
    req,
    bilibili.im.interfaces.v1.RspUpdateTotalUnread.Companion
)
}