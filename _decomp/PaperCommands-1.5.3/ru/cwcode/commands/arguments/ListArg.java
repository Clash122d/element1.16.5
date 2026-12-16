// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments;

import java.util.Collection;
import ru.cwcode.commands.api.Sender;
import java.util.Arrays;
import java.util.List;
import ru.cwcode.commands.Argument;

public class ListArg extends Argument
{
    final List<String> acceptableStrings;
    private final String name;
    
    public ListArg(final String name, final List<String> acceptableStrings) {
        this.name = name;
        this.acceptableStrings = acceptableStrings;
    }
    
    public ListArg(final String name, final String... acceptableStrings) {
        this.name = name;
        this.acceptableStrings = Arrays.asList(acceptableStrings);
    }
    
    @Override
    public boolean valid(final String raw) {
        return this.acceptableStrings.contains(raw);
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        return this.acceptableStrings;
    }
    
    @Override
    public String argumentName() {
        return this.name;
    }
}
