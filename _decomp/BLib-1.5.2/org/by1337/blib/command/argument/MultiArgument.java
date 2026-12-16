// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.command.argument;

import org.slf4j.LoggerFactory;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import org.by1337.blib.command.CommandSyntaxError;
import org.by1337.blib.command.CommandException;
import org.by1337.blib.command.StringReader;
import org.slf4j.Logger;

public class MultiArgument<T> extends Argument<T>
{
    private static final Logger LOGGER;
    private final Argument<T>[] arguments;
    
    public MultiArgument(final String name, final Argument<T>... arguments) {
        super(name);
        this.arguments = arguments;
        for (final Argument<T> argument : arguments) {
            if (!argument.name.equals(name)) {
                MultiArgument.LOGGER.warn("Argument {} has a name {} different from MultiArgument {}", new Object[] { argument, argument.name, name });
            }
        }
    }
    
    @Override
    public void process(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap) throws CommandSyntaxError {
        final int start = reader.getCursor();
        for (final Argument<T> argument : this.arguments) {
            try {
                if (argument.checkRequires(sender)) {
                    argument.process(sender, reader, argumentMap);
                    return;
                }
            }
            catch (final CommandException ignore) {
                reader.setCursor(start);
            }
        }
    }
    
    @Override
    public void tabCompleter(final T sender, final StringReader reader, final ArgumentMap<String, Object> argumentMap, final SuggestionsBuilder builder) throws CommandSyntaxError {
        final int start = reader.getCursor();
        for (final Argument<T> argument : this.arguments) {
            try {
                if (argument.checkRequires(sender)) {
                    final SuggestionsBuilder builder2 = builder.createOffset(builder.getStart());
                    argument.tabCompleter(sender, reader, argumentMap, builder2);
                    builder.add(builder2);
                    return;
                }
            }
            catch (final CommandException ex) {}
        }
        reader.setCursor(start);
    }
    
    static {
        LOGGER = LoggerFactory.getLogger("BLib#MultiArgument");
    }
}
