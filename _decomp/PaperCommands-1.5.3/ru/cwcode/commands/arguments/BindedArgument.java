// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments;

import java.util.List;
import java.util.Collection;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.commands.Argument;

public abstract class BindedArgument extends Argument
{
    protected int bind;
    
    public BindedArgument() {
        this.bind = 0;
    }
    
    @Override
    public boolean valid(final String raw) {
        return true;
    }
    
    @Override
    public Collection<String> completions(final Sender sender) {
        return null;
    }
    
    public BindedArgument bind(final int bind) {
        this.bind = bind;
        return this;
    }
    
    @Override
    public boolean valid(final Sender sender, final String raw, final List<String> arguments) {
        return this.valid(raw, arguments.get(this.bind));
    }
    
    @Override
    public Collection<String> completions(final Sender sender, final List<String> written) {
        return this.completions(sender, written.get(this.bind));
    }
    
    public abstract boolean valid(final String p0, final String p1);
    
    public abstract Collection<String> completions(final Sender p0, final String p1);
}
