// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands;

import java.util.Iterator;
import java.util.ArrayList;
import org.bukkit.scoreboard.Team;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandExecutor;

public class CmdRunAs implements CommandExecutor
{
    Main plugin;
    Logger log;
    
    public CmdRunAs(final Main plugin) {
        this.log = Logger.getLogger("Minecraft");
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (command.getName().equalsIgnoreCase("mycmd-runas") && this.plugin.checkPermissions(player, "mycommand.runas")) {
            if (args.length > 0) {
                if (args[0].equalsIgnoreCase("player")) {
                    if (args.length > 1) {
                        Player SudoPlayer = null;
                        for (final Player p : Bukkit.getOnlinePlayers()) {
                            if (p.getName().equalsIgnoreCase(args[1])) {
                                SudoPlayer = p;
                                break;
                            }
                        }
                        if (SudoPlayer != null) {
                            if (player != null && !player.isOp() && SudoPlayer.isOp()) {
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                                return false;
                            }
                            if (args.length > 2) {
                                String message = args[2];
                                for (int x = 3; x < args.length; ++x) {
                                    message = String.valueOf(message) + " " + args[x];
                                }
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§8Running the command as the player :  §c" + args[1]);
                                message = ReplaceVariables.Replace(player, message, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                                SudoPlayer.chat(message);
                                this.log.info("[MyCmd][RunAs] " + sender.getName() + " used /mycmd-runas " + args[1] + " " + message);
                            }
                            else {
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNot enough arguments");
                            }
                        }
                        else {
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cPlayer not found.");
                        }
                    }
                    else {
                        sender.sendMessage("> §b/mycmd-runas §3player §b<§3name§b> <§3message§b/§3command§b>");
                    }
                    return true;
                }
                if (args[0].equalsIgnoreCase("console")) {
                    if (args.length > 1) {
                        String message2 = args[1];
                        if (args.length > 2) {
                            for (int x2 = 2; x2 < args.length; ++x2) {
                                message2 = String.valueOf(message2) + " " + args[x2];
                            }
                        }
                        if (player != null) {
                            if (!player.isOp()) {
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
                                return false;
                            }
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.RUN_AS_CONSOLE_MESSAGE);
                        }
                        message2 = ReplaceVariables.Replace(player, message2, "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                        if (message2.startsWith("/")) {
                            message2 = message2.replaceFirst("/", "");
                        }
                        this.plugin.RunCommandsAsConsoleSender(message2);
                    }
                    else {
                        sender.sendMessage("> §b/mycmd-runas §3console §b<§3command§b>");
                    }
                    return true;
                }
                if (args[0].equalsIgnoreCase("team")) {
                    if (args.length > 2) {
                        for (final Team t : Bukkit.getServer().getScoreboardManager().getMainScoreboard().getTeams()) {
                            if (t.getName().equalsIgnoreCase(args[1])) {
                                if (player != null) {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§brunning the command for the team : §3" + args[1]);
                                }
                                for (final String p_name : t.getEntries()) {
                                    if (Bukkit.getPlayer(p_name).isOnline()) {
                                        final Player p2 = Bukkit.getPlayer(p_name);
                                        String message3 = args[2];
                                        for (int x3 = 3; x3 < args.length; ++x3) {
                                            message3 = String.valueOf(message3) + " " + args[x3];
                                        }
                                        p2.chat(message3);
                                    }
                                }
                                return true;
                            }
                        }
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§bNo team found with this name : " + args[1]);
                    }
                    else {
                        sender.sendMessage("§bAvailable §3Teams §bon the server : ");
                        String list = "";
                        for (final Team t2 : Bukkit.getServer().getScoreboardManager().getMainScoreboard().getTeams()) {
                            list = String.valueOf(list) + t2.getName() + " §3, §b";
                        }
                        sender.sendMessage("§8* §b" + list);
                    }
                    return false;
                }
                if (args[0].equalsIgnoreCase("tag")) {
                    if (args.length > 2) {
                        int count = 0;
                        String message = args[2];
                        for (int x = 3; x < args.length; ++x) {
                            message = String.valueOf(message) + " " + args[x];
                        }
                        for (final Player p3 : Bukkit.getOnlinePlayers()) {
                            if (p3.getScoreboardTags().contains(args[1])) {
                                p3.chat(message);
                                ++count;
                            }
                        }
                        if (count > 0) {
                            sender.sendMessage("§3" + count + " §bplayers found with the tag : §3" + args[1] + " §bCommand executed.");
                        }
                        else {
                            sender.sendMessage("§bNo one found with this tag : §3" + args[1]);
                        }
                    }
                    else {
                        final ArrayList<String> server_tags = new ArrayList<String>();
                        for (final Player p : Bukkit.getOnlinePlayers()) {
                            if (!p.getScoreboardTags().isEmpty()) {
                                for (final String tag : p.getScoreboardTags()) {
                                    if (!server_tags.contains(tag)) {
                                        server_tags.add(tag);
                                    }
                                }
                            }
                        }
                        sender.sendMessage("§bAvailable §3Tags §bon the server : ");
                        String taglist = "";
                        for (final String s : server_tags) {
                            taglist = String.valueOf(taglist) + s + " §3, §b";
                        }
                        sender.sendMessage("§8* §b" + taglist);
                    }
                    return false;
                }
                sender.sendMessage("§5? Sub-command not found. Type §b/mycmd-runas §5to show the help");
            }
            else {
                sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
                sender.sendMessage("| §b/mycmd-runas §3player §b<§3name§b> <§3message§b/§3command§b>");
                sender.sendMessage("| §b/mycmd-runas §3console §b<§3command§b>");
                sender.sendMessage("| §b/mycmd-runas §3team §b<§3team_name§b> <§3message§b/§3command§b>");
                sender.sendMessage("| §b/mycmd-runas §3team §d (Show a list of all teams on the server)");
                sender.sendMessage("| §b/mycmd-runas §3tag §b<§3tag_name§b> <§3message§b/§3command§b>");
                sender.sendMessage("| §b/mycmd-runas §3tag §d (Show a list of all tags on the server)");
            }
        }
        return false;
    }
}
