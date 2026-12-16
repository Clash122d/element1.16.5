// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.commands;

import java.util.List;
import java.util.Iterator;
import it.emmerrei.mycommand.execute.DispatchCommands;
import it.emmerrei.mycommand.execute.CheckExecutionMode;
import it.emmerrei.mycommand.utilities.enums.CommandExecutionMode;
import org.bukkit.Bukkit;
import it.emmerrei.mycommand.utilities.enums.ExecuteForType;
import it.emmerrei.mycommand.listener.PreprocessEvent;
import it.emmerrei.mycommand.listener.ConsoleListener;
import java.util.ArrayList;
import it.emmerrei.mycommand.MyCommand;
import it.emmerrei.mycommand.LoadCommands;
import org.bukkit.entity.Player;
import org.bukkit.command.Command;
import org.bukkit.command.CommandSender;
import java.util.logging.Logger;
import it.emmerrei.mycommand.Main;
import org.bukkit.command.CommandExecutor;

public class CmdCustomCommands implements CommandExecutor
{
    Main plugin;
    Logger log;
    
    public CmdCustomCommands(final Main plugin) {
        this.log = Logger.getLogger("Minecraft");
        this.plugin = plugin;
    }
    
    public boolean onCommand(final CommandSender sender, final Command command, final String label, final String[] args) {
        Player playersender = null;
        if (sender instanceof Player) {
            playersender = (Player)sender;
        }
        for (final MyCommand MyCmdCommand : LoadCommands.Plugin_Commands) {
            if (MyCmdCommand.getCommand() == null) {
                this.log.info("[Mycmd] The command " + command.getName() + " returns null. Fix it.");
            }
            else {
                int lunghezza = 0;
                String PlayerTypedCommand = "/" + command.getName().split(" ")[0];
                for (int x = 1; x < MyCmdCommand.getCommand().split(" ").length; ++x) {
                    if (command.getName().split(" ").length > x) {
                        PlayerTypedCommand = String.valueOf(PlayerTypedCommand) + " " + command.getName().split(" ")[x];
                        ++lunghezza;
                    }
                }
                if (!PlayerTypedCommand.equalsIgnoreCase(MyCmdCommand.getCommand())) {
                    continue;
                }
                String arguments = "";
                for (int i = 0; i < args.length; ++i) {
                    arguments = String.valueOf(arguments) + " " + args[i];
                }
                if (MyCmdCommand.get_when_to_disable_list().contains(String.valueOf(PlayerTypedCommand) + arguments)) {
                    return false;
                }
                if (MyCmdCommand.getExtraFieldsString().containsKey("disable_on_length")) {
                    int length = 10;
                    try {
                        length = Integer.valueOf(MyCmdCommand.getExtraFieldsString().get("disable_on_length"));
                        if (length < (String.valueOf(PlayerTypedCommand) + arguments).split(" ").length) {
                            return false;
                        }
                    }
                    catch (final NumberFormatException e) {
                        this.log.info("[MyCmd] disable_on_length must be a number. ID: " + MyCmdCommand.getName());
                    }
                }
                if (playersender == null) {
                    final String[] test = new String[1 + args.length];
                    test[0] = command.getName();
                    int index = 1;
                    for (final String s : args) {
                        test[index] = s;
                        ++index;
                    }
                    final List<String> new_runcmd = new ArrayList<String>();
                    for (final String toadd : MyCmdCommand.getCommandsToRun()) {
                        new_runcmd.add(toadd);
                    }
                    ConsoleListener.ExecuteCommandFromConsole(MyCmdCommand, sender, test, command.getName(), lunghezza, new_runcmd, false);
                    return true;
                }
                if (!Main.FIX_FOR_OLD_VERSION_AT_SELECTORS && Main.DEBUG_USE_AT_SELECTORS_PLACEHOLDERS) {
                    arguments = PreprocessEvent.selectorAPIhandle(sender, arguments);
                }
                final ArrayList<Player> ExecuteForPlayers = new ArrayList<Player>();
                if (MyCmdCommand.getExecuteFor() != ExecuteForType.SENDER) {
                    if (MyCmdCommand.getExecuteFor().equals(ExecuteForType.ONLINE_PLAYERS)) {
                        for (final Player p : Bukkit.getOnlinePlayers()) {
                            ExecuteForPlayers.add(p);
                        }
                    }
                    else if (MyCmdCommand.getExecuteFor().equals(ExecuteForType.WORLD_PLAYERS)) {
                        for (final Player p : playersender.getWorld().getPlayers()) {
                            ExecuteForPlayers.add(p);
                        }
                    }
                }
                else {
                    ExecuteForPlayers.add(playersender);
                }
                if (!MyCmdCommand.getExecuteMode().equals(CommandExecutionMode.NORMAL) && !CheckExecutionMode.Check(MyCmdCommand, playersender)) {
                    return false;
                }
                for (final Player player : ExecuteForPlayers) {
                    if (!CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                        CheckExecutionMode.isRunningAnCommand.add(player.getName());
                    }
                    DispatchCommands.ExecuteMyCommandCommands(player, MyCmdCommand, PlayerTypedCommand, arguments, lunghezza);
                    if (CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                        CheckExecutionMode.isRunningAnCommand.remove(player.getName());
                    }
                }
            }
        }
        return true;
    }
}
