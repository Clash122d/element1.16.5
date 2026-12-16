// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import java.util.UUID;
import me.lucko.helper.cooldown.Cooldown;
import java.util.Objects;
import com.google.common.reflect.TypeToken;
import me.lucko.helper.utils.annotation.NonnullByDefault;
import me.lucko.helper.interfaces.TypeAware;

@NonnullByDefault
public interface MetadataKey<T> extends TypeAware<T>
{
    default <T> MetadataKey<T> create(final String id, final TypeToken<T> type) {
        Objects.requireNonNull(id, "id");
        Objects.requireNonNull(type, "type");
        return new MetadataKeyImpl<T>(id, type);
    }
    
    default <T> MetadataKey<T> create(final String id, final Class<T> clazz) {
        return create(id, (com.google.common.reflect.TypeToken<T>)TypeToken.of((Class)clazz));
    }
    
    default MetadataKey<Empty> createEmptyKey(final String id) {
        return create(id, Empty.class);
    }
    
    default MetadataKey<String> createStringKey(final String id) {
        return create(id, String.class);
    }
    
    default MetadataKey<Boolean> createBooleanKey(final String id) {
        return create(id, Boolean.class);
    }
    
    default MetadataKey<Integer> createIntegerKey(final String id) {
        return create(id, Integer.class);
    }
    
    default MetadataKey<Long> createLongKey(final String id) {
        return create(id, Long.class);
    }
    
    default MetadataKey<Double> createDoubleKey(final String id) {
        return create(id, Double.class);
    }
    
    default MetadataKey<Float> createFloatKey(final String id) {
        return create(id, Float.class);
    }
    
    default MetadataKey<Short> createShortKey(final String id) {
        return create(id, Short.class);
    }
    
    default MetadataKey<Character> createCharacterKey(final String id) {
        return create(id, Character.class);
    }
    
    default MetadataKey<Cooldown> createCooldownKey(final String id) {
        return create(id, Cooldown.class);
    }
    
    default MetadataKey<UUID> createUuidKey(final String id) {
        return create(id, UUID.class);
    }
    
    String getId();
    
    TypeToken<T> getType();
    
    T cast(final Object p0) throws ClassCastException;
}
