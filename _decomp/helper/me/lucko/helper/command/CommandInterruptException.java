// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command;

import me.lucko.helper.text.Text;
import org.bukkit.command.CommandSender;
import java.util.function.Consumer;

public class CommandInterruptException extends Exception
{
    private final Consumer<CommandSender> action;
    
    public static void makeAssertion(final boolean condition, final String failMsg) throws CommandInterruptException {
        if (!condition) {
            throw new CommandInterruptException(failMsg);
        }
    }
    
    public CommandInterruptException(final Consumer<CommandSender> action) {
        this.action = action;
    }
    
    public CommandInterruptException(final String message) {
        this.action = (cs -> cs.sendMessage(Text.colorize(message)));
    }
    
    public Consumer<CommandSender> getAction() {
        return this.action;
    }
}
