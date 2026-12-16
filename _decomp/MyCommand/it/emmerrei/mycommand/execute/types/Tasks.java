// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import it.emmerrei.mycommand.utilities.ScriptSystem;
import org.bukkit.plugin.Plugin;
import it.emmerrei.mycommand.Main;
import java.util.Iterator;
import it.emmerrei.mycommand.execute.DispatchCommands;
import org.bukkit.command.CommandSender;
import it.emmerrei.mycommand.listener.ConsoleListener;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.MyCommand;
import java.util.List;
import java.util.HashMap;
import java.util.logging.Logger;

public class Tasks
{
    static Logger log;
    public static HashMap<String, HashMap<String, List<Integer>>> ActiveTasks;
    
    static {
        Tasks.log = Logger.getLogger("Minecraft");
        Tasks.ActiveTasks = new HashMap<String, HashMap<String, List<Integer>>>();
    }
    
    public static void Prepare(final MyCommand command, final Player player, final String PlayerTypedCommand, final String EventGetMessage, final int lunghezza, final ReplaceVariables.ReplaceExceptions PLACEHOLDERS_REPLACE_MODE, final boolean send_centered_text) {
        Boolean task_run_immediately = true;
        Boolean task_run_when_offline = false;
        Boolean task_show_debug = true;
        int task_repeat_every_sec = 5;
        int task_run_n_times = 3;
        if (command.getExtraFieldsString().containsKey("task_run_immediately")) {
            task_run_immediately = Boolean.valueOf(command.getExtraFieldsString().get("task_run_immediately"));
        }
        if (command.getExtraFieldsString().containsKey("task_run_when_offline")) {
            task_run_when_offline = Boolean.valueOf(command.getExtraFieldsString().get("task_run_when_offline"));
        }
        if (command.getExtraFieldsString().containsKey("task_show_debug")) {
            task_show_debug = Boolean.valueOf(command.getExtraFieldsString().get("task_show_debug"));
        }
        if (command.getExtraFieldsString().containsKey("task_repeat_every_sec")) {
            String r_every_x = command.getExtraFieldsString().get("task_repeat_every_sec");
            r_every_x = ReplaceVariables.Replace(player, r_every_x, EventGetMessage, PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
            try {
                task_repeat_every_sec = Integer.valueOf(r_every_x);
            }
            catch (final NumberFormatException e) {
                task_repeat_every_sec = 5;
            }
        }
        if (command.getExtraFieldsString().containsKey("task_run_n_times")) {
            String n_times = command.getExtraFieldsString().get("task_run_n_times");
            n_times = ReplaceVariables.Replace(player, n_times, EventGetMessage, PLACEHOLDERS_REPLACE_MODE, lunghezza, true);
            try {
                task_run_n_times = Integer.valueOf(n_times);
            }
            catch (final NumberFormatException e) {
                task_run_n_times = 1;
            }
        }
        final HashMap<String, String> tempvariables = new HashMap<String, String>();
        final HashMap<String, String> extraStringFields = new HashMap<String, String>();
        String BroadcastPermissionNode = null;
        if (command.getExtraFieldsString().containsKey("broadcast_message_permission_node")) {
            BroadcastPermissionNode = command.getExtraFieldsString().get("broadcast_message_permission_node");
        }
        if (command.getExtraFieldsString().containsKey("broadcast_radius")) {
            extraStringFields.put("broadcast_radius", command.getExtraFieldsString().get("broadcast_radius"));
        }
        final List<String> runcmd = new ArrayList<String>();
        for (final String s : command.getCommandsToRun()) {
            runcmd.add(s);
        }
        if (task_run_immediately) {
            try {
                if (player == null) {
                    final List<String> new_runcmd = new ArrayList<String>();
                    for (final String toadd : command.getCommandsToRun()) {
                        new_runcmd.add(toadd);
                    }
                    ConsoleListener.ExecuteCommandFromConsole(command, (CommandSender)Bukkit.getConsoleSender(), EventGetMessage.split(" "), EventGetMessage, lunghezza, new_runcmd, true);
                }
                else {
                    DispatchCommands.PerformMycmdCommands(player, command.getText(), command.getTypes(), PlayerTypedCommand, runcmd, EventGetMessage, command.getDelayinSec(), lunghezza, command.getName(), tempvariables, command.getFileName(), BroadcastPermissionNode, command.getCost(), PLACEHOLDERS_REPLACE_MODE, send_centered_text, extraStringFields);
                }
            }
            catch (final Exception e2) {
                Tasks.log.info("[MyCmd] An error occurred on the command " + command.getName() + " (RUN_COMMAND_TASK) Error: " + e2);
            }
        }
        Run(command, player, runcmd, task_run_immediately, task_run_when_offline, task_repeat_every_sec, task_run_n_times, PlayerTypedCommand, EventGetMessage, lunghezza, tempvariables, command.getFileName(), task_show_debug, BroadcastPermissionNode, command.getCost(), PLACEHOLDERS_REPLACE_MODE, send_centered_text, extraStringFields);
    }
    
    public static void Run(final MyCommand command, final Player player, final List<String> runcmd, final boolean task_run_immediately, final boolean task_run_when_offline, final int task_repeat_every_sec, final int task_run_n_times, final String PlayerTypedCommand, final String EventGetMessage, final int lunghezza, final HashMap<String, String> tempvariables, final String FileName, final boolean task_show_debug, final String BroadcastPermissionNode, final Double CommandCost, final ReplaceVariables.ReplaceExceptions PLACEHOLDERS_REPLACE_MODE, final boolean send_centered_text, final HashMap<String, String> extraStringFields) {
        String temp_name = "";
        if (player == null) {
            temp_name = "CONSOLE";
        }
        else {
            temp_name = player.getName();
        }
        final String player_name = temp_name;
        if (!Tasks.ActiveTasks.containsKey(player_name)) {
            final HashMap<String, List<Integer>> empty = new HashMap<String, List<Integer>>();
            Tasks.ActiveTasks.put(player_name, empty);
        }
        final int finalid = 0;
        final int id = Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    if (player == null) {
                        ConsoleListener.ExecuteCommandFromConsole(command, (CommandSender)Bukkit.getConsoleSender(), EventGetMessage.split(" "), EventGetMessage, lunghezza, runcmd, true);
                    }
                    else {
                        DispatchCommands.PerformMycmdCommands(player, command.getText(), command.getTypes(), PlayerTypedCommand, runcmd, EventGetMessage, command.getDelayinSec(), lunghezza, command.getName(), tempvariables, FileName, BroadcastPermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, send_centered_text, extraStringFields);
                    }
                    if (Tasks.ActiveTasks.get(player_name).containsKey(command.getName())) {
                        ((List)Tasks.ActiveTasks.get(player_name).get(command.getName())).remove(0);
                    }
                    if (task_run_n_times > 1 || task_run_n_times == -1) {
                        Tasks.ReRun(command, player, command.getCommandsToRun(), task_run_immediately, task_run_when_offline, task_repeat_every_sec, task_run_n_times, PlayerTypedCommand, EventGetMessage, lunghezza, tempvariables, FileName, task_show_debug, BroadcastPermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, send_centered_text, extraStringFields);
                    }
                }
                catch (final Exception e) {
                    Tasks.log.info("[MyCmd] An error occurred on the command TASK" + command.getName() + " Error: " + e);
                }
            }
        }, task_repeat_every_sec * 20L);
        if (Tasks.ActiveTasks.get(player_name).containsKey(command.getName())) {
            ((List)Tasks.ActiveTasks.get(player_name).get(command.getName())).add(id);
        }
        else {
            final List<Integer> taskids = new ArrayList<Integer>();
            taskids.add(id);
            Tasks.ActiveTasks.get(player_name).put(command.getName(), taskids);
        }
    }
    
    protected static void ReRun(final MyCommand command, final Player player, final List<String> runcmd, final boolean task_run_immediately, final boolean task_run_when_offline, final int task_repeat_every_sec, int task_run_n_times, final String PlayerTypedCommand, final String EventGetMessage, final int lunghezza, final HashMap<String, String> tempvariables, final String FileName, final boolean task_show_debug, final String BroadcastPermissionNode, final Double CommandCost, final ReplaceVariables.ReplaceExceptions PLACEHOLDERS_REPLACE_MODE, final boolean send_centered_text, final HashMap<String, String> extraStringFields) {
        String temp_name = "";
        if (player == null) {
            temp_name = "CONSOLE";
        }
        else {
            temp_name = player.getName();
        }
        final String player_name = temp_name;
        if (task_run_n_times == -1) {
            if (task_show_debug) {
                Tasks.log.info("[MyCmd][" + player_name + "] Task done. Re-run for more 'unlimited' times");
            }
        }
        else {
            --task_run_n_times;
            if (task_show_debug) {
                Tasks.log.info("[MyCmd][" + player_name + "] Task done. More " + task_run_n_times + " to run.");
            }
        }
        final List<String> runcmd2 = new ArrayList<String>();
        boolean run_again = true;
        for (final String s : command.getCommandsToRun()) {
            if (s.startsWith("$Script$%while%")) {
                if (player == null) {
                    if (!ScriptSystem.CheckConsoleScripts(s, (CommandSender)player, EventGetMessage, lunghezza)) {
                        run_again = false;
                        break;
                    }
                    runcmd2.add(s);
                }
                else {
                    if (!ScriptSystem.CheckScript(s, player, EventGetMessage, lunghezza)) {
                        run_again = false;
                        break;
                    }
                    runcmd2.add(s);
                }
            }
            else {
                runcmd2.add(s);
            }
        }
        if (run_again) {
            if (task_run_when_offline) {
                Run(command, player, runcmd2, task_run_immediately, task_run_when_offline, task_repeat_every_sec, task_run_n_times, PlayerTypedCommand, EventGetMessage, lunghezza, tempvariables, FileName, task_show_debug, BroadcastPermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, send_centered_text, extraStringFields);
            }
            else if (player.isOnline()) {
                Run(command, player, runcmd2, task_run_immediately, task_run_when_offline, task_repeat_every_sec, task_run_n_times, PlayerTypedCommand, EventGetMessage, lunghezza, tempvariables, FileName, task_show_debug, BroadcastPermissionNode, CommandCost, PLACEHOLDERS_REPLACE_MODE, send_centered_text, extraStringFields);
            }
        }
    }
}
