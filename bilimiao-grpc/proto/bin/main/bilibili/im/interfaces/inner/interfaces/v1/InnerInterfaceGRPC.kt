package bilibili.im.interfaces.inner.interfaces.v1

import bilibili.grpc.GRPCMethod

object InnerInterfaceGRPC {
@JvmStatic
fun updateListInn(
    req: bilibili.im.interfaces.inner.interfaces.v1.ReqOpBlacklist,
) = GRPCMethod<
    bilibili.im.interfaces.inner.interfaces.v1.ReqOpBlacklist, 
    bilibili.im.interfaces.inner.interfaces.v1.RspOpBlacklist
>(
    "bilibili.im.interface.inner.interface.v1.InnerInterface/UpdateListInn",
    req,
    bilibili.im.interfaces.inner.interfaces.v1.RspOpBlacklist.Companion
)
}