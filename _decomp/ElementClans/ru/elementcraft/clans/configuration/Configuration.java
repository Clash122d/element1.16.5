// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.clans.configuration;

import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.NoWhenBranchMatchedException;
import org.jetbrains.annotations.Nullable;
import ru.elementcraft.commons.paper.configuration.configurate.type.ItemConfiguration;
import ru.elementcraft.commons.paper.configuration.configurate.type.BossBarConfiguration;
import me.lucko.helper.serialize.Position;
import me.lucko.helper.serialize.Point;
import kotlin.collections.MapsKt;
import kotlin.TuplesKt;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapperKt;
import net.kyori.adventure.text.minimessage.MiniMessage;
import ru.elementcraft.commons.paper.ExtensionsKt;
import net.kyori.adventure.text.minimessage.tag.resolver.TagResolver;
import net.kyori.adventure.text.ComponentLike;
import kotlin.Pair;
import kotlin.collections.SetsKt;
import ru.elementcraft.commons.universal.configuration.configurate.type.RedisConfiguration;
import java.time.ZoneOffset;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.block.Biome;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import ru.elementcraft.clans.model.Faction;
import java.util.Map;
import java.util.Set;
import java.time.ZoneId;
import org.jetbrains.annotations.NotNull;
import java.time.Duration;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.objectmapping.ConfigSerializable;

