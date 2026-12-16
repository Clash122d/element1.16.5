// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute;

import it.emmerrei.mycommand.utilities.ReplaceVariables;
import it.emmerrei.mycommand.listener.EventCommandExecuter;
import it.emmerrei.mycommand.utilities.enums.CommandExecutionMode;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.Main;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.MyCommand;
import java.util.ArrayList;

public class CheckExecutionMode
{
    public static ArrayList<String> isRunningAnCommand;
    public static boolean ConsoleIsExecuting;
    
    static {
        CheckExecutionMode.isRunningAnCommand = new ArrayList<String>();
        CheckExecutionMode.ConsoleIsExecuting = false;
    }
    
    public static boolean Check(final MyCommand command, final Player player) {
        if (command.getExtraFieldsString().containsKey("execute_mode_bypass_node")) {
            final String bypass_permission = command.getExtraFieldsString().get("execute_mode_bypass_node");
            if (Main.instance.checkPermissions(player, bypass_permission)) {
                player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.SKIPPED_EXECUTE_MODE);
                return true;
            }
        }
        if (command.getExecuteMode().equals(CommandExecutionMode.BLOCK_ONLY) && !EventCommandExecuter.RunByBlock.contains(player.getName())) {
            if (command.getErrorMessage() != null) {
                final String CmdError = ReplaceVariables.Replace(player, command.getErrorMessage(), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                player.sendMessage(CmdError);
            }
            else {
                player.sendMessage("§cThis command can be performed only by a block");
            }
            return false;
        }
        if (command.getExecuteMode().equals(CommandExecutionMode.ITEMFRAME_ONLY)) {
            if (!EventCommandExecuter.RunByItemFrame.contains(player.getName())) {
                if (command.getErrorMessage() != null) {
                    final String CmdError = ReplaceVariables.Replace(player, command.getErrorMessage(), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                    player.sendMessage(CmdError);
                }
                else {
                    player.sendMessage("§cThis command can be performed only from a ItemFrame");
                }
                return false;
            }
        }
        else if (command.getExecuteMode().equals(CommandExecutionMode.FROM_ANOTHER_COMMAND)) {
            if (!CheckExecutionMode.isRunningAnCommand.contains(player.getName())) {
                if (command.getErrorMessage() != null) {
                    final String CmdError = ReplaceVariables.Replace(player, command.getErrorMessage(), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                    player.sendMessage(CmdError);
                }
                else {
                    player.sendMessage("§cThis command can be performed only from another command");
                }
                return false;
            }
        }
        else if (command.getExecuteMode().equals(CommandExecutionMode.NPC_ONLY)) {
            if (!EventCommandExecuter.iSThePlayerIsRunningTheCommandFromTheNPC.contains(player.getName())) {
                if (command.getErrorMessage() != null) {
                    final String CmdError = ReplaceVariables.Replace(player, command.getErrorMessage(), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                    player.sendMessage(CmdError);
                }
                else {
                    player.sendMessage("§cThis command can be performed only from a specific NPC");
                }
                return false;
            }
        }
        else if (command.getExecuteMode().equals(CommandExecutionMode.EVENT_ONLY)) {
            if (!EventCommandExecuter.iSThePlayerIsRunningTheCommandFromTheEVENT.contains(player.getName())) {
                if (command.getErrorMessage() != null) {
                    final String CmdError = ReplaceVariables.Replace(player, command.getErrorMessage(), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                    player.sendMessage(CmdError);
                }
                else {
                    player.sendMessage("§cThis command can be triggered only from a specific Event");
                }
                return false;
            }
        }
        else if (command.getExecuteMode().equals(CommandExecutionMode.CONSOLE_ONLY)) {
            if (!CheckExecutionMode.ConsoleIsExecuting) {
                if (command.getErrorMessage() != null) {
                    final String CmdError = ReplaceVariables.Replace(player, command.getErrorMessage(), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                    player.sendMessage(CmdError);
                }
                else {
                    player.sendMessage("§cThis command can be triggered only from the console.");
                }
                return false;
            }
        }
        else if (command.getExecuteMode().equals(CommandExecutionMode.HOLOGRAMS_ONLY) && !EventCommandExecuter.RunByHologram.contains(player.getName())) {
            if (command.getErrorMessage() != null) {
                final String CmdError = ReplaceVariables.Replace(player, command.getErrorMessage(), "", ReplaceVariables.ReplaceExceptions.NORMAL_MODE, 0, true);
                player.sendMessage(CmdError);
            }
            else {
                player.sendMessage("§cThis command can be triggered only from holograms");
            }
            return false;
        }
        return true;
    }
}
