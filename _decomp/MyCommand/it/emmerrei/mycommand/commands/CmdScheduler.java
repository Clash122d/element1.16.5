// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands;

import java.util.Iterator;
import java.util.List;
import it.emmerrei.mycommand.execute.types.RawText;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import java.io.IOException;
import it.emmerrei.mycommand.utilities.Scheduler;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandExecutor;

public class CmdScheduler implements CommandExecutor
{
    Main plugin;
    Logger log;
    String NO_LIST_FOUND_ERR;
    
    public CmdScheduler(final Main plugin) {
        this.log = Logger.getLogger("Minecraft");
        this.NO_LIST_FOUND_ERR = "§cThere is no command list saved with this name.";
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (!command.getName().equalsIgnoreCase("mycmd-scheduler") || !this.plugin.checkPermissions(player, "mycommand.scheduler")) {
            return false;
        }
        if (player != null && !player.isOp()) {
            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.NO_PERMISSIONS);
            return false;
        }
        if (args.length > 0) {
            if (args[0].equalsIgnoreCase("run")) {
                Scheduler.SchedulerCommand();
            }
            if (args[0].equalsIgnoreCase("create")) {
                if (args.length > 1) {
                    if (this.plugin.scheduler.isSet("scheduler." + args[1])) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThere is already another list with this name saved.");
                        return false;
                    }
                    this.plugin.scheduler.set("scheduler." + args[1], (Object)"");
                    this.plugin.scheduler.set("scheduler." + args[1] + ".date", (Object)"");
                    this.plugin.scheduler.set("scheduler." + args[1] + ".commands", (Object)"");
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aScheduler §e" + args[1] + "§a created");
                    try {
                        this.plugin.scheduler.save(this.plugin.schedulerFile);
                    }
                    catch (final IOException ex) {}
                }
                else {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§3Syntax Error. Please use §b/mycmd-scheduler create <name>");
                }
            }
            if (args[0].equalsIgnoreCase("add")) {
                if (args.length > 1) {
                    if (!this.plugin.scheduler.isSet("scheduler." + args[1])) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + this.NO_LIST_FOUND_ERR);
                        return false;
                    }
                    if (args.length > 2) {
                        if (!args[2].equalsIgnoreCase("date") && !args[2].equalsIgnoreCase("command") && !args[2].equalsIgnoreCase("time")) {
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cSubcommand argument not recognized!");
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§c... add <name> command | date | time");
                            return false;
                        }
                        if (args.length > 3) {
                            if (args[2].equalsIgnoreCase("date")) {
                                String comandodainserire = "";
                                for (int x = 3; x < args.length; ++x) {
                                    comandodainserire = String.valueOf(comandodainserire) + args[x] + " ";
                                }
                                comandodainserire = comandodainserire.trim();
                                this.plugin.scheduler.set("scheduler." + args[1] + ".date", (Object)comandodainserire);
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aScheduler date §c" + args[1] + "§6 update");
                                try {
                                    this.plugin.scheduler.save(this.plugin.schedulerFile);
                                }
                                catch (final IOException ex2) {}
                            }
                            if (args[2].equalsIgnoreCase("time")) {
                                final String time = args[3];
                                final List<String> old_list = this.plugin.scheduler.getStringList("scheduler." + args[1] + ".times");
                                old_list.add(time);
                                this.plugin.scheduler.set("scheduler." + args[1] + ".times", (Object)old_list);
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aScheduler times §c" + args[1] + "§6 update");
                                try {
                                    this.plugin.scheduler.save(this.plugin.schedulerFile);
                                }
                                catch (final IOException ex3) {}
                            }
                            if (args[2].equalsIgnoreCase("command")) {
                                String comandodainserire = "";
                                for (int x = 3; x < args.length; ++x) {
                                    comandodainserire = String.valueOf(comandodainserire) + args[x] + " ";
                                }
                                comandodainserire = comandodainserire.trim();
                                final List<String> loadlist = this.plugin.scheduler.getStringList("scheduler." + args[1] + ".commands");
                                loadlist.add(comandodainserire);
                                this.plugin.scheduler.set("scheduler." + args[1] + ".commands", (Object)loadlist);
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aScheduler commands §b" + args[1] + "§a updated");
                                try {
                                    this.plugin.scheduler.save(this.plugin.schedulerFile);
                                }
                                catch (final IOException ex4) {}
                            }
                        }
                    }
                }
                else {
                    sender.sendMessage("§bUse /mycmd-scheduler add <name> <command/date> <value>");
                    sender.sendMessage("§bExample /mycmd-scheduler add testlist command /deop Pippo");
                    sender.sendMessage("§bOr /mycmd-scheduler add testlist date 29 10 2012");
                }
            }
            if (args[0].equalsIgnoreCase("list")) {
                sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
                if (!this.plugin.scheduler.isSet("scheduler")) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThere is no data to show.");
                    return false;
                }
                final String[] schedulerlist = this.plugin.scheduler.getConfigurationSection("scheduler").getKeys(false).toArray(new String[0]);
                sender.sendMessage("§5Commands list found in the database §d:");
                int i = 1;
                String[] array;
                for (int length = (array = schedulerlist).length, j = 0; j < length; ++j) {
                    final String list_name = array[j];
                    if (Main.RUNNING_ON_SPIGOT && player != null) {
                        RawText.sendRaw(player, "$RUN_COMMAND$ §8" + i + ": §b" + list_name + ";§eClick here to check what's inside;/mycmd-scheduler check " + list_name, ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, true, true);
                    }
                    else {
                        sender.sendMessage("§8" + i + ": §b" + list_name);
                    }
                    ++i;
                }
            }
            if (args[0].equalsIgnoreCase("check")) {
                if (args.length == 1) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dTry with §b/mycmd-scheduler check <name>");
                    return false;
                }
                sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
                if (!this.plugin.scheduler.isSet("scheduler." + args[1])) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + this.NO_LIST_FOUND_ERR);
                    return false;
                }
                sender.sendMessage("|");
                sender.sendMessage("| §5Scheduler list name : §e" + args[1]);
                sender.sendMessage("| §5Date : §3" + this.plugin.scheduler.getString("scheduler." + args[1] + ".date"));
                if (this.plugin.scheduler.isSet("scheduler." + args[1] + ".times")) {
                    sender.sendMessage("| §5Times :");
                    for (final String times : this.plugin.scheduler.getStringList("scheduler." + args[1] + ".times")) {
                        sender.sendMessage("§8 - §b" + times);
                    }
                }
                else {
                    sender.sendMessage("| §aTimes : §cNot set");
                }
                sender.sendMessage("| §5Commands :");
                for (final String comando : this.plugin.scheduler.getStringList("scheduler." + args[1] + ".commands")) {
                    sender.sendMessage("§8 - §b" + comando);
                }
            }
            if (args[0].equalsIgnoreCase("delete")) {
                if (args.length == 1) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dTry with §b/mycmd-scheduler delete <name>");
                    return false;
                }
                if (!this.plugin.scheduler.isSet("scheduler." + args[1])) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + this.NO_LIST_FOUND_ERR);
                    return false;
                }
                if (this.plugin.scheduler.isSet("scheduler." + args[1])) {
                    this.plugin.scheduler.set("scheduler." + args[1], (Object)null);
                    try {
                        this.plugin.scheduler.save(this.plugin.schedulerFile);
                    }
                    catch (final IOException ex5) {}
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aSuccessfully removed.");
                }
            }
            if (args[0].equalsIgnoreCase("remove")) {
                if (args.length <= 2) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dTry with §b/mycmd-scheduler remove <name> commands| time <command>");
                    return false;
                }
                if (!this.plugin.scheduler.isSet("scheduler." + args[1])) {
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + this.NO_LIST_FOUND_ERR);
                    return false;
                }
                if (args[2].equalsIgnoreCase("time") || args[2].equalsIgnoreCase("commands")) {
                    String comandorimuovere = "";
                    for (int x = 3; x < args.length; ++x) {
                        comandorimuovere = String.valueOf(comandorimuovere) + args[x] + " ";
                    }
                    String field = "commands";
                    if (args[2].equalsIgnoreCase("time")) {
                        field = "times";
                    }
                    final List<String> loadlist2 = this.plugin.scheduler.getStringList("scheduler." + args[1] + "." + field);
                    loadlist2.remove(comandorimuovere);
                    this.plugin.scheduler.set("scheduler." + args[1] + "." + field, (Object)loadlist2);
                    try {
                        this.plugin.scheduler.save(this.plugin.schedulerFile);
                    }
                    catch (final IOException ex6) {}
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§eCommand removed.");
                }
            }
        }
        else {
            sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
            sender.sendMessage("");
            sender.sendMessage("| §3/§bmycmd-scheduler §3run      §5(§d§oForce a check§5)");
            sender.sendMessage("| §3/§bmycmd-scheduler §3create §9<§3name§9> §5(§d§oCreate a command list§5)");
            sender.sendMessage("");
            sender.sendMessage("| §3Add or remove commands, date or times from a existing list");
            sender.sendMessage("| §3/§bmycmd-scheduler §3add/remove §9<§3name§9> §3command §9<§3value§9>");
            sender.sendMessage("| §3/§bmycmd-scheduler §3add/remove §9<§3name§9> §3date §9<§38 5 2020§9> ");
            sender.sendMessage("| §3/§bmycmd-scheduler §3add/remove §9<§3name§9> §3time §9<§312:00§9>");
            sender.sendMessage("");
            sender.sendMessage("| §3/§bmycmd-scheduler §3check §9<§3name§9> §5(§d§oLook into a created list§5)");
            sender.sendMessage("| §3/§bmycmd-scheduler §3delete §9<§3name§9> §5(§d§oDelete a list§5)");
            sender.sendMessage("| §3/§bmycmd-scheduler §3list §5(§d§oShows all the created lists by name§5)");
            sender.sendMessage("| §5Example of use :");
            sender.sendMessage("| §3/§bmycmd-scheduler §3add testlist command /deop Notch");
            sender.sendMessage("| §5Or §3/§bmycmd-scheduler §3add testlist date " + Scheduler.DateTime(Scheduler.DATE_FORMAT));
            sender.sendMessage("| §5Or §3/§bmycmd-scheduler §3add testlist date always");
            sender.sendMessage("| §5Or §3/§bmycmd-scheduler §3add whenserverstart date start");
            sender.sendMessage("");
            if (Scheduler.ENABLED) {
                sender.sendMessage("§5Status : §aActive §6running every : §a" + Scheduler.LAUNCH_CHECK_ON_EVERY_N_MIN + " §8(min)");
            }
            else {
                sender.sendMessage("§5Status : §coff - turn it on in config.yml");
            }
        }
        return true;
    }
}
