// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command.argument;

import java.util.function.Function;
import me.lucko.helper.Commands;
import com.google.common.reflect.TypeToken;
import me.lucko.helper.command.CommandInterruptException;
import javax.annotation.Nonnull;
import java.util.Optional;

public interface Argument
{
    int index();
    
    @Nonnull
    Optional<String> value();
    
    @Nonnull
    default <T> Optional<T> parse(@Nonnull final ArgumentParser<T> parser) {
        return parser.parse(this);
    }
    
    @Nonnull
    default <T> T parseOrFail(@Nonnull final ArgumentParser<T> parser) throws CommandInterruptException {
        return parser.parseOrFail(this);
    }
    
    @Nonnull
    default <T> Optional<T> parse(@Nonnull final TypeToken<T> type) {
        return Commands.parserRegistry().find(type).flatMap((Function<? super ArgumentParser<T>, ? extends Optional<? extends T>>)this::parse);
    }
    
    @Nonnull
    default <T> T parseOrFail(@Nonnull final TypeToken<T> type) throws CommandInterruptException {
        final ArgumentParser<T> parser = Commands.parserRegistry().find(type).orElse(null);
        if (parser == null) {
            throw new RuntimeException("Unable to find ArgumentParser for " + type);
        }
        return this.parseOrFail(parser);
    }
    
    @Nonnull
    default <T> Optional<T> parse(@Nonnull final Class<T> clazz) {
        return Commands.parserRegistry().find(clazz).flatMap((Function<? super ArgumentParser<T>, ? extends Optional<? extends T>>)this::parse);
    }
    
    @Nonnull
    default <T> T parseOrFail(@Nonnull final Class<T> clazz) throws CommandInterruptException {
        final ArgumentParser<T> parser = Commands.parserRegistry().find(clazz).orElse(null);
        if (parser == null) {
            throw new RuntimeException("Unable to find ArgumentParser for " + clazz);
        }
        return this.parseOrFail(parser);
    }
    
    boolean isPresent();
    
    default void assertPresent() throws CommandInterruptException {
        CommandInterruptException.makeAssertion(this.isPresent(), "&cArgument at index " + this.index() + " is not present.");
    }
}
