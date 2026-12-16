// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.rtp.service;

import ru.elementcraft.commons.universal.ExtensionsKt;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import java.util.UUID;
import java.time.Instant;
import java.time.Duration;
import ru.elementcraft.rtp.RTPType;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.set.FastSet;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.ObjectSet;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Singleton;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u00006
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B	\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010	\u001a\u00020
                                                   2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eR!\u0010\u0004\u001a\u0015\u0012\f\u0012
                                                    \u0007*\u0004\u0018\u00010\u00060\u00060\u0005¢\u0006\u0002\b\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/rtp/service/CooldownService;", "", "<init>", "()V", "cooldowns", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/ObjectSet;", "Lru/elementcraft/rtp/service/CooldownService$CooldownEntry;", "kotlin.jvm.PlatformType", "Lorg/jetbrains/annotations/NotNull;", "addCooldown", "", "player", "Lorg/bukkit/entity/Player;", "rtpType", "Lru/elementcraft/rtp/RTPType;", "duration", "Ljava/time/Duration;", "remainingTime", "CooldownEntry", "element-rtp" })
@SourceDebugExtension({ """
                        SMAP
                        CooldownService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CooldownService.kt
                        ru/elementcraft/rtp/service/CooldownService
                        + 2 fake.kt
                        kotlin/jvm/internal/FakeKt
                        *L
                        1#1,44:1
                        1#2:45
                        *E
                        """ })
public final class CooldownService
{
    @NotNull
    private final ObjectSet<CooldownEntry> cooldowns;
    
    @Inject
    public CooldownService() {
        final ObjectSet create = FastSet.objects.create();
        Intrinsics.checkNotNullExpressionValue((Object)create, "create(...)");
        this.cooldowns = (ObjectSet<CooldownEntry>)create;
    }
    
