// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.controller;

import ru.elementcraft.clans.model.PlayerKill;
import ru.elementcraft.clans.model.result.RecallResult;
import ru.elementcraft.clans.model.result.RenameClanResult;
import java.util.concurrent.CompletableFuture;
import ru.elementcraft.clans.model.result.ClanDisbandResult;
import ru.elementcraft.clans.model.result.ToggleClanEffectsResult;
import ru.elementcraft.clans.model.result.BuyExperienceBoostResult;
import ru.elementcraft.clans.model.result.BuyLevelResult;
import ru.elementcraft.clans.model.result.ClanLeaveResult;
import ru.elementcraft.clans.model.result.KickResult;
import ru.elementcraft.clans.model.MemberRole;
import ru.elementcraft.clans.model.PlayerDataSnapshot;
import java.util.List;
import ru.elementcraft.commons.paper.LocalOfflinePlayer;
import java.util.UUID;
import net.kyori.adventure.text.Component;
import ru.elementcraft.clans.model.result.ToggleFriendlyFireResult;
import me.lucko.helper.promise.Promise;
import ru.elementcraft.clans.model.result.ClanBankWithdrawResult;
import ru.elementcraft.clans.model.result.ClanBankDepositResult;
import ru.elementcraft.clans.model.ClanFeature;
import org.jetbrains.annotations.Nullable;
import kotlin.Unit;
import ru.elementcraft.clans.model.entity.PlayerData;
import kotlin.jvm.functions.Function2;
import ru.elementcraft.clans.model.result.InvitationRejectResult;
import ru.elementcraft.clans.model.result.InvitationAcceptResult;
import ru.elementcraft.clans.model.result.InvitationSendResult;
import ru.elementcraft.clans.model.ClanDataSnapshot;
import ru.elementcraft.clans.model.result.ClanCreateResult;
import ru.elementcraft.clans.model.Faction;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.Player;
import kotlin.Metadata;
import me.lucko.helper.terminable.module.TerminableModule;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0096\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000e
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u0006
                                                   \u0002\b\u0007
                                                   \u0002\u0010	
                                                   \u0002\b\u0004
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0002\b\b
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010 
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0011
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0004
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0007\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	H&J\b\u0010
                                                   \u001a\u00020\u000bH&J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\u0005H&J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007H&J\u0018\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u0007H&J*\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00072\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u0017H&J*\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u001a2\u0018\u0010\u0016\u001a\u0014\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00150\u0017H&J\u0018\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0007H&J\u0018\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020	H&J\u0018\u0010\u001f\u001a\u00020\u00152\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010 \u001a\u00020!H&J\u0010\u0010"\u001a\u00020\u001a2\u0006\u0010 \u001a\u00020!H&J\u0017\u0010#\u001a\u0004\u0018\u00010!2\u0006\u0010 \u001a\u00020!H&¢\u0006\u0002\u0010$J\u0017\u0010%\u001a\u0004\u0018\u00010!2\u0006\u0010&\u001a\u00020\u001aH&¢\u0006\u0002\u0010'J\u0017\u0010(\u001a\u0004\u0018\u00010)2\u0006\u0010 \u001a\u00020!H&¢\u0006\u0002\u0010*J\u0017\u0010+\u001a\u0004\u0018\u00010\u001a2\u0006\u0010 \u001a\u00020!H&¢\u0006\u0002\u0010,J\u0018\u0010-\u001a\u00020.2\u0006\u0010 \u001a\u00020!2\u0006\u0010/\u001a\u000200H&J\u0018\u00101\u001a\u0002022\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00103\u001a\u00020)H&J\u0018\u00104\u001a\u0002052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u00103\u001a\u00020)H&J\u0010\u00106\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0016\u00107\u001a\b\u0012\u0004\u0012\u00020.082\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u00109\u001a\u00020:2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010;\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010<\u001a\u00020\u0007H&J\u0012\u0010=\u001a\u0004\u0018\u00010>2\u0006\u0010?\u001a\u00020\u0005H&J\u0010\u0010@\u001a\u00020\u00152\u0006\u0010?\u001a\u00020\u0005H&J\u0010\u0010A\u001a\u00020!2\u0006\u0010B\u001a\u00020CH&J\u0010\u0010D\u001a\u00020!2\u0006\u0010B\u001a\u00020CH&J\u0010\u0010E\u001a\u00020)2\u0006\u0010B\u001a\u00020CH&J\u0017\u0010F\u001a\u0004\u0018\u00010)2\u0006\u0010\u0019\u001a\u00020\u001aH&¢\u0006\u0002\u0010GJ\u0018\u0010H\u001a\u00020\u00152\u0006\u0010I\u001a\u00020C2\u0006\u0010J\u001a\u00020CH&J\u0018\u0010K\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020LH&J\u0017\u0010M\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u0019\u001a\u00020\u001aH&¢\u0006\u0002\u0010NJ7\u0010O\u001a\b\u0012\u0004\u0012\u00020\u000b0P2\u0006\u0010Q\u001a\u00020\u001a2\u0006\u0010R\u001a\u00020\u001a2\u0012\u0010S\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020U0T"\u00020UH&¢\u0006\u0002\u0010VJ)\u0010W\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u00072\u0012\u0010S\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020U0T"\u00020UH&¢\u0006\u0002\u0010XJ+\u0010W\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0019\u001a\u00020\u001a2\u0012\u0010S\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020U0T"\u00020UH&¢\u0006\u0002\u0010YJ)\u0010Z\u001a\u00020[2\u0006\u0010B\u001a\u00020C2\u0012\u0010S\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020\0T"\u00020\H&¢\u0006\u0002\u0010]J \u0010^\u001a\u00020\u00152\u0006\u0010_\u001a\u00020C2\u0006\u0010J\u001a\u00020C2\u0006\u0010`\u001a\u00020aH&J\u0018\u0010b\u001a\u00020c2\u0006\u0010_\u001a\u00020C2\u0006\u0010d\u001a\u00020CH&J\u0010\u0010e\u001a\u00020f2\u0006\u0010_\u001a\u00020CH&J\u0010\u0010g\u001a\u00020h2\u0006\u0010I\u001a\u00020CH&J\u0018\u0010i\u001a\u00020j2\u0006\u0010I\u001a\u00020C2\u0006\u00103\u001a\u00020\u001aH&J\u0010\u0010k\u001a\u00020l2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0017\u0010m\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\b\u001a\u00020	H&¢\u0006\u0002\u0010nJ\u0010\u0010o\u001a\u00020p2\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010o\u001a\u00020p2\u0006\u0010\u0011\u001a\u00020\u0007H&J7\u0010q\u001a\b\u0012\u0004\u0012\u00020\u000b0P2\u0006\u0010Q\u001a\u00020\u001a2\u0006\u0010R\u001a\u00020\u001a2\u0012\u0010S\u001a
                                                   \u0012\u0006\b\u0001\u0012\u00020U0T"\u00020UH&¢\u0006\u0002\u0010VJ \u0010r\u001a\b\u0012\u0004\u0012\u00020\u00070s2\u0006\u0010?\u001a\u00020\u00052\b\u0010t\u001a\u0004\u0018\u00010\u0007H&J\u0018\u0010u\u001a\u00020v2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&J\u0010\u0010w\u001a\u00020x2\u0006\u0010I\u001a\u00020CH&J\u0010\u0010y\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0018\u0010z\u001a\u00020\u00152\u0006\u0010I\u001a\u00020C2\u0006\u0010J\u001a\u00020CH&J\u0010\u0010{\u001a\u00020\u00152\u0006\u0010I\u001a\u00020CH&J\u0010\u0010|\u001a\u00020\u00152\u0006\u0010B\u001a\u00020CH&J\u0010\u0010}\u001a\u00020\u00152\u0006\u0010~\u001a\u00020\u007fH&J\u0011\u0010\u0080\u0001\u001a\u00020\u00152\u0006\u0010B\u001a\u00020CH&J\u0011\u0010\u0081\u0001\u001a\u00020\u00152\u0006\u0010B\u001a\u00020CH&J	\u0010\u0082\u0001\u001a\u00020\u0015H&J\u0012\u0010\u0083\u0001\u001a\u00020!2\u0007\u0010\u0084\u0001\u001a\u00020\u001aH&J\u0011\u0010\u0085\u0001\u001a\u00020\u00182\u0006\u0010B\u001a\u00020CH&\u00f8\u0001\u0000\u0082\u0002\u0006
                                                   \u0004\b!0\u0001¨\u0006\u0086\u0001\u00c0\u0006\u0001""" }, d2 = { "Lru/elementcraft/clans/controller/ClanController;", "Lme/lucko/helper/terminable/module/TerminableModule;", "createClan", "Lru/elementcraft/clans/model/result/ClanCreateResult;", "caller", "Lorg/bukkit/entity/Player;", "rawName", "", "faction", "Lru/elementcraft/clans/model/Faction;", "createRandomClan", "Lru/elementcraft/clans/model/ClanDataSnapshot;", "invite", "Lru/elementcraft/clans/model/result/InvitationSendResult;", "target", "acceptInvitation", "Lru/elementcraft/clans/model/result/InvitationAcceptResult;", "clanName", "rejectInvitation", "Lru/elementcraft/clans/model/result/InvitationRejectResult;", "forEachOnlineMember", "", "action", "Lkotlin/Function2;", "Lru/elementcraft/clans/model/entity/PlayerData;", "clanId", "", "sendClanChatMessage", "sender", "content", "changeFaction", "setExperience", "experience", "", "getClanLevel", "getExperienceUntilNextLevel", "(D)Ljava/lang/Double;", "getExperienceForLevel", "level", "(I)Ljava/lang/Double;", "getClanBankLimit", "", "(D)Ljava/lang/Long;", "getClanChestSlots", "(D)Ljava/lang/Integer;", "isClanFeatureAccessible", "", "feature", "Lru/elementcraft/clans/model/ClanFeature;", "depositToClanBank", "Lru/elementcraft/clans/model/result/ClanBankDepositResult;", "amount", "withdrawFromClanBank", "Lru/elementcraft/clans/model/result/ClanBankWithdrawResult;", "setClanHome", "teleportToClanHome", "Lme/lucko/helper/promise/Promise;", "toggleFriendlyFire", "Lru/elementcraft/clans/model/result/ToggleFriendlyFireResult;", "broadcastClanMessage", "text", "fetchBroadcastMessageFor", "Lnet/kyori/adventure/text/Component;", "player", "openClanChest", "getPlayerDeathRating", "playerUuid", "Ljava/util/UUID;", "getPlayerKillRating", "getPlayerTotalRating", "getClanTotalRating", "(I)Ljava/lang/Long;", "mute", "callerUuid", "targetUuid", "unmute", "Lru/elementcraft/commons/paper/LocalOfflinePlayer;", "getClanRatingTopPosition", "(I)Ljava/lang/Integer;", "getRatingTop", "", "skip", "limit", "parameters", "", "Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;", "(II[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Ljava/util/List;", "getClanInformation", "(Ljava/lang/String;[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Lru/elementcraft/clans/model/ClanDataSnapshot;", "(I[Lru/elementcraft/clans/model/ClanDataSnapshot$Parameters;)Lru/elementcraft/clans/model/ClanDataSnapshot;", "getPlayerInformation", "Lru/elementcraft/clans/model/PlayerDataSnapshot;", "Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;", "(Ljava/util/UUID;[Lru/elementcraft/clans/model/PlayerDataSnapshot$Parameters;)Lru/elementcraft/clans/model/PlayerDataSnapshot;", "setRole", "callerUUID", "role", "Lru/elementcraft/clans/model/MemberRole;", "kick", "Lru/elementcraft/clans/model/result/KickResult;", "targetUUID", "leaveClan", "Lru/elementcraft/clans/model/result/ClanLeaveResult;", "buyLevel", "Lru/elementcraft/clans/model/result/BuyLevelResult;", "buyExpBoost", "Lru/elementcraft/clans/model/result/BuyExperienceBoostResult;", "toggleClanEffects", "Lru/elementcraft/clans/model/result/ToggleClanEffectsResult;", "getCachedFactionLeaderClanId", "(Lru/elementcraft/clans/model/Faction;)Ljava/lang/Integer;", "disbandClan", "Lru/elementcraft/clans/model/result/ClanDisbandResult;", "getClanTopByExperience", "inputUniqueClanName", "Ljava/util/concurrent/CompletableFuture;", "currentName", "renameClan", "Lru/elementcraft/clans/model/result/RenameClanResult;", "recall", "Lru/elementcraft/clans/model/result/RecallResult;", "recallAccept", "transfer", "toggleFactionLeaderPrefix", "handleDeath", "handlePlayerKill", "playerKill", "Lru/elementcraft/clans/model/PlayerKill;", "enableClanChatSpy", "disableClanChatSpy", "updateClanRatingTop", "getPassiveExpGainPerMinute", "boostCount", "getPlayerData", "element-clans" })
public interface ClanController extends TerminableModule
{
    @NotNull
    ClanCreateResult createClan(@NotNull final Player caller, @NotNull final String rawName, @NotNull final Faction faction);
    
    @NotNull
    ClanDataSnapshot createRandomClan();
    
    @NotNull
    InvitationSendResult invite(@NotNull final Player caller, @NotNull final Player target);
    
    @NotNull
    InvitationAcceptResult acceptInvitation(@NotNull final Player caller, @NotNull final String clanName);
    
    @NotNull
    InvitationRejectResult rejectInvitation(@NotNull final Player caller, @NotNull final String clanName);
    
    void forEachOnlineMember(@NotNull final String clanName, @NotNull final Function2<? super PlayerData, ? super Player, Unit> action);
    
    void forEachOnlineMember(final int clanId, @NotNull final Function2<? super PlayerData, ? super Player, Unit> action);
    
    void sendClanChatMessage(@NotNull final Player sender, @NotNull final String content);
    
    void changeFaction(@NotNull final String clanName, @NotNull final Faction faction);
    
    void setExperience(@NotNull final String clanName, final double experience);
    
    int getClanLevel(final double experience);
    
    @Nullable
    Double getExperienceUntilNextLevel(final double experience);
    
    @Nullable
    Double getExperienceForLevel(final int level);
    
    @Nullable
    Long getClanBankLimit(final double experience);
    
    @Nullable
    Integer getClanChestSlots(final double experience);
    
    boolean isClanFeatureAccessible(final double experience, @NotNull final ClanFeature feature);
    
    @NotNull
    ClanBankDepositResult depositToClanBank(@NotNull final Player caller, final long amount);
    
    @NotNull
    ClanBankWithdrawResult withdrawFromClanBank(@NotNull final Player caller, final long amount);
    
    void setClanHome(@NotNull final Player caller);
    
    @NotNull
    Promise<Boolean> teleportToClanHome(@NotNull final Player caller);
    
    @NotNull
    ToggleFriendlyFireResult toggleFriendlyFire(@NotNull final Player caller);
    
    void broadcastClanMessage(@NotNull final Player caller, @NotNull final String text);
    
    @Nullable
    Component fetchBroadcastMessageFor(@NotNull final Player player);
    
    void openClanChest(@NotNull final Player player);
    
    double getPlayerDeathRating(@NotNull final UUID playerUuid);
    
    double getPlayerKillRating(@NotNull final UUID playerUuid);
    
    long getPlayerTotalRating(@NotNull final UUID playerUuid);
    
    @Nullable
    Long getClanTotalRating(final int clanId);
    
    void mute(@NotNull final UUID callerUuid, @NotNull final UUID targetUuid);
    
    void unmute(@NotNull final Player caller, @NotNull final LocalOfflinePlayer target);
    
    @Nullable
    Integer getClanRatingTopPosition(final int clanId);
    
    @NotNull
    List<ClanDataSnapshot> getRatingTop(final int skip, final int limit, @NotNull final ClanDataSnapshot.Parameters... parameters);
    
    @NotNull
    ClanDataSnapshot getClanInformation(@NotNull final String clanName, @NotNull final ClanDataSnapshot.Parameters... parameters);
    
    @Nullable
    ClanDataSnapshot getClanInformation(final int clanId, @NotNull final ClanDataSnapshot.Parameters... parameters);
    
    @NotNull
    PlayerDataSnapshot getPlayerInformation(@NotNull final UUID playerUuid, @NotNull final PlayerDataSnapshot.Parameters... parameters);
    
    void setRole(@NotNull final UUID callerUUID, @NotNull final UUID targetUuid, @NotNull final MemberRole role);
    
    @NotNull
    KickResult kick(@NotNull final UUID callerUUID, @NotNull final UUID targetUUID);
    
    @NotNull
    ClanLeaveResult leaveClan(@NotNull final UUID callerUUID);
    
    @NotNull
    BuyLevelResult buyLevel(@NotNull final UUID callerUuid);
    
    @NotNull
    BuyExperienceBoostResult buyExpBoost(@NotNull final UUID callerUuid, final int amount);
    
    @NotNull
    ToggleClanEffectsResult toggleClanEffects(@NotNull final Player caller);
    
    @Nullable
    Integer getCachedFactionLeaderClanId(@NotNull final Faction faction);
    
    @NotNull
    ClanDisbandResult disbandClan(@NotNull final Player caller);
    
    @NotNull
    ClanDisbandResult disbandClan(@NotNull final String clanName);
    
    @NotNull
    List<ClanDataSnapshot> getClanTopByExperience(final int skip, final int limit, @NotNull final ClanDataSnapshot.Parameters... parameters);
    
    @NotNull
    CompletableFuture<String> inputUniqueClanName(@NotNull final Player player, @Nullable final String currentName);
    
    @NotNull
    RenameClanResult renameClan(@NotNull final Player caller, @NotNull final String rawName);
    
    @NotNull
    RecallResult recall(@NotNull final UUID callerUuid);
    
    void recallAccept(@NotNull final Player caller);
    
    void transfer(@NotNull final UUID callerUuid, @NotNull final UUID targetUuid);
    
    void toggleFactionLeaderPrefix(@NotNull final UUID callerUuid);
    
    void handleDeath(@NotNull final UUID playerUuid);
    
    void handlePlayerKill(@NotNull final PlayerKill playerKill);
    
    void enableClanChatSpy(@NotNull final UUID playerUuid);
    
    void disableClanChatSpy(@NotNull final UUID playerUuid);
    
    void updateClanRatingTop();
    
    double getPassiveExpGainPerMinute(final int boostCount);
    
    @NotNull
    PlayerData getPlayerData(@NotNull final UUID playerUuid);
}
