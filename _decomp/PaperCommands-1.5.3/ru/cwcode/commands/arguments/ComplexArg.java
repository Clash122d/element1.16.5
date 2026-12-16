// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments;

import java.util.Collection;
import ru.cwcode.commands.api.Sender;
import java.util.List;
import ru.cwcode.commands.Argument;

public class ComplexArg extends Argument
{
    List<Argument> args;
    
    public ComplexArg(final Argument... args) {
        this.args = List.of(args);
    }
    
    public List<Argument> getArgs() {
        return this.args;
    }
    
    @Override
    public boolean valid(final String raw) {
        return false;
    }
    
    @Override
    public Collection<String> completions(final Sender sender) {
        return null;
    }
    
    @Override
    public String argumentName() {
        return null;
    }
}
