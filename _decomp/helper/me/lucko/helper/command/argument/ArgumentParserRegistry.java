// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command.argument;

import java.util.Collection;
import java.util.Optional;
import javax.annotation.Nonnull;
import com.google.common.reflect.TypeToken;

public interface ArgumentParserRegistry
{
    @Nonnull
     <T> Optional<ArgumentParser<T>> find(@Nonnull final TypeToken<T> p0);
    
    @Nonnull
    default <T> Optional<ArgumentParser<T>> find(@Nonnull final Class<T> clazz) {
        return this.find((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)clazz));
    }
    
    @Nonnull
     <T> Collection<ArgumentParser<T>> findAll(@Nonnull final TypeToken<T> p0);
    
    @Nonnull
    default <T> Collection<ArgumentParser<T>> findAll(@Nonnull final Class<T> clazz) {
        return this.findAll((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)clazz));
    }
    
     <T> void register(@Nonnull final TypeToken<T> p0, @Nonnull final ArgumentParser<T> p1);
    
    default <T> void register(@Nonnull final Class<T> clazz, @Nonnull final ArgumentParser<T> parser) {
        this.register((com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)clazz), parser);
    }
}
