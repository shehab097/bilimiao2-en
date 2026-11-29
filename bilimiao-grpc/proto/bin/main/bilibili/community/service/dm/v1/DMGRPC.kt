package bilibili.community.service.dm.v1

import bilibili.grpc.GRPCMethod

object DMGRPC {
@JvmStatic
fun dmSegMobile(
    req: bilibili.community.service.dm.v1.DmSegMobileReq,
) = GRPCMethod<
    bilibili.community.service.dm.v1.DmSegMobileReq, 
    bilibili.community.service.dm.v1.DmSegMobileReply
>(
    "bilibili.community.service.dm.v1.DM/DmSegMobile",
    req,
    bilibili.community.service.dm.v1.DmSegMobileReply.Companion
)

@JvmStatic
fun dmView(
    req: bilibili.community.service.dm.v1.DmViewReq,
) = GRPCMethod<
    bilibili.community.service.dm.v1.DmViewReq, 
    bilibili.community.service.dm.v1.DmViewReply
>(
    "bilibili.community.service.dm.v1.DM/DmView",
    req,
    bilibili.community.service.dm.v1.DmViewReply.Companion
)

@JvmStatic
fun dmPlayerConfig(
    req: bilibili.community.service.dm.v1.DmPlayerConfigReq,
) = GRPCMethod<
    bilibili.community.service.dm.v1.DmPlayerConfigReq, 
    bilibili.community.service.dm.v1.Response
>(
    "bilibili.community.service.dm.v1.DM/DmPlayerConfig",
    req,
    bilibili.community.service.dm.v1.Response.Companion
)

@JvmStatic
fun dmSegOtt(
    req: bilibili.community.service.dm.v1.DmSegOttReq,
) = GRPCMethod<
    bilibili.community.service.dm.v1.DmSegOttReq, 
    bilibili.community.service.dm.v1.DmSegOttReply
>(
    "bilibili.community.service.dm.v1.DM/DmSegOtt",
    req,
    bilibili.community.service.dm.v1.DmSegOttReply.Companion
)

@JvmStatic
fun dmSegSDK(
    req: bilibili.community.service.dm.v1.DmSegSDKReq,
) = GRPCMethod<
    bilibili.community.service.dm.v1.DmSegSDKReq, 
    bilibili.community.service.dm.v1.DmSegSDKReply
>(
    "bilibili.community.service.dm.v1.DM/DmSegSDK",
    req,
    bilibili.community.service.dm.v1.DmSegSDKReply.Companion
)

@JvmStatic
fun dmExpoReport(
    req: bilibili.community.service.dm.v1.DmExpoReportReq,
) = GRPCMethod<
    bilibili.community.service.dm.v1.DmExpoReportReq, 
    bilibili.community.service.dm.v1.DmExpoReportRes
>(
    "bilibili.community.service.dm.v1.DM/DmExpoReport",
    req,
    bilibili.community.service.dm.v1.DmExpoReportRes.Companion
)
}