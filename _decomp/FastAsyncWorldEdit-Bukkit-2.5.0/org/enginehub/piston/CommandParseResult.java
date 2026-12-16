// 
// Decompiled by Procyon v0.6.0
// 

package org.enginehub.piston;

import com.google.common.collect.Lists;
import java.util.List;
import com.google.common.collect.Iterables;
import com.google.common.collect.ImmutableList;

public interface CommandParseResult
{
    ImmutableList<Command> getExecutionPath();
    
    default Command getPrimaryCommand() {
        return (Command)Iterables.getLast((Iterable)this.getExecutionPath());
    }
    
    ImmutableList<ArgBinding> getBoundArguments();
    
    default List<String> getOriginalArguments() {
        return Lists.transform((List)this.getBoundArguments(), ArgBinding::getInput);
    }
    
    CommandParameters getParameters();
}
