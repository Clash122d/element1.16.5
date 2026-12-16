// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.watcher.thread;

import java.util.Iterator;
import net.kyori.adventure.text.Component;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import ru.elementcraft.commons.paper.adventure.AdventureExtensionsKt;
import java.util.Collection;
import ru.elementcraft.commons.universal.util.RandomUtil;
import net.kyori.adventure.text.ComponentLike;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.commons.__libraries__.com.google.inject.assistedinject.Assisted;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.comet.Comet;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.universal.timer.TimerRunnable;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000"
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\u0007\u0010\bJ\b\u0010	\u001a\u00020
                                                   H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u000b""" }, d2 = { "Lru/elementcraft/comets/watcher/thread/CometNotificationThread;", "Lru/elementcraft/commons/universal/timer/TimerRunnable;", "comet", "Lru/elementcraft/comets/comet/Comet;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "<init>", "(Lru/elementcraft/comets/comet/Comet;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "run", "", "element-comets" })
@SourceDebugExtension({ """
                        SMAP
                        CometNotificationThread.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 CometNotificationThread.kt
                        ru/elementcraft/comets/watcher/thread/CometNotificationThread
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,28:1
                        1863#2,2:29
                        *S KotlinDebug
                        *F
                        + 1 CometNotificationThread.kt
                        ru/elementcraft/comets/watcher/thread/CometNotificationThread
                        *L
                        25#1:29,2
                        *E
                        """ })
public final class CometNotificationThread implements TimerRunnable
{
    @NotNull
    private final Comet comet;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public CometNotificationThread(@Assisted @NotNull final Comet comet, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)comet, "comet");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.comet = comet;
        this.configurationProvider = configurationProvider;
    }
    
    public void run() {
        final Component message = AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace((ComponentLike)AdventureExtensionsKt.replace(AdventureExtensionsKt.replace((ComponentLike)RandomUtil.Companion.randomElement((Collection)((Configuration)this.configurationProvider.get()).getSpawn().getMessages()), "%name%", (ComponentLike)this.comet.getConfig().getName().getComponent()), "%x%", String.valueOf(this.comet.getCraterCenter().getBlockX())), "%y%", String.valueOf(this.comet.getCraterCenter().getBlockY())), "%z%", String.valueOf(this.comet.getCraterCenter().getBlockZ()));
        final Collection onlinePlayers = Bukkit.getOnlinePlayers();
        Intrinsics.checkNotNullExpressionValue((Object)onlinePlayers, "getOnlinePlayers(...)");
        final Iterable $this$forEach$iv = onlinePlayers;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final Player player = (Player)element$iv;
            final int n = 0;
            player.sendMessage(message);
        }
    }
}
