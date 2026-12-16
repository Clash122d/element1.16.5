// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Fetchable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SingularAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import java.util.ArrayList;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMappingsList;

@Deprecated
public final class MutableAttributeMappingList implements AttributeMappingsList
{
    private final List list;
    
    public MutableAttributeMappingList(final int length) {
        this.list = new ArrayList(length);
    }
    
    @Override
    public int size() {
        return this.list.size();
    }
    
    @Override
    public AttributeMapping get(final int idx) {
        return asAttributeMapping(this.list.get(idx));
    }
    
    @Override
    public void forEach(final Consumer<? super AttributeMapping> consumer) {
        for (int i = 0; i < this.list.size(); ++i) {
            consumer.accept(asAttributeMapping(this.list.get(i)));
        }
    }
    
    @Override
    public void indexedForEach(final IndexedConsumer<? super AttributeMapping> consumer) {
        for (int i = 0; i < this.list.size(); ++i) {
            consumer.accept(i, this.get(i));
        }
    }
    
    public void clear() {
        this.list.clear();
    }
    
    public void add(final AttributeMapping attributeMapping) {
        this.list.add(attributeMapping);
    }
    
    @Deprecated
    public SingularAttributeMapping getSingularAttributeMapping(final int idx) {
        return this.list.get(idx);
    }
    
    public void setAttributeMapping(final int i, final AttributeMapping attributeMapping) {
        this.list.set(i, attributeMapping);
    }
    
    private static AttributeMapping asAttributeMapping(final Object o) {
        if (o instanceof BasicAttributeMapping) {
            return (BasicAttributeMapping)o;
        }
        return ((Fetchable)o).asAttributeMapping();
    }
}
