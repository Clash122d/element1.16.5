// 
// Decompiled by Procyon v0.6.0
// 

package org.black_ixx.playerpoints.libs.rosegarden.command.argument;

import java.util.function.Function;
import java.util.List;
import java.util.Optional;
import org.black_ixx.playerpoints.libs.rosegarden.utils.StringPlaceholders;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.InputIterator;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.Argument;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.CommandContext;
import org.black_ixx.playerpoints.libs.rosegarden.command.framework.ArgumentHandler;

public class EnumArgumentHandler<T extends Enum<T>> extends ArgumentHandler<T>
{
    protected EnumArgumentHandler(final Class<T> handledEnumClass) {
        super(handledEnumClass);
    }
    
    @Override
    public T handle(final CommandContext context, final Argument argument, final InputIterator inputIterator) throws HandledArgumentException {
        final String input = inputIterator.next();
        final T[] enumConstants = this.getHandledType().getEnumConstants();
        final Optional<T> value = Stream.of(enumConstants).filter(x -> x.name().equalsIgnoreCase(input)).findFirst();
        if (!value.isPresent()) {
            final StringPlaceholders placeholders = StringPlaceholders.of("enum", this.getHandledType().getSimpleName(), "input", input, "types", Stream.of(enumConstants).map(x -> x.name().toLowerCase()).collect((Collector<? super Object, ?, String>)Collectors.joining(", ")));
            String messageKey;
            if (enumConstants.length <= 10) {
                messageKey = "argument-handler-enum-list";
            }
            else {
                messageKey = "argument-handler-enum";
            }
            throw new HandledArgumentException(messageKey, placeholders);
        }
        return value.get();
    }
    
    @Override
    public List<String> suggest(final CommandContext context, final Argument argument, final String[] args) {
        return Stream.of((T[])this.getHandledType().getEnumConstants()).map((Function<? super T, ?>)Enum::name).map((Function<? super Object, ?>)String::toLowerCase).collect((Collector<? super Object, ?, List<String>>)Collectors.toList());
    }
}
