// 
// Decompiled by Procyon v0.6.0
// 

package net.luckperms.api.node.metadata;

import java.util.Objects;
import java.util.Locale;

final class SimpleNodeMetadataKey<T> implements NodeMetadataKey<T>
{
    private final String name;
    private final Class<T> type;
    
    SimpleNodeMetadataKey(final String name, final Class<T> type) {
        this.name = name.toLowerCase(Locale.ROOT);
        this.type = type;
    }
    
    @Override
    public String name() {
        return this.name;
    }
    
    @Override
    public Class<T> type() {
        return this.type;
    }
    
    @Override
    public String toString() {
        return "NodeMetadataKey(name=" + this.name + ", type=" + this.type.getName() + ")";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final SimpleNodeMetadataKey<?> that = (SimpleNodeMetadataKey<?>)o;
        return this.name.equals(that.name) && this.type.equals(that.type);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.name, this.type);
    }
}
