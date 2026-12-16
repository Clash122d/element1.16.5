// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import it.emmerrei.mycommand.Main;
import org.bukkit.scheduler.BukkitTask;
import it.emmerrei.mycommand.execute.types.ScoreBoard;
import org.bukkit.event.player.PlayerKickEvent;
import org.bukkit.event.Listener;

public class ScoreboardListener implements Listener
{
    @EventHandler
    public void onPlayerKick(final PlayerKickEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (ScoreBoard.players_scoreboard_update_task_id.containsKey(event.getPlayer().getName())) {
            final BukkitTask taskid = ScoreBoard.players_scoreboard_update_task_id.get(event.getPlayer().getName());
            Main.instance.getServer().getScheduler().cancelTask(taskid.getTaskId());
        }
    }
    
    @EventHandler
    public void onPlayerQuit(final PlayerQuitEvent event) {
        if (ScoreBoard.players_scoreboard_update_task_id.containsKey(event.getPlayer().getName())) {
            final BukkitTask taskid = ScoreBoard.players_scoreboard_update_task_id.get(event.getPlayer().getName());
            Main.instance.getServer().getScheduler().cancelTask(taskid.getTaskId());
        }
    }
}
