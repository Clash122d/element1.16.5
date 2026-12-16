// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager.event;

import org.bukkit.event.EventHandler;
import fr.k0bus.creativemanager.manager.InventoryManager;
import java.io.IOException;
import java.util.Properties;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import org.bukkit.event.player.PlayerJoinEvent;
import fr.k0bus.creativemanager.CreativeManager;
import org.bukkit.event.Listener;

public class PlayerLogin implements Listener
{
    private final CreativeManager plugin;
    
    public PlayerLogin(final CreativeManager plugin) {
        this.plugin = plugin;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onLogin(final PlayerJoinEvent e) {
        boolean forceGamemode = false;
        try {
            final BufferedReader is = new BufferedReader(new FileReader("server.properties"));
            final Properties props = new Properties();
            props.load(is);
            is.close();
            forceGamemode = Boolean.parseBoolean(props.getProperty("force-gamemode"));
        }
        catch (final IOException ex) {}
        if (forceGamemode && !e.getPlayer().hasPermission("creativemanager.bypass.inventory")) {
            final InventoryManager im = new InventoryManager(e.getPlayer(), this.plugin);
            if (im.hasContent()) {
                im.loadInventory(this.plugin.getServer().getDefaultGameMode());
            }
            else {
                im.saveInventory(e.getPlayer().getGameMode());
            }
        }
    }
}
