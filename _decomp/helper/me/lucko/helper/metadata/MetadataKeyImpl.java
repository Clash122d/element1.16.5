// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.metadata;

import java.util.Objects;
import com.google.common.reflect.TypeToken;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
final class MetadataKeyImpl<T> implements MetadataKey<T>
{
    private final String id;
    private final TypeToken<T> type;
    
    MetadataKeyImpl(final String id, final TypeToken<T> type) {
        this.id = id.toLowerCase();
        this.type = type;
    }
    
    @Override
    public String getId() {
        return this.id;
    }
    
    @Override
    public TypeToken<T> getType() {
        return this.type;
    }
    
    @Override
    public T cast(final Object object) throws ClassCastException {
        Objects.requireNonNull(object, "object");
        return this.type.getRawType().cast(object);
    }
    
    @Override
    public boolean equals(final Object obj) {
        return obj instanceof MetadataKeyImpl && ((MetadataKeyImpl)obj).getId().equals(this.id);
    }
    
    @Override
    public int hashCode() {
        return this.id.hashCode();
    }
}
