package bilibili.app.resource.privacy.v1

import bilibili.grpc.GRPCMethod

object PrivacyGRPC {
@JvmStatic
fun privacyConfig(
    req: bilibili.app.resource.privacy.v1.NoArgRequest,
) = GRPCMethod<
    bilibili.app.resource.privacy.v1.NoArgRequest, 
    bilibili.app.resource.privacy.v1.PrivacyConfigReply
>(
    "bilibili.app.resource.privacy.v1.Privacy/PrivacyConfig",
    req,
    bilibili.app.resource.privacy.v1.PrivacyConfigReply.Companion
)

@JvmStatic
fun setPrivacyConfig(
    req: bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest,
) = GRPCMethod<
    bilibili.app.resource.privacy.v1.SetPrivacyConfigRequest, 
    bilibili.app.resource.privacy.v1.NoReply
>(
    "bilibili.app.resource.privacy.v1.Privacy/SetPrivacyConfig",
    req,
    bilibili.app.resource.privacy.v1.NoReply.Companion
)
}