// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.argument;

import java.util.Objects;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import java.util.concurrent.CompletableFuture;
import com.mojang.brigadier.suggestion.SuggestionsBuilder;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.arguments.ArgumentType;
import java.util.function.Function;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import org.apiguardian.api.API;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.parser.ArgumentParser;

@API(status = API.Status.INTERNAL, since = "2.0.0")
public final class BrigadierMapping<C, K extends ArgumentParser<C, ?>, S>
{
    private static final SuggestionProvider<?> DELEGATE_TO_CLOUD;
    private final boolean cloudSuggestions;
    private final BrigadierMappingBuilder.SuggestionProviderSupplier<K, S> suggestionsOverride;
    private final Function<K, ? extends ArgumentType<?>> mapper;
    
    public static <T> SuggestionProvider<T> delegateSuggestions() {
        return (SuggestionProvider<T>)BrigadierMapping.DELEGATE_TO_CLOUD;
    }
    
    public static <C, K extends ArgumentParser<C, ?>, S> BrigadierMappingBuilder<K, S> builder() {
        return new BuilderImpl<Object, K, S>();
    }
    
    BrigadierMapping(final boolean cloudSuggestions, final BrigadierMappingBuilder.SuggestionProviderSupplier<K, S> suggestionsOverride, final Function<K, ? extends ArgumentType<?>> mapper) {
        this.cloudSuggestions = cloudSuggestions;
        this.suggestionsOverride = suggestionsOverride;
        this.mapper = mapper;
    }
    
    public Function<K, ? extends ArgumentType<?>> mapper() {
        return this.mapper;
    }
    
    public BrigadierMapping<C, K, S> withNativeSuggestions(final boolean nativeSuggestions) {
        if (nativeSuggestions && this.cloudSuggestions) {
            return new BrigadierMapping<C, K, S>(false, this.suggestionsOverride, this.mapper);
        }
        if (!nativeSuggestions && !this.cloudSuggestions) {
            return new BrigadierMapping<C, K, S>(true, this.suggestionsOverride, this.mapper);
        }
        return this;
    }
    
    public SuggestionProvider<S> makeSuggestionProvider(final K commandArgument) {
        if (this.cloudSuggestions) {
            return delegateSuggestions();
        }
        return (SuggestionProvider<S>)((this.suggestionsOverride == null) ? null : this.suggestionsOverride.provide(commandArgument, delegateSuggestions()));
    }
    
    static {
        DELEGATE_TO_CLOUD = ((c, b) -> b.buildFuture());
    }
    
    private static final class BuilderImpl<C, K extends ArgumentParser<C, ?>, S> implements BrigadierMappingBuilder<K, S>
    {
        private Function<K, ? extends ArgumentType<?>> mapper;
        private boolean cloudSuggestions;
        private SuggestionProviderSupplier<K, S> suggestionsOverride;
        
        private BuilderImpl() {
            this.cloudSuggestions = false;
        }
        
        @Override
        public BrigadierMappingBuilder<K, S> toConstant(final ArgumentType<?> constant) {
            return (BrigadierMappingBuilder<K, S>)this.to(parser -> constant);
        }
        
        @Override
        public BrigadierMappingBuilder<K, S> to(final Function<K, ? extends ArgumentType<?>> mapper) {
            this.mapper = mapper;
            return this;
        }
        
        @Override
        public BrigadierMappingBuilder<K, S> nativeSuggestions() {
            this.cloudSuggestions = false;
            this.suggestionsOverride = null;
            return this;
        }
        
        @Override
        public BrigadierMappingBuilder<K, S> cloudSuggestions() {
            this.cloudSuggestions = true;
            this.suggestionsOverride = null;
            return this;
        }
        
        @Override
        public BrigadierMappingBuilder<K, S> suggestedByConstant(final SuggestionProvider<S> provider) {
            super.suggestedByConstant(provider);
            this.cloudSuggestions = false;
            return this;
        }
        
        @Override
        public BrigadierMappingBuilder<K, S> suggestedBy(final SuggestionProviderSupplier<K, S> provider) {
            this.suggestionsOverride = Objects.requireNonNull(provider, "provider");
            this.cloudSuggestions = false;
            return this;
        }
        
        @Override
        public BrigadierMapping<C, K, S> build() {
            return new BrigadierMapping<C, K, S>(this.cloudSuggestions, this.suggestionsOverride, this.mapper);
        }
    }
}
