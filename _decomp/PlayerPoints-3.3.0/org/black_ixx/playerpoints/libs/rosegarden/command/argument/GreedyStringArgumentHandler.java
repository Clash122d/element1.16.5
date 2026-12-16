// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.argument;

import java.util.Collections;
import java.util.List;
import java.util.ArrayList;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.InputIterator;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.Argument;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;

public class GreedyStringArgumentHandler extends ArgumentHandler<String>
{
    protected GreedyStringArgumentHandler() {
        super(String.class);
    }
    
    @Override
    public String handle(final CommandContext context, final Argument argument, final InputIterator inputIterator) throws HandledArgumentException {
        final List<String> inputs = new ArrayList<String>();
        while (inputIterator.hasNext()) {
            inputs.add(inputIterator.next());
        }
        final String combined = String.join(" ", inputs);
        if (combined.isEmpty()) {
            throw new HandledArgumentException("argument-handler-string");
        }
        return combined;
    }
    
    @Override
    public List<String> suggest(final CommandContext context, final Argument argument, final String[] args) {
        return Collections.singletonList(argument.parameter());
    }
}
