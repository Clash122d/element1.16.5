// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command.argument;

import javax.annotation.Nonnull;
import me.lucko.helper.command.CommandInterruptException;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Function;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public interface ArgumentParser<T>
{
    default <T> ArgumentParser<T> of(final Function<String, Optional<T>> parseFunction) {
        Objects.requireNonNull(parseFunction);
        return parseFunction::apply;
    }
    
    default <T> ArgumentParser<T> of(final Function<String, Optional<T>> parseFunction, final Function<String, CommandInterruptException> generateExceptionFunction) {
        return new ArgumentParser<T>() {
            @Override
            public Optional<T> parse(@Nonnull final String t) {
                return parseFunction.apply(t);
            }
            
            @Override
            public CommandInterruptException generateException(@Nonnull final String s) {
                return generateExceptionFunction.apply(s);
            }
        };
    }
    
    Optional<T> parse(@Nonnull final String p0);
    
    default CommandInterruptException generateException(@Nonnull final String s) {
        return new CommandInterruptException("&cUnable to parse argument: " + s);
    }
    
    default CommandInterruptException generateException(final int missingArgumentIndex) {
        return new CommandInterruptException("&cArgument at index " + missingArgumentIndex + " is missing.");
    }
    
    @Nonnull
    default T parseOrFail(@Nonnull final String s) throws CommandInterruptException {
        final Optional<T> ret = this.parse(s);
        if (!ret.isPresent()) {
            throw this.generateException(s);
        }
        return ret.get();
    }
    
    @Nonnull
    default Optional<T> parse(@Nonnull final Argument argument) {
        return argument.value().flatMap((Function<? super String, ? extends Optional<? extends T>>)this::parse);
    }
    
    @Nonnull
    default T parseOrFail(@Nonnull final Argument argument) throws CommandInterruptException {
        final Optional<String> value = argument.value();
        if (!value.isPresent()) {
            throw this.generateException(argument.index());
        }
        return this.parseOrFail(value.get());
    }
    
    @Nonnull
    default ArgumentParser<T> thenTry(@Nonnull final ArgumentParser<T> other) {
        final ArgumentParser<T> first = this;
        return t -> {
            final Optional<T> ret = first.parse(t);
            return ret.isPresent() ? ret : other.parse(t);
        };
    }
}
