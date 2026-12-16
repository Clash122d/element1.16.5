// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.bauction.command.argument;

import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.bauction.Main;
import java.util.List;
import org.by1337.blib.command.argument.ArgumentIntegerAllowedMath;
import org.by1337.blib.command.argument.ArgumentInteger;
import org.bukkit.command.CommandSender;
import org.by1337.blib.command.argument.Argument;

public class ArgumentFullOrCount extends Argument<CommandSender>
{
    private final ArgumentInteger<CommandSender> argumentInteger;
    
    public ArgumentFullOrCount(final String name) {
        super(name);
        this.argumentInteger = (ArgumentInteger<CommandSender>)new ArgumentIntegerAllowedMath("amount", 1, 64);
    }
    
    public List<String> tabCompleter(final CommandSender sender, final String str) throws CommandSyntaxError {
        if (Main.getCfg().isAllowBuyCount()) {
            if (str.isEmpty()) {
                return List.of("full", "64");
            }
            if (str.startsWith("f")) {
                return List.of("full");
            }
        }
        else if (str.isEmpty()) {
            return List.of("64");
        }
        return this.argumentInteger.tabCompleter((Object)sender, str);
    }
    
    public Object process(final CommandSender sender, final String s) throws CommandSyntaxError {
        if (Main.getCfg().isAllowBuyCount() && s.startsWith("f")) {
            return "full";
        }
        return this.argumentInteger.process((Object)sender, s);
    }
}
