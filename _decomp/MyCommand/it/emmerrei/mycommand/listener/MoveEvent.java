// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import org.bukkit.event.EventHandler;
import it.emmerrei.mycommand.execute.CheckWarmUps;
import java.util.HashMap;
import it.emmerrei.mycommand.execute.types.WarmupsAndCooldowns;
import org.bukkit.event.player.PlayerMoveEvent;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.Listener;

public class MoveEvent implements Listener
{
    static Main plugin;
    
    public MoveEvent(final Main plugin) {
        MoveEvent.plugin = plugin;
    }
    
    @EventHandler
    public void onPlayerMove(final PlayerMoveEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (WarmupsAndCooldowns.WarmUpPlayerlist.containsKey(event.getPlayer().getName()) && !WarmupsAndCooldowns.WarmUpPlayerlist.get(event.getPlayer().getName()).isEmpty()) {
            event.getPlayer().sendMessage("§6Warm-ups for the following command(s) :");
            event.getPlayer().sendMessage("§e" + WarmupsAndCooldowns.WarmUpPlayerlist.get(event.getPlayer().getName()).keySet().toString() + " §6have been cancelled!");
            WarmupsAndCooldowns.WarmUpPlayerlist.get(event.getPlayer().getName()).clear();
        }
        if (CheckWarmUps.Players_in_warmup.containsKey(event.getPlayer()) && !CheckWarmUps.Players_in_warmup.get(event.getPlayer()).isEmpty()) {
            event.getPlayer().sendMessage("§6Warm-ups for the following command(s) :");
            event.getPlayer().sendMessage("§e" + CheckWarmUps.Players_in_warmup.get(event.getPlayer()).toString() + " §6have been cancelled!");
            CheckWarmUps.Players_in_warmup.get(event.getPlayer()).clear();
        }
    }
}
