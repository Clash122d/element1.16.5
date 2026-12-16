// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.argument;

import java.util.Collections;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.InputIterator;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.Argument;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;

public class ShortArgumentHandler extends ArgumentHandler<Short>
{
    protected ShortArgumentHandler() {
        super(Short.class);
    }
    
    @Override
    public Short handle(final CommandContext context, final Argument argument, final InputIterator inputIterator) throws HandledArgumentException {
        final String input = inputIterator.next();
        try {
            return Short.parseShort(input);
        }
        catch (final Exception e) {
            throw new HandledArgumentException("argument-handler-short", StringPlaceholders.of("input", input));
        }
    }
    
    @Override
    public List<String> suggest(final CommandContext context, final Argument argument, final String[] args) {
        return Collections.singletonList(argument.parameter());
    }
}
