// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments.basic;

import java.util.Collection;
import java.util.function.Predicate;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import java.util.function.Function;
import ru.cwcode.commands.Argument;

@Deprecated
public class DynamicArg extends Argument
{
    final Function<Sender, List<String>> dynamicArgument;
    final Predicate<String> predicate;
    private final String name;
    
    public DynamicArg(final String name, final Function<Sender, List<String>> dynamicArgument, final Predicate<String> predicate) {
        this.dynamicArgument = dynamicArgument;
        this.predicate = predicate;
        this.name = name;
    }
    
    @Override
    public Boolean toBoolean() {
        return Boolean.parseBoolean(this.raw);
    }
    
    @Override
    public boolean valid(final String raw) {
        return this.predicate.test(raw);
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        return this.dynamicArgument.apply(sender);
    }
    
    @Override
    public String argumentName() {
        return this.name;
    }
}
