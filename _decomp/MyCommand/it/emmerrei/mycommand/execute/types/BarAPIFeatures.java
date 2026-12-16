// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import org.bukkit.plugin.Plugin;
import java.util.Iterator;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BarStyle;
import org.bukkit.boss.BarColor;
import org.bukkit.configuration.file.FileConfiguration;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.utilities.enums.CommandsType;
import java.util.List;
import org.bukkit.boss.BossBar;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.logging.Logger;

public class BarAPIFeatures
{
    static Logger log;
    static HashMap<Player, BossBar> playerXbar;
    static HashMap<String, Integer> player_seconds_to_remove;
    static HashMap<String, Integer> players_scoreboard_remove_task_id;
    
    static {
        BarAPIFeatures.log = Logger.getLogger("Minecraft");
        BarAPIFeatures.playerXbar = new HashMap<Player, BossBar>();
        BarAPIFeatures.player_seconds_to_remove = new HashMap<String, Integer>();
        BarAPIFeatures.players_scoreboard_remove_task_id = new HashMap<String, Integer>();
    }
    
    public static void SendToPlayer(final Player player, final List<String> Text, final List<CommandsType> Types, final String CommandName, final String Command_FileName, final String PlayerTypedCommand, final int lunghezza) {
        if (!Main.BOSSBAR_SUPPORTED_ON_THIS_VERSION) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThis command type isn't supported on this server version.");
            return;
        }
        Double Percentage = 1.0;
        Integer Seconds = 3;
        String Color = "BLUE";
        String Style = "SOLID";
        String Flag = "NOTHING";
        if (BarAPIFeatures.players_scoreboard_remove_task_id.containsKey(player.getName())) {
            Main.instance.getServer().getScheduler().cancelTask((int)BarAPIFeatures.players_scoreboard_remove_task_id.get(player.getName()));
            BarAPIFeatures.players_scoreboard_remove_task_id.remove(player.getName());
        }
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".bar_percentage")) {
            try {
                Percentage = (double)Main.instance.commands_Configuration.get(Command_FileName).getInt(String.valueOf(CommandName) + ".bar_percentage");
                Percentage /= 10.0;
            }
            catch (final Exception e) {
                BarAPIFeatures.log.info("[Mycmd] An error occurred on command " + CommandName + ". bar_percentage must be an number.");
            }
        }
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".bar_seconds")) {
            try {
                Seconds = Main.instance.commands_Configuration.get(Command_FileName).getInt(String.valueOf(CommandName) + ".bar_seconds");
            }
            catch (final Exception e) {
                BarAPIFeatures.log.info("[Mycmd] An error occurred on command " + CommandName + ". bar_seconds must be an number.");
            }
        }
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".bar_color")) {
            try {
                Color = Main.instance.commands_Configuration.get(Command_FileName).getString(String.valueOf(CommandName) + ".bar_color");
            }
            catch (final Exception e) {
                BarAPIFeatures.log.info("[Mycmd] An error occurred on command " + CommandName + ". bar_color must be an String.");
            }
        }
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".bar_style")) {
            try {
                Style = Main.instance.commands_Configuration.get(Command_FileName).getString(String.valueOf(CommandName) + ".bar_style");
            }
            catch (final Exception e) {
                BarAPIFeatures.log.info("[Mycmd] An error occurred on command " + CommandName + ". bar_style must be an String.");
            }
        }
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CommandName) + ".bar_flag")) {
            try {
                Flag = Main.instance.commands_Configuration.get(Command_FileName).getString(String.valueOf(CommandName) + ".bar_flag");
            }
            catch (final Exception e) {
                BarAPIFeatures.log.info("[Mycmd] An error occurred on command " + CommandName + ". bar_flag must be an String.");
            }
        }
        BarColor bColor = BarColor.BLUE;
        if (Color.equalsIgnoreCase("RED")) {
            bColor = BarColor.RED;
        }
        else if (Color.equalsIgnoreCase("GREEN")) {
            bColor = BarColor.GREEN;
        }
        else if (Color.equalsIgnoreCase("PINK")) {
            bColor = BarColor.PINK;
        }
        else if (Color.equalsIgnoreCase("PURPLE")) {
            bColor = BarColor.PURPLE;
        }
        else if (Color.equalsIgnoreCase("WHITE")) {
            bColor = BarColor.WHITE;
        }
        else if (Color.equalsIgnoreCase("YELLOW")) {
            bColor = BarColor.YELLOW;
        }
        BarStyle BStyle = BarStyle.SOLID;
        if (Style.equalsIgnoreCase("SEGMENTED_6")) {
            BStyle = BarStyle.SEGMENTED_6;
        }
        else if (Style.equalsIgnoreCase("SEGMENTED_10")) {
            BStyle = BarStyle.SEGMENTED_10;
        }
        else if (Style.equalsIgnoreCase("SEGMENTED_12")) {
            BStyle = BarStyle.SEGMENTED_12;
        }
        else if (Style.equalsIgnoreCase("SEGMENTED_20")) {
            BStyle = BarStyle.SEGMENTED_20;
        }
        BarFlag BFlag = BarFlag.PLAY_BOSS_MUSIC;
        if (Flag.equalsIgnoreCase("PLAY_BOSS_MUSIC")) {
            BFlag = BarFlag.PLAY_BOSS_MUSIC;
        }
        else if (Flag.equalsIgnoreCase("DARKEN_SKY")) {
            BFlag = BarFlag.DARKEN_SKY;
        }
        else if (Flag.equalsIgnoreCase("CREATE_FOG")) {
            BFlag = BarFlag.CREATE_FOG;
        }
        for (String s : Text) {
            s = ReplaceVariables.Replace(player, s, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
            final BossBar bar = Bukkit.createBossBar(s, bColor, BStyle, new BarFlag[0]);
            if (!Flag.equalsIgnoreCase("NOTHING")) {
                bar.addFlag(BFlag);
            }
            bar.setProgress((double)Percentage);
            if (s.equalsIgnoreCase("%remove%")) {
                if (Types.contains(CommandsType.BAR_API_TEXT)) {
                    if (!BarAPIFeatures.playerXbar.containsKey(player)) {
                        continue;
                    }
                    BarAPIFeatures.playerXbar.get(player).removePlayer(player);
                }
                else {
                    if (!Types.contains(CommandsType.BAR_API_BROADCAST_TEXT)) {
                        continue;
                    }
                    for (final Player p : Bukkit.getOnlinePlayers()) {
                        if (BarAPIFeatures.playerXbar.containsKey(p)) {
                            BarAPIFeatures.playerXbar.get(p).removePlayer(player);
                        }
                    }
                }
            }
            else {
                if (Types.contains(CommandsType.BAR_API_TEXT)) {
                    if (BarAPIFeatures.playerXbar.containsKey(player)) {
                        BarAPIFeatures.playerXbar.get(player).removePlayer(player);
                    }
                }
                else if (Types.contains(CommandsType.BAR_API_BROADCAST_TEXT)) {
                    for (final Player p : Bukkit.getOnlinePlayers()) {
                        if (BarAPIFeatures.playerXbar.containsKey(p)) {
                            BarAPIFeatures.playerXbar.get(p).removePlayer(player);
                        }
                    }
                }
                if (Types.contains(CommandsType.BAR_API_TEXT)) {
                    BarAPIFeatures.playerXbar.put(player, bar);
                }
                else if (Types.contains(CommandsType.BAR_API_BROADCAST_TEXT)) {
                    for (final Player p : Bukkit.getOnlinePlayers()) {
                        BarAPIFeatures.playerXbar.put(p, bar);
                    }
                }
                if (Seconds > 0) {
                    if (Types.contains(CommandsType.BAR_API_TEXT)) {
                        BarAPIFeatures.playerXbar.get(player).addPlayer(player);
                        BarAPIFeatures.player_seconds_to_remove.put(player.getName(), Seconds);
                        RemoveBossBar(player);
                    }
                    else {
                        if (!Types.contains(CommandsType.BAR_API_BROADCAST_TEXT)) {
                            continue;
                        }
                        for (final Player p : Bukkit.getOnlinePlayers()) {
                            BarAPIFeatures.playerXbar.get(p).addPlayer(p);
                            BarAPIFeatures.player_seconds_to_remove.put(player.getName(), Seconds);
                            RemoveBossBar(p);
                        }
                    }
                }
                else {
                    if (Seconds != 0) {
                        continue;
                    }
                    if (Types.contains(CommandsType.BAR_API_TEXT)) {
                        BarAPIFeatures.playerXbar.get(player).addPlayer(player);
                    }
                    else {
                        if (!Types.contains(CommandsType.BAR_API_BROADCAST_TEXT)) {
                            continue;
                        }
                        for (final Player p : Bukkit.getOnlinePlayers()) {
                            BarAPIFeatures.playerXbar.get(p).addPlayer(p);
                        }
                    }
                }
            }
        }
    }
    
    public static void RemoveBossBar(final Player p) {
        final int task_id = Main.instance.getServer().getScheduler().scheduleSyncRepeatingTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    if (BarAPIFeatures.player_seconds_to_remove.containsKey(p.getName())) {
                        int seconds = BarAPIFeatures.player_seconds_to_remove.get(p.getName());
                        if (seconds < 0) {
                            if (BarAPIFeatures.playerXbar.containsKey(p)) {
                                BarAPIFeatures.playerXbar.get(p).removePlayer(p);
                            }
                            Main.instance.getServer().getScheduler().cancelTask((int)BarAPIFeatures.players_scoreboard_remove_task_id.get(p.getName()));
                            BarAPIFeatures.players_scoreboard_remove_task_id.remove(p.getName());
                            BarAPIFeatures.player_seconds_to_remove.remove(p.getName());
                            return;
                        }
                        Double progress = BarAPIFeatures.playerXbar.get(p).getProgress();
                        progress -= 0.1;
                        if (progress < 0.0) {
                            progress = 0.0;
                        }
                        BarAPIFeatures.playerXbar.get(p).setProgress((double)progress);
                        --seconds;
                        BarAPIFeatures.player_seconds_to_remove.put(p.getName(), seconds);
                    }
                    else {
                        if (BarAPIFeatures.playerXbar.containsKey(p)) {
                            BarAPIFeatures.playerXbar.get(p).removePlayer(p);
                        }
                        Main.instance.getServer().getScheduler().cancelTask((int)BarAPIFeatures.players_scoreboard_remove_task_id.get(p.getName()));
                        BarAPIFeatures.players_scoreboard_remove_task_id.remove(p.getName());
                    }
                }
                catch (final Exception ex) {}
            }
        }, 20L, 20L);
        BarAPIFeatures.players_scoreboard_remove_task_id.put(p.getName(), task_id);
    }
}
