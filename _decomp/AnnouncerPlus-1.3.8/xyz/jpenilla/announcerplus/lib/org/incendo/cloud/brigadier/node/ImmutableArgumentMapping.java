// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.node;

import java.util.List;
import java.util.ArrayList;
import java.util.Objects;
import com.mojang.brigadier.suggestion.SuggestionProvider;
import xyz.jpenilla.announcerplus.lib.org.incendo.cloud.brigadier.suggestion.SuggestionsType;
import com.mojang.brigadier.arguments.ArgumentType;
import org.immutables.value.Generated;
import org.apiguardian.api.API;

@API(status = API.Status.STABLE, consumers = { "xyz.jpenilla.announcerplus.lib.org.incendo.cloud.*" })
@Generated(from = "ArgumentMapping", generator = "Immutables")
final class ImmutableArgumentMapping<S> implements ArgumentMapping<S>
{
    private final ArgumentType<?> argumentType;
    private final SuggestionsType suggestionsType;
    private final SuggestionProvider<S> suggestionProvider;
    
    private ImmutableArgumentMapping(final ArgumentType<?> argumentType, final SuggestionsType suggestionsType, final SuggestionProvider<S> suggestionProvider) {
        this.argumentType = Objects.requireNonNull(argumentType, "argumentType");
        this.suggestionsType = Objects.requireNonNull(suggestionsType, "suggestionsType");
        this.suggestionProvider = suggestionProvider;
    }
    
    private ImmutableArgumentMapping(final Builder<S> builder) {
        this.argumentType = ((Builder<Object>)builder).argumentType;
        this.suggestionProvider = (SuggestionProvider<S>)((Builder<Object>)builder).suggestionProvider;
        this.suggestionsType = ((((Builder<Object>)builder).suggestionsType != null) ? ((Builder<Object>)builder).suggestionsType : Objects.requireNonNull(super.suggestionsType(), "suggestionsType"));
    }
    
    private ImmutableArgumentMapping(final ImmutableArgumentMapping<S> original, final ArgumentType<?> argumentType, final SuggestionsType suggestionsType, final SuggestionProvider<S> suggestionProvider) {
        this.argumentType = argumentType;
        this.suggestionsType = suggestionsType;
        this.suggestionProvider = suggestionProvider;
    }
    
    @Override
    public ArgumentType<?> argumentType() {
        return this.argumentType;
    }
    
    @Override
    public SuggestionsType suggestionsType() {
        return this.suggestionsType;
    }
    
    @Override
    public SuggestionProvider<S> suggestionProvider() {
        return this.suggestionProvider;
    }
    
    public final ImmutableArgumentMapping<S> withArgumentType(final ArgumentType<?> value) {
        if (this.argumentType == value) {
            return this;
        }
        final ArgumentType<?> newValue = Objects.requireNonNull(value, "argumentType");
        return new ImmutableArgumentMapping<S>(this, newValue, this.suggestionsType, this.suggestionProvider);
    }
    
    public final ImmutableArgumentMapping<S> withSuggestionsType(final SuggestionsType value) {
        final SuggestionsType newValue = Objects.requireNonNull(value, "suggestionsType");
        if (this.suggestionsType == newValue) {
            return this;
        }
        return new ImmutableArgumentMapping<S>(this, this.argumentType, newValue, this.suggestionProvider);
    }
    
    public final ImmutableArgumentMapping<S> withSuggestionProvider(final SuggestionProvider<S> value) {
        if (this.suggestionProvider == value) {
            return this;
        }
        return new ImmutableArgumentMapping<S>(this, this.argumentType, this.suggestionsType, value);
    }
    
    @Override
    public boolean equals(final Object another) {
        return this == another || (another instanceof ImmutableArgumentMapping && this.equalTo(0, (ImmutableArgumentMapping<?>)another));
    }
    
    private boolean equalTo(final int synthetic, final ImmutableArgumentMapping<?> another) {
        return this.argumentType.equals((Object)another.argumentType) && this.suggestionsType.equals(another.suggestionsType) && Objects.equals(this.suggestionProvider, another.suggestionProvider);
    }
    
    @Override
    public int hashCode() {
        int h = 5381;
        h += (h << 5) + this.argumentType.hashCode();
        h += (h << 5) + this.suggestionsType.hashCode();
        h += (h << 5) + Objects.hashCode(this.suggestionProvider);
        return h;
    }
    
    @Override
    public String toString() {
        return "ArgumentMapping{argumentType=" + this.argumentType + ", suggestionsType=" + this.suggestionsType + ", suggestionProvider=" + this.suggestionProvider + "}";
    }
    
    public static <S> ImmutableArgumentMapping<S> of(final ArgumentType<?> argumentType, final SuggestionsType suggestionsType, final SuggestionProvider<S> suggestionProvider) {
        return new ImmutableArgumentMapping<S>(argumentType, suggestionsType, suggestionProvider);
    }
    
    public static <S> ImmutableArgumentMapping<S> copyOf(final ArgumentMapping<S> instance) {
        if (instance instanceof ImmutableArgumentMapping) {
            return (ImmutableArgumentMapping)instance;
        }
        return builder().from(instance).build();
    }
    
    public static <S> Builder<S> builder() {
        return new Builder<S>();
    }
    
    @Generated(from = "ArgumentMapping", generator = "Immutables")
    static final class Builder<S>
    {
        private static final long INIT_BIT_ARGUMENT_TYPE = 1L;
        private long initBits;
        private ArgumentType<?> argumentType;
        private SuggestionsType suggestionsType;
        private SuggestionProvider<S> suggestionProvider;
        
        private Builder() {
            this.initBits = 1L;
        }
        
        public final Builder<S> from(final ArgumentMapping<S> instance) {
            Objects.requireNonNull(instance, "instance");
            this.argumentType(instance.argumentType());
            this.suggestionsType(instance.suggestionsType());
            final SuggestionProvider<S> suggestionProviderValue = instance.suggestionProvider();
            if (suggestionProviderValue != null) {
                this.suggestionProvider(suggestionProviderValue);
            }
            return this;
        }
        
        public final Builder<S> argumentType(final ArgumentType<?> argumentType) {
            this.argumentType = Objects.requireNonNull(argumentType, "argumentType");
            this.initBits &= 0xFFFFFFFFFFFFFFFEL;
            return this;
        }
        
        public final Builder<S> suggestionsType(final SuggestionsType suggestionsType) {
            this.suggestionsType = Objects.requireNonNull(suggestionsType, "suggestionsType");
            return this;
        }
        
        public final Builder<S> suggestionProvider(final SuggestionProvider<S> suggestionProvider) {
            this.suggestionProvider = suggestionProvider;
            return this;
        }
        
        public ImmutableArgumentMapping<S> build() {
            if (this.initBits != 0L) {
                throw new IllegalStateException(this.formatRequiredAttributesMessage());
            }
            return new ImmutableArgumentMapping<S>(this, null);
        }
        
        private String formatRequiredAttributesMessage() {
            final List<String> attributes = new ArrayList<String>();
            if ((this.initBits & 0x1L) != 0x0L) {
                attributes.add("argumentType");
            }
            return "Cannot build ArgumentMapping, some of required attributes are not set " + attributes;
        }
    }
}
