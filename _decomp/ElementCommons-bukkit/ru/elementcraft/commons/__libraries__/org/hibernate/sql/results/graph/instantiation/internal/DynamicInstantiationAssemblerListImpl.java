// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import java.util.function.BiConsumer;
import java.util.Iterator;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public class DynamicInstantiationAssemblerListImpl implements DomainResultAssembler<List<?>>
{
    private final JavaType<List<?>> listJavaType;
    private final List<ArgumentReader<?>> argumentReaders;
    
    public DynamicInstantiationAssemblerListImpl(final JavaType<List<?>> listJavaType, final List<ArgumentReader<?>> argumentReaders) {
        this.listJavaType = listJavaType;
        this.argumentReaders = argumentReaders;
    }
    
    @Override
    public JavaType<List<?>> getAssembledJavaType() {
        return this.listJavaType;
    }
    
    @Override
    public List<?> assemble(final RowProcessingState rowProcessingState) {
        final ArrayList<Object> result = new ArrayList<Object>();
        for (final ArgumentReader<?> argumentReader : this.argumentReaders) {
            result.add(argumentReader.assemble(rowProcessingState));
        }
        return result;
    }
    
    @Override
    public void resolveState(final RowProcessingState rowProcessingState) {
        for (final ArgumentReader<?> argumentReader : this.argumentReaders) {
            argumentReader.resolveState(rowProcessingState);
        }
    }
    
    @Override
    public <X> void forEachResultAssembler(final BiConsumer<Initializer<?>, X> consumer, final X arg) {
        for (final ArgumentReader<?> argumentReader : this.argumentReaders) {
            argumentReader.forEachResultAssembler(consumer, arg);
        }
    }
}
