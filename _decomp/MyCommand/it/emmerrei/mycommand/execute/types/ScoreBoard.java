// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import java.util.List;
import org.bukkit.scoreboard.Team;
import org.bukkit.scoreboard.Score;
import java.util.Iterator;
import org.bukkit.scoreboard.Objective;
import org.bukkit.scoreboard.RenderType;
import org.bukkit.scoreboard.DisplaySlot;
import org.bukkit.ChatColor;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.configuration.file.FileConfiguration;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.plugin.Plugin;
import org.bukkit.event.Listener;
import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.listener.ScoreboardListener;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.scheduler.BukkitTask;
import org.bukkit.scoreboard.Scoreboard;
import java.util.HashMap;
import org.bukkit.scoreboard.ScoreboardManager;
import java.util.logging.Logger;

public class ScoreBoard
{
    static Logger log;
    public static ScoreboardManager manager;
    static HashMap<String, Scoreboard> players_scoreboard;
    public static HashMap<String, BukkitTask> players_scoreboard_update_task_id;
    static HashMap<String, BukkitTask> players_scoreboard_remove_task_id;
    static HashMap<String, String> long_displayed_names;
    static HashMap<String, String> long_displayed_names_last_color;
    static HashMap<String, Integer> animated_title_index;
    static boolean KICK_QUIT_EVENT_REGISTERED;
    
    static {
        ScoreBoard.log = Logger.getLogger("Minecraft");
        ScoreBoard.manager = Bukkit.getScoreboardManager();
        ScoreBoard.players_scoreboard = new HashMap<String, Scoreboard>();
        ScoreBoard.players_scoreboard_update_task_id = new HashMap<String, BukkitTask>();
        ScoreBoard.players_scoreboard_remove_task_id = new HashMap<String, BukkitTask>();
        ScoreBoard.long_displayed_names = new HashMap<String, String>();
        ScoreBoard.long_displayed_names_last_color = new HashMap<String, String>();
        ScoreBoard.animated_title_index = new HashMap<String, Integer>();
        ScoreBoard.KICK_QUIT_EVENT_REGISTERED = false;
    }
    
