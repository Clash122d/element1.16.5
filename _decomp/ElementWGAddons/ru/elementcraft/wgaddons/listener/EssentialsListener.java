// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.wgaddons.listener;

import org.bukkit.GameMode;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerChangedWorldEvent;
import ru.elementcraft.commons.__libraries__.jakarta.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import com.earth2me.essentials.Essentials;
import org.bukkit.Server;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000,
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0010\u0002
                                                   \u0002\b\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010	J\u0006\u0010
                                                   \u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000eH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002
                                                   \u0000¨\u0006\u000f""" }, d2 = { "Lru/elementcraft/wgaddons/listener/EssentialsListener;", "Lorg/bukkit/event/Listener;", "plugin", "Lorg/bukkit/plugin/Plugin;", "server", "Lorg/bukkit/Server;", "essentials", "Lcom/earth2me/essentials/Essentials;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lorg/bukkit/Server;Lcom/earth2me/essentials/Essentials;)V", "setup", "", "onPlayerChangedWorldEvent", "event", "Lorg/bukkit/event/player/PlayerChangedWorldEvent;", "element-wg-addons" })
public final class EssentialsListener implements Listener
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final Server server;
    @NotNull
    private final Essentials essentials;
    
    @Inject
    public EssentialsListener(@NotNull final Plugin plugin, @NotNull final Server server, @NotNull final Essentials essentials) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)server, "server");
        Intrinsics.checkNotNullParameter((Object)essentials, "essentials");
        this.plugin = plugin;
        this.server = server;
        this.essentials = essentials;
    }
    
    public final void setup() {
        this.server.getPluginManager().registerEvents((Listener)this, this.plugin);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public final void onPlayerChangedWorldEvent(@NotNull final PlayerChangedWorldEvent event) {
        Intrinsics.checkNotNullParameter((Object)event, "event");
        final Player player2 = event.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        Bukkit.getScheduler().runTask(this.plugin, EssentialsListener::onPlayerChangedWorldEvent$lambda$0);
    }
    
    private static final void onPlayerChangedWorldEvent$lambda$0(final EssentialsListener this$0, final Player $player) {
        if (this$0.essentials.getSettings().isWorldChangeFlyResetEnabled() && $player.getGameMode() != GameMode.CREATIVE && $player.getGameMode() != GameMode.SPECTATOR && !$player.hasPermission("essentials.fly")) {
            $player.setFallDistance(0.0f);
            $player.setAllowFlight(false);
        }
    }
}
