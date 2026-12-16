// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.Main;
import org.bukkit.entity.Player;
import java.util.HashMap;

public class CheckWarmUps
{
    public static HashMap<String, HashMap<String, Integer>> Players_in_warmup;
    public static HashMap<String, HashMap<String, Integer>> players_command_task_id;
    public static HashMap<String, String> Players_Can_Execute;
    
    static {
        CheckWarmUps.Players_in_warmup = new HashMap<String, HashMap<String, Integer>>();
        CheckWarmUps.players_command_task_id = new HashMap<String, HashMap<String, Integer>>();
        CheckWarmUps.Players_Can_Execute = new HashMap<String, String>();
    }
    
    public static boolean Check(final Player player, final String Command_Name, final int seconds) {
        if (!CheckWarmUps.Players_in_warmup.containsKey(player.getName())) {
            AddPlayer(player.getName(), Command_Name, seconds);
            return false;
        }
        if (!CheckWarmUps.Players_in_warmup.get(player.getName()).containsKey(Command_Name)) {
            AddPlayer(player.getName(), Command_Name, seconds);
            return false;
        }
        return true;
    }
    
    public static void AddPlayer(final String Player_Name, final String Command_Name, final int seconds) {
        if (!CheckWarmUps.Players_in_warmup.containsKey(Player_Name)) {
            final HashMap<String, Integer> templist = new HashMap<String, Integer>();
            templist.put(Command_Name, seconds);
            CheckWarmUps.Players_in_warmup.put(Player_Name, templist);
            LaunchAndRemoveCommand(Player_Name, Command_Name, seconds);
        }
        else if (!CheckWarmUps.Players_in_warmup.get(Player_Name).containsKey(Command_Name)) {
            CheckWarmUps.Players_in_warmup.get(Player_Name).put(Command_Name, seconds);
            LaunchAndRemoveCommand(Player_Name, Command_Name, seconds);
        }
    }
    
    public static void LaunchAndRemoveCommand(final String Player_Name, final String Command_To_Remove, final int seconds) {
        final int task_id = Main.instance.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (!CheckWarmUps.Players_in_warmup.containsKey(Player_Name)) {
                    Bukkit.getScheduler().cancelTask((int)CheckWarmUps.players_command_task_id.get(Player_Name).get(Command_To_Remove));
                    return;
                }
                if (!CheckWarmUps.Players_in_warmup.get(Player_Name).containsKey(Command_To_Remove)) {
                    Bukkit.getScheduler().cancelTask((int)CheckWarmUps.players_command_task_id.get(Player_Name).get(Command_To_Remove));
                    return;
                }
                int seconds = (int)CheckWarmUps.Players_in_warmup.get(Player_Name).get(Command_To_Remove);
                if (--seconds <= 0) {
                    CheckWarmUps.Players_in_warmup.get(Player_Name).remove(Command_To_Remove);
                    if (!CheckWarmUps.Players_Can_Execute.containsKey(Player_Name)) {
                        CheckWarmUps.Players_Can_Execute.put(Player_Name, Command_To_Remove);
                    }
                    if (Bukkit.getPlayer(Player_Name) != null) {
                        Bukkit.getPlayer(Player_Name).chat(Command_To_Remove);
                    }
                    Bukkit.getScheduler().cancelTask((int)CheckWarmUps.players_command_task_id.get(Player_Name).get(Command_To_Remove));
                    return;
                }
                CheckWarmUps.Players_in_warmup.get(Player_Name).put(Command_To_Remove, seconds);
            }
        }, 20L, 20L);
        if (CheckWarmUps.players_command_task_id.containsKey(Player_Name)) {
            CheckWarmUps.players_command_task_id.get(Player_Name).put(Command_To_Remove, task_id);
        }
        else {
            final HashMap<String, Integer> templist = new HashMap<String, Integer>();
            templist.put(Command_To_Remove, task_id);
            CheckWarmUps.players_command_task_id.put(Player_Name, templist);
        }
    }
}
