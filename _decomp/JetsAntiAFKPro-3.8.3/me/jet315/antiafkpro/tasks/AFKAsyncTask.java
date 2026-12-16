// 
// Decompiled by Procyon v0.6.0
// 

package me.jet315.antiafkpro.tasks;

import me.jet315.antiafkpro.utils.MouseLocation;
import java.util.Iterator;
import me.jet315.antiafkpro.actions.ActionNode;
import me.jet315.antiafkpro.manager.AFKPlayer;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.plugin.Plugin;
import me.jet315.antiafkpro.properties.Messages;
import me.jet315.antiafkpro.properties.Properties;
import me.jet315.antiafkpro.gui.GUIController;
import me.jet315.antiafkpro.manager.ActionController;
import me.jet315.antiafkpro.manager.PlayerController;
import me.jet315.antiafkpro.JetsAntiAFKPro;
import org.bukkit.scheduler.BukkitRunnable;

public class AFKAsyncTask extends BukkitRunnable
{
    private JetsAntiAFKPro plugin;
    private PlayerController playerController;
    private ActionController actionController;
    private GUIController guiController;
    private Properties properties;
    private Messages messages;
    private int counter;
    
    public void enable() {
        this.runTaskTimerAsynchronously((Plugin)this.plugin, 20L, (long)(this.properties.getCheckDelay() * 20));
    }
    
    public AFKAsyncTask(final JetsAntiAFKPro plugin, final PlayerController playerController, final ActionController actionController, final GUIController guiController, final Properties properties, final Messages messages) {
        this.counter = 596;
        this.plugin = plugin;
        this.playerController = playerController;
        this.actionController = actionController;
        this.guiController = guiController;
        this.properties = properties;
        this.messages = messages;
    }
    
    public void run() {
        this.counter += this.properties.getCheckDelay();
        if (this.counter >= 600) {
            if (this.properties.isStorePlayerTime()) {
                this.plugin.getAntiAFKProAPI().refreshTop100AFKPlayers();
            }
            this.counter = 0;
        }
        for (final Player player : Bukkit.getOnlinePlayers()) {
            final AFKPlayer afkPlayer = this.playerController.getOnlinePlayers().get(player.getUniqueId());
            if (afkPlayer != null) {
                if (JetsAntiAFKPro.getInstance().getProperties().getPlaytimeExemptWorlds().contains(afkPlayer.getPlayer().getWorld().getName())) {
                    continue;
                }
                afkPlayer.setSessionPlayTime(afkPlayer.getSessionPlayTime() + this.properties.getCheckDelay());
                if ((this.properties.getStopCountingPlaytime() == -1 || afkPlayer.getSecondsAFK() <= this.properties.getStopCountingPlaytime()) && (!this.properties.isDisablePlaytimeInVanish() || !afkPlayer.getPlayer().isInvisible())) {
                    afkPlayer.setSecondsPlayed(afkPlayer.getSecondsPlayed() + this.properties.getCheckDelay());
                    this.actionController.checkPlayerAgainstTimeNodes(afkPlayer);
                }
                if (this.updateAFKPlayer(afkPlayer)) {
                    if (this.properties.isIgnoreOppedPlayers() && afkPlayer.getPlayer().isOp()) {
                        continue;
                    }
                    this.actionController.checkPlayerAgainstAFKNodes(afkPlayer);
                    this.actionController.checkPlayerAgainstReturnAFKActionNodes(afkPlayer);
                }
                else {
                    if (afkPlayer.getActionNodesToExecuteWhenReturnFromAFK().size() > 0) {
                        final Iterator<ActionNode> iterator2 = afkPlayer.getActionNodesToExecuteWhenReturnFromAFK().iterator();
                        while (iterator2.hasNext()) {
                            Bukkit.getScheduler().runTaskLater((Plugin)this.plugin, (Runnable)new Runnable() {
                                final /* synthetic */ ActionNode val$action = iterator2.next();
                                
                                @Override
                                public void run() {
                                    this.val$action.execute(afkPlayer);
                                }
                            }, 5L);
                        }
                        afkPlayer.getActionNodesToExecuteWhenReturnFromAFK().clear();
                    }
                    if (!afkPlayer.isPlayerAFKByCommand()) {
                        continue;
                    }
                    afkPlayer.setPlayerAFKByCommand(false);
                    if (!this.messages.getPlayerReturnFromAFK().equalsIgnoreCase("none")) {
                        afkPlayer.getPlayer().sendMessage(this.messages.getPlayerReturnFromAFK().replaceAll("%PREFIX%", this.properties.getPluginPrefix()));
                    }
                    if (this.messages.getPlayerReturnFromAFKBroadcast().equalsIgnoreCase("none")) {
                        continue;
                    }
                    final Iterator iterator3 = Bukkit.getOnlinePlayers().iterator();
                    while (iterator3.hasNext()) {
                        ((Player)iterator3.next()).sendMessage(this.messages.getPlayerReturnFromAFKBroadcast().replaceAll("%PREFIX%", this.properties.getPluginPrefix()).replaceAll("%PLAYER%", player.getName()));
                    }
                }
            }
        }
        this.guiController.refreshPlayerTimeInventories();
    }
    
    private boolean updateAFKPlayer(final AFKPlayer afkPlayer) {
        final MouseLocation lastMouseLocation = new MouseLocation(afkPlayer.getPlayer());
        final MouseLocation lastMouseLocation2 = afkPlayer.getLastMouseLocation();
        afkPlayer.setLastMouseLocation(lastMouseLocation);
        if (lastMouseLocation2 != null && lastMouseLocation.isMouseLocationEqual(lastMouseLocation2)) {
            afkPlayer.setSecondsAFK(afkPlayer.getSecondsAFK() + this.properties.getCheckDelay());
            return true;
        }
        afkPlayer.setSecondsAFK(0);
        return false;
    }
}
