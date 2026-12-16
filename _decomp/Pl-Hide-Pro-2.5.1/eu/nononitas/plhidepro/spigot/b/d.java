// 
// Decompiled by Procyon v0.6.0
// 

package eu.nononitas.plhidepro.spigot.b;

import java.util.concurrent.ConcurrentHashMap;
import java.util.List;
import java.lang.reflect.Field;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import org.bukkit.plugin.Plugin;
import java.util.function.Consumer;
import java.util.Objects;
import eu.nononitas.plhidepro.c.c;
import org.bukkit.Bukkit;
import eu.nononitas.plhidepro.spigot.PlHideProSpigot;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import eu.nononitas.plhidepro.api.player.PlHidePlayer;
import eu.nononitas.plhidepro.PlHidePro;
import eu.nononitas.plhidepro.spigot.a.a;
import org.bukkit.event.player.PlayerLoginEvent;
import java.util.UUID;
import java.util.Set;
import org.bukkit.event.Listener;

public class d implements Listener
{
    static Set<UUID> a;
    
    @EventHandler
    public void a(final PlayerLoginEvent playerLoginEvent) {
        final a a = new a(playerLoginEvent.getPlayer());
        PlHidePro.a().a((PlHidePlayer)a);
        d.a.add(playerLoginEvent.getPlayer().getUniqueId());
        PlHidePro.b().a("Registered player: " + playerLoginEvent.getPlayer().getName() + " \nGroup " + a.getGroup().getGroupNames() + " \nGroup mode commands " + a.getGroupModeCommands() + " \nGroup mode tabcomplete " + a.getGroupModeTabcomplete() + " \nInherited groups " + a.getGroup().getInheritedGroups() + " \nUnblock pl-named-commands execution " + a.unblockPluginNamedCommandsExecution() + " \nUnblock pl-named-commands tabcomplete " + a.unblockPluginNamedCommandsTabcomplete());
    }
    
    @EventHandler
    public void a(final PlayerQuitEvent playerQuitEvent) {
        PlHidePro.a().a(playerQuitEvent.getPlayer());
        PlHidePro.b().a("Unregistered player: " + playerQuitEvent.getPlayer().getName());
    }
    
    @EventHandler
    public void a(final PlayerJoinEvent playerJoinEvent) {
        if (PlHideProSpigot.e().getConfig().getBoolean("update-notify") && playerJoinEvent.getPlayer().hasPermission("plhide.reload")) {
            Bukkit.getScheduler().runTaskAsynchronously((Plugin)PlHideProSpigot.e(), () -> {
                c.a(false);
                Objects.requireNonNull(obj);
                final Iterable<Object> iterable;
                iterable.forEach((Consumer<? super Object>)obj::sendMessage);
                return;
            });
        }
        if (PlHideProSpigot.a()) {
            return;
        }
        final Player player = playerJoinEvent.getPlayer();
        if (PlHideProSpigot.e().getConfig().getBoolean("replace-f3-server-brand")) {
            try {
                final Field declaredField = playerJoinEvent.getPlayer().getClass().getDeclaredField("channels");
                declaredField.setAccessible(true);
                ((Set)declaredField.get(playerJoinEvent.getPlayer())).add(PlHideProSpigot.b());
                player.sendPluginMessage((Plugin)PlHideProSpigot.e(), PlHideProSpigot.b(), eu.nononitas.plhidepro.c.a.a(PlHideProSpigot.a("f3-server-brand") + ChatColor.RESET));
            }
            catch (final ReflectiveOperationException ex) {
                PlHideProSpigot.e().getLogger().severe("Can't add brand channel to Player " + player.getName());
                ex.printStackTrace();
            }
        }
    }
    
    static {
        d.a = (Set<UUID>)ConcurrentHashMap.newKeySet();
    }
}