@ConfigSerializable
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000p
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0010\u0006
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u000e
                                                   \u0002\b	
                                                   \u0002\u0010"
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0002\b\u0007
                                                   \u0002\u0010$
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\b\\b\u0087\b\u0018\u00002\u00020\u0001:\b\u008a\u0001\u008b\u0001\u008c\u0001\u008d\u0001B\u0085\u0003\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010	\u001a\u00020
                                                   \u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0005\u0012\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a\u0012\b\b\u0002\u0010\u001b\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001d\u001a\u00020\b\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001c\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001c\u0012\b\b\u0002\u0010 \u001a\u00020\u001c\u0012\b\b\u0002\u0010!\u001a\u00020\u0010\u0012\b\b\u0002\u0010"\u001a\u00020\u0010\u0012\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$\u0012\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0$\u0012\b\b\u0002\u0010(\u001a\u00020)\u0012\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u001a\u0012\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a\u0012\b\b\u0002\u0010-\u001a\u00020.\u0012\b\b\u0002\u0010/\u001a\u00020\u0005\u0012\b\b\u0002\u00100\u001a\u00020\b\u0012\b\b\u0002\u00101\u001a\u000202¢\u0006\u0004\b3\u00104J	\u0010c\u001a\u00020\u0003H\u00c6\u0003J	\u0010d\u001a\u00020\u0005H\u00c6\u0003J	\u0010e\u001a\u00020\u0005H\u00c6\u0003J	\u0010f\u001a\u00020\bH\u00c6\u0003J	\u0010g\u001a\u00020
                                                   H\u00c6\u0003J	\u0010h\u001a\u00020\fH\u00c6\u0003J	\u0010i\u001a\u00020\bH\u00c6\u0003J	\u0010j\u001a\u00020\u0005H\u00c6\u0003J	\u0010k\u001a\u00020\u0010H\u00c6\u0003J	\u0010l\u001a\u00020\u0010H\u00c6\u0003J	\u0010m\u001a\u00020\u0010H\u00c6\u0003J	\u0010n\u001a\u00020\u0005H\u00c6\u0003J	\u0010o\u001a\u00020\u0005H\u00c6\u0003J	\u0010p\u001a\u00020\u0005H\u00c6\u0003J	\u0010q\u001a\u00020\u0005H\u00c6\u0003J	\u0010r\u001a\u00020\u0005H\u00c6\u0003J	\u0010s\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010t\u001a\b\u0012\u0004\u0012\u00020\u00100\u001aH\u00c6\u0003J	\u0010u\u001a\u00020\u001cH\u00c6\u0003J	\u0010v\u001a\u00020\bH\u00c6\u0003J	\u0010w\u001a\u00020\u001cH\u00c6\u0003J	\u0010x\u001a\u00020\u001cH\u00c6\u0003J	\u0010y\u001a\u00020\u001cH\u00c6\u0003J	\u0010z\u001a\u00020\u0010H\u00c6\u0003J	\u0010{\u001a\u00020\u0010H\u00c6\u0003J\u0015\u0010|\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$H\u00c6\u0003J\u0015\u0010}\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0$H\u00c6\u0003J	\u0010~\u001a\u00020)H\u00c6\u0003J\u000f\u0010\u007f\u001a\b\u0012\u0004\u0012\u00020+0\u001aH\u00c6\u0003J\u0010\u0010\u0080\u0001\u001a\b\u0012\u0004\u0012\u00020\u00100\u001aH\u00c6\u0003J
                                                   \u0010\u0081\u0001\u001a\u00020.H\u00c6\u0003J
                                                   \u0010\u0082\u0001\u001a\u00020\u0005H\u00c6\u0003J
                                                   \u0010\u0083\u0001\u001a\u00020\bH\u00c6\u0003J
                                                   \u0010\u0084\u0001\u001a\u000202H\u00c6\u0003J\u0088\u0003\u0010\u0085\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010	\u001a\u00020
                                                   2\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\b2\b\b\u0002\u0010\u000e\u001a\u00020\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0014\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0016\u001a\u00020\u00052\b\b\u0002\u0010\u0017\u001a\u00020\u00052\b\b\u0002\u0010\u0018\u001a\u00020\u00052\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a2\b\b\u0002\u0010\u001b\u001a\u00020\u001c2\b\b\u0002\u0010\u001d\u001a\u00020\b2\b\b\u0002\u0010\u001e\u001a\u00020\u001c2\b\b\u0002\u0010\u001f\u001a\u00020\u001c2\b\b\u0002\u0010 \u001a\u00020\u001c2\b\b\u0002\u0010!\u001a\u00020\u00102\b\b\u0002\u0010"\u001a\u00020\u00102\u0014\b\u0002\u0010#\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$2\u0014\b\u0002\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0$2\b\b\u0002\u0010(\u001a\u00020)2\u000e\b\u0002\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u001a2\u000e\b\u0002\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a2\b\b\u0002\u0010-\u001a\u00020.2\b\b\u0002\u0010/\u001a\u00020\u00052\b\b\u0002\u00100\u001a\u00020\b2\b\b\u0002\u00101\u001a\u000202H\u00c6\u0001J\u0015\u0010\u0086\u0001\u001a\u00020\u00032	\u0010\u0087\u0001\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J
                                                   \u0010\u0088\u0001\u001a\u00020\u001cH\u00d6\u0001J
                                                   \u0010\u0089\u0001\u001a\u00020\u0010H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b5\u00106R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b7\u00108R\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b9\u00108R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b
                                                   \u0000\u001a\u0004\b:\u0010;R\u0011\u0010	\u001a\u00020
                                                   ¢\u0006\b
                                                   \u0000\u001a\u0004\b<\u0010=R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b
                                                   \u0000\u001a\u0004\b>\u0010?R\u0011\u0010\r\u001a\u00020\b¢\u0006\b
                                                   \u0000\u001a\u0004\b@\u0010;R\u0011\u0010\u000e\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\bA\u00108R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b
                                                   \u0000\u001a\u0004\bB\u0010CR\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b
                                                   \u0000\u001a\u0004\bD\u0010CR\u0011\u0010\u0012\u001a\u00020\u0010¢\u0006\b
                                                   \u0000\u001a\u0004\bE\u0010CR\u0011\u0010\u0013\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\bF\u00108R\u0011\u0010\u0014\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\bG\u00108R\u0011\u0010\u0015\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\bH\u00108R\u0011\u0010\u0016\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\bI\u00108R\u0011\u0010\u0017\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\bJ\u00108R\u0011\u0010\u0018\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\bK\u00108R\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a¢\u0006\b
                                                   \u0000\u001a\u0004\bL\u0010MR\u0011\u0010\u001b\u001a\u00020\u001c¢\u0006\b
                                                   \u0000\u001a\u0004\bN\u0010OR\u0011\u0010\u001d\u001a\u00020\b¢\u0006\b
                                                   \u0000\u001a\u0004\bP\u0010;R\u0011\u0010\u001e\u001a\u00020\u001c¢\u0006\b
                                                   \u0000\u001a\u0004\bQ\u0010OR\u0011\u0010\u001f\u001a\u00020\u001c¢\u0006\b
                                                   \u0000\u001a\u0004\bR\u0010OR\u0011\u0010 \u001a\u00020\u001c¢\u0006\b
                                                   \u0000\u001a\u0004\bS\u0010OR\u0011\u0010!\u001a\u00020\u0010¢\u0006\b
                                                   \u0000\u001a\u0004\bT\u0010CR\u0011\u0010"\u001a\u00020\u0010¢\u0006\b
                                                   \u0000\u001a\u0004\bU\u0010CR\u001d\u0010#\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020&0$¢\u0006\b
                                                   \u0000\u001a\u0004\bV\u0010WR\u001d\u0010'\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c0$¢\u0006\b
                                                   \u0000\u001a\u0004\bX\u0010WR\u0011\u0010(\u001a\u00020)¢\u0006\b
                                                   \u0000\u001a\u0004\bY\u0010ZR\u0017\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u001a¢\u0006\b
                                                   \u0000\u001a\u0004\b[\u0010MR\u0017\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00100\u001a¢\u0006\b
                                                   \u0000\u001a\u0004\b\\u0010MR\u0011\u0010-\u001a\u00020.¢\u0006\b
                                                   \u0000\u001a\u0004\b]\u0010^R\u0011\u0010/\u001a\u00020\u0005¢\u0006\b
                                                   \u0000\u001a\u0004\b_\u00108R\u0011\u00100\u001a\u00020\b¢\u0006\b
                                                   \u0000\u001a\u0004\b`\u0010;R\u0011\u00101\u001a\u000202¢\u0006\b
                                                   \u0000\u001a\u0004\ba\u0010b¨\u0006\u008e\u0001""" }, d2 = { "Lru/elementcraft/clans/configuration/Configuration;", "", "userErrorDebugMode", "", "guiNormalUpdateRate", "Ljava/time/Duration;", "guiFastUpdateRate", "cometDestroyExperience", "", "timeZone", "Ljava/time/ZoneId;", "redis", "Lru/elementcraft/clans/configuration/Configuration$RedisConfig;", "clanCreationPrice", "inviteReceiveCooldown", "clanChatFormat", "", "clanChatSpyFormat", "clanBroadcastFormat", "clanChestSaveRate", "clanRatingTopUpdateRate", "clanChatCooldown", "broadcastCooldown", "recallCooldown", "recallLiveTime", "clanHomeForbiddenWorlds", "", "expBoostPrice", "", "expBoostValue", "levelPrice", "clanNameLengthMin", "clanNameLengthMax", "placeholderClanEmpty", "placeholderClanDisplayNameFormat", "placeholderClanStarFormat", "", "Lru/elementcraft/clans/model/Faction;", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "clanLevelExperience", "factionLeaders", "Lru/elementcraft/clans/configuration/Configuration$FactionLeaders;", "waterBiomes", "Lorg/bukkit/block/Biome;", "passiveExperienceDisabledWorlds", "factionPlaceholders", "Lru/elementcraft/clans/configuration/Configuration$FactionPlaceholders;", "passiveExpTickRate", "passiveExpAmountPerMinute", "wars", "Lru/elementcraft/clans/configuration/Configuration$Wars;", "<init>", "(ZLjava/time/Duration;Ljava/time/Duration;DLjava/time/ZoneId;Lru/elementcraft/clans/configuration/Configuration$RedisConfig;DLjava/time/Duration;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/Duration;Ljava/time/Duration;Ljava/time/Duration;Ljava/time/Duration;Ljava/time/Duration;Ljava/time/Duration;Ljava/util/Set;IDIIILjava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/util/Map;Lru/elementcraft/clans/configuration/Configuration$FactionLeaders;Ljava/util/Set;Ljava/util/Set;Lru/elementcraft/clans/configuration/Configuration$FactionPlaceholders;Ljava/time/Duration;DLru/elementcraft/clans/configuration/Configuration$Wars;)V", "getUserErrorDebugMode", "()Z", "getGuiNormalUpdateRate", "()Ljava/time/Duration;", "getGuiFastUpdateRate", "getCometDestroyExperience", "()D", "getTimeZone", "()Ljava/time/ZoneId;", "getRedis", "()Lru/elementcraft/clans/configuration/Configuration$RedisConfig;", "getClanCreationPrice", "getInviteReceiveCooldown", "getClanChatFormat", "()Ljava/lang/String;", "getClanChatSpyFormat", "getClanBroadcastFormat", "getClanChestSaveRate", "getClanRatingTopUpdateRate", "getClanChatCooldown", "getBroadcastCooldown", "getRecallCooldown", "getRecallLiveTime", "getClanHomeForbiddenWorlds", "()Ljava/util/Set;", "getExpBoostPrice", "()I", "getExpBoostValue", "getLevelPrice", "getClanNameLengthMin", "getClanNameLengthMax", "getPlaceholderClanEmpty", "getPlaceholderClanDisplayNameFormat", "getPlaceholderClanStarFormat", "()Ljava/util/Map;", "getClanLevelExperience", "getFactionLeaders", "()Lru/elementcraft/clans/configuration/Configuration$FactionLeaders;", "getWaterBiomes", "getPassiveExperienceDisabledWorlds", "getFactionPlaceholders", "()Lru/elementcraft/clans/configuration/Configuration$FactionPlaceholders;", "getPassiveExpTickRate", "getPassiveExpAmountPerMinute", "getWars", "()Lru/elementcraft/clans/configuration/Configuration$Wars;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "component32", "component33", "component34", "copy", "equals", "other", "hashCode", "toString", "RedisConfig", "FactionLeaders", "FactionPlaceholders", "Wars", "element-clans" })
public final class Configuration
{
    private final boolean userErrorDebugMode;
    @NotNull
    private final Duration guiNormalUpdateRate;
    @NotNull
    private final Duration guiFastUpdateRate;
    private final double cometDestroyExperience;
    @NotNull
    private final ZoneId timeZone;
    @NotNull
    private final RedisConfig redis;
    private final double clanCreationPrice;
    @NotNull
    private final Duration inviteReceiveCooldown;
    @NotNull
    private final String clanChatFormat;
    @NotNull
    private final String clanChatSpyFormat;
    @NotNull
    private final String clanBroadcastFormat;
    @NotNull
    private final Duration clanChestSaveRate;
    @NotNull
    private final Duration clanRatingTopUpdateRate;
    @NotNull
    private final Duration clanChatCooldown;
    @NotNull
    private final Duration broadcastCooldown;
    @NotNull
    private final Duration recallCooldown;
    @NotNull
    private final Duration recallLiveTime;
    @NotNull
    private final Set<String> clanHomeForbiddenWorlds;
    private final int expBoostPrice;
    private final double expBoostValue;
    private final int levelPrice;
    private final int clanNameLengthMin;
    private final int clanNameLengthMax;
    @NotNull
    private final String placeholderClanEmpty;
    @NotNull
    private final String placeholderClanDisplayNameFormat;
    @NotNull
    private final Map<Faction, ComponentWrapper> placeholderClanStarFormat;
    @NotNull
    private final Map<Integer, Integer> clanLevelExperience;
    @NotNull
    private final FactionLeaders factionLeaders;
    @NotNull
    private final Set<Biome> waterBiomes;
    @NotNull
    private final Set<String> passiveExperienceDisabledWorlds;
    @NotNull
    private final FactionPlaceholders factionPlaceholders;
    @NotNull
    private final Duration passiveExpTickRate;
    private final double passiveExpAmountPerMinute;
    @NotNull
    private final Wars wars;
    
    public Configuration(final boolean userErrorDebugMode, @NotNull final Duration guiNormalUpdateRate, @NotNull final Duration guiFastUpdateRate, final double cometDestroyExperience, @NotNull final ZoneId timeZone, @NotNull final RedisConfig redis, final double clanCreationPrice, @NotNull final Duration inviteReceiveCooldown, @NotNull final String clanChatFormat, @NotNull final String clanChatSpyFormat, @NotNull final String clanBroadcastFormat, @NotNull final Duration clanChestSaveRate, @NotNull final Duration clanRatingTopUpdateRate, @NotNull final Duration clanChatCooldown, @NotNull final Duration broadcastCooldown, @NotNull final Duration recallCooldown, @NotNull final Duration recallLiveTime, @NotNull final Set<String> clanHomeForbiddenWorlds, final int expBoostPrice, final double expBoostValue, final int levelPrice, final int clanNameLengthMin, final int clanNameLengthMax, @NotNull final String placeholderClanEmpty, @NotNull final String placeholderClanDisplayNameFormat, @NotNull final Map<Faction, ComponentWrapper> placeholderClanStarFormat, @NotNull final Map<Integer, Integer> clanLevelExperience, @NotNull final FactionLeaders factionLeaders, @NotNull final Set<? extends Biome> waterBiomes, @NotNull final Set<String> passiveExperienceDisabledWorlds, @NotNull final FactionPlaceholders factionPlaceholders, @NotNull final Duration passiveExpTickRate, final double passiveExpAmountPerMinute, @NotNull final Wars wars) {
        Intrinsics.checkNotNullParameter((Object)guiNormalUpdateRate, "guiNormalUpdateRate");
        Intrinsics.checkNotNullParameter((Object)guiFastUpdateRate, "guiFastUpdateRate");
        Intrinsics.checkNotNullParameter((Object)timeZone, "timeZone");
        Intrinsics.checkNotNullParameter((Object)redis, "redis");
        Intrinsics.checkNotNullParameter((Object)inviteReceiveCooldown, "inviteReceiveCooldown");
        Intrinsics.checkNotNullParameter((Object)clanChatFormat, "clanChatFormat");
        Intrinsics.checkNotNullParameter((Object)clanChatSpyFormat, "clanChatSpyFormat");
        Intrinsics.checkNotNullParameter((Object)clanBroadcastFormat, "clanBroadcastFormat");
        Intrinsics.checkNotNullParameter((Object)clanChestSaveRate, "clanChestSaveRate");
        Intrinsics.checkNotNullParameter((Object)clanRatingTopUpdateRate, "clanRatingTopUpdateRate");
        Intrinsics.checkNotNullParameter((Object)clanChatCooldown, "clanChatCooldown");
        Intrinsics.checkNotNullParameter((Object)broadcastCooldown, "broadcastCooldown");
        Intrinsics.checkNotNullParameter((Object)recallCooldown, "recallCooldown");
        Intrinsics.checkNotNullParameter((Object)recallLiveTime, "recallLiveTime");
        Intrinsics.checkNotNullParameter((Object)clanHomeForbiddenWorlds, "clanHomeForbiddenWorlds");
        Intrinsics.checkNotNullParameter((Object)placeholderClanEmpty, "placeholderClanEmpty");
        Intrinsics.checkNotNullParameter((Object)placeholderClanDisplayNameFormat, "placeholderClanDisplayNameFormat");
        Intrinsics.checkNotNullParameter((Object)placeholderClanStarFormat, "placeholderClanStarFormat");
        Intrinsics.checkNotNullParameter((Object)clanLevelExperience, "clanLevelExperience");
        Intrinsics.checkNotNullParameter((Object)factionLeaders, "factionLeaders");
        Intrinsics.checkNotNullParameter((Object)waterBiomes, "waterBiomes");
        Intrinsics.checkNotNullParameter((Object)passiveExperienceDisabledWorlds, "passiveExperienceDisabledWorlds");
        Intrinsics.checkNotNullParameter((Object)factionPlaceholders, "factionPlaceholders");
        Intrinsics.checkNotNullParameter((Object)passiveExpTickRate, "passiveExpTickRate");
        Intrinsics.checkNotNullParameter((Object)wars, "wars");
        this.userErrorDebugMode = userErrorDebugMode;
        this.guiNormalUpdateRate = guiNormalUpdateRate;
        this.guiFastUpdateRate = guiFastUpdateRate;
        this.cometDestroyExperience = cometDestroyExperience;
        this.timeZone = timeZone;
        this.redis = redis;
        this.clanCreationPrice = clanCreationPrice;
        this.inviteReceiveCooldown = inviteReceiveCooldown;
        this.clanChatFormat = clanChatFormat;
        this.clanChatSpyFormat = clanChatSpyFormat;
        this.clanBroadcastFormat = clanBroadcastFormat;
        this.clanChestSaveRate = clanChestSaveRate;
        this.clanRatingTopUpdateRate = clanRatingTopUpdateRate;
        this.clanChatCooldown = clanChatCooldown;
        this.broadcastCooldown = broadcastCooldown;
        this.recallCooldown = recallCooldown;
        this.recallLiveTime = recallLiveTime;
        this.clanHomeForbiddenWorlds = clanHomeForbiddenWorlds;
        this.expBoostPrice = expBoostPrice;
        this.expBoostValue = expBoostValue;
        this.levelPrice = levelPrice;
        this.clanNameLengthMin = clanNameLengthMin;
        this.clanNameLengthMax = clanNameLengthMax;
        this.placeholderClanEmpty = placeholderClanEmpty;
        this.placeholderClanDisplayNameFormat = placeholderClanDisplayNameFormat;
        this.placeholderClanStarFormat = placeholderClanStarFormat;
        this.clanLevelExperience = clanLevelExperience;
        this.factionLeaders = factionLeaders;
        this.waterBiomes = (Set<Biome>)waterBiomes;
        this.passiveExperienceDisabledWorlds = passiveExperienceDisabledWorlds;
        this.factionPlaceholders = factionPlaceholders;
        this.passiveExpTickRate = passiveExpTickRate;
        this.passiveExpAmountPerMinute = passiveExpAmountPerMinute;
        this.wars = wars;
    }
    
    public final boolean getUserErrorDebugMode() {
        return this.userErrorDebugMode;
    }
    
    @NotNull
    public final Duration getGuiNormalUpdateRate() {
        return this.guiNormalUpdateRate;
    }
    
    @NotNull
    public final Duration getGuiFastUpdateRate() {
        return this.guiFastUpdateRate;
    }
    
    public final double getCometDestroyExperience() {
        return this.cometDestroyExperience;
    }
    
    @NotNull
    public final ZoneId getTimeZone() {
        return this.timeZone;
    }
    
    @NotNull
    public final RedisConfig getRedis() {
        return this.redis;
    }
    
    public final double getClanCreationPrice() {
        return this.clanCreationPrice;
    }
    
    @NotNull
    public final Duration getInviteReceiveCooldown() {
        return this.inviteReceiveCooldown;
    }
    
    @NotNull
    public final String getClanChatFormat() {
        return this.clanChatFormat;
    }
    
    @NotNull
    public final String getClanChatSpyFormat() {
        return this.clanChatSpyFormat;
    }
    
    @NotNull
    public final String getClanBroadcastFormat() {
        return this.clanBroadcastFormat;
    }
    
    @NotNull
    public final Duration getClanChestSaveRate() {
        return this.clanChestSaveRate;
    }
    
    @NotNull
    public final Duration getClanRatingTopUpdateRate() {
        return this.clanRatingTopUpdateRate;
    }
    
    @NotNull
    public final Duration getClanChatCooldown() {
        return this.clanChatCooldown;
    }
    
    @NotNull
    public final Duration getBroadcastCooldown() {
        return this.broadcastCooldown;
    }
    
    @NotNull
    public final Duration getRecallCooldown() {
        return this.recallCooldown;
    }
    
    @NotNull
    public final Duration getRecallLiveTime() {
        return this.recallLiveTime;
    }
    
    @NotNull
    public final Set<String> getClanHomeForbiddenWorlds() {
        return this.clanHomeForbiddenWorlds;
    }
    
    public final int getExpBoostPrice() {
        return this.expBoostPrice;
    }
    
    public final double getExpBoostValue() {
        return this.expBoostValue;
    }
    
    public final int getLevelPrice() {
        return this.levelPrice;
    }
    
    public final int getClanNameLengthMin() {
        return this.clanNameLengthMin;
    }
    
    public final int getClanNameLengthMax() {
        return this.clanNameLengthMax;
    }
    
    @NotNull
    public final String getPlaceholderClanEmpty() {
        return this.placeholderClanEmpty;
    }
    
    @NotNull
    public final String getPlaceholderClanDisplayNameFormat() {
        return this.placeholderClanDisplayNameFormat;
    }
    
    @NotNull
    public final Map<Faction, ComponentWrapper> getPlaceholderClanStarFormat() {
        return this.placeholderClanStarFormat;
    }
    
    @NotNull
    public final Map<Integer, Integer> getClanLevelExperience() {
        return this.clanLevelExperience;
    }
    
    @NotNull
    public final FactionLeaders getFactionLeaders() {
        return this.factionLeaders;
    }
    
    @NotNull
    public final Set<Biome> getWaterBiomes() {
        return this.waterBiomes;
    }
    
    @NotNull
    public final Set<String> getPassiveExperienceDisabledWorlds() {
        return this.passiveExperienceDisabledWorlds;
    }
    
    @NotNull
    public final FactionPlaceholders getFactionPlaceholders() {
        return this.factionPlaceholders;
    }
    
    @NotNull
    public final Duration getPassiveExpTickRate() {
        return this.passiveExpTickRate;
    }
    
    public final double getPassiveExpAmountPerMinute() {
        return this.passiveExpAmountPerMinute;
    }
    
    @NotNull
    public final Wars getWars() {
        return this.wars;
    }
    
    public final boolean component1() {
        return this.userErrorDebugMode;
    }
    
    @NotNull
    public final Duration component2() {
        return this.guiNormalUpdateRate;
    }
    
    @NotNull
    public final Duration component3() {
        return this.guiFastUpdateRate;
    }
    
    public final double component4() {
        return this.cometDestroyExperience;
    }
    
    @NotNull
    public final ZoneId component5() {
        return this.timeZone;
    }
    
    @NotNull
    public final RedisConfig component6() {
        return this.redis;
    }
    
    public final double component7() {
        return this.clanCreationPrice;
    }
    
    @NotNull
    public final Duration component8() {
        return this.inviteReceiveCooldown;
    }
    
    @NotNull
    public final String component9() {
        return this.clanChatFormat;
    }
    
    @NotNull
    public final String component10() {
        return this.clanChatSpyFormat;
    }
    
    @NotNull
    public final String component11() {
        return this.clanBroadcastFormat;
    }
    
    @NotNull
    public final Duration component12() {
        return this.clanChestSaveRate;
    }
    
    @NotNull
    public final Duration component13() {
        return this.clanRatingTopUpdateRate;
    }
    
    @NotNull
    public final Duration component14() {
        return this.clanChatCooldown;
    }
    
    @NotNull
    public final Duration component15() {
        return this.broadcastCooldown;
    }
    
    @NotNull
    public final Duration component16() {
        return this.recallCooldown;
    }
    
    @NotNull
    public final Duration component17() {
        return this.recallLiveTime;
    }
    
    @NotNull
    public final Set<String> component18() {
        return this.clanHomeForbiddenWorlds;
    }
    
    public final int component19() {
        return this.expBoostPrice;
    }
    
    public final double component20() {
        return this.expBoostValue;
    }
    
    public final int component21() {
        return this.levelPrice;
    }
    
    public final int component22() {
        return this.clanNameLengthMin;
    }
    
    public final int component23() {
        return this.clanNameLengthMax;
    }
    
    @NotNull
    public final String component24() {
        return this.placeholderClanEmpty;
    }
    
    @NotNull
    public final String component25() {
        return this.placeholderClanDisplayNameFormat;
    }
    
    @NotNull
    public final Map<Faction, ComponentWrapper> component26() {
        return this.placeholderClanStarFormat;
    }
    
    @NotNull
    public final Map<Integer, Integer> component27() {
        return this.clanLevelExperience;
    }
    
    @NotNull
    public final FactionLeaders component28() {
        return this.factionLeaders;
    }
    
    @NotNull
    public final Set<Biome> component29() {
        return this.waterBiomes;
    }
    
    @NotNull
    public final Set<String> component30() {
        return this.passiveExperienceDisabledWorlds;
    }
    
    @NotNull
    public final FactionPlaceholders component31() {
        return this.factionPlaceholders;
    }
    
    @NotNull
    public final Duration component32() {
        return this.passiveExpTickRate;
    }
    
    public final double component33() {
        return this.passiveExpAmountPerMinute;
    }
    
    @NotNull
    public final Wars component34() {
        return this.wars;
    }
    
    @NotNull
    public final Configuration copy(final boolean userErrorDebugMode, @NotNull final Duration guiNormalUpdateRate, @NotNull final Duration guiFastUpdateRate, final double cometDestroyExperience, @NotNull final ZoneId timeZone, @NotNull final RedisConfig redis, final double clanCreationPrice, @NotNull final Duration inviteReceiveCooldown, @NotNull final String clanChatFormat, @NotNull final String clanChatSpyFormat, @NotNull final String clanBroadcastFormat, @NotNull final Duration clanChestSaveRate, @NotNull final Duration clanRatingTopUpdateRate, @NotNull final Duration clanChatCooldown, @NotNull final Duration broadcastCooldown, @NotNull final Duration recallCooldown, @NotNull final Duration recallLiveTime, @NotNull final Set<String> clanHomeForbiddenWorlds, final int expBoostPrice, final double expBoostValue, final int levelPrice, final int clanNameLengthMin, final int clanNameLengthMax, @NotNull final String placeholderClanEmpty, @NotNull final String placeholderClanDisplayNameFormat, @NotNull final Map<Faction, ComponentWrapper> placeholderClanStarFormat, @NotNull final Map<Integer, Integer> clanLevelExperience, @NotNull final FactionLeaders factionLeaders, @NotNull final Set<? extends Biome> waterBiomes, @NotNull final Set<String> passiveExperienceDisabledWorlds, @NotNull final FactionPlaceholders factionPlaceholders, @NotNull final Duration passiveExpTickRate, final double passiveExpAmountPerMinute, @NotNull final Wars wars) {
        Intrinsics.checkNotNullParameter((Object)guiNormalUpdateRate, "guiNormalUpdateRate");
        Intrinsics.checkNotNullParameter((Object)guiFastUpdateRate, "guiFastUpdateRate");
        Intrinsics.checkNotNullParameter((Object)timeZone, "timeZone");
        Intrinsics.checkNotNullParameter((Object)redis, "redis");
        Intrinsics.checkNotNullParameter((Object)inviteReceiveCooldown, "inviteReceiveCooldown");
        Intrinsics.checkNotNullParameter((Object)clanChatFormat, "clanChatFormat");
        Intrinsics.checkNotNullParameter((Object)clanChatSpyFormat, "clanChatSpyFormat");
        Intrinsics.checkNotNullParameter((Object)clanBroadcastFormat, "clanBroadcastFormat");
        Intrinsics.checkNotNullParameter((Object)clanChestSaveRate, "clanChestSaveRate");
        Intrinsics.checkNotNullParameter((Object)clanRatingTopUpdateRate, "clanRatingTopUpdateRate");
        Intrinsics.checkNotNullParameter((Object)clanChatCooldown, "clanChatCooldown");
        Intrinsics.checkNotNullParameter((Object)broadcastCooldown, "broadcastCooldown");
        Intrinsics.checkNotNullParameter((Object)recallCooldown, "recallCooldown");
        Intrinsics.checkNotNullParameter((Object)recallLiveTime, "recallLiveTime");
        Intrinsics.checkNotNullParameter((Object)clanHomeForbiddenWorlds, "clanHomeForbiddenWorlds");
        Intrinsics.checkNotNullParameter((Object)placeholderClanEmpty, "placeholderClanEmpty");
        Intrinsics.checkNotNullParameter((Object)placeholderClanDisplayNameFormat, "placeholderClanDisplayNameFormat");
        Intrinsics.checkNotNullParameter((Object)placeholderClanStarFormat, "placeholderClanStarFormat");
        Intrinsics.checkNotNullParameter((Object)clanLevelExperience, "clanLevelExperience");
        Intrinsics.checkNotNullParameter((Object)factionLeaders, "factionLeaders");
        Intrinsics.checkNotNullParameter((Object)waterBiomes, "waterBiomes");
        Intrinsics.checkNotNullParameter((Object)passiveExperienceDisabledWorlds, "passiveExperienceDisabledWorlds");
        Intrinsics.checkNotNullParameter((Object)factionPlaceholders, "factionPlaceholders");
        Intrinsics.checkNotNullParameter((Object)passiveExpTickRate, "passiveExpTickRate");
        Intrinsics.checkNotNullParameter((Object)wars, "wars");
        return new Configuration(userErrorDebugMode, guiNormalUpdateRate, guiFastUpdateRate, cometDestroyExperience, timeZone, redis, clanCreationPrice, inviteReceiveCooldown, clanChatFormat, clanChatSpyFormat, clanBroadcastFormat, clanChestSaveRate, clanRatingTopUpdateRate, clanChatCooldown, broadcastCooldown, recallCooldown, recallLiveTime, clanHomeForbiddenWorlds, expBoostPrice, expBoostValue, levelPrice, clanNameLengthMin, clanNameLengthMax, placeholderClanEmpty, placeholderClanDisplayNameFormat, placeholderClanStarFormat, clanLevelExperience, factionLeaders, waterBiomes, passiveExperienceDisabledWorlds, factionPlaceholders, passiveExpTickRate, passiveExpAmountPerMinute, wars);
    }
    
    @NotNull
    @Override
    public String toString() {
        return "Configuration(userErrorDebugMode=" + this.userErrorDebugMode + ", guiNormalUpdateRate=" + this.guiNormalUpdateRate + ", guiFastUpdateRate=" + this.guiFastUpdateRate + ", cometDestroyExperience=" + this.cometDestroyExperience + ", timeZone=" + this.timeZone + ", redis=" + this.redis + ", clanCreationPrice=" + this.clanCreationPrice + ", inviteReceiveCooldown=" + this.inviteReceiveCooldown + ", clanChatFormat=" + this.clanChatFormat + ", clanChatSpyFormat=" + this.clanChatSpyFormat + ", clanBroadcastFormat=" + this.clanBroadcastFormat + ", clanChestSaveRate=" + this.clanChestSaveRate + ", clanRatingTopUpdateRate=" + this.clanRatingTopUpdateRate + ", clanChatCooldown=" + this.clanChatCooldown + ", broadcastCooldown=" + this.broadcastCooldown + ", recallCooldown=" + this.recallCooldown + ", recallLiveTime=" + this.recallLiveTime + ", clanHomeForbiddenWorlds=" + this.clanHomeForbiddenWorlds + ", expBoostPrice=" + this.expBoostPrice + ", expBoostValue=" + this.expBoostValue + ", levelPrice=" + this.levelPrice + ", clanNameLengthMin=" + this.clanNameLengthMin + ", clanNameLengthMax=" + this.clanNameLengthMax + ", placeholderClanEmpty=" + this.placeholderClanEmpty + ", placeholderClanDisplayNameFormat=" + this.placeholderClanDisplayNameFormat + ", placeholderClanStarFormat=" + this.placeholderClanStarFormat + ", clanLevelExperience=" + this.clanLevelExperience + ", factionLeaders=" + this.factionLeaders + ", waterBiomes=" + this.waterBiomes + ", passiveExperienceDisabledWorlds=" + this.passiveExperienceDisabledWorlds + ", factionPlaceholders=" + this.factionPlaceholders + ", passiveExpTickRate=" + this.passiveExpTickRate + ", passiveExpAmountPerMinute=" + this.passiveExpAmountPerMinute + ", wars=" + this.wars;
    }
    
    @Override
    public int hashCode() {
        int result = Boolean.hashCode(this.userErrorDebugMode);
        result = result * 31 + this.guiNormalUpdateRate.hashCode();
        result = result * 31 + this.guiFastUpdateRate.hashCode();
        result = result * 31 + Double.hashCode(this.cometDestroyExperience);
        result = result * 31 + this.timeZone.hashCode();
        result = result * 31 + this.redis.hashCode();
        result = result * 31 + Double.hashCode(this.clanCreationPrice);
        result = result * 31 + this.inviteReceiveCooldown.hashCode();
        result = result * 31 + this.clanChatFormat.hashCode();
        result = result * 31 + this.clanChatSpyFormat.hashCode();
        result = result * 31 + this.clanBroadcastFormat.hashCode();
        result = result * 31 + this.clanChestSaveRate.hashCode();
        result = result * 31 + this.clanRatingTopUpdateRate.hashCode();
        result = result * 31 + this.clanChatCooldown.hashCode();
        result = result * 31 + this.broadcastCooldown.hashCode();
        result = result * 31 + this.recallCooldown.hashCode();
        result = result * 31 + this.recallLiveTime.hashCode();
        result = result * 31 + this.clanHomeForbiddenWorlds.hashCode();
        result = result * 31 + Integer.hashCode(this.expBoostPrice);
        result = result * 31 + Double.hashCode(this.expBoostValue);
        result = result * 31 + Integer.hashCode(this.levelPrice);
        result = result * 31 + Integer.hashCode(this.clanNameLengthMin);
        result = result * 31 + Integer.hashCode(this.clanNameLengthMax);
        result = result * 31 + this.placeholderClanEmpty.hashCode();
        result = result * 31 + this.placeholderClanDisplayNameFormat.hashCode();
        result = result * 31 + this.placeholderClanStarFormat.hashCode();
        result = result * 31 + this.clanLevelExperience.hashCode();
        result = result * 31 + this.factionLeaders.hashCode();
        result = result * 31 + this.waterBiomes.hashCode();
        result = result * 31 + this.passiveExperienceDisabledWorlds.hashCode();
        result = result * 31 + this.factionPlaceholders.hashCode();
        result = result * 31 + this.passiveExpTickRate.hashCode();
        result = result * 31 + Double.hashCode(this.passiveExpAmountPerMinute);
        result = result * 31 + this.wars.hashCode();
        return result;
    }
    
    @Override
    public boolean equals(@Nullable final Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Configuration)) {
            return false;
        }
        final Configuration configuration = (Configuration)other;
        return this.userErrorDebugMode == configuration.userErrorDebugMode && Intrinsics.areEqual((Object)this.guiNormalUpdateRate, (Object)configuration.guiNormalUpdateRate) && Intrinsics.areEqual((Object)this.guiFastUpdateRate, (Object)configuration.guiFastUpdateRate) && Double.compare(this.cometDestroyExperience, configuration.cometDestroyExperience) == 0 && Intrinsics.areEqual((Object)this.timeZone, (Object)configuration.timeZone) && Intrinsics.areEqual((Object)this.redis, (Object)configuration.redis) && Double.compare(this.clanCreationPrice, configuration.clanCreationPrice) == 0 && Intrinsics.areEqual((Object)this.inviteReceiveCooldown, (Object)configuration.inviteReceiveCooldown) && Intrinsics.areEqual((Object)this.clanChatFormat, (Object)configuration.clanChatFormat) && Intrinsics.areEqual((Object)this.clanChatSpyFormat, (Object)configuration.clanChatSpyFormat) && Intrinsics.areEqual((Object)this.clanBroadcastFormat, (Object)configuration.clanBroadcastFormat) && Intrinsics.areEqual((Object)this.clanChestSaveRate, (Object)configuration.clanChestSaveRate) && Intrinsics.areEqual((Object)this.clanRatingTopUpdateRate, (Object)configuration.clanRatingTopUpdateRate) && Intrinsics.areEqual((Object)this.clanChatCooldown, (Object)configuration.clanChatCooldown) && Intrinsics.areEqual((Object)this.broadcastCooldown, (Object)configuration.broadcastCooldown) && Intrinsics.areEqual((Object)this.recallCooldown, (Object)configuration.recallCooldown) && Intrinsics.areEqual((Object)this.recallLiveTime, (Object)configuration.recallLiveTime) && Intrinsics.areEqual((Object)this.clanHomeForbiddenWorlds, (Object)configuration.clanHomeForbiddenWorlds) && this.expBoostPrice == configuration.expBoostPrice && Double.compare(this.expBoostValue, configuration.expBoostValue) == 0 && this.levelPrice == configuration.levelPrice && this.clanNameLengthMin == configuration.clanNameLengthMin && this.clanNameLengthMax == configuration.clanNameLengthMax && Intrinsics.areEqual((Object)this.placeholderClanEmpty, (Object)configuration.placeholderClanEmpty) && Intrinsics.areEqual((Object)this.placeholderClanDisplayNameFormat, (Object)configuration.placeholderClanDisplayNameFormat) && Intrinsics.areEqual((Object)this.placeholderClanStarFormat, (Object)configuration.placeholderClanStarFormat) && Intrinsics.areEqual((Object)this.clanLevelExperience, (Object)configuration.clanLevelExperience) && Intrinsics.areEqual((Object)this.factionLeaders, (Object)configuration.factionLeaders) && Intrinsics.areEqual((Object)this.waterBiomes, (Object)configuration.waterBiomes) && Intrinsics.areEqual((Object)this.passiveExperienceDisabledWorlds, (Object)configuration.passiveExperienceDisabledWorlds) && Intrinsics.areEqual((Object)this.factionPlaceholders, (Object)configuration.factionPlaceholders) && Intrinsics.areEqual((Object)this.passiveExpTickRate, (Object)configuration.passiveExpTickRate) && Double.compare(this.passiveExpAmountPerMinute, configuration.passiveExpAmountPerMinute) == 0 && Intrinsics.areEqual((Object)this.wars, (Object)configuration.wars);
    }
    
    public Configuration() {
        this(false, null, null, 0.0, null, null, 0.0, null, null, null, null, null, null, null, null, null, null, null, 0, 0.0, 0, 0, 0, null, null, null, null, null, null, null, null, null, 0.0, null, -1, 3, null);
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000&
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0010\b
                                                       \u0002\b\r
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J	\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0011\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0012\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0013\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0017\u001a\u00020\u0007H\u00d6\u0001J	\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0019""" }, d2 = { "Lru/elementcraft/clans/configuration/Configuration$RedisConfig;", "", "connection", "Lru/elementcraft/commons/universal/configuration/configurate/type/RedisConfiguration;", "instanceName", "", "bankTransactionsToKeep", "", "<init>", "(Lru/elementcraft/commons/universal/configuration/configurate/type/RedisConfiguration;Ljava/lang/String;I)V", "getConnection", "()Lru/elementcraft/commons/universal/configuration/configurate/type/RedisConfiguration;", "getInstanceName", "()Ljava/lang/String;", "getBankTransactionsToKeep", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "element-clans" })
    public static final class RedisConfig
    {
        @NotNull
        private final RedisConfiguration connection;
        @NotNull
        private final String instanceName;
        private final int bankTransactionsToKeep;
        
        public RedisConfig(@NotNull final RedisConfiguration connection, @NotNull final String instanceName, final int bankTransactionsToKeep) {
            Intrinsics.checkNotNullParameter((Object)connection, "connection");
            Intrinsics.checkNotNullParameter((Object)instanceName, "instanceName");
            this.connection = connection;
            this.instanceName = instanceName;
            this.bankTransactionsToKeep = bankTransactionsToKeep;
        }
        
        @NotNull
        public final RedisConfiguration getConnection() {
            return this.connection;
        }
        
        @NotNull
        public final String getInstanceName() {
            return this.instanceName;
        }
        
        public final int getBankTransactionsToKeep() {
            return this.bankTransactionsToKeep;
        }
        
        @NotNull
        public final RedisConfiguration component1() {
            return this.connection;
        }
        
        @NotNull
        public final String component2() {
            return this.instanceName;
        }
        
        public final int component3() {
            return this.bankTransactionsToKeep;
        }
        
        @NotNull
        public final RedisConfig copy(@NotNull final RedisConfiguration connection, @NotNull final String instanceName, final int bankTransactionsToKeep) {
            Intrinsics.checkNotNullParameter((Object)connection, "connection");
            Intrinsics.checkNotNullParameter((Object)instanceName, "instanceName");
            return new RedisConfig(connection, instanceName, bankTransactionsToKeep);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "RedisConfig(connection=" + this.connection + ", instanceName=" + this.instanceName + ", bankTransactionsToKeep=" + this.bankTransactionsToKeep;
        }
        
        @Override
        public int hashCode() {
            int result = this.connection.hashCode();
            result = result * 31 + this.instanceName.hashCode();
            result = result * 31 + Integer.hashCode(this.bankTransactionsToKeep);
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RedisConfig)) {
                return false;
            }
            final RedisConfig redisConfig = (RedisConfig)other;
            return Intrinsics.areEqual((Object)this.connection, (Object)redisConfig.connection) && Intrinsics.areEqual((Object)this.instanceName, (Object)redisConfig.instanceName) && this.bankTransactionsToKeep == redisConfig.bankTransactionsToKeep;
        }
        
        public RedisConfig() {
            this(null, null, 0, 7, null);
        }
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000*
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0002\b\f
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0006
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000e\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u000f\u001a\u00020\u0010J	\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J	\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b	\u0010
                                                       R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000b\u0010
                                                       R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010
                                                       R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\r\u0010
                                                       ¨\u0006\u001c""" }, d2 = { "Lru/elementcraft/clans/configuration/Configuration$FactionLeaders;", "", "lpGroupFire", "", "lpGroupWater", "lpGroupAir", "lpGroupEarth", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getLpGroupFire", "()Ljava/lang/String;", "getLpGroupWater", "getLpGroupAir", "getLpGroupEarth", "byFaction", "faction", "Lru/elementcraft/clans/model/Faction;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "element-clans" })
    public static final class FactionLeaders
    {
        @NotNull
        private final String lpGroupFire;
        @NotNull
        private final String lpGroupWater;
        @NotNull
        private final String lpGroupAir;
        @NotNull
        private final String lpGroupEarth;
        
        public FactionLeaders(@NotNull final String lpGroupFire, @NotNull final String lpGroupWater, @NotNull final String lpGroupAir, @NotNull final String lpGroupEarth) {
            Intrinsics.checkNotNullParameter((Object)lpGroupFire, "lpGroupFire");
            Intrinsics.checkNotNullParameter((Object)lpGroupWater, "lpGroupWater");
            Intrinsics.checkNotNullParameter((Object)lpGroupAir, "lpGroupAir");
            Intrinsics.checkNotNullParameter((Object)lpGroupEarth, "lpGroupEarth");
            this.lpGroupFire = lpGroupFire;
            this.lpGroupWater = lpGroupWater;
            this.lpGroupAir = lpGroupAir;
            this.lpGroupEarth = lpGroupEarth;
        }
        
        @NotNull
        public final String getLpGroupFire() {
            return this.lpGroupFire;
        }
        
        @NotNull
        public final String getLpGroupWater() {
            return this.lpGroupWater;
        }
        
        @NotNull
        public final String getLpGroupAir() {
            return this.lpGroupAir;
        }
        
        @NotNull
        public final String getLpGroupEarth() {
            return this.lpGroupEarth;
        }
        
        @NotNull
        public final String byFaction(@NotNull final Faction faction) {
            Intrinsics.checkNotNullParameter((Object)faction, "faction");
            return switch (WhenMappings.$EnumSwitchMapping$0[faction.ordinal()]) {
                case 1 -> this.lpGroupAir;
                case 2 -> this.lpGroupWater;
                case 3 -> this.lpGroupEarth;
                case 4 -> this.lpGroupFire;
                default -> throw new NoWhenBranchMatchedException();
            };
        }
        
        @NotNull
        public final String component1() {
            return this.lpGroupFire;
        }
        
        @NotNull
        public final String component2() {
            return this.lpGroupWater;
        }
        
        @NotNull
        public final String component3() {
            return this.lpGroupAir;
        }
        
        @NotNull
        public final String component4() {
            return this.lpGroupEarth;
        }
        
        @NotNull
        public final FactionLeaders copy(@NotNull final String lpGroupFire, @NotNull final String lpGroupWater, @NotNull final String lpGroupAir, @NotNull final String lpGroupEarth) {
            Intrinsics.checkNotNullParameter((Object)lpGroupFire, "lpGroupFire");
            Intrinsics.checkNotNullParameter((Object)lpGroupWater, "lpGroupWater");
            Intrinsics.checkNotNullParameter((Object)lpGroupAir, "lpGroupAir");
            Intrinsics.checkNotNullParameter((Object)lpGroupEarth, "lpGroupEarth");
            return new FactionLeaders(lpGroupFire, lpGroupWater, lpGroupAir, lpGroupEarth);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "FactionLeaders(lpGroupFire=" + this.lpGroupFire + ", lpGroupWater=" + this.lpGroupWater + ", lpGroupAir=" + this.lpGroupAir + ", lpGroupEarth=" + this.lpGroupEarth;
        }
        
        @Override
        public int hashCode() {
            int result = this.lpGroupFire.hashCode();
            result = result * 31 + this.lpGroupWater.hashCode();
            result = result * 31 + this.lpGroupAir.hashCode();
            result = result * 31 + this.lpGroupEarth.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FactionLeaders)) {
                return false;
            }
            final FactionLeaders factionLeaders = (FactionLeaders)other;
            return Intrinsics.areEqual((Object)this.lpGroupFire, (Object)factionLeaders.lpGroupFire) && Intrinsics.areEqual((Object)this.lpGroupWater, (Object)factionLeaders.lpGroupWater) && Intrinsics.areEqual((Object)this.lpGroupAir, (Object)factionLeaders.lpGroupAir) && Intrinsics.areEqual((Object)this.lpGroupEarth, (Object)factionLeaders.lpGroupEarth);
        }
        
        public FactionLeaders() {
            this(null, null, null, null, 15, null);
        }
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00000
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0010$
                                                       \u0002\u0018\u0002
                                                       \u0002\b\r
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\u0004\b\b\u0010	J	\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u0015\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J\u0015\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0003J?\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0014\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u00052\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J	\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b
                                                       \u0010\u000bR\u001d\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000e\u0010¨\u0006\u001a""" }, d2 = { "Lru/elementcraft/clans/configuration/Configuration$FactionPlaceholders;", "", "none", "Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "normal", "", "Lru/elementcraft/clans/model/Faction;", "leader", "<init>", "(Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;Ljava/util/Map;Ljava/util/Map;)V", "getNone", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ComponentWrapper;", "getNormal", "()Ljava/util/Map;", "getLeader", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-clans" })
    public static final class FactionPlaceholders
    {
        @NotNull
        private final ComponentWrapper none;
        @NotNull
        private final Map<Faction, ComponentWrapper> normal;
        @NotNull
        private final Map<Faction, ComponentWrapper> leader;
        
        public FactionPlaceholders(@NotNull final ComponentWrapper none, @NotNull final Map<Faction, ComponentWrapper> normal, @NotNull final Map<Faction, ComponentWrapper> leader) {
            Intrinsics.checkNotNullParameter((Object)none, "none");
            Intrinsics.checkNotNullParameter((Object)normal, "normal");
            Intrinsics.checkNotNullParameter((Object)leader, "leader");
            this.none = none;
            this.normal = normal;
            this.leader = leader;
        }
        
        @NotNull
        public final ComponentWrapper getNone() {
            return this.none;
        }
        
        @NotNull
        public final Map<Faction, ComponentWrapper> getNormal() {
            return this.normal;
        }
        
        @NotNull
        public final Map<Faction, ComponentWrapper> getLeader() {
            return this.leader;
        }
        
        @NotNull
        public final ComponentWrapper component1() {
            return this.none;
        }
        
        @NotNull
        public final Map<Faction, ComponentWrapper> component2() {
            return this.normal;
        }
        
        @NotNull
        public final Map<Faction, ComponentWrapper> component3() {
            return this.leader;
        }
        
        @NotNull
        public final FactionPlaceholders copy(@NotNull final ComponentWrapper none, @NotNull final Map<Faction, ComponentWrapper> normal, @NotNull final Map<Faction, ComponentWrapper> leader) {
            Intrinsics.checkNotNullParameter((Object)none, "none");
            Intrinsics.checkNotNullParameter((Object)normal, "normal");
            Intrinsics.checkNotNullParameter((Object)leader, "leader");
            return new FactionPlaceholders(none, normal, leader);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "FactionPlaceholders(none=" + this.none + ", normal=" + this.normal + ", leader=" + this.leader;
        }
        
        @Override
        public int hashCode() {
            int result = this.none.hashCode();
            result = result * 31 + this.normal.hashCode();
            result = result * 31 + this.leader.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FactionPlaceholders)) {
                return false;
            }
            final FactionPlaceholders factionPlaceholders = (FactionPlaceholders)other;
            return Intrinsics.areEqual((Object)this.none, (Object)factionPlaceholders.none) && Intrinsics.areEqual((Object)this.normal, (Object)factionPlaceholders.normal) && Intrinsics.areEqual((Object)this.leader, (Object)factionPlaceholders.leader);
        }
        
        public FactionPlaceholders() {
            this(null, null, null, 7, null);
        }
    }
    
    @ConfigSerializable
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u0000P
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0007
                                                       \u0002\u0010\b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\u000e
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0010"
                                                       \u0002\b\u0003
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0002
                                                       \u0002\u0018\u0002
                                                       \u0002\b4
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B\u00e1\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010	\u001a\u00020\u0003\u0012\b\b\u0002\u0010
                                                       \u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016\u0012\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0019\u001a\u00020\u001a\u0012\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ	\u0010<\u001a\u00020\u0003H\u00c6\u0003J	\u0010=\u001a\u00020\u0003H\u00c6\u0003J	\u0010>\u001a\u00020\u0003H\u00c6\u0003J	\u0010?\u001a\u00020\u0003H\u00c6\u0003J	\u0010@\u001a\u00020\u0003H\u00c6\u0003J	\u0010A\u001a\u00020\u0003H\u00c6\u0003J	\u0010B\u001a\u00020\u0003H\u00c6\u0003J	\u0010C\u001a\u00020\u000bH\u00c6\u0003J	\u0010D\u001a\u00020\u0003H\u00c6\u0003J	\u0010E\u001a\u00020\u000eH\u00c6\u0003J	\u0010F\u001a\u00020\u0010H\u00c6\u0003J	\u0010G\u001a\u00020\u0010H\u00c6\u0003J	\u0010H\u001a\u00020\u0013H\u00c6\u0003J	\u0010I\u001a\u00020\u0013H\u00c6\u0003J\u000f\u0010J\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016H\u00c6\u0003J\u000f\u0010K\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016H\u00c6\u0003J	\u0010L\u001a\u00020\u000eH\u00c6\u0003J	\u0010M\u001a\u00020\u001aH\u00c6\u0003J\u000f\u0010N\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016H\u00c6\u0003J	\u0010O\u001a\u00020\u001dH\u00c6\u0003J\u00e3\u0001\u0010P\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010	\u001a\u00020\u00032\b\b\u0002\u0010
                                                       \u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\u000e\b\u0002\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u00162\b\b\u0002\u0010\u0018\u001a\u00020\u000e2\b\b\u0002\u0010\u0019\u001a\u00020\u001a2\u000e\b\u0002\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00162\b\b\u0002\u0010\u001c\u001a\u00020\u001dH\u00c6\u0001J\u0013\u0010Q\u001a\u00020R2\b\u0010S\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010T\u001a\u00020\u000bH\u00d6\u0001J	\u0010U\u001a\u00020\u000eH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b \u0010!R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b"\u0010!R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b#\u0010!R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b$\u0010!R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b%\u0010!R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b&\u0010!R\u0011\u0010	\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b'\u0010!R\u0011\u0010
                                                       \u001a\u00020\u000b¢\u0006\b
                                                       \u0000\u001a\u0004\b(\u0010)R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b*\u0010!R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b
                                                       \u0000\u001a\u0004\b+\u0010,R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b
                                                       \u0000\u001a\u0004\b-\u0010.R\u0011\u0010\u0011\u001a\u00020\u0010¢\u0006\b
                                                       \u0000\u001a\u0004\b/\u0010.R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b
                                                       \u0000\u001a\u0004\b0\u00101R\u0011\u0010\u0014\u001a\u00020\u0013¢\u0006\b
                                                       \u0000\u001a\u0004\b2\u00101R\u0017\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016¢\u0006\b
                                                       \u0000\u001a\u0004\b3\u00104R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00100\u0016¢\u0006\b
                                                       \u0000\u001a\u0004\b5\u00104R\u0011\u0010\u0018\u001a\u00020\u000e¢\u0006\b
                                                       \u0000\u001a\u0004\b6\u0010,R\u0011\u0010\u0019\u001a\u00020\u001a¢\u0006\b
                                                       \u0000\u001a\u0004\b7\u00108R\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0016¢\u0006\b
                                                       \u0000\u001a\u0004\b9\u00104R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b
                                                       \u0000\u001a\u0004\b:\u0010;¨\u0006V""" }, d2 = { "Lru/elementcraft/clans/configuration/Configuration$Wars;", "", "queryReminderPeriod", "Ljava/time/Duration;", "queryMaxIdleTime", "querySendCooldown", "matchmakingReminderPeriod", "matchmakingMaxDuration", "matchmakingTimeoutCooldown", "warStatusCheckPeriod", "minTeamSize", "", "warFightMaxDuration", "arenaName", "", "blueTeamRoom", "Lme/lucko/helper/serialize/Point;", "redTeamRoom", "blueTeamHologram", "Lme/lucko/helper/serialize/Position;", "redTeamHologram", "blueTeamSpawns", "", "redTeamSpawns", "hologramsContent", "matchmakingRemainingTimeBossBar", "Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration;", "blockedCommands", "rewardChestItem", "Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "<init>", "(Ljava/time/Duration;Ljava/time/Duration;Ljava/time/Duration;Ljava/time/Duration;Ljava/time/Duration;Ljava/time/Duration;Ljava/time/Duration;ILjava/time/Duration;Ljava/lang/String;Lme/lucko/helper/serialize/Point;Lme/lucko/helper/serialize/Point;Lme/lucko/helper/serialize/Position;Lme/lucko/helper/serialize/Position;Ljava/util/Set;Ljava/util/Set;Ljava/lang/String;Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration;Ljava/util/Set;Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;)V", "getQueryReminderPeriod", "()Ljava/time/Duration;", "getQueryMaxIdleTime", "getQuerySendCooldown", "getMatchmakingReminderPeriod", "getMatchmakingMaxDuration", "getMatchmakingTimeoutCooldown", "getWarStatusCheckPeriod", "getMinTeamSize", "()I", "getWarFightMaxDuration", "getArenaName", "()Ljava/lang/String;", "getBlueTeamRoom", "()Lme/lucko/helper/serialize/Point;", "getRedTeamRoom", "getBlueTeamHologram", "()Lme/lucko/helper/serialize/Position;", "getRedTeamHologram", "getBlueTeamSpawns", "()Ljava/util/Set;", "getRedTeamSpawns", "getHologramsContent", "getMatchmakingRemainingTimeBossBar", "()Lru/elementcraft/commons/paper/configuration/configurate/type/BossBarConfiguration;", "getBlockedCommands", "getRewardChestItem", "()Lru/elementcraft/commons/paper/configuration/configurate/type/ItemConfiguration;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "copy", "equals", "", "other", "hashCode", "toString", "element-clans" })
    @SourceDebugExtension({ """
                            SMAP
                            Configuration.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 Configuration.kt
                            ru/elementcraft/clans/configuration/Configuration$Wars
                            + 2 _Collections.kt
                            kotlin/collections/CollectionsKt___CollectionsKt
                            *L
                            1#1,208:1
                            1557#2:209
                            1628#2,3:210
                            *S KotlinDebug
                            *F
                            + 1 Configuration.kt
                            ru/elementcraft/clans/configuration/Configuration$Wars
                            *L
                            204#1:209
                            204#1:210,3
                            *E
                            """ })
    public static final class Wars
    {
        @NotNull
        private final Duration queryReminderPeriod;
        @NotNull
        private final Duration queryMaxIdleTime;
        @NotNull
        private final Duration querySendCooldown;
        @NotNull
        private final Duration matchmakingReminderPeriod;
        @NotNull
        private final Duration matchmakingMaxDuration;
        @NotNull
        private final Duration matchmakingTimeoutCooldown;
        @NotNull
        private final Duration warStatusCheckPeriod;
        private final int minTeamSize;
        @NotNull
        private final Duration warFightMaxDuration;
        @NotNull
        private final String arenaName;
        @NotNull
        private final Point blueTeamRoom;
        @NotNull
        private final Point redTeamRoom;
        @NotNull
        private final Position blueTeamHologram;
        @NotNull
        private final Position redTeamHologram;
        @NotNull
        private final Set<Point> blueTeamSpawns;
        @NotNull
        private final Set<Point> redTeamSpawns;
        @NotNull
        private final String hologramsContent;
        @NotNull
        private final BossBarConfiguration matchmakingRemainingTimeBossBar;
        @NotNull
        private final Set<String> blockedCommands;
        @NotNull
        private final ItemConfiguration rewardChestItem;
        
        public Wars(@NotNull final Duration queryReminderPeriod, @NotNull final Duration queryMaxIdleTime, @NotNull final Duration querySendCooldown, @NotNull final Duration matchmakingReminderPeriod, @NotNull final Duration matchmakingMaxDuration, @NotNull final Duration matchmakingTimeoutCooldown, @NotNull final Duration warStatusCheckPeriod, final int minTeamSize, @NotNull final Duration warFightMaxDuration, @NotNull final String arenaName, @NotNull final Point blueTeamRoom, @NotNull final Point redTeamRoom, @NotNull final Position blueTeamHologram, @NotNull final Position redTeamHologram, @NotNull final Set<Point> blueTeamSpawns, @NotNull final Set<Point> redTeamSpawns, @NotNull final String hologramsContent, @NotNull final BossBarConfiguration matchmakingRemainingTimeBossBar, @NotNull final Set<String> blockedCommands, @NotNull final ItemConfiguration rewardChestItem) {
            Intrinsics.checkNotNullParameter((Object)queryReminderPeriod, "queryReminderPeriod");
            Intrinsics.checkNotNullParameter((Object)queryMaxIdleTime, "queryMaxIdleTime");
            Intrinsics.checkNotNullParameter((Object)querySendCooldown, "querySendCooldown");
            Intrinsics.checkNotNullParameter((Object)matchmakingReminderPeriod, "matchmakingReminderPeriod");
            Intrinsics.checkNotNullParameter((Object)matchmakingMaxDuration, "matchmakingMaxDuration");
            Intrinsics.checkNotNullParameter((Object)matchmakingTimeoutCooldown, "matchmakingTimeoutCooldown");
            Intrinsics.checkNotNullParameter((Object)warStatusCheckPeriod, "warStatusCheckPeriod");
            Intrinsics.checkNotNullParameter((Object)warFightMaxDuration, "warFightMaxDuration");
            Intrinsics.checkNotNullParameter((Object)arenaName, "arenaName");
            Intrinsics.checkNotNullParameter((Object)blueTeamRoom, "blueTeamRoom");
            Intrinsics.checkNotNullParameter((Object)redTeamRoom, "redTeamRoom");
            Intrinsics.checkNotNullParameter((Object)blueTeamHologram, "blueTeamHologram");
            Intrinsics.checkNotNullParameter((Object)redTeamHologram, "redTeamHologram");
            Intrinsics.checkNotNullParameter((Object)blueTeamSpawns, "blueTeamSpawns");
            Intrinsics.checkNotNullParameter((Object)redTeamSpawns, "redTeamSpawns");
            Intrinsics.checkNotNullParameter((Object)hologramsContent, "hologramsContent");
            Intrinsics.checkNotNullParameter((Object)matchmakingRemainingTimeBossBar, "matchmakingRemainingTimeBossBar");
            Intrinsics.checkNotNullParameter((Object)blockedCommands, "blockedCommands");
            Intrinsics.checkNotNullParameter((Object)rewardChestItem, "rewardChestItem");
            this.queryReminderPeriod = queryReminderPeriod;
            this.queryMaxIdleTime = queryMaxIdleTime;
            this.querySendCooldown = querySendCooldown;
            this.matchmakingReminderPeriod = matchmakingReminderPeriod;
            this.matchmakingMaxDuration = matchmakingMaxDuration;
            this.matchmakingTimeoutCooldown = matchmakingTimeoutCooldown;
            this.warStatusCheckPeriod = warStatusCheckPeriod;
            this.minTeamSize = minTeamSize;
            this.warFightMaxDuration = warFightMaxDuration;
            this.arenaName = arenaName;
            this.blueTeamRoom = blueTeamRoom;
            this.redTeamRoom = redTeamRoom;
            this.blueTeamHologram = blueTeamHologram;
            this.redTeamHologram = redTeamHologram;
            this.blueTeamSpawns = blueTeamSpawns;
            this.redTeamSpawns = redTeamSpawns;
            this.hologramsContent = hologramsContent;
            this.matchmakingRemainingTimeBossBar = matchmakingRemainingTimeBossBar;
            this.blockedCommands = blockedCommands;
            this.rewardChestItem = rewardChestItem;
        }
        
        @NotNull
        public final Duration getQueryReminderPeriod() {
            return this.queryReminderPeriod;
        }
        
        @NotNull
        public final Duration getQueryMaxIdleTime() {
            return this.queryMaxIdleTime;
        }
        
        @NotNull
        public final Duration getQuerySendCooldown() {
            return this.querySendCooldown;
        }
        
        @NotNull
        public final Duration getMatchmakingReminderPeriod() {
            return this.matchmakingReminderPeriod;
        }
        
        @NotNull
        public final Duration getMatchmakingMaxDuration() {
            return this.matchmakingMaxDuration;
        }
        
        @NotNull
        public final Duration getMatchmakingTimeoutCooldown() {
            return this.matchmakingTimeoutCooldown;
        }
        
        @NotNull
        public final Duration getWarStatusCheckPeriod() {
            return this.warStatusCheckPeriod;
        }
        
        public final int getMinTeamSize() {
            return this.minTeamSize;
        }
        
        @NotNull
        public final Duration getWarFightMaxDuration() {
            return this.warFightMaxDuration;
        }
        
        @NotNull
        public final String getArenaName() {
            return this.arenaName;
        }
        
        @NotNull
        public final Point getBlueTeamRoom() {
            return this.blueTeamRoom;
        }
        
        @NotNull
        public final Point getRedTeamRoom() {
            return this.redTeamRoom;
        }
        
        @NotNull
        public final Position getBlueTeamHologram() {
            return this.blueTeamHologram;
        }
        
        @NotNull
        public final Position getRedTeamHologram() {
            return this.redTeamHologram;
        }
        
        @NotNull
        public final Set<Point> getBlueTeamSpawns() {
            return this.blueTeamSpawns;
        }
        
        @NotNull
        public final Set<Point> getRedTeamSpawns() {
            return this.redTeamSpawns;
        }
        
        @NotNull
        public final String getHologramsContent() {
            return this.hologramsContent;
        }
        
        @NotNull
        public final BossBarConfiguration getMatchmakingRemainingTimeBossBar() {
            return this.matchmakingRemainingTimeBossBar;
        }
        
        @NotNull
        public final Set<String> getBlockedCommands() {
            return this.blockedCommands;
        }
        
        @NotNull
        public final ItemConfiguration getRewardChestItem() {
            return this.rewardChestItem;
        }
        
        @NotNull
        public final Duration component1() {
            return this.queryReminderPeriod;
        }
        
        @NotNull
        public final Duration component2() {
            return this.queryMaxIdleTime;
        }
        
        @NotNull
        public final Duration component3() {
            return this.querySendCooldown;
        }
        
        @NotNull
        public final Duration component4() {
            return this.matchmakingReminderPeriod;
        }
        
        @NotNull
        public final Duration component5() {
            return this.matchmakingMaxDuration;
        }
        
        @NotNull
        public final Duration component6() {
            return this.matchmakingTimeoutCooldown;
        }
        
        @NotNull
        public final Duration component7() {
            return this.warStatusCheckPeriod;
        }
        
        public final int component8() {
            return this.minTeamSize;
        }
        
        @NotNull
        public final Duration component9() {
            return this.warFightMaxDuration;
        }
        
        @NotNull
        public final String component10() {
            return this.arenaName;
        }
        
        @NotNull
        public final Point component11() {
            return this.blueTeamRoom;
        }
        
        @NotNull
        public final Point component12() {
            return this.redTeamRoom;
        }
        
        @NotNull
        public final Position component13() {
            return this.blueTeamHologram;
        }
        
        @NotNull
        public final Position component14() {
            return this.redTeamHologram;
        }
        
        @NotNull
        public final Set<Point> component15() {
            return this.blueTeamSpawns;
        }
        
        @NotNull
        public final Set<Point> component16() {
            return this.redTeamSpawns;
        }
        
        @NotNull
        public final String component17() {
            return this.hologramsContent;
        }
        
        @NotNull
        public final BossBarConfiguration component18() {
            return this.matchmakingRemainingTimeBossBar;
        }
        
        @NotNull
        public final Set<String> component19() {
            return this.blockedCommands;
        }
        
        @NotNull
        public final ItemConfiguration component20() {
            return this.rewardChestItem;
        }
        
        @NotNull
        public final Wars copy(@NotNull final Duration queryReminderPeriod, @NotNull final Duration queryMaxIdleTime, @NotNull final Duration querySendCooldown, @NotNull final Duration matchmakingReminderPeriod, @NotNull final Duration matchmakingMaxDuration, @NotNull final Duration matchmakingTimeoutCooldown, @NotNull final Duration warStatusCheckPeriod, final int minTeamSize, @NotNull final Duration warFightMaxDuration, @NotNull final String arenaName, @NotNull final Point blueTeamRoom, @NotNull final Point redTeamRoom, @NotNull final Position blueTeamHologram, @NotNull final Position redTeamHologram, @NotNull final Set<Point> blueTeamSpawns, @NotNull final Set<Point> redTeamSpawns, @NotNull final String hologramsContent, @NotNull final BossBarConfiguration matchmakingRemainingTimeBossBar, @NotNull final Set<String> blockedCommands, @NotNull final ItemConfiguration rewardChestItem) {
            Intrinsics.checkNotNullParameter((Object)queryReminderPeriod, "queryReminderPeriod");
            Intrinsics.checkNotNullParameter((Object)queryMaxIdleTime, "queryMaxIdleTime");
            Intrinsics.checkNotNullParameter((Object)querySendCooldown, "querySendCooldown");
            Intrinsics.checkNotNullParameter((Object)matchmakingReminderPeriod, "matchmakingReminderPeriod");
            Intrinsics.checkNotNullParameter((Object)matchmakingMaxDuration, "matchmakingMaxDuration");
            Intrinsics.checkNotNullParameter((Object)matchmakingTimeoutCooldown, "matchmakingTimeoutCooldown");
            Intrinsics.checkNotNullParameter((Object)warStatusCheckPeriod, "warStatusCheckPeriod");
            Intrinsics.checkNotNullParameter((Object)warFightMaxDuration, "warFightMaxDuration");
            Intrinsics.checkNotNullParameter((Object)arenaName, "arenaName");
            Intrinsics.checkNotNullParameter((Object)blueTeamRoom, "blueTeamRoom");
            Intrinsics.checkNotNullParameter((Object)redTeamRoom, "redTeamRoom");
            Intrinsics.checkNotNullParameter((Object)blueTeamHologram, "blueTeamHologram");
            Intrinsics.checkNotNullParameter((Object)redTeamHologram, "redTeamHologram");
            Intrinsics.checkNotNullParameter((Object)blueTeamSpawns, "blueTeamSpawns");
            Intrinsics.checkNotNullParameter((Object)redTeamSpawns, "redTeamSpawns");
            Intrinsics.checkNotNullParameter((Object)hologramsContent, "hologramsContent");
            Intrinsics.checkNotNullParameter((Object)matchmakingRemainingTimeBossBar, "matchmakingRemainingTimeBossBar");
            Intrinsics.checkNotNullParameter((Object)blockedCommands, "blockedCommands");
            Intrinsics.checkNotNullParameter((Object)rewardChestItem, "rewardChestItem");
            return new Wars(queryReminderPeriod, queryMaxIdleTime, querySendCooldown, matchmakingReminderPeriod, matchmakingMaxDuration, matchmakingTimeoutCooldown, warStatusCheckPeriod, minTeamSize, warFightMaxDuration, arenaName, blueTeamRoom, redTeamRoom, blueTeamHologram, redTeamHologram, blueTeamSpawns, redTeamSpawns, hologramsContent, matchmakingRemainingTimeBossBar, blockedCommands, rewardChestItem);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "Wars(queryReminderPeriod=" + this.queryReminderPeriod + ", queryMaxIdleTime=" + this.queryMaxIdleTime + ", querySendCooldown=" + this.querySendCooldown + ", matchmakingReminderPeriod=" + this.matchmakingReminderPeriod + ", matchmakingMaxDuration=" + this.matchmakingMaxDuration + ", matchmakingTimeoutCooldown=" + this.matchmakingTimeoutCooldown + ", warStatusCheckPeriod=" + this.warStatusCheckPeriod + ", minTeamSize=" + this.minTeamSize + ", warFightMaxDuration=" + this.warFightMaxDuration + ", arenaName=" + this.arenaName + ", blueTeamRoom=" + this.blueTeamRoom + ", redTeamRoom=" + this.redTeamRoom + ", blueTeamHologram=" + this.blueTeamHologram + ", redTeamHologram=" + this.redTeamHologram + ", blueTeamSpawns=" + this.blueTeamSpawns + ", redTeamSpawns=" + this.redTeamSpawns + ", hologramsContent=" + this.hologramsContent + ", matchmakingRemainingTimeBossBar=" + this.matchmakingRemainingTimeBossBar + ", blockedCommands=" + this.blockedCommands + ", rewardChestItem=" + this.rewardChestItem;
        }
        
        @Override
        public int hashCode() {
            int result = this.queryReminderPeriod.hashCode();
            result = result * 31 + this.queryMaxIdleTime.hashCode();
            result = result * 31 + this.querySendCooldown.hashCode();
            result = result * 31 + this.matchmakingReminderPeriod.hashCode();
            result = result * 31 + this.matchmakingMaxDuration.hashCode();
            result = result * 31 + this.matchmakingTimeoutCooldown.hashCode();
            result = result * 31 + this.warStatusCheckPeriod.hashCode();
            result = result * 31 + Integer.hashCode(this.minTeamSize);
            result = result * 31 + this.warFightMaxDuration.hashCode();
            result = result * 31 + this.arenaName.hashCode();
            result = result * 31 + this.blueTeamRoom.hashCode();
            result = result * 31 + this.redTeamRoom.hashCode();
            result = result * 31 + this.blueTeamHologram.hashCode();
            result = result * 31 + this.redTeamHologram.hashCode();
            result = result * 31 + this.blueTeamSpawns.hashCode();
            result = result * 31 + this.redTeamSpawns.hashCode();
            result = result * 31 + this.hologramsContent.hashCode();
            result = result * 31 + this.matchmakingRemainingTimeBossBar.hashCode();
            result = result * 31 + this.blockedCommands.hashCode();
            result = result * 31 + this.rewardChestItem.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Wars)) {
                return false;
            }
            final Wars wars = (Wars)other;
            return Intrinsics.areEqual((Object)this.queryReminderPeriod, (Object)wars.queryReminderPeriod) && Intrinsics.areEqual((Object)this.queryMaxIdleTime, (Object)wars.queryMaxIdleTime) && Intrinsics.areEqual((Object)this.querySendCooldown, (Object)wars.querySendCooldown) && Intrinsics.areEqual((Object)this.matchmakingReminderPeriod, (Object)wars.matchmakingReminderPeriod) && Intrinsics.areEqual((Object)this.matchmakingMaxDuration, (Object)wars.matchmakingMaxDuration) && Intrinsics.areEqual((Object)this.matchmakingTimeoutCooldown, (Object)wars.matchmakingTimeoutCooldown) && Intrinsics.areEqual((Object)this.warStatusCheckPeriod, (Object)wars.warStatusCheckPeriod) && this.minTeamSize == wars.minTeamSize && Intrinsics.areEqual((Object)this.warFightMaxDuration, (Object)wars.warFightMaxDuration) && Intrinsics.areEqual((Object)this.arenaName, (Object)wars.arenaName) && Intrinsics.areEqual((Object)this.blueTeamRoom, (Object)wars.blueTeamRoom) && Intrinsics.areEqual((Object)this.redTeamRoom, (Object)wars.redTeamRoom) && Intrinsics.areEqual((Object)this.blueTeamHologram, (Object)wars.blueTeamHologram) && Intrinsics.areEqual((Object)this.redTeamHologram, (Object)wars.redTeamHologram) && Intrinsics.areEqual((Object)this.blueTeamSpawns, (Object)wars.blueTeamSpawns) && Intrinsics.areEqual((Object)this.redTeamSpawns, (Object)wars.redTeamSpawns) && Intrinsics.areEqual((Object)this.hologramsContent, (Object)wars.hologramsContent) && Intrinsics.areEqual((Object)this.matchmakingRemainingTimeBossBar, (Object)wars.matchmakingRemainingTimeBossBar) && Intrinsics.areEqual((Object)this.blockedCommands, (Object)wars.blockedCommands) && Intrinsics.areEqual((Object)this.rewardChestItem, (Object)wars.rewardChestItem);
        }
        
        public Wars() {
            this(null, null, null, null, null, null, null, 0, null, null, null, null, null, null, null, null, null, null, null, null, 1048575, null);
        }
    }
}
