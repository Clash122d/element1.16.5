// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.execute.types;

import it.emmerrei.mycommand.Main;
import it.emmerrei.mycommand.listener.ConsoleListener;
import org.bukkit.command.CommandSender;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.MyCommand;
import java.util.logging.Logger;

public class AliasType
{
    static Logger log;
    
    static {
        AliasType.log = Logger.getLogger("Minecraft");
    }
    
    public static void ExecuteAliasForPlayer(final MyCommand command, final Player player, final String EventGetMessage, final int lunghezza) {
        if (command.getAlias() != null) {
            try {
                String alias = command.getAlias();
                if ((command.getAlias().contains("$arg") && EventGetMessage.split(" ").length <= 1 + lunghezza) || (command.getAlias().contains("$multiargs") && EventGetMessage.split(" ").length <= 1 + lunghezza)) {
                    if (command.getErrorMessage() != null) {
                        final String error = ReplaceVariables.Replace(player, command.getErrorMessage(), EventGetMessage, ReplaceVariables.ReplaceExceptions.NORMAL_MODE, lunghezza, true);
                        player.sendMessage(error);
                    }
                    else {
                        player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.COMMAND_ARGS_LINE1 + " " + EventGetMessage);
                    }
                }
                else if (command.getAlias().contains("$arg") || command.getAlias().contains("$multiargs")) {
                    alias = ReplaceVariables.Replace(player, alias, EventGetMessage, ReplaceVariables.ReplaceExceptions.NO_COLORCODE, lunghezza, true);
                    player.chat(alias);
                }
                else {
                    final String toExecute = String.valueOf(alias) + EventGetMessage.replaceFirst(EventGetMessage.split(" ")[0], "");
                    alias = ReplaceVariables.Replace(player, alias, EventGetMessage, ReplaceVariables.ReplaceExceptions.NO_COLORCODE, lunghezza, true);
                    player.chat(toExecute);
                }
            }
            catch (final Exception e) {
                AliasType.log.info("[Mycmd] An error occurred on command " + command.getName());
            }
        }
    }
    
    public static void ExecuteAliasForConsole(final MyCommand command, final CommandSender sender, final String[] args, final String argumentstyped, final int lunghezza) {
        if (command.getAlias() != null) {
            try {
                String alias = command.getAlias();
                if ((command.getAlias().contains("$arg") && args.length <= 1 + lunghezza) || (command.getAlias().contains("$multiargs") && args.length <= 1 + lunghezza)) {
                    if (command.getErrorMessage() != null) {
                        final String error = ConsoleListener.ReplaceVariablesForConsole(command.getErrorMessage(), argumentstyped, lunghezza, ReplaceVariables.ReplaceExceptions.NORMAL_MODE);
                        sender.sendMessage(error);
                    }
                    else {
                        sender.sendMessage(String.valueOf(Language.CHAT_PREFIX) + Language.COMMAND_ARGS_LINE1 + " " + args);
                    }
                }
                else if (command.getAlias().contains("$arg") || command.getAlias().contains("$multiargs")) {
                    alias = ConsoleListener.ReplaceVariablesForConsole(alias, argumentstyped, lunghezza, ReplaceVariables.ReplaceExceptions.NORMAL_MODE);
                    alias = alias.replaceFirst("/", "");
                    Main.instance.RunCommandsAsConsoleSender(alias);
                }
                else {
                    String toExecute = String.valueOf(alias) + " " + argumentstyped;
                    alias = ConsoleListener.ReplaceVariablesForConsole(alias, argumentstyped, lunghezza, ReplaceVariables.ReplaceExceptions.NORMAL_MODE);
                    toExecute = toExecute.replaceFirst("/", "");
                    Main.instance.RunCommandsAsConsoleSender(toExecute);
                }
            }
            catch (final Exception e) {
                AliasType.log.info("[Mycmd] An error occurred on command " + command.getName());
            }
        }
    }
}
