// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import java.util.Collections;
import org.by1337.blib.command.CommandSyntaxError;
import java.util.List;
import java.util.function.Supplier;
import org.bukkit.command.CommandSender;

public class ArgumentIfHasPerm<T extends CommandSender> extends Argument<T>
{
    private final Argument<T> argument;
    private final String permission;
    
    public ArgumentIfHasPerm(final String name, final Argument<T> argument, final String permission) {
        super(name);
        this.argument = argument;
        this.permission = permission;
    }
    
    public ArgumentIfHasPerm(final String name, final Supplier<List<String>> exx, final Argument<T> argument, final String permission) {
        super(name, exx);
        this.argument = argument;
        this.permission = permission;
    }
    
    @Override
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        if (sender.hasPermission(this.permission)) {
            return this.argument.process(sender, str);
        }
        return null;
    }
    
    @Override
    public List<String> tabCompleter(final T sender, final String str) throws CommandSyntaxError {
        if (sender.hasPermission(this.permission)) {
            return this.argument.tabCompleter(sender, str);
        }
        return Collections.emptyList();
    }
    
    @Override
    public boolean allowAsync() {
        return true;
    }
}
