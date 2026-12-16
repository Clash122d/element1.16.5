// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.litecommands.argument.basictype;

import java.util.Optional;
import java.util.function.Consumer;
import java.util.Collection;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.litecommands.suggestion.Suggestion;
import java.util.List;
import ru.elementcraft.commons.__libraries__.litecommands.command.LiteInvocation;
import java.util.function.Function;
import java.util.Objects;
import ru.elementcraft.commons.__libraries__.litecommands.command.InvalidUsage;
import ru.elementcraft.commons.__libraries__.panda_std.Result;
import java.util.function.Supplier;

final class TypeUtils
{
    static final String[] NUMBER_SHORT_SUGGESTION;
    static final String[] NUMBER_SUGGESTION;
    static final String[] DECIMAL_SUGGESTION;
    static final String[] STRING_SUGGESTION;
    static final String[] CHARACTER_SUGGESTION;
    static final String[] BOOLEAN_SUGGESTION;
    
    private TypeUtils() {
    }
    
    static <T> Result<T, InvalidUsage> parse(final Supplier<T> parse) {
        final Class<NumberFormatException> exceptionType = NumberFormatException.class;
        Objects.requireNonNull(parse);
        return Result.supplyThrowing(exceptionType, parse::get).mapErr(error -> InvalidUsage.INSTANCE);
    }
    
    static List<Suggestion> suggestion(final Function<String, ?> parse, final LiteInvocation invocation, final String... suggestions) {
        final List<Suggestion> parsedSuggestions = new ArrayList<Suggestion>(Suggestion.of(suggestions));
        final Optional<Suggestion> filter;
        final Optional<Suggestion> optionalSuggestion = filter = invocation.argument(invocation.arguments().length - 1).filter(argument -> !argument.isEmpty()).map((Function<? super String, ? extends Suggestion>)Suggestion::of).filter(argument -> validate(parse, argument));
        final List<Suggestion> obj = parsedSuggestions;
        Objects.requireNonNull((ArrayList)obj);
        filter.ifPresent(obj::add);
        return parsedSuggestions;
    }
    
    static boolean validate(final Function<String, ?> parse, final Suggestion suggestion) {
        try {
            parse.apply(suggestion.single());
            return true;
        }
        catch (final NumberFormatException ignore) {
            return false;
        }
    }
    
    static {
        NUMBER_SHORT_SUGGESTION = new String[] { "0", "1", "5", "10", "25", "50" };
        NUMBER_SUGGESTION = new String[] { "0", "1", "5", "10", "25", "50", "100", "250", "500" };
        DECIMAL_SUGGESTION = new String[] { "0", "1", "1.5", "10", "10.5", "100", "100.5" };
        STRING_SUGGESTION = new String[0];
        CHARACTER_SUGGESTION = new String[] { "a", "b", "c", "d", "e", "f", "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "r", "s", "t", "u", "w", "x", "y", "z", "0", "1", "2", "3", "4", "5", "6", "7", "8", "9" };
        BOOLEAN_SUGGESTION = new String[] { "true", "false" };
    }
}
