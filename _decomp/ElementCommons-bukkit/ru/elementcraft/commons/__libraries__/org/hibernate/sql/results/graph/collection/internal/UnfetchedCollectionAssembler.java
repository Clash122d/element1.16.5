// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.collection.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public class UnfetchedCollectionAssembler implements DomainResultAssembler
{
    private final PluralAttributeMapping fetchedMapping;
    
    public UnfetchedCollectionAssembler(final PluralAttributeMapping fetchedMapping) {
        this.fetchedMapping = fetchedMapping;
    }
    
    @Override
    public Object assemble(final RowProcessingState rowProcessingState) {
        return LazyPropertyInitializer.UNFETCHED_PROPERTY;
    }
    
    @Override
    public JavaType getAssembledJavaType() {
        return this.fetchedMapping.getJavaType();
    }
}
