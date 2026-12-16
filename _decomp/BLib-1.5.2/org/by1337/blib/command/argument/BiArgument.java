// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import java.util.Collection;
import java.util.ArrayList;
import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.command.CommandException;
import java.util.List;
import java.util.function.Supplier;

public class BiArgument<T> extends Argument<T>
{
    private final Argument<T> first;
    private final Argument<T> second;
    
    public BiArgument(final String name, final Argument<T> first, final Argument<T> second) {
        super(name);
        this.first = first;
        this.second = second;
    }
    
    public BiArgument(final String name, final Supplier<List<String>> exx, final Argument<T> first, final Argument<T> second) {
        super(name, exx);
        this.first = first;
        this.second = second;
    }
    
    @Override
    public Object process(final T sender, final String str) throws CommandSyntaxError {
        try {
            if (this.first.checkRequires(sender)) {
                return this.first.process(sender, str);
            }
        }
        catch (final CommandException ex) {}
        if (this.second.checkRequires(sender)) {
            return this.second.process(sender, str);
        }
        return null;
    }
    
    @Override
    public List<String> tabCompleter(final T sender, final String str) throws CommandSyntaxError {
        final List<String> list = new ArrayList<String>();
        CommandSyntaxError err;
        try {
            if (this.first.checkRequires(sender)) {
                list.addAll(this.first.tabCompleter(sender, str));
            }
            err = null;
        }
        catch (final CommandSyntaxError error) {
            err = error;
        }
        try {
            if (this.second.checkRequires(sender)) {
                list.addAll(this.second.tabCompleter(sender, str));
            }
        }
        catch (final CommandSyntaxError error) {
            if (err != null) {
                throw err;
            }
        }
        return list;
    }
    
    @Override
    public boolean allowAsync() {
        return this.first.allowAsync() && this.second.allowAsync();
    }
}
