// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands;

import java.util.Iterator;
import java.util.List;
import org.bukkit.block.Block;
import java.io.IOException;
import java.util.ArrayList;
import org.bukkit.ChatColor;
import org.bukkit.block.Sign;
import java.util.Set;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandExecutor;

public class CmdSignSet implements CommandExecutor
{
    Main plugin;
    static Logger log;
    
    static {
        CmdSignSet.log = Logger.getLogger("Minecraft");
    }
    
    public CmdSignSet(final Main plugin) {
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player player = null;
        if (sender instanceof Player) {
            player = (Player)sender;
        }
        if (command.getName().equalsIgnoreCase("mycmd-signset")) {
            if (!this.plugin.checkPermissions(player, "mycommand.sign.set")) {
                return false;
            }
            sender.sendMessage(this.plugin.MYCMD_HEAD_TITLE);
            if (args.length > 0) {
                if (args[0].equalsIgnoreCase("create")) {
                    if (player == null) {
                        sender.sendMessage("Console cannot run this command.");
                        return false;
                    }
                    if (args.length <= 1) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dTry with §b/mycmd-signset §3<create> <listname>");
                        return false;
                    }
                    final Block block = player.getTargetBlock((Set)null, 300);
                    if (!(block.getState() instanceof Sign)) {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cCan't find the sign on target");
                        return false;
                    }
                    final Sign sign = (Sign)block.getState();
                    if (sign.getLine(0).isEmpty() && sign.getLine(1).isEmpty() && sign.getLine(2).isEmpty() && sign.getLine(3).isEmpty()) {
                        sign.setLine(0, ChatColor.GREEN + Main.SIGN_HEADER);
                        sign.setLine(1, args[1]);
                        sign.update();
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aSuccessfully created with list name §2 " + args[1]);
                        return true;
                    }
                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cThe target sign must be empty");
                    return false;
                }
                else {
                    if (args[0].equalsIgnoreCase("check")) {
                        if (args.length > 1) {
                            if (this.plugin.SignsDBConfig.isSet(args[1])) {
                                final List<String> Commands = this.plugin.SignsDBConfig.getStringList(String.valueOf(args[1]) + ".commands");
                                sender.sendMessage("+ §bShowing all command(s) in " + args[1] + " list");
                                if (Commands.isEmpty()) {
                                    sender.sendMessage("| §cEmpty");
                                    return false;
                                }
                                int i = 1;
                                for (final String s : Commands) {
                                    sender.sendMessage("| §b" + i + " §8:§r " + s);
                                    ++i;
                                }
                            }
                            else {
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found with this name");
                            }
                        }
                        else {
                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dTry with §b/mycmd-signset §3<check> <listname>");
                        }
                        return true;
                    }
                    if (args[0].equalsIgnoreCase("list")) {
                        final String[] AllLists = this.plugin.SignsDBConfig.getConfigurationSection("").getKeys(false).toArray(new String[0]);
                        sender.sendMessage("+ §bShowing all created list(s)");
                        if (AllLists.length == 0) {
                            sender.sendMessage("| §cNo list created");
                            return false;
                        }
                        int i = 1;
                        String[] array;
                        for (int length = (array = AllLists).length, j = 0; j < length; ++j) {
                            final String s = array[j];
                            sender.sendMessage("| §b" + i + " §8:§r " + s);
                            ++i;
                        }
                        return true;
                    }
                    else {
                        if (args[0].equalsIgnoreCase("edit")) {
                            if (args.length > 2) {
                                if (this.plugin.SignsDBConfig.isSet(args[1]) || (!this.plugin.SignsDBConfig.isSet(args[1]) && args[2].equalsIgnoreCase("create"))) {
                                    if (args[2].equalsIgnoreCase("create")) {
                                        final List<String> EmptyList = new ArrayList<String>();
                                        EmptyList.add("");
                                        this.plugin.SignsDBConfig.set(String.valueOf(args[1]) + ".commands", (Object)EmptyList);
                                        try {
                                            this.plugin.SignsDBConfig.save(this.plugin.SignsDBConfigFile);
                                        }
                                        catch (final IOException e) {
                                            e.printStackTrace();
                                        }
                                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aCreated new list with §1" + args[1] + "§a name.");
                                    }
                                    if (args[2].equalsIgnoreCase("add") || args[2].equalsIgnoreCase("remove")) {
                                        if (args.length > 3) {
                                            final List<String> oldlist = this.plugin.SignsDBConfig.getStringList(String.valueOf(args[1]) + ".commands");
                                            String message = args[3];
                                            for (int x = 4; x < args.length; ++x) {
                                                message = String.valueOf(message) + " " + args[x];
                                            }
                                            if (args[2].equalsIgnoreCase("add")) {
                                                oldlist.add(message);
                                            }
                                            else if (args[2].equalsIgnoreCase("remove")) {
                                                oldlist.remove(message);
                                            }
                                            this.plugin.SignsDBConfig.set(String.valueOf(args[1]) + ".commands", (Object)oldlist);
                                            try {
                                                this.plugin.SignsDBConfig.save(this.plugin.SignsDBConfigFile);
                                            }
                                            catch (final IOException e2) {
                                                e2.printStackTrace();
                                            }
                                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aUpdated.");
                                        }
                                        else {
                                            sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dTry with §b/mycmd-signset §3edit " + args[1] + " <add/remove> <value>");
                                        }
                                    }
                                }
                                else {
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cNothing found with this name!");
                                    sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dIf you want create a new list type §b/mycmd-signset §3edit " + args[1] + " create");
                                }
                            }
                            else {
                                sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§dTry with §b/mycmd-signset §3edit <listname> <create/add/remove> <value>");
                            }
                            return false;
                        }
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§cSub-Command not found.Type §d/mycmd-signset §cfor see the help page");
                        return false;
                    }
                }
            }
            else {
                sender.sendMessage("| §b/mycmd-signset §3create <listname> §d§o()");
                sender.sendMessage("| §b/mycmd-signset §3edit <listname> <create/add/remove> <value>");
                sender.sendMessage("| §b/mycmd-signset §3check <listname>");
                sender.sendMessage("| §b/mycmd-signset §3list");
            }
        }
        return false;
    }
}
