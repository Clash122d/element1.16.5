// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.watcher.thread;

import org.bukkit.Location;
import java.util.Iterator;
import java.util.Collection;
import ru.cwcode.soul_krt.elementcraft.elementtraining.ElementTrainingAPI;
import org.bukkit.entity.Player;
import kotlin.NoWhenBranchMatchedException;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.LazyKt;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.ComponentLike;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import kotlin.Lazy;
import net.kyori.adventure.bossbar.BossBar;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.comet.Comet;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.universal.timer.TimerRunnable;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000,
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0006
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0011H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0013\u0010\b\u001a\u00070	¢\u0006\u0002\b
                                                   X\u0082\u0004¢\u0006\u0002
                                                   \u0000R \u0010\u000b\u001a\u00070	¢\u0006\u0002\b
                                                   8BX\u0082\u0084\u0002¢\u0006\f
                                                   \u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010¨\u0006\u0013""" }, d2 = { "Lru/elementcraft/comets/watcher/thread/CometBossBarUpdaterThread;", "Lru/elementcraft/commons/universal/timer/TimerRunnable;", "comet", "Lru/elementcraft/comets/comet/Comet;", "server", "Lorg/bukkit/Server;", "<init>", "(Lru/elementcraft/comets/comet/Comet;Lorg/bukkit/Server;)V", "nearbyBossBar", "Lnet/kyori/adventure/bossbar/BossBar;", "Lorg/jetbrains/annotations/NotNull;", "farBossBar", "getFarBossBar", "()Lnet/kyori/adventure/bossbar/BossBar;", "farBossBar$delegate", "Lkotlin/Lazy;", "run", "", "cancel", "element-comets" })
@SourceDebugExtension({ """
                        SMAP
                        CometBossBarUpdaterThread.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CometBossBarUpdaterThread.kt
                        ru/elementcraft/comets/watcher/thread/CometBossBarUpdaterThread
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,76:1
                        1863#2,2:77
                        1863#2,2:79
                        *S KotlinDebug
                        *F
                        + 1 CometBossBarUpdaterThread.kt
                        ru/elementcraft/comets/watcher/thread/CometBossBarUpdaterThread
                        *L
                        48#1:77,2
                        70#1:79,2
                        *E
                        """ })
public final class CometBossBarUpdaterThread implements TimerRunnable
{
    @NotNull
    private final Comet comet;
    @NotNull
    private final Server server;
    @NotNull
    private final BossBar nearbyBossBar;
    @NotNull
    private final Lazy farBossBar$delegate;
    
    @Inject
    public CometBossBarUpdaterThread(@Assisted @NotNull final Comet comet, @NotNull final Server server) {
        Intrinsics.checkNotNullParameter((Object)comet, "comet");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        this.comet = comet;
        this.server = server;
        final BossBar bossBar = BossBar.bossBar((ComponentLike)Component.text(), 0.0f, BossBar.Color.YELLOW, BossBar.Overlay.PROGRESS);
        Intrinsics.checkNotNullExpressionValue((Object)bossBar, "bossBar(...)");
        this.nearbyBossBar = bossBar;
        this.farBossBar$delegate = LazyKt.lazy(CometBossBarUpdaterThread::farBossBar_delegate$lambda$0);
    }
    
    private final BossBar getFarBossBar() {
        return (BossBar)this.farBossBar$delegate.getValue();
    }
    
    public void run() {
        this.nearbyBossBar.name(AdventureExtensionsKt.replace((ComponentLike)this.comet.getConfig().getBossbarContents(), "%hp_percent%", String.valueOf(this.comet.healthPercent())));
        this.nearbyBossBar.progress((float)(this.comet.healthPercent() / 100.0));
        final BossBar nearbyBossBar = this.nearbyBossBar;
        nearbyBossBar.color(switch (WhenMappings.$EnumSwitchMapping$0[this.comet.getElement().ordinal()]) {
            case 1 -> BossBar.Color.RED;
            case 2 -> BossBar.Color.BLUE;
            case 3 -> BossBar.Color.WHITE;
            case 4 -> BossBar.Color.GREEN;
            default -> throw new NoWhenBranchMatchedException();
        });
        final Collection onlinePlayers = this.server.getOnlinePlayers();
        Intrinsics.checkNotNullExpressionValue((Object)onlinePlayers, "getOnlinePlayers(...)");
        final Iterable $this$forEach$iv = onlinePlayers;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Player player = (Player)element$iv;
            final int n = 0;
            final boolean isOnTraining = ElementTrainingAPI.getLevelRunnerService().hasRunner(player);
            if (isOnTraining) {
                player.hideBossBar(this.getFarBossBar());
                player.hideBossBar(this.nearbyBossBar);
            }
            else {
                final Comet comet = this.comet;
                final Location location = player.getLocation();
                Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
                final boolean nearDistance = comet.distance(location) <= 70.0;
                if (!nearDistance) {
                    player.hideBossBar(this.nearbyBossBar);
                    player.showBossBar(this.getFarBossBar());
                }
                else {
                    player.hideBossBar(this.getFarBossBar());
                    player.showBossBar(this.nearbyBossBar);
                }
            }
        }
    }
    
    public void cancel() {
        final Collection onlinePlayers = this.server.getOnlinePlayers();
        Intrinsics.checkNotNullExpressionValue((Object)onlinePlayers, "getOnlinePlayers(...)");
        final Iterable $this$forEach$iv = onlinePlayers;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Player it = (Player)element$iv;
            final int n = 0;
            it.hideBossBar(this.nearbyBossBar);
            it.hideBossBar(this.getFarBossBar());
        }
    }
    
    private static final BossBar farBossBar_delegate$lambda$0(final CometBossBarUpdaterThread this$0) {
        final Location loc = this$0.comet.getCraterCenter();
        final ComponentLike componentLike = (ComponentLike)this$0.comet.getConfig().getFarBossbarContents();
        final String s = "%world%";
        final String name = loc.getWorld().getName();
        Intrinsics.checkNotNullExpressionValue((Object)name, "getName(...)");
        return BossBar.bossBar(AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace(componentLike, s, name), "%x%", String.valueOf((int)loc.getX())), "%y%", String.valueOf((int)loc.getY())), "%z%", String.valueOf((int)loc.getZ())), 1.0f, BossBar.Color.YELLOW, BossBar.Overlay.PROGRESS);
    }
}
