// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.Iterator;
import java.io.IOException;
import it.emmerrei.mycommand.commands.CmdEdit;
import it.emmerrei.mycommand.Main;
import java.util.logging.Logger;
import java.util.HashMap;

public class CheckCooldown
{
    public static HashMap<String, HashMap<String, Integer>> Players_in_cooldown;
    public static HashMap<String, HashMap<String, Integer>> players_command_task_id;
    static Logger log;
    
    static {
        CheckCooldown.Players_in_cooldown = new HashMap<String, HashMap<String, Integer>>();
        CheckCooldown.players_command_task_id = new HashMap<String, HashMap<String, Integer>>();
        CheckCooldown.log = Logger.getLogger("Minecraft");
    }
    
    public static void saveOnDisable() {
        if (!CheckCooldown.Players_in_cooldown.isEmpty()) {
            try {
                if (!Main.instance.pending_cooldowns_File.exists()) {
                    CmdEdit.CreateNewFile("saved_cooldowns.yml", false);
                }
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
            int count = 0;
            for (final String PlayerName : CheckCooldown.Players_in_cooldown.keySet()) {
                for (final String command_in_cooldown : CheckCooldown.Players_in_cooldown.get(PlayerName).keySet()) {
                    Main.instance.pending_cooldowns_FC.set("custom_commands." + PlayerName + "." + command_in_cooldown, CheckCooldown.Players_in_cooldown.get(PlayerName).get(command_in_cooldown));
                    ++count;
                }
            }
            try {
                Main.instance.pending_cooldowns_FC.save(Main.instance.pending_cooldowns_File);
                CheckCooldown.log.info("| " + count + " (custom) commands in cooldown saved.");
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    public static void onEnable() {
        if (Main.instance.pending_cooldowns_File.exists()) {
            if (!Main.instance.pending_cooldowns_FC.isSet("custom_commands")) {
                return;
            }
            final String[] saved_players = Main.instance.pending_cooldowns_FC.getConfigurationSection("custom_commands").getKeys(false).toArray(new String[0]);
            int count = 0;
            String[] array;
            for (int length = (array = saved_players).length, i = 0; i < length; ++i) {
                final String player = array[i];
                final String[] commands = Main.instance.pending_cooldowns_FC.getConfigurationSection("custom_commands." + player).getKeys(false).toArray(new String[0]);
                String[] array2;
                for (int length2 = (array2 = commands).length, j = 0; j < length2; ++j) {
                    final String cmd = array2[j];
                    int time = 1;
                    try {
                        time = Main.instance.pending_cooldowns_FC.getInt("custom_commands." + player + "." + cmd);
                        Check(player, cmd, time);
                        ++count;
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                }
                Main.instance.pending_cooldowns_FC.set("custom_commands." + player, (Object)null);
            }
            try {
                Main.instance.pending_cooldowns_FC.save(Main.instance.pending_cooldowns_File);
                CheckCooldown.log.info("| " + count + " (custom) commands in cooldown added.");
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    public static boolean Check(final String Player_Name, final String Command_Name, final int seconds) {
        if (!CheckCooldown.Players_in_cooldown.containsKey(Player_Name)) {
            AddPlayer(Player_Name, Command_Name, seconds);
            return true;
        }
        if (!CheckCooldown.Players_in_cooldown.get(Player_Name).containsKey(Command_Name)) {
            AddPlayer(Player_Name, Command_Name, seconds);
            return true;
        }
        return false;
    }
    
    public static void AddPlayer(final String Player_Name, final String Command_Name, final int seconds) {
        if (!CheckCooldown.Players_in_cooldown.containsKey(Player_Name)) {
            final HashMap<String, Integer> templist = new HashMap<String, Integer>();
            templist.put(Command_Name, seconds);
            CheckCooldown.Players_in_cooldown.put(Player_Name, templist);
            RemoveCommand(Player_Name, Command_Name);
        }
        else if (!CheckCooldown.Players_in_cooldown.get(Player_Name).containsKey(Command_Name)) {
            CheckCooldown.Players_in_cooldown.get(Player_Name).put(Command_Name, seconds);
            RemoveCommand(Player_Name, Command_Name);
        }
    }
    
    public static void RemoveCommand(final String Player_Name, final String Command_Name_To_Remove) {
        final int task_id = Main.instance.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (!CheckCooldown.Players_in_cooldown.containsKey(Player_Name)) {
                    Bukkit.getScheduler().cancelTask((int)CheckCooldown.players_command_task_id.get(Player_Name).get(Command_Name_To_Remove));
                    return;
                }
                if (!CheckCooldown.Players_in_cooldown.get(Player_Name).containsKey(Command_Name_To_Remove)) {
                    Bukkit.getScheduler().cancelTask((int)CheckCooldown.players_command_task_id.get(Player_Name).get(Command_Name_To_Remove));
                    return;
                }
                int seconds = (int)CheckCooldown.Players_in_cooldown.get(Player_Name).get(Command_Name_To_Remove);
                if (--seconds <= 0) {
                    CheckCooldown.Players_in_cooldown.get(Player_Name).remove(Command_Name_To_Remove);
                    Bukkit.getScheduler().cancelTask((int)CheckCooldown.players_command_task_id.get(Player_Name).get(Command_Name_To_Remove));
                    return;
                }
                CheckCooldown.Players_in_cooldown.get(Player_Name).put(Command_Name_To_Remove, seconds);
            }
        }, 20L, 20L);
        if (CheckCooldown.players_command_task_id.containsKey(Player_Name)) {
            CheckCooldown.players_command_task_id.get(Player_Name).put(Command_Name_To_Remove, task_id);
        }
        else {
            final HashMap<String, Integer> templist = new HashMap<String, Integer>();
            templist.put(Command_Name_To_Remove, task_id);
            CheckCooldown.players_command_task_id.put(Player_Name, templist);
        }
    }
}