    public static void Send(final String CmdName, final Player player, final String Command_FileName, final String PlayerTypedCommand, final int lunghezza) {
        if (!ScoreBoard.KICK_QUIT_EVENT_REGISTERED) {
            final ScoreboardListener SBListener = new ScoreboardListener();
            Main.instance.getServer().getPluginManager().registerEvents((Listener)SBListener, (Plugin)Main.instance);
            ScoreBoard.log.info(String.valueOf(Language.CHAT_PREFIX) + "Scoreboard listener registered.");
            ScoreBoard.KICK_QUIT_EVENT_REGISTERED = true;
        }
        if (ScoreBoard.players_scoreboard_update_task_id.containsKey(player.getName())) {
            ScoreBoard.players_scoreboard_update_task_id.get(player.getName()).cancel();
            ScoreBoard.players_scoreboard_update_task_id.remove(player.getName());
        }
        if (ScoreBoard.players_scoreboard_remove_task_id.containsKey(player.getName())) {
            ScoreBoard.players_scoreboard_remove_task_id.get(player.getName()).cancel();
            ScoreBoard.players_scoreboard_remove_task_id.remove(player.getName());
        }
        if (ScoreBoard.players_scoreboard.containsKey(player.getName()) && ScoreBoard.players_scoreboard.get(player.getName()) != null) {
            ScoreBoard.players_scoreboard.put(player.getName(), null);
            final Scoreboard board = ScoreBoard.manager.getNewScoreboard();
            player.setScoreboard(board);
        }
        if (ScoreBoard.long_displayed_names.containsKey(player.getName())) {
            ScoreBoard.long_displayed_names.remove(player.getName());
        }
        String scoreboard_displayed_name = "§aScoreBoard";
        boolean marquee_effect = false;
        boolean refresh = false;
        long refresh_ticks = 5L;
        long remove_after_n_ticks = 100L;
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CmdName) + ".scoreboard_name")) {
            scoreboard_displayed_name = Main.instance.commands_Configuration.get(Command_FileName).getString(String.valueOf(CmdName) + ".scoreboard_name");
            if (scoreboard_displayed_name.startsWith("$marquee$")) {
                scoreboard_displayed_name = scoreboard_displayed_name.replace("$marquee$", "");
                marquee_effect = true;
            }
            scoreboard_displayed_name = ReplaceVariables.Replace(player, scoreboard_displayed_name, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
        }
        ScoreBoard.long_displayed_names.put(player.getName(), scoreboard_displayed_name);
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CmdName) + ".scoreboard_refresh_ticks")) {
            try {
                refresh_ticks = Main.instance.commands_Configuration.get(Command_FileName).getLong(String.valueOf(CmdName) + ".scoreboard_refresh_ticks");
            }
            catch (final Exception e) {
                refresh_ticks = 5L;
            }
            if (refresh_ticks > 0L) {
                refresh = true;
            }
            else {
                marquee_effect = false;
                refresh = false;
            }
        }
        if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CmdName) + ".delaytimer")) {
            if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CmdName) + ".delaytimer_format")) {
                if (Main.instance.commands_Configuration.get(Command_FileName).getString(String.valueOf(CmdName) + ".delaytimer_format").equalsIgnoreCase("TICKS")) {
                    remove_after_n_ticks = Main.instance.commands_Configuration.get(Command_FileName).getLong(String.valueOf(CmdName) + ".delaytimer");
                }
                else {
                    remove_after_n_ticks = Main.instance.commands_Configuration.get(Command_FileName).getLong(String.valueOf(CmdName) + ".delaytimer") * 20L;
                }
            }
            else {
                remove_after_n_ticks = Main.instance.commands_Configuration.get(Command_FileName).getLong(String.valueOf(CmdName) + ".delaytimer") * 20L;
            }
        }
        Create_UpdateScoreboard(CmdName, player, Command_FileName, PlayerTypedCommand, lunghezza, marquee_effect, refresh, refresh_ticks, false, false);
        if (remove_after_n_ticks != 0L) {
            Remove(player, remove_after_n_ticks);
        }
    }
    
    public static void Create_UpdateScoreboard(final String CmdName, final Player player, final String Command_FileName, final String PlayerTypedCommand, final int lunghezza, final boolean marquee_effect, final boolean refresh, final long refresh_ticks, final boolean update, boolean animated_title) {
        String obj_cmdName = "";
        if (CmdName.length() > 15) {
            obj_cmdName = CmdName.substring(0, 15);
        }
        else {
            obj_cmdName = CmdName;
        }
        if (update && ScoreBoard.players_scoreboard.get(player.getName()) != null) {
            final Objective objective = ScoreBoard.players_scoreboard.get(player.getName()).getObjective(obj_cmdName);
            String scoreboard_displayed_name = "§aScoreBoard";
            if (ScoreBoard.long_displayed_names.containsKey(player.getName())) {
                scoreboard_displayed_name = ScoreBoard.long_displayed_names.get(player.getName());
            }
            if (Main.IS_AFTER_1_13) {
                if (scoreboard_displayed_name.length() > 128) {
                    scoreboard_displayed_name = scoreboard_displayed_name.substring(0, 128);
                }
            }
            else if (scoreboard_displayed_name.length() > 32) {
                scoreboard_displayed_name = scoreboard_displayed_name.substring(0, 32);
            }
            if (scoreboard_displayed_name.substring(scoreboard_displayed_name.length() - 1, scoreboard_displayed_name.length()).equalsIgnoreCase("§")) {
                scoreboard_displayed_name = scoreboard_displayed_name.substring(0, scoreboard_displayed_name.length() - 1);
            }
            objective.setDisplayName(scoreboard_displayed_name);
            if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CmdName) + ".scoreboard_text")) {
                int index = 0;
                for (final String line : Main.instance.commands_Configuration.get(Command_FileName).getStringList(String.valueOf(CmdName) + ".scoreboard_text")) {
                    int value = 0;
                    try {
                        final Double dv = Double.valueOf(ReplaceVariables.Replace(player, line.split(";")[0], PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true));
                        value = dv.intValue();
                    }
                    catch (final NumberFormatException e) {
                        value = 0;
                        ScoreBoard.log.info("[MyCmd] An error occurred at cmd :" + CmdName + ". The scoreboard value, must be a number. (Number;Text)");
                    }
                    String text = line.split(";")[1];
                    text = ReplaceVariables.Replace(player, text, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                    if (Main.IS_AFTER_1_13) {
                        if (text.length() > 64) {
                            text = text.substring(0, 64);
                        }
                    }
                    else if (text.length() > 40) {
                        text = text.substring(0, 40);
                    }
                    boolean isNumber = false;
                    int n = 0;
                    try {
                        n = Integer.valueOf(line.split(";")[0]);
                        isNumber = true;
                    }
                    catch (final NumberFormatException ex) {}
                    if (!isNumber && ScoreBoard.players_scoreboard.get(player.getName()) != null) {
                        if (ScoreBoard.players_scoreboard.get(player.getName()).getTeam("mycmd_" + index) != null) {
                            String entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.GREEN).toString();
                            if (index == 1) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.GRAY).toString();
                            }
                            else if (index == 2) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.GOLD).toString();
                            }
                            else if (index == 3) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.DARK_RED).toString();
                            }
                            else if (index == 4) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.DARK_PURPLE).toString();
                            }
                            else if (index == 5) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.DARK_GREEN).toString();
                            }
                            else if (index == 6) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.DARK_GRAY).toString();
                            }
                            else if (index == 7) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.DARK_BLUE).toString();
                            }
                            else if (index == 8) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.DARK_AQUA).toString();
                            }
                            else if (index == 9) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.BLUE).toString();
                            }
                            else if (index == 10) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.AQUA).toString();
                            }
                            else if (index == 11) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.RED).toString();
                            }
                            else if (index == 12) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.WHITE).toString();
                            }
                            else if (index == 13) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.GREEN).toString();
                            }
                            else if (index == 14) {
                                entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.YELLOW).toString();
                            }
                            ScoreBoard.players_scoreboard.get(player.getName()).getTeam("mycmd_" + index).removeEntry(entry_name);
                            ScoreBoard.players_scoreboard.get(player.getName()).getTeam("mycmd_" + index).addEntry(entry_name);
                            ScoreBoard.players_scoreboard.get(player.getName()).getTeam("mycmd_" + index).setPrefix(text);
                            objective.getScore(entry_name).setScore(value);
                        }
                        else {
                            ScoreBoard.players_scoreboard.get(player.getName()).getTeam("mycmd_" + index).setPrefix(text);
                        }
                    }
                    else if (ScoreBoard.players_scoreboard.get(player.getName()) != null) {
                        ScoreBoard.players_scoreboard.get(player.getName()).getTeam("mycmd_" + index).setPrefix(text);
                    }
                    ++index;
                }
            }
            else {
                final Score score = objective.getScore("Empty");
                score.setScore(0);
            }
            if (marquee_effect || refresh) {
                Update_and_MarqueeEffect(CmdName, player, Command_FileName, PlayerTypedCommand, lunghezza, refresh_ticks, marquee_effect, refresh, animated_title);
            }
        }
        else {
            final Scoreboard board = Bukkit.getScoreboardManager().getNewScoreboard();
            final Objective objective2 = board.registerNewObjective(obj_cmdName, "dummy", "MyCommand");
            objective2.setDisplaySlot(DisplaySlot.SIDEBAR);
            String scoreboard_displayed_name2 = "§aScoreBoard";
            if (ScoreBoard.long_displayed_names.containsKey(player.getName())) {
                scoreboard_displayed_name2 = ScoreBoard.long_displayed_names.get(player.getName());
            }
            if (Main.IS_AFTER_1_13) {
                if (scoreboard_displayed_name2.length() > 128) {
                    scoreboard_displayed_name2 = scoreboard_displayed_name2.substring(0, 128);
                }
            }
            else if (scoreboard_displayed_name2.length() > 32) {
                scoreboard_displayed_name2 = scoreboard_displayed_name2.substring(0, 32);
            }
            if (scoreboard_displayed_name2.substring(scoreboard_displayed_name2.length() - 1, scoreboard_displayed_name2.length()).equalsIgnoreCase("§")) {
                scoreboard_displayed_name2 = scoreboard_displayed_name2.substring(0, scoreboard_displayed_name2.length() - 1);
            }
            objective2.setDisplayName(scoreboard_displayed_name2);
            if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CmdName) + ".scoreboard_rendertype") && !Main.FIX_USE_OLD_SCOREBOARD) {
                try {
                    final String Rendertype = Main.instance.commands_Configuration.get(Command_FileName).getString(String.valueOf(CmdName) + ".scoreboard_rendertype");
                    if (Rendertype.equalsIgnoreCase("HEARTS")) {
                        objective2.setRenderType(RenderType.HEARTS);
                    }
                    else {
                        objective2.setRenderType(RenderType.INTEGER);
                    }
                }
                catch (final Exception e2) {
                    ScoreBoard.log.info("[MYCMD] impossible obtain the scoreboard_rendertype on the command " + CmdName);
                }
            }
            if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CmdName) + ".scoreboard_text")) {
                int index2 = 0;
                for (final String line2 : Main.instance.commands_Configuration.get(Command_FileName).getStringList(String.valueOf(CmdName) + ".scoreboard_text")) {
                    int value2 = 0;
                    try {
                        final Double dv2 = Double.valueOf(ReplaceVariables.Replace(player, line2.split(";")[0], PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true));
                        value2 = dv2.intValue();
                    }
                    catch (final NumberFormatException e3) {
                        value2 = 0;
                        ScoreBoard.log.info("[MyCmd] An error occurred at cmd :" + CmdName + ". The scoreboard value, must be a number. (Number;Text)");
                    }
                    String text2 = line2.split(";")[1];
                    text2 = ReplaceVariables.Replace(player, text2, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                    if (Main.IS_AFTER_1_13) {
                        if (text2.length() > 64) {
                            text2 = text2.substring(0, 64);
                        }
                    }
                    else if (text2.length() > 40) {
                        text2 = text2.substring(0, 40);
                    }
                    final Team mycmdteam = board.registerNewTeam("mycmd_" + index2);
                    String entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.GREEN).toString();
                    if (index2 == 1) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.GRAY).toString();
                    }
                    else if (index2 == 2) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.GOLD).toString();
                    }
                    else if (index2 == 3) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.DARK_RED).toString();
                    }
                    else if (index2 == 4) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.DARK_PURPLE).toString();
                    }
                    else if (index2 == 5) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.DARK_GREEN).toString();
                    }
                    else if (index2 == 6) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.DARK_GRAY).toString();
                    }
                    else if (index2 == 7) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.DARK_BLUE).toString();
                    }
                    else if (index2 == 8) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.DARK_AQUA).toString();
                    }
                    else if (index2 == 9) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.BLUE).toString();
                    }
                    else if (index2 == 10) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.AQUA).toString();
                    }
                    else if (index2 == 11) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.RED).toString();
                    }
                    else if (index2 == 12) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.WHITE).toString();
                    }
                    else if (index2 == 13) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.GREEN).toString();
                    }
                    else if (index2 == 14) {
                        entry_name = new StringBuilder().append(ChatColor.BLACK).append(ChatColor.YELLOW).toString();
                    }
                    mycmdteam.addEntry(entry_name);
                    mycmdteam.setPrefix(text2);
                    objective2.getScore(entry_name).setScore(value2);
                    ++index2;
                }
            }
            else {
                final Score score2 = objective2.getScore("Empty");
                score2.setScore(0);
            }
            if (Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CmdName) + ".scoreboard_title")) {
                animated_title = true;
            }
            player.setScoreboard(board);
            ScoreBoard.players_scoreboard.put(player.getName(), board);
            if (marquee_effect || refresh) {
                Update_and_MarqueeEffect(CmdName, player, Command_FileName, PlayerTypedCommand, lunghezza, refresh_ticks, marquee_effect, refresh, animated_title);
            }
        }
    }
    
    public static void Update_and_MarqueeEffect(final String CmdName, final Player player, final String Command_FileName, final String PlayerTypedCommand, final int lunghezza, final long refresh_ticks, final boolean marquee_effect, final boolean refresh, final boolean animated_title) {
        if (ScoreBoard.players_scoreboard.containsKey(player.getName()) && ScoreBoard.players_scoreboard.get(player.getName()) != null) {
            if (marquee_effect) {
                final Scoreboard board = ScoreBoard.players_scoreboard.get(player.getName());
                String Title = "";
                if (ScoreBoard.long_displayed_names.containsKey(player.getName())) {
                    Title = ScoreBoard.long_displayed_names.get(player.getName());
                }
                String firstchar = Title.substring(0, 1);
                if (firstchar.equalsIgnoreCase("§")) {
                    firstchar = Title.substring(0, 3);
                    ScoreBoard.long_displayed_names_last_color.put(player.getName(), Title.substring(0, 2));
                    Title = Title.substring(3, Title.length());
                }
                else {
                    Title = Title.substring(1, Title.length());
                }
                Title = String.valueOf(Title) + firstchar;
                if (!Title.startsWith("§") && ScoreBoard.long_displayed_names_last_color.containsKey(player.getName())) {
                    Title = String.valueOf(ScoreBoard.long_displayed_names_last_color.get(player.getName())) + Title;
                }
                ScoreBoard.long_displayed_names.put(player.getName(), Title);
                if (!refresh) {
                    String scoreboard_displayed_name = Title;
                    if (Main.IS_AFTER_1_13) {
                        if (scoreboard_displayed_name.length() > 128) {
                            scoreboard_displayed_name = scoreboard_displayed_name.substring(0, 128);
                        }
                    }
                    else if (scoreboard_displayed_name.length() > 32) {
                        scoreboard_displayed_name = scoreboard_displayed_name.substring(0, 32);
                    }
                    if (scoreboard_displayed_name.substring(scoreboard_displayed_name.length() - 1, scoreboard_displayed_name.length()).equalsIgnoreCase("§")) {
                        scoreboard_displayed_name = scoreboard_displayed_name.substring(0, scoreboard_displayed_name.length() - 1);
                    }
                    board.getObjective(DisplaySlot.SIDEBAR).setDisplayName(scoreboard_displayed_name);
                }
            }
            else if (animated_title && Main.instance.commands_Configuration.get(Command_FileName).isSet(String.valueOf(CmdName) + ".scoreboard_title")) {
                int index = 0;
                if (ScoreBoard.animated_title_index.containsKey(player.getName())) {
                    index = ScoreBoard.animated_title_index.get(player.getName());
                }
                final List<String> text_lines = Main.instance.commands_Configuration.get(Command_FileName).getStringList(String.valueOf(CmdName) + ".scoreboard_title");
                String scoreboard_displayed_name2 = "";
                if (index >= text_lines.size()) {
                    index = 0;
                }
                scoreboard_displayed_name2 = text_lines.get(index);
                scoreboard_displayed_name2 = ReplaceVariables.Replace(player, scoreboard_displayed_name2, PlayerTypedCommand, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                if (Main.IS_AFTER_1_13) {
                    if (scoreboard_displayed_name2.length() > 128) {
                        scoreboard_displayed_name2 = scoreboard_displayed_name2.substring(0, 128);
                    }
                }
                else if (scoreboard_displayed_name2.length() > 32) {
                    scoreboard_displayed_name2 = scoreboard_displayed_name2.substring(0, 32);
                }
                final Scoreboard board2 = ScoreBoard.players_scoreboard.get(player.getName());
                board2.getObjective(DisplaySlot.SIDEBAR).setDisplayName(scoreboard_displayed_name2);
                ++index;
                ScoreBoard.animated_title_index.put(player.getName(), index);
            }
            UpdateMarquee_or_Update(CmdName, player, Command_FileName, PlayerTypedCommand, lunghezza, refresh_ticks, marquee_effect, refresh, animated_title);
        }
    }
    
    public static void UpdateMarquee_or_Update(final String CmdName, final Player player, final String Command_FileName, final String PlayerTypedCommand, final int lunghezza, final long refresh_ticks, final boolean marquee_effect, final boolean refresh, final boolean animated_title) {
        final BukkitTask task_id = Main.instance.getServer().getScheduler().runTaskLaterAsynchronously((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                if (ScoreBoard.players_scoreboard.containsKey(player.getName()) && ScoreBoard.players_scoreboard.get(player.getName()) != null) {
                    if (marquee_effect && !refresh) {
                        ScoreBoard.Update_and_MarqueeEffect(CmdName, player, Command_FileName, PlayerTypedCommand, lunghezza, refresh_ticks, marquee_effect, refresh, animated_title);
                    }
                    else {
                        ScoreBoard.Create_UpdateScoreboard(CmdName, player, Command_FileName, PlayerTypedCommand, lunghezza, marquee_effect, refresh, refresh_ticks, true, animated_title);
                    }
                }
            }
        }, refresh_ticks);
        ScoreBoard.players_scoreboard_update_task_id.put(player.getName(), task_id);
    }
    
    public static void Remove(final Player player, final Long ticks) {
        final Scoreboard board = ScoreBoard.manager.getNewScoreboard();
        final BukkitTask task_id = Main.instance.getServer().getScheduler().runTaskLaterAsynchronously((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                player.setScoreboard(board);
                ScoreBoard.players_scoreboard.put(player.getName(), null);
            }
        }, (long)ticks);
        ScoreBoard.players_scoreboard_remove_task_id.put(player.getName(), task_id);
    }
}
