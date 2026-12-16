// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.commands.arguments;

import org.black_ixx.playerpoints.libs.rosegarden.command.framework.Argument;
import java.util.Arrays;
import java.util.List;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import java.util.function.Function;
import org.black_ixx.playerpoints.libs.rosegarden.command.argument.StringArgumentHandler;

public class StringSuggestingArgumentHandler extends StringArgumentHandler
{
    private final Function<CommandContext, List<String>> suggestionsFunction;
    
    public StringSuggestingArgumentHandler(final String... suggestions) {
        this(context -> Arrays.asList(suggestions));
    }
    
    public StringSuggestingArgumentHandler(final Function<CommandContext, List<String>> suggestionsFunction) {
        this.suggestionsFunction = suggestionsFunction;
    }
    
    @Override
    public List<String> suggest(final CommandContext context, final Argument argument, final String[] args) {
        return this.suggestionsFunction.apply(context);
    }
}
