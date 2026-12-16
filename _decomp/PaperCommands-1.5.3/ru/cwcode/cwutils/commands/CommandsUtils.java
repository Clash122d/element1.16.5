// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.commands;

import java.util.Optional;
import java.util.Iterator;
import java.util.Collection;

public class CommandsUtils
{
    public static boolean containsCommand(final Collection<String> commands, final String message) {
        for (String command : commands) {
            if (message.startsWith(command) || message.startsWith("/" + command)) {
                return true;
            }
            final String[] cmd = message.split(":", 2);
            if (cmd.length > 1 && (cmd[1].startsWith(command) || (command.startsWith("/") && cmd[1].startsWith(command.substring(1))))) {
                return true;
            }
        }
        return false;
    }
    
    public static Optional<String> getCommand(final Collection<String> commands, final String message) {
        for (String command : commands) {
            if (message.startsWith(command) || message.startsWith("/" + command)) {
                return Optional.of(command);
            }
            final String[] cmd = message.split(":", 2);
            if (cmd.length > 1 && (cmd[1].startsWith(command) || (command.startsWith("/") && cmd[1].startsWith(command.substring(1))))) {
                return Optional.of(command);
            }
        }
        return Optional.empty();
    }
}
