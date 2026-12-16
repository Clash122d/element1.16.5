// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97;

import org.bukkit.event.EventHandler;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.ChatColor;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.Listener;

public class Actualizacion implements Listener
{
    private PlayerKits plugin;
    
    public Actualizacion(final PlayerKits plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler
    public void Join(final PlayerJoinEvent event) {
        final Player jugador = event.getPlayer();
        final FileConfiguration config = this.plugin.getConfig();
        if (config.getString("Config.update_notify").equals("true") && jugador.isOp() && !this.plugin.version.equals(this.plugin.latestversion)) {
            jugador.sendMessage(String.valueOf(PlayerKits.nombrePlugin) + ChatColor.RED + " There is a new version available. " + ChatColor.YELLOW + "(" + ChatColor.GRAY + this.plugin.latestversion + ChatColor.YELLOW + ")");
            jugador.sendMessage(ChatColor.RED + "You can download it at: " + ChatColor.GREEN + "https://www.spigotmc.org/resources/75185/");
        }
    }
}