    public final void addCooldown(@NotNull final Player player, @NotNull final RTPType rtpType, @NotNull final Duration duration) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)rtpType, "rtpType");
        Intrinsics.checkNotNullParameter((Object)duration, "duration");
        synchronized (this.cooldowns) {
            final int n = 0;
            this.cooldowns.removeIf(CooldownService::addCooldown$lambda$4$lambda$1);
            this.cooldowns.removeIf(CooldownService::addCooldown$lambda$4$lambda$3);
            final ObjectSet<CooldownEntry> cooldowns = this.cooldowns;
            final UUID uniqueId = player.getUniqueId();
            Intrinsics.checkNotNullExpressionValue((Object)uniqueId, "getUniqueId(...)");
            final Instant now = Instant.now();
            Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
            cooldowns.add((Object)new CooldownEntry(uniqueId, rtpType, duration, now));
        }
    }
    
    @Nullable
    public final Duration remainingTime(@NotNull final Player player, @NotNull final RTPType rtpType) {
        Intrinsics.checkNotNullParameter((Object)player, "player");
        Intrinsics.checkNotNullParameter((Object)rtpType, "rtpType");
        synchronized (this.cooldowns) {
            final int n = 0;
            while (true) {
                for (final Object next : (Iterable)this.cooldowns) {
                    final CooldownEntry it = (CooldownEntry)next;
                    final int n2 = 0;
                    if (Intrinsics.areEqual((Object)it.getPlayerUuid(), (Object)player.getUniqueId()) && it.getRtpType() == rtpType) {
                        final CooldownEntry cooldownEntry = (CooldownEntry)next;
                        final CooldownEntry cooldownEntry2 = cooldownEntry;
                        return (cooldownEntry2 != null) ? cooldownEntry2.remainingTime() : null;
                    }
                }
                final CooldownEntry cooldownEntry = null;
                continue;
            }
        }
    }
    
    private static final boolean addCooldown$lambda$4$lambda$0(final CooldownEntry it) {
        return it.remainingTime() == null;
    }
    
    private static final boolean addCooldown$lambda$4$lambda$1(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    private static final boolean addCooldown$lambda$4$lambda$2(final Player $player, final RTPType $rtpType, final CooldownEntry it) {
        return Intrinsics.areEqual((Object)it.getPlayerUuid(), (Object)$player.getUniqueId()) && it.getRtpType() == $rtpType;
    }
    
    private static final boolean addCooldown$lambda$4$lambda$3(final Function1 $tmp0, final Object p0) {
        return (boolean)$tmp0.invoke(p0);
    }
    
    @Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                       \u00008
                                                       \u0002\u0018\u0002
                                                       \u0002\u0010\u0000
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0000
                                                       \u0002\u0018\u0002
                                                       \u0002\b\u0011
                                                       \u0002\u0010\u000b
                                                       \u0002\b\u0002
                                                       \u0002\u0010\b
                                                       \u0000
                                                       \u0002\u0010\u000e
                                                       \u0000\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	¢\u0006\u0004\b
                                                       \u0010\u000bJ\b\u0010\u0014\u001a\u0004\u0018\u00010\u0007J	\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J	\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J	\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J	\u0010\u0018\u001a\u00020	H\u00c6\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020	H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J	\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J	\u0010\u001f\u001a\u00020 H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                       \u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b
                                                       \u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020	¢\u0006\b
                                                       \u0000\u001a\u0004\b\u0012\u0010\u0013¨\u0006!""" }, d2 = { "Lru/elementcraft/rtp/service/CooldownService$CooldownEntry;", "", "playerUuid", "Ljava/util/UUID;", "rtpType", "Lru/elementcraft/rtp/RTPType;", "duration", "Ljava/time/Duration;", "startTime", "Ljava/time/Instant;", "<init>", "(Ljava/util/UUID;Lru/elementcraft/rtp/RTPType;Ljava/time/Duration;Ljava/time/Instant;)V", "getPlayerUuid", "()Ljava/util/UUID;", "getRtpType", "()Lru/elementcraft/rtp/RTPType;", "getDuration", "()Ljava/time/Duration;", "getStartTime", "()Ljava/time/Instant;", "remainingTime", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "element-rtp" })
    @SourceDebugExtension({ """
                            SMAP
                            CooldownService.kt
                            Kotlin
                            *S Kotlin
                            *F
                            + 1 CooldownService.kt
                            ru/elementcraft/rtp/service/CooldownService$CooldownEntry
                            + 2 fake.kt
                            kotlin/jvm/internal/FakeKt
                            *L
                            1#1,44:1
                            1#2:45
                            *E
                            """ })
    private static final class CooldownEntry
    {
        @NotNull
        private final UUID playerUuid;
        @NotNull
        private final RTPType rtpType;
        @NotNull
        private final Duration duration;
        @NotNull
        private final Instant startTime;
        
        public CooldownEntry(@NotNull final UUID playerUuid, @NotNull final RTPType rtpType, @NotNull final Duration duration, @NotNull final Instant startTime) {
            Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
            Intrinsics.checkNotNullParameter((Object)rtpType, "rtpType");
            Intrinsics.checkNotNullParameter((Object)duration, "duration");
            Intrinsics.checkNotNullParameter((Object)startTime, "startTime");
            this.playerUuid = playerUuid;
            this.rtpType = rtpType;
            this.duration = duration;
            this.startTime = startTime;
        }
        
        @NotNull
        public final UUID getPlayerUuid() {
            return this.playerUuid;
        }
        
        @NotNull
        public final RTPType getRtpType() {
            return this.rtpType;
        }
        
        @NotNull
        public final Duration getDuration() {
            return this.duration;
        }
        
        @NotNull
        public final Instant getStartTime() {
            return this.startTime;
        }
        
        @Nullable
        public final Duration remainingTime() {
            final Instant now = Instant.now();
            Intrinsics.checkNotNullExpressionValue((Object)now, "now(...)");
            final Instant plusMillis = this.startTime.plusMillis(this.duration.toMillis());
            Intrinsics.checkNotNullExpressionValue((Object)plusMillis, "plusMillis(...)");
            final Duration it = ExtensionsKt.timeUntil(now, plusMillis);
            final int n = 0;
            return ExtensionsKt.isPositive(it) ? it : null;
        }
        
        @NotNull
        public final UUID component1() {
            return this.playerUuid;
        }
        
        @NotNull
        public final RTPType component2() {
            return this.rtpType;
        }
        
        @NotNull
        public final Duration component3() {
            return this.duration;
        }
        
        @NotNull
        public final Instant component4() {
            return this.startTime;
        }
        
        @NotNull
        public final CooldownEntry copy(@NotNull final UUID playerUuid, @NotNull final RTPType rtpType, @NotNull final Duration duration, @NotNull final Instant startTime) {
            Intrinsics.checkNotNullParameter((Object)playerUuid, "playerUuid");
            Intrinsics.checkNotNullParameter((Object)rtpType, "rtpType");
            Intrinsics.checkNotNullParameter((Object)duration, "duration");
            Intrinsics.checkNotNullParameter((Object)startTime, "startTime");
            return new CooldownEntry(playerUuid, rtpType, duration, startTime);
        }
        
        @NotNull
        @Override
        public String toString() {
            return "CooldownEntry(playerUuid=" + this.playerUuid + ", rtpType=" + this.rtpType + ", duration=" + this.duration + ", startTime=" + this.startTime;
        }
        
        @Override
        public int hashCode() {
            int result = this.playerUuid.hashCode();
            result = result * 31 + this.rtpType.hashCode();
            result = result * 31 + this.duration.hashCode();
            result = result * 31 + this.startTime.hashCode();
            return result;
        }
        
        @Override
        public boolean equals(@Nullable final Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CooldownEntry)) {
                return false;
            }
            final CooldownEntry cooldownEntry = (CooldownEntry)other;
            return Intrinsics.areEqual((Object)this.playerUuid, (Object)cooldownEntry.playerUuid) && this.rtpType == cooldownEntry.rtpType && Intrinsics.areEqual((Object)this.duration, (Object)cooldownEntry.duration) && Intrinsics.areEqual((Object)this.startTime, (Object)cooldownEntry.startTime);
        }
    }
}
