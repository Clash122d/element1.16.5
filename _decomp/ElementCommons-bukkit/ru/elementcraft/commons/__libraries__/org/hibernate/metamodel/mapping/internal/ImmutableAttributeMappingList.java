// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import java.util.Objects;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import java.util.function.Consumer;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;

public final class ImmutableAttributeMappingList implements AttributeMappingsList
{
    private final AttributeMapping[] list;
    
    private ImmutableAttributeMappingList(final ArrayList<AttributeMapping> objects) {
        this.list = objects.toArray(new AttributeMapping[0]);
    }
    
    @Override
    public int size() {
        return this.list.length;
    }
    
    @Override
    public AttributeMapping get(final int i) {
        return this.list[i];
    }
    
    @Override
    public void forEach(final Consumer<? super AttributeMapping> attributeMappingConsumer) {
        for (final AttributeMapping o : this.list) {
            attributeMappingConsumer.accept(o);
        }
    }
    
    @Override
    public void indexedForEach(final IndexedConsumer<? super AttributeMapping> consumer) {
        for (int i = 0; i < this.list.length; ++i) {
            consumer.accept(i, this.list[i]);
        }
    }
    
    public final class AttributeMappingIterator
    {
        private int idx;
        
        public AttributeMappingIterator() {
            this.idx = 0;
        }
        
        public boolean hasNext() {
            return this.idx < ImmutableAttributeMappingList.this.list.length;
        }
        
        public AttributeMapping next() {
            return ImmutableAttributeMappingList.this.list[this.idx++];
        }
    }
    
    public static final class Builder
    {
        private final ArrayList<AttributeMapping> builderList;
        
        public Builder(final int sizeHint) {
            this.builderList = new ArrayList<AttributeMapping>(sizeHint);
        }
        
        public void add(final AttributeMapping attributeMapping) {
            Objects.requireNonNull(attributeMapping);
            this.builderList.add(attributeMapping);
        }
        
        public AttributeMappingsList build() {
            return new ImmutableAttributeMappingList(this.builderList);
        }
        
        public boolean assertFetchableIndexes() {
            for (int i = 0; i < this.builderList.size(); ++i) {
                final AttributeMapping attributeMapping = this.builderList.get(i);
                assert i == attributeMapping.getFetchableKey();
            }
            return true;
        }
    }
}
