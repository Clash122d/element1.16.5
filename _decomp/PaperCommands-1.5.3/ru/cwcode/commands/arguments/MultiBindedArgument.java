// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments;

import java.util.List;
import java.util.Collection;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.commands.Argument;

public abstract class MultiBindedArgument extends Argument
{
    int[] binds;
    
    @Override
    public boolean valid(final String raw) {
        return true;
    }
    
    @Override
    public Collection<String> completions(final Sender sender) {
        return null;
    }
    
    public MultiBindedArgument bind(final int... binds) {
        this.binds = binds;
        return this;
    }
    
    @Override
    public boolean valid(final Sender sender, final String raw, final List<String> arguments) {
        final String[] offsetValues = new String[this.binds.length];
        for (int i = 0; i < this.binds.length; ++i) {
            offsetValues[i] = arguments.get(this.binds[i]);
        }
        return this.valid(raw, offsetValues);
    }
    
    @Override
    public Collection<String> completions(final Sender sender, final List<String> written) {
        final String[] offsetValues = new String[this.binds.length];
        for (int i = 0; i < this.binds.length; ++i) {
            offsetValues[i] = written.get(this.binds[i]);
        }
        return this.completions(sender, offsetValues);
    }
    
    public abstract boolean valid(final String p0, final String[] p1);
    
    public abstract Collection<String> completions(final Sender p0, final String[] p1);
}
