// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import java.util.Iterator;
import java.io.IOException;
import it.emmerrei.mycommand.commands.CmdEdit;
import it.emmerrei.mycommand.Main;
import java.util.logging.Logger;
import java.util.ArrayList;
import java.util.HashMap;

public class WarmupsAndCooldowns
{
    public static HashMap<String, HashMap<String, Long>> WarmUpPlayerlist;
    public static HashMap<String, HashMap<String, Long>> CoolDownPlayerlist;
    public static HashMap<String, ArrayList<String>> SetCooldownAfterWarmUp;
    static Logger log;
    static int CooldownTaskID;
    static int WarmUPTaskID;
    
    static {
        WarmupsAndCooldowns.WarmUpPlayerlist = new HashMap<String, HashMap<String, Long>>();
        WarmupsAndCooldowns.CoolDownPlayerlist = new HashMap<String, HashMap<String, Long>>();
        WarmupsAndCooldowns.SetCooldownAfterWarmUp = new HashMap<String, ArrayList<String>>();
        WarmupsAndCooldowns.log = Logger.getLogger("Minecraft");
        WarmupsAndCooldowns.CooldownTaskID = -1;
        WarmupsAndCooldowns.WarmUPTaskID = -1;
    }
    
    public static void saveOnDisable() {
        if (!WarmupsAndCooldowns.CoolDownPlayerlist.isEmpty()) {
            try {
                if (!Main.instance.pending_cooldowns_File.exists()) {
                    CmdEdit.CreateNewFile("saved_cooldowns.yml", false);
                }
            }
            catch (final IOException e) {
                e.printStackTrace();
            }
            int count = 0;
            for (final String PlayerName : WarmupsAndCooldowns.CoolDownPlayerlist.keySet()) {
                for (final String command_in_cooldown : WarmupsAndCooldowns.CoolDownPlayerlist.get(PlayerName).keySet()) {
                    Main.instance.pending_cooldowns_FC.set("other_plugin_commands." + PlayerName + "." + command_in_cooldown, WarmupsAndCooldowns.CoolDownPlayerlist.get(PlayerName).get(command_in_cooldown));
                    ++count;
                }
            }
            try {
                Main.instance.pending_cooldowns_FC.save(Main.instance.pending_cooldowns_File);
                WarmupsAndCooldowns.log.info("| " + count + " (other) commands in cooldown saved.");
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    public static void onEnable() {
        if (Main.instance.pending_cooldowns_File.exists()) {
            if (!Main.instance.pending_cooldowns_FC.isSet("other_plugin_commands")) {
                return;
            }
            final String[] saved_players = Main.instance.pending_cooldowns_FC.getConfigurationSection("other_plugin_commands").getKeys(false).toArray(new String[0]);
            int count = 0;
            String[] array;
            for (int length = (array = saved_players).length, i = 0; i < length; ++i) {
                final String player = array[i];
                final String[] commands = Main.instance.pending_cooldowns_FC.getConfigurationSection("other_plugin_commands." + player).getKeys(false).toArray(new String[0]);
                String[] array2;
                for (int length2 = (array2 = commands).length, j = 0; j < length2; ++j) {
                    final String cmd = array2[j];
                    long time = 20L;
                    try {
                        time = Main.instance.pending_cooldowns_FC.getInt("other_plugin_commands." + player + "." + cmd);
                        final HashMap<String, Long> Command_and_Time = new HashMap<String, Long>();
                        Command_and_Time.put(cmd, time);
                        WarmupsAndCooldowns.CoolDownPlayerlist.put(player, Command_and_Time);
                        ++count;
                    }
                    catch (final Exception e) {
                        e.printStackTrace();
                    }
                }
                Main.instance.pending_cooldowns_FC.set("other_plugin_commands." + player, (Object)null);
            }
            try {
                Main.instance.pending_cooldowns_FC.save(Main.instance.pending_cooldowns_File);
                WarmupsAndCooldowns.log.info("| " + count + " (other) commands in cooldown added.");
                CooldownsTask();
            }
            catch (final IOException e2) {
                e2.printStackTrace();
            }
        }
    }
    
    public static boolean SetWarmUp(final Player player, final Long WarmUpTime, final String comandoperintero, final String SuccessMessage, final boolean setCooldown, final Long CooldownTime, final boolean show_bypass_message) {
        if (WarmupsAndCooldowns.WarmUpPlayerlist.containsKey(player.getName())) {
            for (final String commandCheck : WarmupsAndCooldowns.WarmUpPlayerlist.get(player.getName()).keySet()) {
                if (commandCheck.split(" ")[0].equals(comandoperintero.split(" ")[0])) {
                    player.sendMessage(String.format(Language.WARMUP3, (long)WarmupsAndCooldowns.WarmUpPlayerlist.get(player.getName()).get(commandCheck) / 20L));
                    return false;
                }
            }
        }
        final String DelayedCommand = comandoperintero.replaceFirst("/", "");
        if (Main.instance.checkPermissions(player, "mycommand.bypass.warmup")) {
            if (show_bypass_message) {
                player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.WARMUP2);
            }
            player.performCommand(DelayedCommand);
            return false;
        }
        if (WarmupsAndCooldowns.WarmUpPlayerlist.containsKey(player.getName())) {
            WarmupsAndCooldowns.WarmUpPlayerlist.get(player.getName()).put(comandoperintero, WarmUpTime);
        }
        else {
            final HashMap<String, Long> Command_and_Time = new HashMap<String, Long>();
            Command_and_Time.put(comandoperintero, WarmUpTime);
            WarmupsAndCooldowns.WarmUpPlayerlist.put(player.getName(), Command_and_Time);
        }
        if (setCooldown) {
            if (WarmupsAndCooldowns.SetCooldownAfterWarmUp.containsKey(player.getName())) {
                WarmupsAndCooldowns.SetCooldownAfterWarmUp.get(player.getName()).add(String.valueOf(comandoperintero.split(" ")[0]) + ";" + CooldownTime + ";" + SuccessMessage);
            }
            else {
                final ArrayList<String> commandList = new ArrayList<String>();
                commandList.add(String.valueOf(comandoperintero.split(" ")[0]) + ";" + CooldownTime + ";" + SuccessMessage);
                WarmupsAndCooldowns.SetCooldownAfterWarmUp.put(player.getName(), commandList);
            }
        }
        player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + String.format(Language.WARMUP1, WarmUpTime / 20L));
        if (WarmupsAndCooldowns.WarmUPTaskID == -1) {
            WarmupsAndCooldowns.WarmUPTaskID = Main.instance.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)Main.instance, (Runnable)new Runnable() {
                @Override
                public void run() {
                    final ArrayList<String> PlayersToRemove = new ArrayList<String>();
                    final HashMap<String, Long> Updated_Command_and_Time = new HashMap<String, Long>();
                    for (final String player : WarmupsAndCooldowns.WarmUpPlayerlist.keySet()) {
                        final HashMap<String, Long> Command_and_Time = WarmupsAndCooldowns.WarmUpPlayerlist.get(player);
                        for (final String command : Command_and_Time.keySet()) {
                            Long time = Command_and_Time.get(command);
                            time -= 20L;
                            Updated_Command_and_Time.put(command, time);
                        }
                    }
                    for (final String player : WarmupsAndCooldowns.WarmUpPlayerlist.keySet()) {
                        for (final String command2 : Updated_Command_and_Time.keySet()) {
                            if (Updated_Command_and_Time.get(command2) <= 0L) {
                                final Player OnlinePlayer = Bukkit.getPlayer(player);
                                if (OnlinePlayer.isOnline()) {
                                    OnlinePlayer.performCommand(command2.replaceFirst("/", ""));
                                    if (WarmupsAndCooldowns.SetCooldownAfterWarmUp.containsKey(OnlinePlayer.getName())) {
                                        for (final String s : WarmupsAndCooldowns.SetCooldownAfterWarmUp.get(OnlinePlayer.getName())) {
                                            if (s.split(";")[0].equalsIgnoreCase(command2.split(" ")[0])) {
                                                final Long cooldowntime = Long.valueOf(s.split(";")[1]);
                                                String SuccessMsg = s.split(";")[2];
                                                if (SuccessMsg.equals("null")) {
                                                    SuccessMsg = null;
                                                }
                                                WarmupsAndCooldowns.SetCooldown(OnlinePlayer, cooldowntime, s.split(";")[0], SuccessMsg, false, show_bypass_message);
                                                WarmupsAndCooldowns.SetCooldownAfterWarmUp.get(OnlinePlayer.getName()).remove(s);
                                                break;
                                            }
                                        }
                                    }
                                }
                                WarmupsAndCooldowns.WarmUpPlayerlist.get(player).remove(command2);
                            }
                            else {
                                WarmupsAndCooldowns.WarmUpPlayerlist.get(player).put(command2, Updated_Command_and_Time.get(command2));
                            }
                        }
                    }
                    for (final String player : WarmupsAndCooldowns.WarmUpPlayerlist.keySet()) {
                        if (WarmupsAndCooldowns.WarmUpPlayerlist.get(player).isEmpty()) {
                            PlayersToRemove.add(player);
                        }
                    }
                    for (final String playerName : PlayersToRemove) {
                        if (WarmupsAndCooldowns.WarmUpPlayerlist.containsKey(playerName)) {
                            WarmupsAndCooldowns.WarmUpPlayerlist.remove(playerName);
                        }
                    }
                    if (WarmupsAndCooldowns.WarmUpPlayerlist.isEmpty()) {
                        Main.instance.getServer().getScheduler().cancelTask(WarmupsAndCooldowns.WarmUPTaskID);
                        WarmupsAndCooldowns.WarmUPTaskID = -1;
                    }
                }
            }, 20L, 20L);
        }
        return true;
    }
    
    public static boolean SetCooldown(final Player player, final Long delaytimer, final String comandoperintero, String SuccessMessage, final boolean ExecuteCommand, final boolean show_bypass_message) {
        if (WarmupsAndCooldowns.CoolDownPlayerlist.containsKey(player.getName()) && WarmupsAndCooldowns.CoolDownPlayerlist.get(player.getName()).containsKey(comandoperintero.split(" ")[0])) {
            String message = Language.COOLDOWN1;
            final Long ticks_remaining = (Long)WarmupsAndCooldowns.CoolDownPlayerlist.get(player.getName()).get(comandoperintero.split(" ")[0]);
            message = TranslateTicksintoTime(message, ticks_remaining);
            player.sendMessage(message);
            return false;
        }
        if (ExecuteCommand) {
            final String comandodaeseguire = comandoperintero.replaceAll("/", "");
            player.performCommand(comandodaeseguire);
        }
        if (SuccessMessage != null) {
            SuccessMessage = ReplaceVariables.Replace(player, SuccessMessage, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
            player.sendMessage(SuccessMessage);
        }
        if (Main.instance.checkPermissions(player, "mycommand.bypass.cooldown")) {
            if (show_bypass_message) {
                player.sendMessage(Language.COOLDOWN2);
            }
            return false;
        }
        if (WarmupsAndCooldowns.CoolDownPlayerlist.containsKey(player.getName())) {
            WarmupsAndCooldowns.CoolDownPlayerlist.get(player.getName()).put(comandoperintero.split(" ")[0], delaytimer);
        }
        else {
            final HashMap<String, Long> Command_and_Time = new HashMap<String, Long>();
            Command_and_Time.put(comandoperintero.split(" ")[0], delaytimer);
            WarmupsAndCooldowns.CoolDownPlayerlist.put(player.getName(), Command_and_Time);
        }
        CooldownsTask();
        return true;
    }
    
    public static void CooldownsTask() {
        if (WarmupsAndCooldowns.CooldownTaskID == -1) {
            WarmupsAndCooldowns.CooldownTaskID = Main.instance.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)Main.instance, (Runnable)new Runnable() {
                @Override
                public void run() {
                    final ArrayList<String> PlayersToRemove = new ArrayList<String>();
                    final HashMap<String, Long> Updated_Command_and_Time = new HashMap<String, Long>();
                    for (final String player : WarmupsAndCooldowns.CoolDownPlayerlist.keySet()) {
                        final HashMap<String, Long> Command_and_Time = WarmupsAndCooldowns.CoolDownPlayerlist.get(player);
                        for (final String command : Command_and_Time.keySet()) {
                            Long time = Command_and_Time.get(command);
                            time -= 20L;
                            Updated_Command_and_Time.put(command, time);
                        }
                    }
                    for (final String player : WarmupsAndCooldowns.CoolDownPlayerlist.keySet()) {
                        for (final String command2 : Updated_Command_and_Time.keySet()) {
                            if (Updated_Command_and_Time.get(command2) <= 0L) {
                                WarmupsAndCooldowns.CoolDownPlayerlist.get(player).remove(command2);
                            }
                            else {
                                WarmupsAndCooldowns.CoolDownPlayerlist.get(player).put(command2, Updated_Command_and_Time.get(command2));
                            }
                        }
                    }
                    for (final String player : WarmupsAndCooldowns.CoolDownPlayerlist.keySet()) {
                        if (WarmupsAndCooldowns.CoolDownPlayerlist.get(player).isEmpty()) {
                            PlayersToRemove.add(player);
                        }
                    }
                    for (final String playerName : PlayersToRemove) {
                        if (WarmupsAndCooldowns.CoolDownPlayerlist.containsKey(playerName)) {
                            WarmupsAndCooldowns.CoolDownPlayerlist.remove(playerName);
                        }
                    }
                    if (WarmupsAndCooldowns.CoolDownPlayerlist.isEmpty()) {
                        Main.instance.getServer().getScheduler().cancelTask(WarmupsAndCooldowns.CooldownTaskID);
                        WarmupsAndCooldowns.CooldownTaskID = -1;
                    }
                }
            }, 20L, 20L);
        }
    }
    
    public static String TranslateTicksintoTime(String message, Long ticks_remaining) {
        int days;
        for (days = 0; ticks_remaining > 1728000L; ticks_remaining -= 1728000L, ++days) {}
        int hours;
        for (hours = 0; ticks_remaining > 72000L; ticks_remaining -= 72000L, ++hours) {}
        int minutes;
        for (minutes = 0; ticks_remaining > 1200L; ticks_remaining -= 1200L, ++minutes) {}
        final int seconds = (int)(ticks_remaining / 20L);
        if (days == 0) {
            message = message.replace("$days", "");
        }
        else if (days == 1) {
            message = message.replace("$days", String.valueOf(days) + Language.TIME_DAY);
        }
        else {
            message = message.replace("$days", String.valueOf(days) + Language.TIME_DAYS);
        }
        if (hours == 0) {
            message = message.replace("$hours", "");
        }
        else if (hours == 1) {
            message = message.replace("$hours", String.valueOf(hours) + Language.TIME_HOUR);
        }
        else {
            message = message.replace("$hours", String.valueOf(hours) + Language.TIME_HOURS);
        }
        if (minutes == 0) {
            message = message.replace("$minutes", "");
        }
        else if (minutes == 1) {
            message = message.replace("$minutes", String.valueOf(minutes) + Language.TIME_MINUTE);
        }
        else {
            message = message.replace("$minutes", String.valueOf(minutes) + Language.TIME_MINUTES);
        }
        if (seconds == 1) {
            message = message.replace("$seconds", String.valueOf(seconds) + Language.TIME_SECOND);
        }
        else {
            message = message.replace("$seconds", String.valueOf(seconds) + Language.TIME_SECONDS);
        }
        return message;
    }
    
    public static String TranslateSecondsintoTime(String message, int seconds) {
        int days;
        for (days = 0; seconds > 86400; seconds -= 86400, ++days) {}
        int hours;
        for (hours = 0; seconds > 3600; seconds -= 3600, ++hours) {}
        int minutes;
        for (minutes = 0; seconds > 60; seconds -= 60, ++minutes) {}
        if (days == 0) {
            message = message.replace("$days", "");
        }
        else if (days == 1) {
            message = message.replace("$days", String.valueOf(days) + Language.TIME_DAY);
        }
        else {
            message = message.replace("$days", String.valueOf(days) + Language.TIME_DAYS);
        }
        if (hours == 0) {
            message = message.replace("$hours", "");
        }
        else if (hours == 1) {
            message = message.replace("$hours", String.valueOf(hours) + Language.TIME_HOUR);
        }
        else {
            message = message.replace("$hours", String.valueOf(hours) + Language.TIME_HOURS);
        }
        if (minutes == 0) {
            message = message.replace("$minutes", "");
        }
        else if (minutes == 1) {
            message = message.replace("$minutes", String.valueOf(minutes) + Language.TIME_MINUTE);
        }
        else {
            message = message.replace("$minutes", String.valueOf(minutes) + Language.TIME_MINUTES);
        }
        if (seconds == 1) {
            message = message.replace("$seconds", String.valueOf(seconds) + Language.TIME_SECOND);
        }
        else {
            message = message.replace("$seconds", String.valueOf(seconds) + Language.TIME_SECONDS);
        }
        return message;
    }
}
