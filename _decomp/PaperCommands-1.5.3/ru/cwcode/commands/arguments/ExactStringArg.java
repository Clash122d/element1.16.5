// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.commands.arguments;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import ru.cwcode.commands.api.Sender;
import ru.cwcode.commands.Argument;

public class ExactStringArg extends Argument
{
    final String exactString;
    
    public ExactStringArg(final String exactString) {
        this.exactString = exactString;
    }
    
    public String getExactString() {
        return this.exactString;
    }
    
    @Override
    public boolean valid(final String raw) {
        return this.exactString.equalsIgnoreCase(raw);
    }
    
    @Override
    public List<String> completions(final Sender sender) {
        return Collections.singletonList(this.exactString);
    }
    
    @Override
    public String argumentName() {
        return this.exactString;
    }
}
