// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.commands.admin;

import java.util.HashMap;
import java.util.Collection;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Arrays;
import de.Keyle.MyPet.api.player.Permissions;
import org.bukkit.entity.Player;
import org.bukkit.command.CommandSender;
import de.Keyle.MyPet.commands.admin.npc.CommandOptionShop;
import de.Keyle.MyPet.commands.admin.npc.CommandOptionWallet;
import de.Keyle.MyPet.api.commands.CommandOption;
import java.util.Map;
import java.util.List;
import de.Keyle.MyPet.api.commands.CommandOptionTabCompleter;

public class CommandOptionNpc implements CommandOptionTabCompleter
{
    private static List<String> optionsList;
    public static final Map<String, CommandOption> COMMAND_OPTIONS;
    
    public CommandOptionNpc() {
        CommandOptionNpc.COMMAND_OPTIONS.put("wallet", new CommandOptionWallet());
        CommandOptionNpc.COMMAND_OPTIONS.put("shop", new CommandOptionShop());
    }
    
    @Override
    public boolean onCommandOption(final CommandSender sender, final String[] args) {
        if (sender instanceof Player && !Permissions.has((Player)sender, "MyPet.admin", false)) {
            return true;
        }
        if (args.length < 1) {
            return false;
        }
        final String[] parameter = Arrays.copyOfRange(args, 1, args.length);
        final CommandOption option = CommandOptionNpc.COMMAND_OPTIONS.get(args[0].toLowerCase());
        return option != null && option.onCommandOption(sender, parameter);
    }
    
    @Override
    public List<String> onTabComplete(final CommandSender commandSender, final String[] strings) {
        if (commandSender instanceof Player && !Permissions.has((Player)commandSender, "MyPet.admin", false)) {
            return Collections.emptyList();
        }
        if (strings.length == 2) {
            if (CommandOptionNpc.optionsList.size() != CommandOptionNpc.COMMAND_OPTIONS.keySet().size()) {
                Collections.sort(CommandOptionNpc.optionsList = new ArrayList<String>(CommandOptionNpc.COMMAND_OPTIONS.keySet()));
            }
            return CommandOptionNpc.optionsList;
        }
        if (strings.length >= 2) {
            final CommandOption co = CommandOptionNpc.COMMAND_OPTIONS.get(strings[1].toLowerCase());
            if (co != null && co instanceof CommandOptionTabCompleter) {
                return ((CommandOptionTabCompleter)co).onTabComplete(commandSender, strings);
            }
        }
        return Collections.emptyList();
    }
    
    static {
        CommandOptionNpc.optionsList = new ArrayList<String>();
        COMMAND_OPTIONS = new HashMap<String, CommandOption>();
    }
}
