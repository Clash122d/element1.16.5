// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal;

import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public class ArgumentReader<A> implements DomainResultAssembler<A>
{
    private final DomainResultAssembler<A> delegateAssembler;
    private final String alias;
    
    public ArgumentReader(final DomainResultAssembler<A> delegateAssembler, final String alias) {
        this.delegateAssembler = delegateAssembler;
        this.alias = alias;
    }
    
    public String getAlias() {
        return this.alias;
    }
    
    @Override
    public A assemble(final RowProcessingState rowProcessingState) {
        return this.delegateAssembler.assemble(rowProcessingState);
    }
    
    @Override
    public JavaType<A> getAssembledJavaType() {
        return this.delegateAssembler.getAssembledJavaType();
    }
    
    @Override
    public void resolveState(final RowProcessingState rowProcessingState) {
        this.delegateAssembler.resolveState(rowProcessingState);
    }
    
    @Override
    public Initializer<?> getInitializer() {
        return this.delegateAssembler.getInitializer();
    }
    
    @Override
    public <X> void forEachResultAssembler(final BiConsumer<Initializer<?>, X> consumer, final X arg) {
        this.delegateAssembler.forEachResultAssembler(consumer, arg);
    }
}
