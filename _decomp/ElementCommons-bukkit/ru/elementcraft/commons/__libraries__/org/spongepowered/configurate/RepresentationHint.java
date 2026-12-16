// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate;

import ru.elementcraft.commons.__libraries__.io.leangen.geantyref.TypeToken;
import com.google.auto.value.AutoValue;

@AutoValue
public abstract class RepresentationHint<V>
{
    public static <V> RepresentationHint<V> of(final String identifier, final Class<V> valueType) {
        return builder().identifier(identifier).valueType(valueType).build();
    }
    
    public static <V> RepresentationHint<V> of(final String identifier, final TypeToken<V> valueType) {
        return builder().identifier(identifier).valueType(valueType).build();
    }
    
    public static <V> Builder<V> builder() {
        return new AutoValue_RepresentationHint.Builder<V>();
    }
    
    RepresentationHint() {
    }
    
    public abstract String identifier();
    
    public abstract TypeToken<V> valueType();
    
    public abstract V defaultValue();
    
    public abstract boolean inheritable();
    
    @AutoValue.Builder
    public abstract static class Builder<V>
    {
        Builder() {
            this.inheritable(true);
        }
        
        public abstract Builder<V> identifier(final String identifier);
        
        public final Builder<V> valueType(final Class<V> valueType) {
            return this.valueType(TypeToken.get(valueType));
        }
        
        public abstract Builder<V> valueType(final TypeToken<V> valueType);
        
        public abstract Builder<V> defaultValue(final V defaultValue);
        
        public abstract Builder<V> inheritable(final boolean inheritable);
        
        public abstract RepresentationHint<V> build();
    }
}
