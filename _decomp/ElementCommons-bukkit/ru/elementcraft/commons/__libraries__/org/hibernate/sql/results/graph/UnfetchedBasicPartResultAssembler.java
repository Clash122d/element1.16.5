// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class UnfetchedBasicPartResultAssembler<J> implements DomainResultAssembler<J>
{
    private final JavaType<J> javaType;
    
    public UnfetchedBasicPartResultAssembler(final JavaType<J> javaType) {
        this.javaType = javaType;
    }
    
    @Override
    public J assemble(final RowProcessingState rowProcessingState) {
        return null;
    }
    
    @Override
    public JavaType<J> getAssembledJavaType() {
        return this.javaType;
    }
}
