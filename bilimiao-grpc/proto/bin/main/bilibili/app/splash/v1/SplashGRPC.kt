package bilibili.app.splash.v1

import bilibili.grpc.GRPCMethod

object SplashGRPC {
@JvmStatic
fun list(
    req: bilibili.app.splash.v1.SplashReq,
) = GRPCMethod<
    bilibili.app.splash.v1.SplashReq, 
    bilibili.app.splash.v1.SplashReply
>(
    "bilibili.app.splash.v1.Splash/List",
    req,
    bilibili.app.splash.v1.SplashReply.Companion
)
}