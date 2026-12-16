// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import java.util.Collection;
import org.bukkit.event.player.PlayerCommandSendEvent;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.List;
import java.util.HashMap;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.Listener;

public class CommandSuggestionListener implements Listener
{
    static Main plugin;
    static Logger log;
    static HashMap<String, List<String>> Group_list;
    static boolean IS_WHITELIST;
    static boolean REMOVE_COLONS_IN_BLACKLIST_MODE;
    
    static {
        CommandSuggestionListener.log = Logger.getLogger("Minecraft");
        CommandSuggestionListener.Group_list = new HashMap<String, List<String>>();
        CommandSuggestionListener.IS_WHITELIST = true;
        CommandSuggestionListener.REMOVE_COLONS_IN_BLACKLIST_MODE = true;
    }
    
    public CommandSuggestionListener(final Main plugin) {
        CommandSuggestionListener.plugin = plugin;
    }
    
    public static void TabFilterPrepare() {
        CommandSuggestionListener.Group_list.clear();
        if (CommandSuggestionListener.plugin.antitab_database.isSet("COMMAND_LIST")) {
            final String[] GroupsList = CommandSuggestionListener.plugin.antitab_database.getConfigurationSection("COMMAND_LIST").getKeys(false).toArray(new String[0]);
            int groupn = 0;
            String[] array;
            for (int length = (array = GroupsList).length, i = 0; i < length; ++i) {
                final String group = array[i];
                final List<String> white_or_black_commands = new ArrayList<String>();
                for (String commandtoblock : CommandSuggestionListener.plugin.antitab_database.getStringList("COMMAND_LIST." + group)) {
                    if (commandtoblock.startsWith("/")) {
                        commandtoblock = commandtoblock.replaceFirst("/", "");
                    }
                    white_or_black_commands.add(commandtoblock);
                }
                CommandSuggestionListener.Group_list.put(group, white_or_black_commands);
                ++groupn;
            }
            final String mode = CommandSuggestionListener.plugin.antitab_database.getString("MODE");
            if (mode.equalsIgnoreCase("BLACKLIST")) {
                CommandSuggestionListener.IS_WHITELIST = false;
            }
            if (CommandSuggestionListener.plugin.antitab_database.isSet("REMOVE_COLONS_IF_BLACKLIST_MODE")) {
                CommandSuggestionListener.REMOVE_COLONS_IN_BLACKLIST_MODE = CommandSuggestionListener.plugin.antitab_database.getBoolean("REMOVE_COLONS_IF_BLACKLIST_MODE");
            }
            if (CommandSuggestionListener.IS_WHITELIST) {
                CommandSuggestionListener.log.info("| TabSuggestion Blocker Enabled. WHITELIST MODE - " + groupn + " Groups loaded");
            }
            else {
                CommandSuggestionListener.log.info("| TabSuggestion Blocker Enabled. BLACKLIST MODE - " + groupn + " Groups loaded");
            }
        }
        else {
            CommandSuggestionListener.log.info("| TabSuggestion Blocker can't find the COMMAND_LIST. Check your config file.");
        }
    }
    
    @EventHandler
    public void onCommandSuggestionSend(final PlayerCommandSendEvent event) {
        final Player player = event.getPlayer();
        if (CommandSuggestionListener.plugin.checkPermissions(player, "mycommand.antitab.admin")) {
            return;
        }
        if (CommandSuggestionListener.IS_WHITELIST) {
            event.getCommands().clear();
            for (final String group : CommandSuggestionListener.Group_list.keySet()) {
                if (group.equalsIgnoreCase("default")) {
                    event.getCommands().addAll(CommandSuggestionListener.Group_list.get("default"));
                }
                else {
                    if (!CommandSuggestionListener.plugin.checkPermissions(player, "mycommand.antitab." + group.toLowerCase())) {
                        continue;
                    }
                    event.getCommands().addAll(CommandSuggestionListener.Group_list.get(group));
                }
            }
        }
        else {
            if (CommandSuggestionListener.REMOVE_COLONS_IN_BLACKLIST_MODE) {
                event.getCommands().removeIf(command -> command.contains(":"));
            }
            for (final String group : CommandSuggestionListener.Group_list.keySet()) {
                if (group.equalsIgnoreCase("default")) {
                    event.getCommands().removeAll(CommandSuggestionListener.Group_list.get("default"));
                }
                else {
                    if (!CommandSuggestionListener.plugin.checkPermissions(player, "mycommand.antitab." + group.toLowerCase())) {
                        continue;
                    }
                    event.getCommands().removeAll(CommandSuggestionListener.Group_list.get(group));
                }
            }
        }
    }
}
