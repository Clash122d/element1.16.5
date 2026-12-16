// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.service;

import ru.elementcraft.commons.universal.timer.TimerRunnable;
import org.bukkit.Location;
import java.util.List;
import net.kyori.adventure.util.Ticks;
import ru.elementcraft.commons.paper.area.Area;
import org.bukkit.World;
import kotlin.collections.CollectionsKt;
import ru.elementcraft.comets.configuration.CometConfiguration;
import java.util.Iterator;
import java.util.Collection;
import ru.elementcraft.commons.paper.configuration.configurate.type.ComponentWrapper;
import net.kyori.adventure.text.ComponentLike;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.Nullable;
import kotlin.Unit;
import java.time.Duration;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.LazyKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.Lazy;
import java.util.TimerTask;
import org.bukkit.Server;
import java.util.Timer;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000J
                                                   \u0002\u0018\u0002
                                                   \u0002\u0010\u0000
                                                   \u0000
                                                   \u0002\u0018\u0002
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
                                                   \u0002\u0010	
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010	\u001a\u00020
                                                   ¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001aJ\u0006\u0010\u001c\u001a\u00020\u001aJ\u0006\u0010\u001d\u001a\u00020\u001aJ\b\u0010\u001e\u001a\u0004\u0018\u00010\u0013J\b\u0010\u001f\u001a\u00020\u001aH\u0002R\u0014\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010	\u001a\u00020
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082.¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u000f\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002
                                                   \u0000R \u0010\u0012\u001a\u00070\u0013¢\u0006\u0002\b\u00148FX\u0086\u0084\u0002¢\u0006\f
                                                   \u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0015\u0010\u0016¨\u0006 """ }, d2 = { "Lru/elementcraft/comets/service/CometSpawnScheduler;", "", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "cometSpawnService", "Lru/elementcraft/comets/service/CometSpawnService;", "timer", "Ljava/util/Timer;", "server", "Lorg/bukkit/Server;", "<init>", "(Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/comets/service/CometSpawnService;Ljava/util/Timer;Lorg/bukkit/Server;)V", "timerTask", "Ljava/util/TimerTask;", "lock", "remainingSeconds", "", "estimatedScanTime", "Ljava/time/Duration;", "Lorg/jetbrains/annotations/NotNull;", "getEstimatedScanTime", "()Ljava/time/Duration;", "estimatedScanTime$delegate", "Lkotlin/Lazy;", "setup", "", "schedule", "reset", "destroy", "remainingTime", "tick", "element-comets" })
@SourceDebugExtension({ """
                        SMAP
                        CometSpawnScheduler.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CometSpawnScheduler.kt
                        ru/elementcraft/comets/service/CometSpawnScheduler
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,88:1
                        1863#2,2:89
                        1863#2,2:91
                        *S KotlinDebug
                        *F
                        + 1 CometSpawnScheduler.kt
                        ru/elementcraft/comets/service/CometSpawnScheduler
                        *L
                        78#1:89,2
                        83#1:91,2
                        *E
                        """ })
public final class CometSpawnScheduler
{
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    @NotNull
    private final CometSpawnService cometSpawnService;
    @NotNull
    private final Timer timer;
    @NotNull
    private final Server server;
    private TimerTask timerTask;
    @NotNull
    private final Object lock;
    private long remainingSeconds;
    @NotNull
    private final Lazy estimatedScanTime$delegate;
    
    @Inject
    public CometSpawnScheduler(@NotNull final ConfigurationProvider<Configuration> configurationProvider, @NotNull final CometSpawnService cometSpawnService, @NotNull final Timer timer, @NotNull final Server server) {
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        Intrinsics.checkNotNullParameter((Object)cometSpawnService, "cometSpawnService");
        Intrinsics.checkNotNullParameter((Object)timer, "timer");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        this.configurationProvider = configurationProvider;
        this.cometSpawnService = cometSpawnService;
        this.timer = timer;
        this.server = server;
        this.lock = new Object();
        this.remainingSeconds = -1L;
        this.estimatedScanTime$delegate = LazyKt.lazy(CometSpawnScheduler::estimatedScanTime_delegate$lambda$0);
    }
    
    @NotNull
    public final Duration getEstimatedScanTime() {
        return (Duration)this.estimatedScanTime$delegate.getValue();
    }
    
    public final void setup() {
        this.timerTask = ((TimerRunnable)CometSpawnScheduler::setup$lambda$1).wrap();
        final Timer timer = this.timer;
        TimerTask timerTask;
        if ((timerTask = this.timerTask) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timerTask");
            timerTask = null;
        }
        timer.scheduleAtFixedRate(timerTask, 0L, 1000L);
    }
    
    public final void schedule() {
        synchronized (this.lock) {
            final int n = 0;
            this.remainingSeconds = ((Configuration)this.configurationProvider.get()).getSpawn().getPeriod().toSeconds();
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final void reset() {
        synchronized (this.lock) {
            final int n = 0;
            this.remainingSeconds = -1L;
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    public final void destroy() {
        TimerTask timerTask;
        if ((timerTask = this.timerTask) == null) {
            Intrinsics.throwUninitializedPropertyAccessException("timerTask");
            timerTask = null;
        }
        timerTask.cancel();
    }
    
    @Nullable
    public final Duration remainingTime() {
        return (this.remainingSeconds == -1L) ? null : Duration.ofSeconds(this.remainingSeconds);
    }
    
    private final void tick() {
        synchronized (this.lock) {
            final int n = 0;
            if (this.remainingSeconds == -1L) {
                return;
            }
            if (this.remainingSeconds - 1L < 0L) {
                this.cometSpawnService.spawn();
                this.reset();
                return;
            }
            --this.remainingSeconds;
            final Configuration config = (Configuration)this.configurationProvider.get();
            if (this.remainingSeconds == 300 - RangesKt.coerceAtLeast(this.getEstimatedScanTime().getSeconds(), 0L)) {
                final ComponentWrapper message = config.getMessages().getCometWillSpawnAfter5m();
                final Collection onlinePlayers = Bukkit.getOnlinePlayers();
                Intrinsics.checkNotNullExpressionValue((Object)onlinePlayers, "getOnlinePlayers(...)");
                final Iterable $this$forEach$iv = onlinePlayers;
                final int $i$f$forEach = 0;
                for (final Object element$iv : $this$forEach$iv) {
                    final Player player = (Player)element$iv;
                    final int n2 = 0;
                    player.sendMessage((ComponentLike)message);
                }
            }
            if (this.remainingSeconds == 60 - RangesKt.coerceAtLeast(this.getEstimatedScanTime().getSeconds(), 0L)) {
                final ComponentWrapper message = config.getMessages().getCometWillSpawnAfter1m();
                final Collection onlinePlayers2 = Bukkit.getOnlinePlayers();
                Intrinsics.checkNotNullExpressionValue((Object)onlinePlayers2, "getOnlinePlayers(...)");
                final Iterable $this$forEach$iv = onlinePlayers2;
                final int $i$f$forEach = 0;
                for (final Object element$iv : $this$forEach$iv) {
                    final Player player = (Player)element$iv;
                    final int n3 = 0;
                    player.sendMessage((ComponentLike)message);
                }
            }
            final Unit instance = Unit.INSTANCE;
        }
    }
    
    private static final Duration estimatedScanTime_delegate$lambda$0(final CometSpawnScheduler this$0) {
        final CometConfiguration template = (CometConfiguration)CollectionsKt.first((Iterable)((Configuration)this$0.configurationProvider.get()).getComets());
        final List worlds = this$0.server.getWorlds();
        Intrinsics.checkNotNullExpressionValue((Object)worlds, "getWorlds(...)");
        final Location spawnLocation = ((World)CollectionsKt.first(worlds)).getSpawnLocation();
        Intrinsics.checkNotNullExpressionValue((Object)spawnLocation, "getSpawnLocation(...)");
        final Area regenerationArea = new Area(spawnLocation, template.getCrater().getRegenerationLength(), template.getCrater().getRegenerationHeight(), template.getCrater().getRegenerationWidth());
        return Ticks.duration(regenerationArea.size() / ((Configuration)this$0.configurationProvider.get()).getPerfomance().getScanBlocksPerTick());
    }
    
    private static final void setup$lambda$1(final CometSpawnScheduler this$0) {
        this$0.tick();
    }
}
