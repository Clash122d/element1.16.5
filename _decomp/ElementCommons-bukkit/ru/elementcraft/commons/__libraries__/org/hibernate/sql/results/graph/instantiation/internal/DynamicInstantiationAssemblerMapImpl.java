// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.instantiation.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import java.util.function.BiConsumer;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import java.util.Iterator;
import java.util.Set;
import java.util.HashSet;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;

public class DynamicInstantiationAssemblerMapImpl implements DomainResultAssembler<Map<?, ?>>
{
    private final JavaType<Map<?, ?>> mapJavaType;
    private final List<ArgumentReader<?>> argumentReaders;
    
    public DynamicInstantiationAssemblerMapImpl(final JavaType<Map<?, ?>> mapJavaType, final List<ArgumentReader<?>> argumentReaders) {
        this.mapJavaType = mapJavaType;
        this.argumentReaders = argumentReaders;
        final Set<String> aliases = new HashSet<String>();
        for (final ArgumentReader<?> argumentReader : argumentReaders) {
            if (argumentReader.getAlias() == null) {
                throw new IllegalStateException("alias for Map dynamic instantiation argument cannot be null");
            }
            if (!aliases.add(argumentReader.getAlias())) {
                throw new IllegalStateException("Encountered duplicate alias for Map dynamic instantiation argument [" + argumentReader.getAlias());
            }
        }
    }
    
    private DynamicInstantiationAssemblerMapImpl(final List<ArgumentReader<?>> argumentReaders, final JavaType<Map<?, ?>> mapJavaType) {
        this.mapJavaType = mapJavaType;
        this.argumentReaders = argumentReaders;
    }
    
    @Override
    public JavaType<Map<?, ?>> getAssembledJavaType() {
        return this.mapJavaType;
    }
    
    @Override
    public Map<?, ?> assemble(final RowProcessingState rowProcessingState) {
        final HashMap<String, Object> result = new HashMap<String, Object>();
        for (final ArgumentReader<?> argumentReader : this.argumentReaders) {
            result.put(argumentReader.getAlias(), argumentReader.assemble(rowProcessingState));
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
