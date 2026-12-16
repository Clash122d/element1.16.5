// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ImmutableAttributeMappingsMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmptyAttributeMappingsMap;
import java.util.Objects;
import java.util.LinkedHashMap;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface AttributeMappingsMap
{
    void forEachValue(final Consumer<? super AttributeMapping> p0);
    
    int size();
    
    AttributeMapping get(final String p0);
    
    Iterable<AttributeMapping> valueIterator();
    
    default Builder builder() {
        return new Builder();
    }
    
    public static final class Builder
    {
        private LinkedHashMap<String, AttributeMapping> storage;
        
        private Builder() {
        }
        
        public void put(final String name, final AttributeMapping mapping) {
            Objects.requireNonNull(name);
            Objects.requireNonNull(mapping);
            if (this.storage == null) {
                this.storage = new LinkedHashMap<String, AttributeMapping>();
            }
            this.storage.put(name, mapping);
        }
        
        public AttributeMappingsMap build() {
            if (this.storage == null) {
                return EmptyAttributeMappingsMap.INSTANCE;
            }
            return new ImmutableAttributeMappingsMap(this.storage);
        }
    }
}
