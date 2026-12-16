// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import java.util.List;
import com.google.common.base.Joiner;
import org.bukkit.entity.Entity;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import it.emmerrei.mycommand.execute.DispatchCommands;
import it.emmerrei.mycommand.execute.CheckExecutionMode;
import it.emmerrei.mycommand.utilities.enums.CommandExecutionMode;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.utilities.enums.ExecuteForType;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.execute.CheckCommandCost;
import it.emmerrei.mycommand.execute.CheckCommandPermissions;
import it.emmerrei.mycommand.utilities.enums.CommandsType;
import org.bukkit.command.CommandSender;
import it.emmerrei.mycommand.MyCommand;
import it.emmerrei.mycommand.LoadCommands;
import java.util.ArrayList;
import org.bukkit.event.player.PlayerCommandPreprocessEvent;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.Listener;

public class PreprocessEvent implements Listener
{
    static Main plugin;
    static Logger log;
    
    static {
        PreprocessEvent.log = Logger.getLogger("Minecraft");
    }
    
    public PreprocessEvent(final Main plugin) {
        PreprocessEvent.plugin = plugin;
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onPlayerCommandPreprocess(final PlayerCommandPreprocessEvent event) {
        if (event.isCancelled()) {
            return;
        }
        final Player playersender = event.getPlayer();
        String PlayerTypedCommand = event.getMessage().split(" ")[0];
        int lunghezza = 0;
        if (!Main.COMMANDS_NAME.containsKey(PlayerTypedCommand.toLowerCase())) {
            return;
        }
        final ArrayList<String> AllTheCommandWhoStartWithTheSamePiece = new ArrayList<String>();
        for (final String s : Main.COMMANDS_NAME.keySet()) {
            if (s.split(" ")[0].equals(PlayerTypedCommand.toLowerCase())) {
                AllTheCommandWhoStartWithTheSamePiece.add(s);
            }
        }
        final ArrayList<String> AllTheCommandWhoStartWithTheSamePieceLenghtOrder = new ArrayList<String>();
        int LongerCommandFound = 0;
        for (final String s2 : AllTheCommandWhoStartWithTheSamePiece) {
            if (s2.split(" ").length > LongerCommandFound) {
                LongerCommandFound = s2.split(" ").length;
            }
        }
        while (LongerCommandFound > 0) {
            for (final String s2 : AllTheCommandWhoStartWithTheSamePiece) {
                if (s2.split(" ").length >= LongerCommandFound && !AllTheCommandWhoStartWithTheSamePieceLenghtOrder.contains(s2)) {
                    AllTheCommandWhoStartWithTheSamePieceLenghtOrder.add(s2);
                }
            }
            --LongerCommandFound;
        }
        for (final MyCommand command : LoadCommands.Plugin_Commands) {
            if (command.getCommand() == null) {
                PreprocessEvent.log.info("[Mycmd] The /command of " + command.getName() + " returned null. Fix it.");
            }
            else {
                lunghezza = 0;
                PlayerTypedCommand = event.getMessage().split(" ")[0];
                for (int x = 1; x < command.getCommand().split(" ").length; ++x) {
                    if (event.getMessage().split(" ").length > x) {
                        PlayerTypedCommand = String.valueOf(PlayerTypedCommand) + " " + event.getMessage().split(" ")[x];
                        ++lunghezza;
                    }
                }
                if (!PlayerTypedCommand.toLowerCase().equalsIgnoreCase(command.getCommand().toLowerCase())) {
                    continue;
                }
                boolean command_match = true;
                if (AllTheCommandWhoStartWithTheSamePieceLenghtOrder.size() > 1) {
                    String toCheck = event.getMessage().split(" ")[0];
                    for (final String s3 : AllTheCommandWhoStartWithTheSamePieceLenghtOrder) {
                        command_match = false;
                        for (int c = 1; c < s3.split(" ").length; ++c) {
                            if (event.getMessage().split(" ").length > c) {
                                toCheck = String.valueOf(toCheck) + " " + event.getMessage().split(" ")[c];
                            }
                        }
                        if (s3.equalsIgnoreCase(toCheck)) {
                            command_match = (Main.COMMANDS_NAME.containsKey(toCheck.toLowerCase()) && Main.COMMANDS_NAME.get(toCheck.toLowerCase()).equalsIgnoreCase(command.getName()));
                            break;
                        }
                        command_match = false;
                        toCheck = event.getMessage().split(" ")[0];
                    }
                }
                if (!command_match) {
                    continue;
                }
                if (command.isRegistered()) {
                    return;
                }
                if (command.get_when_to_disable_list().contains(event.getMessage())) {
                    return;
                }
                if (command.getExtraFieldsString().containsKey("disable_on_length")) {
                    int length = 10;
                    try {
                        length = Integer.valueOf(command.getExtraFieldsString().get("disable_on_length"));
                        if (length < event.getMessage().split(" ").length) {
                            return;
                        }
                    }
                    catch (final NumberFormatException e) {
                        PreprocessEvent.log.info("[MyCmd] disable_on_length must be a number. ID: " + command.getName());
                    }
                }
                if (!Main.FIX_FOR_OLD_VERSION_AT_SELECTORS && Main.DEBUG_USE_AT_SELECTORS_PLACEHOLDERS) {
                    event.setMessage(selectorAPIhandle((CommandSender)event.getPlayer(), event.getMessage()));
                }
                if (Main.DEBUG_CONSOLE) {
                    PreprocessEvent.log.info(String.valueOf(playersender.getName()) + " issued mycmd (" + command.getName() + ") command " + event.getMessage());
                }
                if (command.getTypes().contains(CommandsType.ADD_PERMISSION)) {
                    if (!CheckCommandPermissions.Check(playersender, command)) {
                        event.setCancelled(true);
                    }
                }
                else if (command.getTypes().contains(CommandsType.ADD_COST)) {
                    if (command.getItemCost() != null && !CheckCommandCost.CheckItemCost(command, playersender)) {
                        event.setCancelled(true);
                        return;
                    }
                    if (Main.USE_VAULT && Main.instance.economy != null && !CheckCommandCost.CheckCost(command, playersender)) {
                        event.setCancelled(true);
                    }
                }
                else {
                    final ArrayList<Player> ExecuteForPlayers = new ArrayList<Player>();
                    if (command.getExecuteFor() != ExecuteForType.SENDER) {
                        if (command.getExecuteFor().equals(ExecuteForType.ONLINE_PLAYERS)) {
                            for (final Player p : Bukkit.getOnlinePlayers()) {
                                ExecuteForPlayers.add(p);
                            }
                        }
                        else if (command.getExecuteFor().equals(ExecuteForType.WORLD_PLAYERS)) {
                            for (final Player p : playersender.getWorld().getPlayers()) {
                                ExecuteForPlayers.add(p);
                            }
                        }
                    }
                    else {
                        ExecuteForPlayers.add(playersender);
                    }
                    if (!command.getExecuteMode().equals(CommandExecutionMode.NORMAL) && !CheckExecutionMode.Check(command, playersender)) {
                        event.setCancelled(true);
                        return;
                    }
                    for (final Player player : ExecuteForPlayers) {
                        if (!CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                            CheckExecutionMode.isRunningAnCommand.add(player.getName());
                        }
                        DispatchCommands.ExecuteMyCommandCommands(player, command, PlayerTypedCommand, event.getMessage(), lunghezza);
                        if (CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                            CheckExecutionMode.isRunningAnCommand.remove(player.getName());
                        }
                    }
                    if (!command.hasOverlay()) {
                        event.setCancelled(true);
                    }
                }
            }
        }
    }
    
    public static String selectorAPIhandle(final CommandSender sender, final String command) {
        final String[] args = command.split(" ");
        for (int i = 0; i < args.length; ++i) {
            final String arg = args[i];
            if (arg.startsWith("@")) {
                try {
                    final List<Entity> selected = Bukkit.getServer().selectEntities(sender, arg);
                    if (selected.size() == 1) {
                        final Entity entity = selected.iterator().next();
                        args[i] = ((entity instanceof Player) ? entity.getName() : entity.getUniqueId().toString());
                    }
                }
                catch (final IllegalArgumentException ex) {}
            }
        }
        return Joiner.on(' ').join((Object[])args);
    }
}
