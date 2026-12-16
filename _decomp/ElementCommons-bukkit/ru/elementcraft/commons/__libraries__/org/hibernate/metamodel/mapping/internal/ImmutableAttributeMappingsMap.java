// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import java.util.function.Consumer;
import java.util.Iterator;
import java.util.Map;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsMap;

public final class ImmutableAttributeMappingsMap implements AttributeMappingsMap
{
    private final HashMap<String, Integer> mapStore;
    private final AttributeMapping[] orderedValues;
    
    public ImmutableAttributeMappingsMap(final LinkedHashMap<String, AttributeMapping> sortedSource) {
        final int size = sortedSource.size();
        this.orderedValues = new AttributeMapping[size];
        this.mapStore = new HashMap<String, Integer>(size);
        int idx = 0;
        for (final Map.Entry<String, AttributeMapping> entry : sortedSource.entrySet()) {
            this.orderedValues[idx] = entry.getValue();
            this.mapStore.put(entry.getKey(), idx);
            ++idx;
        }
    }
    
    @Override
    public void forEachValue(final Consumer<? super AttributeMapping> action) {
        for (final AttributeMapping o : this.orderedValues) {
            action.accept(o);
        }
    }
    
    @Override
    public int size() {
        return this.orderedValues.length;
    }
    
    @Override
    public AttributeMapping get(final String name) {
        final Object o = this.mapStore.get(name);
        if (o == null) {
            return null;
        }
        final Integer integer = (Integer)o;
        return this.orderedValues[integer];
    }
    
    @Override
    public Iterable<AttributeMapping> valueIterator() {
        return new AttributeMappingIterable();
    }
    
    private final class AttributeMappingIterable implements Iterable<AttributeMapping>
    {
        @Override
        public Iterator<AttributeMapping> iterator() {
            return new AttributeMappingIterator();
        }
    }
    
    private final class AttributeMappingIterator implements Iterator<AttributeMapping>
    {
        private int idx;
        
        private AttributeMappingIterator() {
            this.idx = 0;
        }
        
        @Override
        public boolean hasNext() {
            return this.idx < ImmutableAttributeMappingsMap.this.orderedValues.length;
        }
        
        @Override
        public AttributeMapping next() {
            return ImmutableAttributeMappingsMap.this.orderedValues[this.idx++];
        }
    }
}
