// 
// Decompiled by Procyon v0.6.0
// 

package pk.ajneb97.api;

import pk.ajneb97.managers.JugadorManager;
import org.bukkit.configuration.file.FileConfiguration;
import net.md_5.bungee.api.ChatColor;
import pk.ajneb97.otros.Utilidades;
import org.bukkit.entity.Player;
import pk.ajneb97.PlayerKits;

public class PlayerKitsAPI
{
    private static PlayerKits plugin;
    
    public PlayerKitsAPI(final PlayerKits plugin) {
        PlayerKitsAPI.plugin = plugin;
    }
    
    public static String getCooldown(final Player player, final String kit) {
        final FileConfiguration config = PlayerKitsAPI.plugin.getConfig();
        final FileConfiguration configKits = PlayerKitsAPI.plugin.getKits();
        final JugadorManager jManager = PlayerKitsAPI.plugin.getJugadorManager();
        final String cooldown = Utilidades.getCooldown(kit, player, configKits, config, jManager);
        if (cooldown.equals("ready")) {
            return ChatColor.translateAlternateColorCodes('&', config.getString("Messages.cooldownPlaceholderReady"));
        }
        if (cooldown.equals("no_existe")) {
            return null;
        }
        return cooldown;
    }
    
    public static String getNBTSeparationCharacter() {
        return PlayerKitsAPI.plugin.getNbtSeparationChar();
    }
}
