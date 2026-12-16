// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener.extra;

import org.bukkit.event.EventHandler;
import java.util.Iterator;
import java.util.List;
import org.bukkit.entity.Entity;
import it.emmerrei.mycommand.listener.EventCommandExecuter;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import java.util.ArrayList;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.Listener;

public class PlayerDeath implements Listener
{
    public static String ReplaceDeathVariables(final Player killer, final Player morto, String command_string) {
        if (killer instanceof Player) {
            command_string = command_string.replace("$killer", killer.getName());
        }
        if (morto instanceof Player) {
            command_string = command_string.replace("$killed_player", morto.getName());
            command_string = command_string.replace("$death_cause", morto.getLastDamageCause().getCause().toString());
        }
        return command_string;
    }
    
    @EventHandler
    public void onPlayerDeath(final PlayerDeathEvent event) {
        if (!ExtraListener.EXECUTE_FOR_PLAYER_KILLED && !ExtraListener.EXECUTE_FOR_KILLER) {
            return;
        }
        final Entity entity = (Entity)event.getEntity();
        if (entity instanceof Player) {
            final Player morto = (Player)entity;
            final Player killer = event.getEntity().getKiller();
            if (killer instanceof Player && ExtraListener.EXECUTE_FOR_KILLER) {
                boolean noexecute = false;
                if (ExtraListener.PREVENT_SUICIDE && killer instanceof Player && morto instanceof Player && killer.getName().equalsIgnoreCase(morto.getName())) {
                    noexecute = true;
                }
                if (ExtraListener.IGNORE_ENVIRONMENT_OR_MOBS_DEATHCAUSE && !(killer instanceof Player)) {
                    noexecute = true;
                }
                if (!noexecute && Main.instance.playereventconfig.isSet("PlayerDeath.execute_for_killer")) {
                    final List<String> CommandsList = new ArrayList<String>();
                    for (String s : Main.instance.playereventconfig.getStringList("PlayerDeath.execute_for_killer")) {
                        s = ReplaceDeathVariables(killer, morto, s);
                        CommandsList.add(s);
                    }
                    EventCommandExecuter.Execute(killer, CommandsList, ExecuteByType.PLAYER, EventCommandExecuter.RunningFromEvent.EXTRA_EVENTS);
                }
            }
            if (morto instanceof Player && ExtraListener.EXECUTE_FOR_PLAYER_KILLED) {
                boolean noexecute = false;
                if (ExtraListener.PREVENT_SUICIDE && killer instanceof Player && morto instanceof Player && morto.getName().equalsIgnoreCase(killer.getName())) {
                    noexecute = true;
                }
                if (ExtraListener.IGNORE_ENVIRONMENT_OR_MOBS_DEATHCAUSE && !(killer instanceof Player)) {
                    noexecute = true;
                }
                if (!noexecute && Main.instance.playereventconfig.isSet("PlayerDeath.execute_for_defeated")) {
                    final List<String> CommandsList = new ArrayList<String>();
                    for (String s : Main.instance.playereventconfig.getStringList("PlayerDeath.execute_for_defeated")) {
                        s = ReplaceDeathVariables(killer, morto, s);
                        CommandsList.add(s);
                    }
                    EventCommandExecuter.Execute(morto, CommandsList, ExecuteByType.PLAYER, EventCommandExecuter.RunningFromEvent.EXTRA_EVENTS);
                }
            }
        }
    }
}
