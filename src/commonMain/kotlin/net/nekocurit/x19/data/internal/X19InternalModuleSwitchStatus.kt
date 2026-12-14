package net.nekocurit.x19.data.internal

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
import net.nekocurit.x19.data.X19AuthEntity

@Serializable
data class X19InternalModuleSwitchStatus(
    @SerialName("SuperTurnTableEnabled")
    val superTurnTableEnabled: Boolean = false,
    @SerialName("ImageUploadForbidden")
    val imageUploadForbidden: Boolean = false,
    @SerialName("ProfileBoard")
    val profileBoard: Boolean = false,
    @SerialName("LotteryEnabled")
    val lotteryEnabled: Boolean = false,
    @SerialName("anti_cheat_server_enable")
    val antiCheatServerEnable: Boolean = false,
    @SerialName("DeveloperInfoForbidden")
    val developerInfoForbidden: Boolean = false,
    @SerialName("CommunityComment")
    val communityComment: Boolean = false,
    @SerialName("ChatForbidden")
    val chatForbidden: Boolean = false,
    @SerialName("ItemComment")
    val itemComment: Boolean = false,
    @SerialName("ItemCommentReply")
    val itemCommentReply: Boolean = false,
    @SerialName("PurpleCrystalLotteryEnabled")
    val purpleCrystalLotteryEnabled: Boolean = false,
    @SerialName("NicknameReview")
    val nicknameReview: Boolean = false,
    @SerialName("vip_banner_top_switch")
    val vipBannerTopSwitch: Boolean = false,
    @SerialName("CommunityLiveDanmu")
    val communityLiveDanmu: Boolean = false,
    @SerialName("DisableCloseSdk")
    val disableCloseSdk: Boolean = false,
    @SerialName("DisablePcClient")
    val disablePcClient: Boolean = false,
    @SerialName("DisablePcRefund")
    val disablePcRefund: Boolean = false,
    @SerialName("rog_reward_setting")
    val rogRewardSetting: Boolean = false,
    @SerialName("DonateClaimItem")
    val donateClaimItem: Boolean = false,
    @SerialName("EnableSkinChecker")
    val enableSkinChecker: Boolean = false,
    @SerialName("CommunityForum")
    val communityForum: Boolean = false,
    @SerialName("EnableGeo")
    val enableGeo: Boolean = false,
    @SerialName("UserInfoChangeForbidden")
    val userInfoChangeForbidden: Boolean = false,
    @SerialName("CommunityLive")
    val communityLive: Boolean = false,
    @SerialName("RentalServerSummary")
    val rentalServerSummary: Boolean = false,
    @SerialName("UserInfoChangeForbidden:") // 网易你tm在干什么, 返回多打个冒号
    val disableProfileChange: Boolean = false,
    @SerialName("MomentSend")
    val momentSend: Boolean = false,
    @SerialName("UpdateSignature")
    val updateSignature: Boolean = false,
    @SerialName("MomentComment")
    val momentComment: Boolean = false,
    @SerialName("HomeCommunityEnabled")
    val homeCommunityEnabled: Boolean = false,
    @SerialName("SeasonModComment")
    val seasonModComment: Boolean = false,
    @SerialName("GreenCrystalLotteryEnabled")
    val greenCrystalLotteryEnabled: Boolean = false,
    @SerialName("LobbyGame")
    val lobbyGame: Boolean = false,
    @SerialName("VipMaintainEnabled")
    val vipMaintainEnabled: Boolean = false,
    @SerialName("LobbyVoiceForbidden")
    val lobbyVoiceForbidden: Boolean = false,
    @SerialName("ItemPackage")
    val itemPackage: Boolean = false,
    @SerialName("MomentPublicComment")
    val momentPublicComment: Boolean = false,
    @SerialName("DisablePackage")
    val disablePackage: Boolean = false,
    @SerialName("CommentNotice")
    val commentNotice: Boolean = false,
    @SerialName("ForumForbidden")
    val forumForbidden: Boolean = false,
    @SerialName("DeveloperPageComment")
    val developerPageComment: Boolean = false,
    @SerialName("ForbidTransferEnterRoom")
    val forbidTransferEnterRoom: Boolean = false,
    @SerialName("FriendApplyMsgForbidden")
    val friendApplyMsgForbidden: Boolean = false,
): X19AuthEntity()