// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.hook.hooks;

import com.massivecraft.factions.event.PowerLossEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import com.massivecraft.factions.entity.MPlayer;
import com.massivecraft.factions.event.EventFactionsPowerChange;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import me.realized.duels.util.Log;
import me.realized.duels.util.reflect.ReflectionUtil;
import me.realized.duels.arena.ArenaManagerImpl;
import me.realized.duels.config.Config;
import me.realized.duels.DuelsPlugin;
import me.realized.duels.util.hook.PluginHook;

public class FactionsHook extends PluginHook<DuelsPlugin>
{
    public static final String NAME = "Factions";
    private final Config config;
    private final ArenaManagerImpl arenaManager;
    
    public FactionsHook(final DuelsPlugin plugin) {
        super(plugin, "Factions");
        this.config = plugin.getConfiguration();
        this.arenaManager = plugin.getArenaManager();
        Listener listener = null;
        if (ReflectionUtil.getClassUnsafe("com.massivecraft.factions.event.PowerLossEvent") != null) {
            listener = (Listener)new FactionsUUIDListener();
        }
        else if (ReflectionUtil.getClassUnsafe("com.massivecraft.factions.event.EventFactionsPowerChange") != null) {
            listener = (Listener)new Factions2Listener();
        }
        if (listener == null) {
            Log.error("Could not detect this version of Factions. Please contact the developer if you believe this is an error.");
            return;
        }
        Bukkit.getPluginManager().registerEvents(listener, (Plugin)plugin);
    }
    
    public class Factions2Listener implements Listener
    {
        @EventHandler
        public void on(final EventFactionsPowerChange event) {
            if (!FactionsHook.this.config.isFNoPowerLoss()) {
                return;
            }
            final MPlayer mPlayer = event.getMPlayer();
            final Player player = mPlayer.getPlayer();
            if (player == null || !FactionsHook.this.arenaManager.isInMatch(player)) {
                return;
            }
            event.setCancelled(true);
        }
    }
    
    public class FactionsUUIDListener implements Listener
    {
        @EventHandler
        public void on(final PowerLossEvent event) {
            if (!FactionsHook.this.config.isFuNoPowerLoss()) {
                return;
            }
            final Player player = event.getfPlayer().getPlayer();
            if (player == null || !FactionsHook.this.arenaManager.isInMatch(player)) {
                return;
            }
            event.setCancelled(true);
        }
    }
}
