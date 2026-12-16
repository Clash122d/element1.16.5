// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands;

import java.io.IOException;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandExecutor;

public class CmdVariables implements CommandExecutor
{
    Main plugin;
    Logger log;
    
    public CmdVariables(final Main plugin) {
        this.log = Logger.getLogger("Minecraft");
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (command.getName().equalsIgnoreCase("mycmd-variables")) {
            if (!this.plugin.checkPermissions(player, "mycommand.variables")) {
                sender.sendMessage(Language.NO_PERMISSIONS);
                return false;
            }
            sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
            if (args.length > 0) {
                if (args[0].equalsIgnoreCase("create")) {
                    if (args.length > 1) {
                        if (this.plugin.othersdb.isSet("variables." + args[1])) {
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§bThere is another variable with this name. Try a different name");
                            return false;
                        }
                        this.plugin.othersdb.set("variables." + args[1], (Object)"");
                        try {
                            this.plugin.othersdb.save(this.plugin.othersFile);
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aVariable §2" + args[1] + "§a created.");
                        }
                        catch (final IOException ex) {}
                    }
                    else {
                        sender.sendMessage("§bUse /mycmd-variables §9create <name>");
                    }
                }
                else if (args[0].equalsIgnoreCase("delete")) {
                    if (args.length == 1) {
                        sender.sendMessage("§b/mycmd-variables §3delete <name>");
                        return false;
                    }
                    if (!this.plugin.othersdb.isSet("variables." + args[1])) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§9Nothing found with that name");
                        return false;
                    }
                    this.plugin.othersdb.set("variables." + args[1], (Object)null);
                    try {
                        this.plugin.othersdb.save(this.plugin.othersFile);
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aSuccessfully removed.");
                    }
                    catch (final IOException ex2) {}
                }
                else if (args[0].equalsIgnoreCase("list")) {
                    if (!this.plugin.othersdb.isSet("variables")) {
                        sender.sendMessage("§cNothing found here.");
                        return false;
                    }
                    final String[] variableslist = this.plugin.othersdb.getConfigurationSection("variables").getKeys(true).toArray(new String[0]);
                    String message = "";
                    if (variableslist.length == 0) {
                        sender.sendMessage("§cNothing found here.");
                    }
                    else {
                        String[] array;
                        for (int length = (array = variableslist).length, i = 0; i < length; ++i) {
                            final String s = array[i];
                            if (!Main.instance.othersdb.isConfigurationSection("variables." + s)) {
                                message = "§6" + message + s + " §e,§6 ";
                            }
                        }
                        sender.sendMessage("§eAll available variables :");
                        sender.sendMessage(message);
                    }
                }
                else if (args[0].equalsIgnoreCase("check")) {
                    if (args.length == 1) {
                        sender.sendMessage("§a/mycmd-variables §9check <name>");
                        return false;
                    }
                    if (!this.plugin.othersdb.isSet("variables." + args[1])) {
                        sender.sendMessage("§b| Nothing found with that name : §c( " + args[1] + " )");
                        return false;
                    }
                    sender.sendMessage("§b| Name §8: §7" + args[1]);
                    if (!Main.instance.othersdb.isConfigurationSection("variables." + args[1])) {
                        sender.sendMessage("§b| Data §8: §7" + this.plugin.othersdb.getString("variables." + args[1]).toString());
                    }
                    else {
                        sender.sendMessage("§b| Data §8: §7 variables." + args[1] + " is a section.");
                    }
                }
                else if (args[0].equalsIgnoreCase("set")) {
                    if (args.length > 1) {
                        if (!this.plugin.othersdb.isSet("variables." + args[1])) {
                            sender.sendMessage("§b| Nothing found with that name : §c( " + args[1] + " )");
                            sender.sendMessage("§b| Create a new variable with the command §e/mycmd-variables create " + args[1]);
                            return false;
                        }
                        if (args.length <= 2) {
                            sender.sendMessage("§eNot enough arguments!");
                            sender.sendMessage("§aTry with : §b/mycmd-variables set " + args[1] + " Ciao!");
                            return false;
                        }
                        String message2 = args[2];
                        for (int x = 3; x < args.length; ++x) {
                            message2 = String.valueOf(message2) + " " + args[x];
                        }
                        Double trydouble = 0.0;
                        boolean isdouble = false;
                        try {
                            trydouble = Double.valueOf(message2);
                            if (trydouble % 1.0 == 0.0) {
                                this.plugin.othersdb.set("variables." + args[1], (Object)trydouble.longValue());
                            }
                            else {
                                this.plugin.othersdb.set("variables." + args[1], (Object)trydouble);
                            }
                            isdouble = true;
                        }
                        catch (final NumberFormatException e1) {
                            this.plugin.othersdb.set("variables." + args[1], (Object)message2);
                        }
                        try {
                            this.plugin.othersdb.save(this.plugin.othersFile);
                        }
                        catch (final IOException ex3) {}
                        sender.sendMessage("§aVariable §b" + args[1] + "§a updated");
                        if (isdouble) {
                            sender.sendMessage("§aNew content for " + args[1] + " : §b" + trydouble);
                        }
                        else {
                            sender.sendMessage("§aNew content for " + args[1] + " : §b" + message2);
                        }
                    }
                    else {
                        sender.sendMessage("§eNot enough arguments!");
                        sender.sendMessage("§aTry with : §b/mycmd-variables set <name> Ciao!");
                    }
                }
                else if (args[0].equalsIgnoreCase("add") || args[0].equalsIgnoreCase("remove")) {
                    if (args.length > 2) {
                        Double OldValue = 0.0;
                        Double toAdd = 0.0;
                        try {
                            OldValue = this.plugin.othersdb.getDouble("variables." + args[1]);
                        }
                        catch (final Exception e2) {
                            this.log.info("[MyCmd] The variable " + args[0] + " must be an number");
                        }
                        try {
                            toAdd = Double.valueOf(args[2]);
                        }
                        catch (final NumberFormatException e3) {
                            sender.sendMessage("The value must be an number!");
                            return false;
                        }
                        if (args[0].equalsIgnoreCase("add")) {
                            OldValue += toAdd;
                        }
                        else {
                            OldValue -= toAdd;
                            if (OldValue < 0.0) {
                                OldValue = 0.0;
                            }
                        }
                        if (OldValue % 1.0 == 0.0) {
                            this.plugin.othersdb.set("variables." + args[1], (Object)OldValue.longValue());
                        }
                        else {
                            this.plugin.othersdb.set("variables." + args[1], (Object)OldValue);
                        }
                        try {
                            this.plugin.othersdb.save(this.plugin.othersFile);
                        }
                        catch (final IOException e4) {
                            e4.printStackTrace();
                        }
                        sender.sendMessage("§aVariable §b" + args[1] + "§a updated");
                        sender.sendMessage("§aNew value for " + args[1] + " : §b" + OldValue);
                    }
                    else {
                        sender.sendMessage("§eNot enough arguments!");
                        sender.sendMessage("§aTry with : §b/mycmd-variables add <var_name> 1");
                        sender.sendMessage("§aOr §b/mycmd-variables remove <var_name> 1");
                    }
                }
            }
            else {
                sender.sendMessage("§e*> Create global placeholder to be used in a command*");
                sender.sendMessage("| §b/mycmd-variables §3create §b<§3name§b> §d(Create a new variable)");
                sender.sendMessage("| §b/mycmd-variables §3set §b<§3name§b> <§3value§b>  §d(Edit a variable)");
                sender.sendMessage("| §b/mycmd-variables §b<§3add§b/§3remove§b> <§3name§b> <§3value§b>  §d(+/- operation)");
                sender.sendMessage("| §b/mycmd-variables §3delete §b<§3name§b> §d(Delete variable)");
                sender.sendMessage("| §b/mycmd-variables §3check §b<§3name§b>  §d(Check the content of a var.)");
                sender.sendMessage("| §b/mycmd-variables §3list  §d(Show all created variables)");
                sender.sendMessage("| §eUse the dot '.' in the variable name for create a section in the config file.");
            }
        }
        return false;
    }
}
