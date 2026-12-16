// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands;

import java.util.HashMap;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;
import org.bukkit.entity.Player;
import java.util.Arrays;
import org.bukkit.ChatColor;
import de.Keyle.MyPet.api.util.locale.Translation;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.Collections;
import java.util.Collection;
import java.util.ArrayList;
import de.Keyle.MyPet.commands.settings.CommandSettingsPetLivingSound;
import de.Keyle.MyPet.commands.settings.CommandSettingHealthbar;
import de.Keyle.MyPet.api.commands.CommandOption;
import java.util.Map;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandTabCompleter;

public class CommandSettings implements CommandTabCompleter
{
    private static List<String> optionsList;
    private static Map<String, CommandOption> commandOptions;
    
    public CommandSettings() {
        CommandSettings.commandOptions.put("healthbar", new CommandSettingHealthbar());
        CommandSettings.commandOptions.put("idle-volume", new CommandSettingsPetLivingSound());
        if (CommandSettings.optionsList.size() != CommandSettings.commandOptions.keySet().size()) {
            Collections.sort(CommandSettings.optionsList = new ArrayList<String>(CommandSettings.commandOptions.keySet()));
        }
    }
    
    public boolean onCommand(final CommandSender sender, final org.bukkit.command.Command command, final String label, final String[] args) {
        if (args.length < 1) {
            sender.sendMessage(Translation.getString("Message.Command.Help.MissingParameter", sender));
            sender.sendMessage(" -> " + ChatColor.DARK_AQUA + String.join(ChatColor.RESET + ", " + ChatColor.DARK_AQUA, CommandSettings.commandOptions.keySet()));
            return false;
        }
        final String[] parameter = Arrays.copyOfRange(args, 1, args.length);
        final CommandOption option = CommandSettings.commandOptions.get(args[0].toLowerCase());
        return option != null && option.onCommandOption(sender, parameter);
    }
    
    public List<String> onTabComplete(final CommandSender sender, final org.bukkit.command.Command command, final String s, final String[] strings) {
        if (sender instanceof Player) {
            if (strings.length == 1) {
                return this.filterTabCompletionResults(CommandSettings.optionsList, strings[0]);
            }
            if (strings.length >= 1) {
                final CommandOption co = CommandSettings.commandOptions.get(strings[0]);
                if (co != null && co instanceof CommandOptionTabCompleter) {
                    return ((CommandOptionTabCompleter)co).onTabComplete(sender, strings);
                }
            }
        }
        return Collections.emptyList();
    }
    
    static {
        CommandSettings.optionsList = new ArrayList<String>();
        CommandSettings.commandOptions = new HashMap<String, CommandOption>();
    }
}
