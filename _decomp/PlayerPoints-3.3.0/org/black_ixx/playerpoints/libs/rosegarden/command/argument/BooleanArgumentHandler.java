// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.argument;

import java.util.Arrays;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.InputIterator;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.Argument;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;

public class BooleanArgumentHandler extends ArgumentHandler<Boolean>
{
    protected BooleanArgumentHandler() {
        super(Boolean.class);
    }
    
    @Override
    public Boolean handle(final CommandContext context, final Argument argument, final InputIterator inputIterator) throws HandledArgumentException {
        final String input = inputIterator.next();
        final String lowerCase = input.toLowerCase();
        switch (lowerCase) {
            case "true": {
                return true;
            }
            case "false": {
                return false;
            }
            default: {
                throw new HandledArgumentException("argument-handler-boolean", StringPlaceholders.of("input", input));
            }
        }
    }
    
    @Override
    public List<String> suggest(final CommandContext context, final Argument argument, final String[] args) {
        return Arrays.asList("true", "false");
    }
}
