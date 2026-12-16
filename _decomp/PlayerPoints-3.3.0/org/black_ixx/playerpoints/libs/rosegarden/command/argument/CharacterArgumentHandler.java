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

public class CharacterArgumentHandler extends ArgumentHandler<Character>
{
    protected CharacterArgumentHandler() {
        super(Character.class);
    }
    
    @Override
    public Character handle(final CommandContext context, final Argument argument, final InputIterator inputIterator) throws HandledArgumentException {
        final String input = inputIterator.next();
        if (input.length() != 1) {
            throw new HandledArgumentException("argument-handler-character", StringPlaceholders.of("input", input));
        }
        return input.charAt(0);
    }
    
    @Override
    public List<String> suggest(final CommandContext context, final Argument argument, final String[] args) {
        return Collections.singletonList(argument.parameter());
    }
}
