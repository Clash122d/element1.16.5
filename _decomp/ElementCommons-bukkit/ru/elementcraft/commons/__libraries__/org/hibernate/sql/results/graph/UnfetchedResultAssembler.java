// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.bytecode.enhance.spi.LazyPropertyInitializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class UnfetchedResultAssembler<J> implements DomainResultAssembler<J>
{
    private final JavaType<J> javaType;
    
    public UnfetchedResultAssembler(final JavaType<J> javaType) {
        this.javaType = javaType;
    }
    
    @Override
    public J assemble(final RowProcessingState rowProcessingState) {
        return (J)LazyPropertyInitializer.UNFETCHED_PROPERTY;
    }
    
    @Override
    public JavaType<J> getAssembledJavaType() {
        return this.javaType;
    }
}
