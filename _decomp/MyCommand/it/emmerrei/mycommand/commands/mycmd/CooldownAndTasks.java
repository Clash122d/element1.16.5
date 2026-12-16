// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands.mycmd;

import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.Main;
import java.util.List;
import it.emmerrei.mycommand.execute.types.Tasks;
import java.util.Iterator;
import java.util.HashMap;
import it.emmerrei.mycommand.execute.CheckCooldown;
import org.bukkit.command.CommandSender;

public class CooldownAndTasks
{
    public static boolean RunCooldownCmd(final CommandSender sender, final String[] args) {
        if (args.length <= 3) {
            if (args.length > 1) {
                final String player_name = args[1];
                if (CheckCooldown.Players_in_cooldown.containsKey(player_name)) {
                    sender.sendMessage("§bThe player §e" + player_name + " §bhave some command's in cooldown :");
                    for (final String s : CheckCooldown.Players_in_cooldown.get(player_name).keySet()) {
                        sender.sendMessage("§b" + s + " §3time left : §b " + CheckCooldown.Players_in_cooldown.get(player_name).get(s));
                    }
                }
                else {
                    sender.sendMessage("§bCan't find active cooldown's for §e" + player_name);
                }
            }
            else {
                sender.sendMessage("§3/§bmycmd editcooldown §3<player> <command> <time>");
                sender.sendMessage("§3/§bmycmd editcooldown §3<player> §dShow active cooldowns");
            }
            return true;
        }
        final String player_name = args[1];
        final String command_to_check = args[2];
        int new_time = 0;
        try {
            new_time = Integer.valueOf(args[3]);
        }
        catch (final NumberFormatException e) {
            sender.sendMessage("§cTime must be a number. Retry.");
            return false;
        }
        if (!CheckCooldown.Players_in_cooldown.containsKey(player_name)) {
            sender.sendMessage("§bNo cooldown found for the player §e" + player_name);
            return true;
        }
        if (CheckCooldown.Players_in_cooldown.get(player_name).containsKey(command_to_check)) {
            final int seconds = (int)CheckCooldown.Players_in_cooldown.get(player_name).get(command_to_check);
            CheckCooldown.Players_in_cooldown.get(player_name).put(command_to_check, new_time);
            sender.sendMessage("§aNew cooldown time for §2" + command_to_check + " §aset to §2" + new_time + " §8(Before was §7" + seconds + ")");
            return true;
        }
        sender.sendMessage("§bThe player §e" + player_name + " §bhave some command's in cooldown, but nothing match with §e" + command_to_check);
        return true;
    }
    
    public static boolean RunTasksCmd(final CommandSender sender, final String[] args) {
        if (args.length > 2) {
            if (args[1].equalsIgnoreCase("cancelfor")) {
                final String playername = args[2];
                if (Tasks.ActiveTasks.containsKey(playername)) {
                    for (final String commandname : Tasks.ActiveTasks.get(playername).keySet()) {
                        final List<Integer> taskids = (List<Integer>)Tasks.ActiveTasks.get(playername).get(commandname);
                        for (final int taskid : taskids) {
                            Main.instance.getServer().getScheduler().cancelTask(taskid);
                            sender.sendMessage("§aCancelled the task ID §d" + taskid + " §afor §e" + playername);
                        }
                    }
                    Tasks.ActiveTasks.get(playername).clear();
                }
                else {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNo tasks found for this player");
                }
            }
            else {
                sender.sendMessage("§aCorrect usage : /mycmd tasks cancelfor <playername>");
            }
            return true;
        }
        int count = 0;
        sender.sendMessage("§5MyCommand ongoing §dRUN_CONSOLE_TASK §dtask's");
        sender.sendMessage("§eTask ID §b|§e Player name §b|§e Command name");
        for (final String playername2 : Tasks.ActiveTasks.keySet()) {
            for (final String commandname2 : Tasks.ActiveTasks.get(playername2).keySet()) {
                final List<Integer> taskids2 = (List<Integer>)Tasks.ActiveTasks.get(playername2).get(commandname2);
                for (final int taskid2 : taskids2) {
                    sender.sendMessage("§d" + taskid2 + " §b| §e" + playername2 + " §b| §e" + commandname2);
                    ++count;
                }
            }
        }
        if (count == 0) {
            sender.sendMessage("§cNo active task found.");
        }
        sender.sendMessage("§a/mycmd tasks cancelfor <playername>");
        return false;
    }
}
