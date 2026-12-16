// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.HashMap;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Arrays;
import de.Keyle.MyPet.api.util.locale.Translation;
import de.Keyle.MyPet.api.player.Permissions;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.commands.admin.CommandOptionTest;
import de.Keyle.MyPet.api.MyPetVersion;
import de.Keyle.MyPet.commands.admin.CommandOptionInfo;
import de.Keyle.MyPet.commands.admin.CommandOptionUpdate;
import de.Keyle.MyPet.commands.admin.CommandOptionSwitch;
import de.Keyle.MyPet.commands.admin.CommandOptionTicket;
import de.Keyle.MyPet.commands.admin.CommandOptionCleanup;
import de.Keyle.MyPet.commands.admin.CommandOptionRemove;
import de.Keyle.MyPet.commands.admin.CommandOptionClone;
import de.Keyle.MyPet.commands.admin.CommandOptionCreate;
import de.Keyle.MyPet.commands.admin.CommandOptionSkilltree;
import de.Keyle.MyPet.commands.admin.CommandOptionReload;
import de.Keyle.MyPet.commands.admin.CommandOptionRespawn;
import de.Keyle.MyPet.commands.admin.CommandOptionExpRate;
import de.Keyle.MyPet.commands.admin.CommandOptionExp;
import de.Keyle.MyPet.commands.admin.CommandOptionName;
import de.Keyle.MyPet.api.commands.CommandOption;
import java.util.Map;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandAdmin implements CommandTabCompleter
{
    private static List<String> optionsList;
    public static final Map<String, CommandOption> COMMAND_OPTIONS;
    
    public CommandAdmin() {
        CommandAdmin.COMMAND_OPTIONS.clear();
        CommandAdmin.COMMAND_OPTIONS.put("name", new CommandOptionName());
        CommandAdmin.COMMAND_OPTIONS.put("exp", new CommandOptionExp());
        CommandAdmin.COMMAND_OPTIONS.put("exp-rate", new CommandOptionExpRate());
        CommandAdmin.COMMAND_OPTIONS.put("respawn", new CommandOptionRespawn());
        CommandAdmin.COMMAND_OPTIONS.put("reload", new CommandOptionReload());
        CommandAdmin.COMMAND_OPTIONS.put("skilltree", new CommandOptionSkilltree());
        CommandAdmin.COMMAND_OPTIONS.put("create", new CommandOptionCreate());
        CommandAdmin.COMMAND_OPTIONS.put("clone", new CommandOptionClone());
        CommandAdmin.COMMAND_OPTIONS.put("remove", new CommandOptionRemove());
        CommandAdmin.COMMAND_OPTIONS.put("cleanup", new CommandOptionCleanup());
        CommandAdmin.COMMAND_OPTIONS.put("ticket", new CommandOptionTicket());
        CommandAdmin.COMMAND_OPTIONS.put("switch", new CommandOptionSwitch());
        CommandAdmin.COMMAND_OPTIONS.put("update", new CommandOptionUpdate());
        CommandAdmin.COMMAND_OPTIONS.put("info", new CommandOptionInfo());
        if (MyPetVersion.getBuild().equals("9999")) {
            CommandAdmin.COMMAND_OPTIONS.put("test", new CommandOptionTest());
        }
        CommandAdmin.COMMAND_OPTIONS.put("build", (sender, parameter) -> {
            sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] MyPet-" + MyPetVersion.getVersion() + "-b#" + MyPetVersion.getBuild());
            return true;
        });
    }
    
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        if (sender instanceof Player && !Permissions.has((Player)sender, "MyPet.admin", false)) {
            sender.sendMessage(Translation.getString("Message.No.Allowed", sender));
            return true;
        }
        if (args.length < 1) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + String.join(ChatColor.RESET + ", " + ChatColor.DARK_AQUA, CommandAdmin.COMMAND_OPTIONS.keySet()));
            return false;
        }
        final String[] parameter = Arrays.copyOfRange(args, 1, args.length);
        final CommandOption option = CommandAdmin.COMMAND_OPTIONS.get(args[0].toLowerCase());
        if (option != null) {
            return option.onCommandOption(sender, parameter);
        }
        sender.sendMessage("[" + ChatColor.AQUA + "MyPet" + ChatColor.RESET + "] \"" + ChatColor.ITALIC + args[0].toLowerCase() + ChatColor.RESET + "\" is not a valid option!");
        return false;
    }
    
    public List<String> onTabComplete(final CommandSender commandSender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        if (commandSender instanceof Player && !Permissions.has((Player)commandSender, "MyPet.admin", false)) {
            return Collections.emptyList();
        }
        if (strings.length == 1) {
            if (CommandAdmin.optionsList.size() != CommandAdmin.COMMAND_OPTIONS.keySet().size()) {
                Collections.sort(CommandAdmin.optionsList = new ArrayList<String>(CommandAdmin.COMMAND_OPTIONS.keySet()));
            }
            return this.filterTabCompletionResults(CommandAdmin.optionsList, strings[0]);
        }
        if (strings.length >= 1) {
            final CommandOption co = CommandAdmin.COMMAND_OPTIONS.get(strings[0]);
            if (co != null && co instanceof CommandOptionTabCompleter) {
                return ((CommandOptionTabCompleter)co).onTabComplete(commandSender, strings);
            }
        }
        return Collections.emptyList();
    }
    
    static {
        CommandAdmin.optionsList = new ArrayList<String>();
        COMMAND_OPTIONS = new HashMap<String, CommandOption>();
    }
}
