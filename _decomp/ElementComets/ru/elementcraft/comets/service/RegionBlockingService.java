// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.comets.service;

import net.kyori.adventure.text.ComponentLike;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import ru.elementcraft.comets.watcher.CometWatchSession;
import java.util.Iterator;
import com.sk89q.worldedit.regions.Region;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.paper.area.Area;
import ru.elementcraft.comets.regeneration.RegenerationTarget;
import java.util.Collection;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import kotlin.text.StringsKt;
import java.util.Locale;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import ru.elementcraft.comets.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import ru.elementcraft.comets.regeneration.WorldRegenerationService;
import org.bukkit.plugin.Plugin;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import ru.elementcraft.comets.watcher.CometWatcher;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import ru.elementcraft.commons.__libraries__.com.google.inject.Singleton;
import org.bukkit.event.Listener;

@Singleton
@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000P
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020	\u0012\f\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0006\u0010\u000f\u001a\u00020\u0010J\u0010\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0007J\u0018\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0010\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\b\u001a\u00020	X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010
                                                   \u001a\b\u0012\u0004\u0012\u00020\f0\u000bX\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u001b""" }, d2 = { "Lru/elementcraft/comets/service/RegionBlockingService;", "Lorg/bukkit/event/Listener;", "cometWatcher", "Lru/elementcraft/comets/watcher/CometWatcher;", "server", "Lorg/bukkit/Server;", "plugin", "Lorg/bukkit/plugin/Plugin;", "regenerationService", "Lru/elementcraft/comets/regeneration/WorldRegenerationService;", "configurationProvider", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/comets/configuration/Configuration;", "<init>", "(Lru/elementcraft/comets/watcher/CometWatcher;Lorg/bukkit/Server;Lorg/bukkit/plugin/Plugin;Lru/elementcraft/comets/regeneration/WorldRegenerationService;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;)V", "setup", "", "onCommand", "event", "Lorg/bukkit/event/player/PlayerCommandPreprocessEvent;", "clashes", "", "area", "Lru/elementcraft/commons/paper/area/Area;", "selection", "Lcom/sk89q/worldedit/regions/Region;", "prevent", "element-comets" })
@SourceDebugExtension({ """
                        SMAP
                        RegionBlockingService.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 RegionBlockingService.kt
                        ru/elementcraft/comets/service/RegionBlockingService
                        + 2 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,64:1
                        1755#2,3:65
                        *S KotlinDebug
                        *F
                        + 1 RegionBlockingService.kt
                        ru/elementcraft/comets/service/RegionBlockingService
                        *L
                        43#1:65,3
                        *E
                        """ })
public final class RegionBlockingService implements Listener
{
    @NotNull
    private final CometWatcher cometWatcher;
    @NotNull
    private final Server server;
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final WorldRegenerationService regenerationService;
    @NotNull
    private final ConfigurationProvider<Configuration> configurationProvider;
    
    @Inject
    public RegionBlockingService(@NotNull final CometWatcher cometWatcher, @NotNull final Server server, @NotNull final Plugin plugin, @NotNull final WorldRegenerationService regenerationService, @NotNull final ConfigurationProvider<Configuration> configurationProvider) {
        Intrinsics.checkNotNullParameter((Object)cometWatcher, "cometWatcher");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)regenerationService, "regenerationService");
        Intrinsics.checkNotNullParameter((Object)configurationProvider, "configurationProvider");
        this.cometWatcher = cometWatcher;
        this.server = server;
        this.plugin = plugin;
        this.regenerationService = regenerationService;
        this.configurationProvider = configurationProvider;
    }
    
    public final void setup() {
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    @EventHandler(priority = EventPriority.HIGH, ignoreCancelled = true)
    public final void onCommand(@NotNull final PlayerCommandPreprocessEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final String message = event.getMessage();
        Intrinsics.checkNotNullExpressionValue((Object)message, "getMessage(...)");
        final String s = message;
        final Locale default1 = Locale.getDefault();
        Intrinsics.checkNotNullExpressionValue((Object)default1, "getDefault(...)");
        final String lowerCase = s.toLowerCase(default1);
        Intrinsics.checkNotNullExpressionValue((Object)lowerCase, "toLowerCase(...)");
        final String command = lowerCase;
        if (!StringsKt.startsWith$default(command, "/rg claim", false, 2, (Object)null) && !StringsKt.startsWith$default(command, "/region claim", false, 2, (Object)null) && !StringsKt.startsWith$default(command, "/worldguard:rg claim", false, 2, (Object)null) && !StringsKt.startsWith$default(command, "/worldguard:region claim", false, 2, (Object)null)) {
            return;
        }
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        final Region selection2 = WorldGuardPlugin.inst().getWorldEdit().getSession(player).getSelection();
        if (selection2 == null) {
            return;
        }
        final Region selection = selection2;
        final Iterable $this$any$iv = this.regenerationService.queue();
        final int $i$f$any = 0;
        boolean b = false;
        Label_0216: {
            if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                b = false;
            }
            else {
                for (final Object element$iv : $this$any$iv) {
                    final RegenerationTarget it = (RegenerationTarget)element$iv;
                    final int n = 0;
                    if (this.clashes(it.targetArea(), selection)) {
                        b = true;
                        break Label_0216;
                    }
                }
                b = false;
            }
        }
        if (b) {
            this.prevent(event);
            return;
        }
        final CometWatchSession cometWatchSession = this.cometWatcher.getCometWatchSession();
        if (cometWatchSession == null) {
            return;
        }
        final CometWatchSession cometSession = cometWatchSession;
        if (this.clashes(new Area(cometSession.getComet().getCraterCenter(), 150, 256, 150), selection)) {
            this.prevent(event);
        }
    }
    
    private final boolean clashes(final Area area, final Region selection) {
        return area.contains(new Area(selection));
    }
    
    private final void prevent(final PlayerCommandPreprocessEvent event) {
        event.getPlayer().sendMessage((ComponentLike)((Configuration)this.configurationProvider.get()).getMessages().getOnRegionCreationBlocked());
        event.setCancelled(true);
    }
}
