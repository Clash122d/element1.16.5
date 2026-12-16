// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public class NullValueAssembler<J> implements DomainResultAssembler<J>
{
    private final JavaType<J> javaType;
    
    public NullValueAssembler(final JavaType<J> javaType) {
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
