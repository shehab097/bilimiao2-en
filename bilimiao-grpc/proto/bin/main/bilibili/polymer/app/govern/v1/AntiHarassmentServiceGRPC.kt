package bilibili.polymer.app.govern.v1

import bilibili.grpc.GRPCMethod

object AntiHarassmentServiceGRPC {
@JvmStatic
fun storeAntiHarassmentSettings(
    req: bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq,
) = GRPCMethod<
    bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsReq, 
    bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsRsp
>(
    "bilibili.polymer.app.govern.v1.AntiHarassmentService/StoreAntiHarassmentSettings",
    req,
    bilibili.polymer.app.govern.v1.StoreAntiHarassmentSettingsRsp.Companion
)

@JvmStatic
fun loadAntiHarassmentSettings(
    req: bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq,
) = GRPCMethod<
    bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsReq, 
    bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp
>(
    "bilibili.polymer.app.govern.v1.AntiHarassmentService/LoadAntiHarassmentSettings",
    req,
    bilibili.polymer.app.govern.v1.LoadAntiHarassmentSettingsRsp.Companion
)
}