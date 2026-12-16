// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import org.bukkit.event.EventPriority;
import it.emmerrei.mycommand.execute.DispatchCommands;
import it.emmerrei.mycommand.utilities.enums.CommandExecutionMode;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.utilities.enums.ExecuteForType;
import it.emmerrei.mycommand.execute.CheckCommandPermissions;
import it.emmerrei.mycommand.utilities.enums.CommandsType;
import java.util.ArrayList;
import it.emmerrei.mycommand.MyCommand;
import it.emmerrei.mycommand.LoadCommands;
import org.bukkit.event.player.AsyncPlayerChatEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.plugin.Plugin;
import java.util.Iterator;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.execute.CheckExecutionMode;
import java.util.List;
import org.bukkit.entity.Player;
import java.util.HashMap;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.Listener;

public class ChatListener implements Listener
{
    static Main plugin;
    static Logger log;
    public static HashMap<Player, String> Players_inside_live_command;
    
    static {
        ChatListener.log = Logger.getLogger("Minecraft");
        ChatListener.Players_inside_live_command = new HashMap<Player, String>();
    }
    
    public ChatListener(final Main plugin) {
        ChatListener.plugin = plugin;
    }
    
    public static void ExecuteASync(final Player player, final List<String> commands, final String eventMessage) {
        Main.instance.getServer().getScheduler().scheduleSyncDelayedTask((Plugin)Main.instance, (Runnable)new Runnable() {
            @Override
            public void run() {
                try {
                    if (!CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                        CheckExecutionMode.isRunningAnCommand.add(player.getName());
                    }
                    for (String cmd : commands) {
                        cmd = ReplaceVariables.Replace(player, cmd, eventMessage, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                        if (cmd.startsWith("$RUN_CONSOLE$")) {
                            cmd = cmd.replace("$RUN_CONSOLE$", "");
                            if (cmd.startsWith("/")) {
                                cmd = cmd.replaceFirst("/", "");
                            }
                            Main.instance.RunCommandsAsConsoleSender(cmd);
                        }
                        else {
                            player.chat(cmd);
                        }
                    }
                    if (CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                        CheckExecutionMode.isRunningAnCommand.remove(player.getName());
                    }
                }
                catch (final Exception e) {
                    ChatListener.log.severe(e.toString());
                }
            }
        }, 4L);
    }
    
    @EventHandler
    public void onPlayerQuit(final PlayerQuitEvent event) {
        if (ChatListener.Players_inside_live_command.containsKey(event.getPlayer())) {
            ChatListener.Players_inside_live_command.remove(event.getPlayer());
        }
    }
    
    @EventHandler(priority = EventPriority.HIGH)
    public void onAsyncPlayerChatEvent(final AsyncPlayerChatEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (ChatListener.Players_inside_live_command.containsKey(event.getPlayer())) {
            final String cmd_name = ChatListener.Players_inside_live_command.get(event.getPlayer());
            MyCommand command = null;
            for (final MyCommand cmd : LoadCommands.Plugin_Commands) {
                if (cmd.getName().equalsIgnoreCase(cmd_name)) {
                    command = cmd;
                }
            }
            if (command == null) {
                event.getPlayer().sendMessage("§cCan't find the source command.");
                ChatListener.Players_inside_live_command.remove(event.getPlayer());
                return;
            }
            String escape_custom_parameter = "quit";
            if (command.getExtraFieldsString().containsKey("escape-parameter")) {
                escape_custom_parameter = command.getExtraFieldsString().get("escape-parameter");
            }
            if (event.getMessage().equalsIgnoreCase("exit") || event.getMessage().equalsIgnoreCase("close") || event.getMessage().equalsIgnoreCase(escape_custom_parameter)) {
                ChatListener.Players_inside_live_command.remove(event.getPlayer());
                String exit_message = "§bBye!";
                if (command.getExtraFieldsString().containsKey("exit-message")) {
                    exit_message = command.getExtraFieldsString().get("exit-message");
                    exit_message = ReplaceVariables.Replace(event.getPlayer(), exit_message, event.getMessage(), ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                }
                event.getPlayer().sendMessage(exit_message);
            }
            else {
                String answer = "";
                if (command.getExtraFieldsString().containsKey("answer")) {
                    answer = command.getExtraFieldsString().get("answer");
                }
                if (event.getMessage().equalsIgnoreCase(answer) || answer.equalsIgnoreCase("*")) {
                    if (command.getCommandsToRun().size() > 0) {
                        if (command.getExtraFieldsString().containsKey("success-message")) {
                            String successmessage = command.getExtraFieldsString().get("success-message");
                            successmessage = ReplaceVariables.Replace(event.getPlayer(), successmessage, event.getMessage(), ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                            event.getPlayer().sendMessage(successmessage);
                        }
                        ExecuteASync(event.getPlayer(), command.getCommandsToRun(), event.getMessage());
                    }
                    else {
                        event.getPlayer().sendMessage("§aCorrect");
                    }
                    ChatListener.Players_inside_live_command.remove(event.getPlayer());
                }
                else {
                    String incorrect_answer = "§cIncorrect answer. Type §4close §cto quit this prompt";
                    if (command.getExtraFieldsString().containsKey("incorrect-answer")) {
                        incorrect_answer = command.getExtraFieldsString().get("incorrect-answer");
                        incorrect_answer = ReplaceVariables.Replace(event.getPlayer(), incorrect_answer, event.getMessage(), ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                    }
                    event.getPlayer().sendMessage(incorrect_answer);
                    for (String s : command.getText()) {
                        s = ReplaceVariables.Replace(event.getPlayer(), s, event.getMessage(), ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                        event.getPlayer().sendMessage(s);
                    }
                }
            }
            event.setCancelled(true);
        }
        else {
            final Player player = event.getPlayer();
            String TypedMessage = event.getMessage().split(" ")[0];
            int lunghezza = 0;
            if (TypedMessage.split(" ")[0].startsWith("/")) {
                return;
            }
            if (!Main.COMMANDS_NAME.containsKey(TypedMessage.toLowerCase())) {
                return;
            }
            final ArrayList<String> AllTheCommandWhoStartWithTheSamePiece = new ArrayList<String>();
            for (final String s2 : Main.COMMANDS_NAME.keySet()) {
                if (s2.split(" ")[0].equals(TypedMessage.toLowerCase())) {
                    AllTheCommandWhoStartWithTheSamePiece.add(s2);
                }
            }
            final ArrayList<String> AllTheCommandWhoStartWithTheSamePieceLenghtOrder = new ArrayList<String>();
            int LongerCommandFound = 0;
            for (final String s3 : AllTheCommandWhoStartWithTheSamePiece) {
                if (s3.split(" ").length > LongerCommandFound) {
                    LongerCommandFound = s3.split(" ").length;
                }
            }
            while (LongerCommandFound > 0) {
                for (final String s3 : AllTheCommandWhoStartWithTheSamePiece) {
                    if (s3.split(" ").length >= LongerCommandFound && !AllTheCommandWhoStartWithTheSamePieceLenghtOrder.contains(s3)) {
                        AllTheCommandWhoStartWithTheSamePieceLenghtOrder.add(s3);
                    }
                }
                --LongerCommandFound;
            }
            for (final MyCommand command2 : LoadCommands.Plugin_Commands) {
                if (command2.getCommand() == null) {
                    ChatListener.log.info("[Mycmd] The /command of " + command2.getName() + " retured null. Fix it.");
                }
                else {
                    lunghezza = 0;
                    TypedMessage = event.getMessage().split(" ")[0];
                    for (int x = 1; x < command2.getCommand().split(" ").length; ++x) {
                        if (event.getMessage().split(" ").length > x) {
                            TypedMessage = String.valueOf(TypedMessage) + " " + event.getMessage().split(" ")[x];
                            ++lunghezza;
                        }
                    }
                    if (!TypedMessage.toLowerCase().equalsIgnoreCase(command2.getCommand().toLowerCase())) {
                        continue;
                    }
                    boolean command_match = true;
                    if (AllTheCommandWhoStartWithTheSamePieceLenghtOrder.size() > 1) {
                        String toCheck = event.getMessage().split(" ")[0];
                        for (final String s4 : AllTheCommandWhoStartWithTheSamePieceLenghtOrder) {
                            command_match = false;
                            for (int c = 1; c < s4.split(" ").length; ++c) {
                                if (event.getMessage().split(" ").length > c) {
                                    toCheck = String.valueOf(toCheck) + " " + event.getMessage().split(" ")[c];
                                }
                            }
                            if (s4.equalsIgnoreCase(toCheck)) {
                                command_match = (Main.COMMANDS_NAME.containsKey(toCheck.toLowerCase()) && Main.COMMANDS_NAME.get(toCheck.toLowerCase()).equalsIgnoreCase(command2.getName()));
                                break;
                            }
                            command_match = false;
                            toCheck = event.getMessage().split(" ")[0];
                        }
                    }
                    if (!command_match) {
                        continue;
                    }
                    if (command2.get_when_to_disable_list().contains(event.getMessage())) {
                        return;
                    }
                    if (command2.getExtraFieldsString().containsKey("disable_on_length")) {
                        int length = 10;
                        try {
                            length = Integer.valueOf(command2.getExtraFieldsString().get("disable_on_length"));
                            if (length < event.getMessage().split(" ").length) {
                                return;
                            }
                        }
                        catch (final NumberFormatException e) {
                            ChatListener.log.info("[MyCmd] disable_on_length must be a number. ID: " + command2.getName());
                        }
                    }
                    if (Main.DEBUG_CONSOLE) {
                        ChatListener.log.info(String.valueOf(player.getName()) + " issued mycmd (" + command2.getName() + ") chat command " + event.getMessage());
                    }
                    if (command2.getTypes().contains(CommandsType.ADD_PERMISSION)) {
                        if (!CheckCommandPermissions.Check(player, command2)) {
                            event.setCancelled(true);
                        }
                    }
                    else {
                        final ArrayList<Player> ExecuteForPlayers = new ArrayList<Player>();
                        if (command2.getExecuteFor() != ExecuteForType.SENDER) {
                            if (command2.getExecuteFor().equals(ExecuteForType.ONLINE_PLAYERS)) {
                                for (final Player p : Bukkit.getOnlinePlayers()) {
                                    ExecuteForPlayers.add(p);
                                }
                            }
                            else if (command2.getExecuteFor().equals(ExecuteForType.WORLD_PLAYERS)) {
                                for (final Player p : player.getWorld().getPlayers()) {
                                    ExecuteForPlayers.add(p);
                                }
                            }
                        }
                        else {
                            ExecuteForPlayers.add(player);
                        }
                        if (!command2.getExecuteMode().equals(CommandExecutionMode.NORMAL) && !CheckExecutionMode.Check(command2, player)) {
                            event.setCancelled(true);
                            return;
                        }
                        for (final Player p : ExecuteForPlayers) {
                            if (!CheckExecutionMode.isRunningAnCommand.contains(p.getName())) {
                                CheckExecutionMode.isRunningAnCommand.add(p.getName());
                            }
                            final String FinalTypedCommand = TypedMessage;
                            final int l = lunghezza;
                            Main.instance.getServer().getScheduler().runTask((Plugin)Main.instance, (Runnable)new Runnable() {
                                @Override
                                public void run() {
                                    try {
                                        DispatchCommands.ExecuteMyCommandCommands(p, command2, FinalTypedCommand, event.getMessage(), l);
                                    }
                                    catch (final Exception e) {
                                        ChatListener.log.severe(e.toString());
                                    }
                                }
                            });
                            if (CheckExecutionMode.isRunningAnCommand.contains(p.getName())) {
                                CheckExecutionMode.isRunningAnCommand.remove(p.getName());
                            }
                        }
                        if (!command2.hasOverlay()) {
                            event.setCancelled(true);
                        }
                    }
                }
            }
        }
    }
}
