package bilibili.app.dynamic.v2

import bilibili.grpc.GRPCMethod

object DynamicGRPC {
@JvmStatic
fun alumniDynamics(
    req: bilibili.app.dynamic.v2.AlumniDynamicsReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.AlumniDynamicsReq, 
    bilibili.app.dynamic.v2.AlumniDynamicsReply
>(
    "bilibili.app.dynamic.v2.Dynamic/AlumniDynamics",
    req,
    bilibili.app.dynamic.v2.AlumniDynamicsReply.Companion
)

@JvmStatic
fun campusBillBoard(
    req: bilibili.app.dynamic.v2.CampusBillBoardReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusBillBoardReq, 
    bilibili.app.dynamic.v2.CampusBillBoardReply
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusBillBoard",
    req,
    bilibili.app.dynamic.v2.CampusBillBoardReply.Companion
)

@JvmStatic
fun campusEntryTab(
    req: bilibili.app.dynamic.v2.CampusEntryTabReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusEntryTabReq, 
    bilibili.app.dynamic.v2.CampusEntryTabResp
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusEntryTab",
    req,
    bilibili.app.dynamic.v2.CampusEntryTabResp.Companion
)

@JvmStatic
fun campusFeedback(
    req: bilibili.app.dynamic.v2.CampusFeedbackReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusFeedbackReq, 
    bilibili.app.dynamic.v2.CampusFeedbackReply
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusFeedback",
    req,
    bilibili.app.dynamic.v2.CampusFeedbackReply.Companion
)

@JvmStatic
fun campusHomePages(
    req: bilibili.app.dynamic.v2.CampusHomePagesReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusHomePagesReq, 
    bilibili.app.dynamic.v2.CampusHomePagesReply
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusHomePages",
    req,
    bilibili.app.dynamic.v2.CampusHomePagesReply.Companion
)

@JvmStatic
fun campusMateLikeList(
    req: bilibili.app.dynamic.v2.CampusMateLikeListReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusMateLikeListReq, 
    bilibili.app.dynamic.v2.CampusMateLikeListReply
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusMateLikeList",
    req,
    bilibili.app.dynamic.v2.CampusMateLikeListReply.Companion
)

@JvmStatic
fun campusMngDetail(
    req: bilibili.app.dynamic.v2.CampusMngDetailReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusMngDetailReq, 
    bilibili.app.dynamic.v2.CampusMngDetailReply
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusMngDetail",
    req,
    bilibili.app.dynamic.v2.CampusMngDetailReply.Companion
)

@JvmStatic
fun campusMngQuizOperate(
    req: bilibili.app.dynamic.v2.CampusMngQuizOperateReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusMngQuizOperateReq, 
    bilibili.app.dynamic.v2.CampusMngQuizOperateReply
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusMngQuizOperate",
    req,
    bilibili.app.dynamic.v2.CampusMngQuizOperateReply.Companion
)

@JvmStatic
fun campusMngSubmit(
    req: bilibili.app.dynamic.v2.CampusMngSubmitReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusMngSubmitReq, 
    bilibili.app.dynamic.v2.CampusMngSubmitReply
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusMngSubmit",
    req,
    bilibili.app.dynamic.v2.CampusMngSubmitReply.Companion
)

@JvmStatic
fun campusRcmd(
    req: bilibili.app.dynamic.v2.CampusRcmdReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusRcmdReq, 
    bilibili.app.dynamic.v2.CampusRcmdReply
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusRcmd",
    req,
    bilibili.app.dynamic.v2.CampusRcmdReply.Companion
)

@JvmStatic
fun campusRcmdFeed(
    req: bilibili.app.dynamic.v2.CampusRcmdFeedReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusRcmdFeedReq, 
    bilibili.app.dynamic.v2.CampusRcmdFeedReply
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusRcmdFeed",
    req,
    bilibili.app.dynamic.v2.CampusRcmdFeedReply.Companion
)

@JvmStatic
fun campusRecommend(
    req: bilibili.app.dynamic.v2.CampusRecommendReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusRecommendReq, 
    bilibili.app.dynamic.v2.CampusRecommendReply
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusRecommend",
    req,
    bilibili.app.dynamic.v2.CampusRecommendReply.Companion
)

@JvmStatic
fun campusRedDot(
    req: bilibili.app.dynamic.v2.CampusRedDotReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusRedDotReq, 
    bilibili.app.dynamic.v2.CampusRedDotReply
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusRedDot",
    req,
    bilibili.app.dynamic.v2.CampusRedDotReply.Companion
)

@JvmStatic
fun campusSquare(
    req: bilibili.app.dynamic.v2.CampusSquareReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusSquareReq, 
    bilibili.app.dynamic.v2.CampusSquareReply
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusSquare",
    req,
    bilibili.app.dynamic.v2.CampusSquareReply.Companion
)

@JvmStatic
fun campusTopicRcmdFeed(
    req: bilibili.app.dynamic.v2.CampusTopicRcmdFeedReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.CampusTopicRcmdFeedReq, 
    bilibili.app.dynamic.v2.CampusTopicRcmdFeedReply
>(
    "bilibili.app.dynamic.v2.Dynamic/CampusTopicRcmdFeed",
    req,
    bilibili.app.dynamic.v2.CampusTopicRcmdFeedReply.Companion
)

@JvmStatic
fun dynAdditionCommonFollow(
    req: bilibili.app.dynamic.v2.DynAdditionCommonFollowReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynAdditionCommonFollowReq, 
    bilibili.app.dynamic.v2.DynAdditionCommonFollowReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynAdditionCommonFollow",
    req,
    bilibili.app.dynamic.v2.DynAdditionCommonFollowReply.Companion
)

@JvmStatic
fun dynAll(
    req: bilibili.app.dynamic.v2.DynAllReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynAllReq, 
    bilibili.app.dynamic.v2.DynAllReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynAll",
    req,
    bilibili.app.dynamic.v2.DynAllReply.Companion
)

@JvmStatic
fun dynAllPersonal(
    req: bilibili.app.dynamic.v2.DynAllPersonalReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynAllPersonalReq, 
    bilibili.app.dynamic.v2.DynAllPersonalReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynAllPersonal",
    req,
    bilibili.app.dynamic.v2.DynAllPersonalReply.Companion
)

@JvmStatic
fun dynAllUpdOffset(
    req: bilibili.app.dynamic.v2.DynAllUpdOffsetReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynAllUpdOffsetReq, 
    bilibili.app.dynamic.v2.NoReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynAllUpdOffset",
    req,
    bilibili.app.dynamic.v2.NoReply.Companion
)

@JvmStatic
fun dynDetail(
    req: bilibili.app.dynamic.v2.DynDetailReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynDetailReq, 
    bilibili.app.dynamic.v2.DynDetailReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynDetail",
    req,
    bilibili.app.dynamic.v2.DynDetailReply.Companion
)

@JvmStatic
fun dynDetails(
    req: bilibili.app.dynamic.v2.DynDetailsReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynDetailsReq, 
    bilibili.app.dynamic.v2.DynDetailsReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynDetails",
    req,
    bilibili.app.dynamic.v2.DynDetailsReply.Companion
)

@JvmStatic
fun dynFakeCard(
    req: bilibili.app.dynamic.v2.DynFakeCardReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynFakeCardReq, 
    bilibili.app.dynamic.v2.DynFakeCardReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynFakeCard",
    req,
    bilibili.app.dynamic.v2.DynFakeCardReply.Companion
)

@JvmStatic
fun dynFriend(
    req: bilibili.app.dynamic.v2.DynFriendReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynFriendReq, 
    bilibili.app.dynamic.v2.DynFriendReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynFriend",
    req,
    bilibili.app.dynamic.v2.DynFriendReply.Companion
)

@JvmStatic
fun dynLight(
    req: bilibili.app.dynamic.v2.DynLightReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynLightReq, 
    bilibili.app.dynamic.v2.DynLightReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynLight",
    req,
    bilibili.app.dynamic.v2.DynLightReply.Companion
)

@JvmStatic
fun dynMixUpListViewMore(
    req: bilibili.app.dynamic.v2.DynMixUpListViewMoreReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynMixUpListViewMoreReq, 
    bilibili.app.dynamic.v2.DynMixUpListViewMoreReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynMixUpListViewMore",
    req,
    bilibili.app.dynamic.v2.DynMixUpListViewMoreReply.Companion
)

@JvmStatic
fun dynRcmdUpExchange(
    req: bilibili.app.dynamic.v2.DynRcmdUpExchangeReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynRcmdUpExchangeReq, 
    bilibili.app.dynamic.v2.DynRcmdUpExchangeReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynRcmdUpExchange",
    req,
    bilibili.app.dynamic.v2.DynRcmdUpExchangeReply.Companion
)

@JvmStatic
fun dynSearch(
    req: bilibili.app.dynamic.v2.DynSearchReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynSearchReq, 
    bilibili.app.dynamic.v2.DynSearchReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynSearch",
    req,
    bilibili.app.dynamic.v2.DynSearchReply.Companion
)

@JvmStatic
fun dynServerDetails(
    req: bilibili.app.dynamic.v2.DynServerDetailsReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynServerDetailsReq, 
    bilibili.app.dynamic.v2.DynServerDetailsReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynServerDetails",
    req,
    bilibili.app.dynamic.v2.DynServerDetailsReply.Companion
)

@JvmStatic
fun dynSpace(
    req: bilibili.app.dynamic.v2.DynSpaceReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynSpaceReq, 
    bilibili.app.dynamic.v2.DynSpaceRsp
>(
    "bilibili.app.dynamic.v2.Dynamic/DynSpace",
    req,
    bilibili.app.dynamic.v2.DynSpaceRsp.Companion
)

@JvmStatic
fun dynSpaceSearchDetails(
    req: bilibili.app.dynamic.v2.DynSpaceSearchDetailsReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynSpaceSearchDetailsReq, 
    bilibili.app.dynamic.v2.DynSpaceSearchDetailsReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynSpaceSearchDetails",
    req,
    bilibili.app.dynamic.v2.DynSpaceSearchDetailsReply.Companion
)

@JvmStatic
fun dynTab(
    req: bilibili.app.dynamic.v2.DynTabReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynTabReq, 
    bilibili.app.dynamic.v2.DynTabReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynTab",
    req,
    bilibili.app.dynamic.v2.DynTabReply.Companion
)

@JvmStatic
fun dynThumb(
    req: bilibili.app.dynamic.v2.DynThumbReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynThumbReq, 
    bilibili.app.dynamic.v2.NoReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynThumb",
    req,
    bilibili.app.dynamic.v2.NoReply.Companion
)

@JvmStatic
fun dynUnLoginRcmd(
    req: bilibili.app.dynamic.v2.DynRcmdReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynRcmdReq, 
    bilibili.app.dynamic.v2.DynRcmdReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynUnLoginRcmd",
    req,
    bilibili.app.dynamic.v2.DynRcmdReply.Companion
)

@JvmStatic
fun dynVideo(
    req: bilibili.app.dynamic.v2.DynVideoReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynVideoReq, 
    bilibili.app.dynamic.v2.DynVideoReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynVideo",
    req,
    bilibili.app.dynamic.v2.DynVideoReply.Companion
)

@JvmStatic
fun dynVideoPersonal(
    req: bilibili.app.dynamic.v2.DynVideoPersonalReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynVideoPersonalReq, 
    bilibili.app.dynamic.v2.DynVideoPersonalReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynVideoPersonal",
    req,
    bilibili.app.dynamic.v2.DynVideoPersonalReply.Companion
)

@JvmStatic
fun dynVideoUpdOffset(
    req: bilibili.app.dynamic.v2.DynVideoUpdOffsetReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynVideoUpdOffsetReq, 
    bilibili.app.dynamic.v2.NoReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynVideoUpdOffset",
    req,
    bilibili.app.dynamic.v2.NoReply.Companion
)

@JvmStatic
fun dynVote(
    req: bilibili.app.dynamic.v2.DynVoteReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.DynVoteReq, 
    bilibili.app.dynamic.v2.DynVoteReply
>(
    "bilibili.app.dynamic.v2.Dynamic/DynVote",
    req,
    bilibili.app.dynamic.v2.DynVoteReply.Companion
)

@JvmStatic
fun feedFilter(
    req: bilibili.app.dynamic.v2.FeedFilterReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.FeedFilterReq, 
    bilibili.app.dynamic.v2.FeedFilterReply
>(
    "bilibili.app.dynamic.v2.Dynamic/FeedFilter",
    req,
    bilibili.app.dynamic.v2.FeedFilterReply.Companion
)

@JvmStatic
fun fetchTabSetting(
    req: bilibili.app.dynamic.v2.NoReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.NoReq, 
    bilibili.app.dynamic.v2.FetchTabSettingReply
>(
    "bilibili.app.dynamic.v2.Dynamic/FetchTabSetting",
    req,
    bilibili.app.dynamic.v2.FetchTabSettingReply.Companion
)

@JvmStatic
fun homeSubscribe(
    req: bilibili.app.dynamic.v2.HomeSubscribeReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.HomeSubscribeReq, 
    bilibili.app.dynamic.v2.HomeSubscribeReply
>(
    "bilibili.app.dynamic.v2.Dynamic/HomeSubscribe",
    req,
    bilibili.app.dynamic.v2.HomeSubscribeReply.Companion
)

@JvmStatic
fun lbsPoi(
    req: bilibili.app.dynamic.v2.LbsPoiReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.LbsPoiReq, 
    bilibili.app.dynamic.v2.LbsPoiReply
>(
    "bilibili.app.dynamic.v2.Dynamic/LbsPoi",
    req,
    bilibili.app.dynamic.v2.LbsPoiReply.Companion
)

@JvmStatic
fun legacyTopicFeed(
    req: bilibili.app.dynamic.v2.LegacyTopicFeedReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.LegacyTopicFeedReq, 
    bilibili.app.dynamic.v2.LegacyTopicFeedReply
>(
    "bilibili.app.dynamic.v2.Dynamic/LegacyTopicFeed",
    req,
    bilibili.app.dynamic.v2.LegacyTopicFeedReply.Companion
)

@JvmStatic
fun likeList(
    req: bilibili.app.dynamic.v2.LikeListReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.LikeListReq, 
    bilibili.app.dynamic.v2.LikeListReply
>(
    "bilibili.app.dynamic.v2.Dynamic/LikeList",
    req,
    bilibili.app.dynamic.v2.LikeListReply.Companion
)

@JvmStatic
fun officialAccounts(
    req: bilibili.app.dynamic.v2.OfficialAccountsReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.OfficialAccountsReq, 
    bilibili.app.dynamic.v2.OfficialAccountsReply
>(
    "bilibili.app.dynamic.v2.Dynamic/OfficialAccounts",
    req,
    bilibili.app.dynamic.v2.OfficialAccountsReply.Companion
)

@JvmStatic
fun officialDynamics(
    req: bilibili.app.dynamic.v2.OfficialDynamicsReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.OfficialDynamicsReq, 
    bilibili.app.dynamic.v2.OfficialDynamicsReply
>(
    "bilibili.app.dynamic.v2.Dynamic/OfficialDynamics",
    req,
    bilibili.app.dynamic.v2.OfficialDynamicsReply.Companion
)

@JvmStatic
fun reactionList(
    req: bilibili.app.dynamic.v2.ReactionListReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.ReactionListReq, 
    bilibili.app.dynamic.v2.ReactionListReply
>(
    "bilibili.app.dynamic.v2.Dynamic/ReactionList",
    req,
    bilibili.app.dynamic.v2.ReactionListReply.Companion
)

@JvmStatic
fun repostList(
    req: bilibili.app.dynamic.v2.RepostListReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.RepostListReq, 
    bilibili.app.dynamic.v2.RepostListRsp
>(
    "bilibili.app.dynamic.v2.Dynamic/RepostList",
    req,
    bilibili.app.dynamic.v2.RepostListRsp.Companion
)

@JvmStatic
fun schoolRecommend(
    req: bilibili.app.dynamic.v2.SchoolRecommendReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.SchoolRecommendReq, 
    bilibili.app.dynamic.v2.SchoolRecommendReply
>(
    "bilibili.app.dynamic.v2.Dynamic/SchoolRecommend",
    req,
    bilibili.app.dynamic.v2.SchoolRecommendReply.Companion
)

@JvmStatic
fun schoolSearch(
    req: bilibili.app.dynamic.v2.SchoolSearchReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.SchoolSearchReq, 
    bilibili.app.dynamic.v2.SchoolSearchReply
>(
    "bilibili.app.dynamic.v2.Dynamic/SchoolSearch",
    req,
    bilibili.app.dynamic.v2.SchoolSearchReply.Companion
)

@JvmStatic
fun setDecision(
    req: bilibili.app.dynamic.v2.SetDecisionReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.SetDecisionReq, 
    bilibili.app.dynamic.v2.NoReply
>(
    "bilibili.app.dynamic.v2.Dynamic/SetDecision",
    req,
    bilibili.app.dynamic.v2.NoReply.Companion
)

@JvmStatic
fun setRecentCampus(
    req: bilibili.app.dynamic.v2.SetRecentCampusReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.SetRecentCampusReq, 
    bilibili.app.dynamic.v2.NoReply
>(
    "bilibili.app.dynamic.v2.Dynamic/SetRecentCampus",
    req,
    bilibili.app.dynamic.v2.NoReply.Companion
)

@JvmStatic
fun subscribeCampus(
    req: bilibili.app.dynamic.v2.SubscribeCampusReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.SubscribeCampusReq, 
    bilibili.app.dynamic.v2.NoReply
>(
    "bilibili.app.dynamic.v2.Dynamic/SubscribeCampus",
    req,
    bilibili.app.dynamic.v2.NoReply.Companion
)

@JvmStatic
fun topicList(
    req: bilibili.app.dynamic.v2.TopicListReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.TopicListReq, 
    bilibili.app.dynamic.v2.TopicListReply
>(
    "bilibili.app.dynamic.v2.Dynamic/TopicList",
    req,
    bilibili.app.dynamic.v2.TopicListReply.Companion
)

@JvmStatic
fun topicSquare(
    req: bilibili.app.dynamic.v2.TopicSquareReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.TopicSquareReq, 
    bilibili.app.dynamic.v2.TopicSquareReply
>(
    "bilibili.app.dynamic.v2.Dynamic/TopicSquare",
    req,
    bilibili.app.dynamic.v2.TopicSquareReply.Companion
)

@JvmStatic
fun unfollowMatch(
    req: bilibili.app.dynamic.v2.UnfollowMatchReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.UnfollowMatchReq, 
    bilibili.app.dynamic.v2.NoReply
>(
    "bilibili.app.dynamic.v2.Dynamic/UnfollowMatch",
    req,
    bilibili.app.dynamic.v2.NoReply.Companion
)

@JvmStatic
fun updateTabSetting(
    req: bilibili.app.dynamic.v2.UpdateTabSettingReq,
) = GRPCMethod<
    bilibili.app.dynamic.v2.UpdateTabSettingReq, 
    bilibili.app.dynamic.v2.NoReply
>(
    "bilibili.app.dynamic.v2.Dynamic/UpdateTabSetting",
    req,
    bilibili.app.dynamic.v2.NoReply.Companion
)
}