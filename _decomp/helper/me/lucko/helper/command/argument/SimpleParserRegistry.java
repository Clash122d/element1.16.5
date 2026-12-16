// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.command.argument;

import java.util.concurrent.CopyOnWriteArrayList;
import java.util.Collections;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.Objects;
import java.util.Optional;
import javax.annotation.Nonnull;
import java.util.concurrent.ConcurrentHashMap;
import java.util.List;
import com.google.common.reflect.TypeToken;
import java.util.Map;

public class SimpleParserRegistry implements ArgumentParserRegistry
{
    private final Map<TypeToken<?>, List<ArgumentParser<?>>> parsers;
    
    public SimpleParserRegistry() {
        this.parsers = new ConcurrentHashMap<TypeToken<?>, List<ArgumentParser<?>>>();
    }
    
    @Nonnull
    @Override
    public <T> Optional<ArgumentParser<T>> find(@Nonnull final TypeToken<T> type) {
        Objects.requireNonNull(type, "type");
        final List<ArgumentParser<?>> parsers = this.parsers.get(type);
        if (parsers == null || parsers.isEmpty()) {
            return Optional.empty();
        }
        return (Optional<ArgumentParser<T>>)Optional.of(parsers.get(0));
    }
    
    @Nonnull
    @Override
    public <T> Collection<ArgumentParser<T>> findAll(@Nonnull final TypeToken<T> type) {
        Objects.requireNonNull(type, "type");
        final List<ArgumentParser<?>> parsers = this.parsers.get(type);
        if (parsers == null || parsers.isEmpty()) {
            return (Collection<ArgumentParser<T>>)ImmutableList.of();
        }
        return (Collection<ArgumentParser<T>>)Collections.unmodifiableList((List<?>)parsers);
    }
    
    @Override
    public <T> void register(@Nonnull final TypeToken<T> type, @Nonnull final ArgumentParser<T> parser) {
        Objects.requireNonNull(type, "type");
        Objects.requireNonNull(parser, "parser");
        final List<ArgumentParser<?>> list = this.parsers.computeIfAbsent((com.google.common.reflect.TypeToken<?>)type, t -> new CopyOnWriteArrayList());
        if (!list.contains(parser)) {
            list.add(parser);
        }
    }
}
