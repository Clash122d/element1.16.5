// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument;

import java.util.Objects;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import java.util.function.Function;
import com.mojang.brigadier.arguments.ArgumentType;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

public interface BrigadierMappingBuilder<K extends ArgumentParser<?, ?>, S>
{
    BrigadierMappingBuilder<K, S> toConstant(final ArgumentType<?> constant);
    
    BrigadierMappingBuilder<K, S> to(final Function<K, ? extends ArgumentType<?>> mapper);
    
    BrigadierMappingBuilder<K, S> nativeSuggestions();
    
    BrigadierMappingBuilder<K, S> cloudSuggestions();
    
    default BrigadierMappingBuilder<K, S> suggestedByConstant(final SuggestionProvider<S> provider) {
        Objects.requireNonNull(provider, "provider");
        return this.suggestedBy((argument, useCloud) -> provider);
    }
    
    BrigadierMappingBuilder<K, S> suggestedBy(final SuggestionProviderSupplier<K, S> provider);
    
    BrigadierMapping<?, K, S> build();
    
    @FunctionalInterface
    public interface SuggestionProviderSupplier<K extends ArgumentParser<?, ?>, S>
    {
        SuggestionProvider<? super S> provide(final K argument, final SuggestionProvider<S> useCloud);
    }
}
