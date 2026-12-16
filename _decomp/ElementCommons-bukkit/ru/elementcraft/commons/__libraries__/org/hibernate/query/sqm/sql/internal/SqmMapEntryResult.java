// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.Initializer;
import java.util.function.BiConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi.RowProcessingState;
import java.util.BitSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResultAssembler;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.AssemblerCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.InitializerParent;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.graph.DomainResult;
import java.util.Map;

public class SqmMapEntryResult<K, V, R extends Map.Entry<K, V>> implements DomainResult<R>
{
    private final DomainResult<K> keyResult;
    private final DomainResult<V> valueResult;
    private final JavaType<R> javaType;
    private final String alias;
    
    public SqmMapEntryResult(final DomainResult<K> keyResult, final DomainResult<V> valueResult, final String alias, final JavaType<R> javaType) {
        this.alias = alias;
        this.keyResult = keyResult;
        this.valueResult = valueResult;
        this.javaType = javaType;
    }
    
    @Override
    public String getResultVariable() {
        return this.alias;
    }
    
    @Override
    public DomainResultAssembler<R> createResultAssembler(final InitializerParent<?> parent, final AssemblerCreationState creationState) {
        final DomainResultAssembler<K> keyAssembler = this.keyResult.createResultAssembler(null, creationState);
        final DomainResultAssembler<V> valueAssembler = this.valueResult.createResultAssembler(null, creationState);
        return new EntryDomainResultAssembler<Object, Object, R>(this.javaType, keyAssembler, valueAssembler);
    }
    
    @Override
    public JavaType<R> getResultJavaType() {
        return this.javaType;
    }
    
    @Override
    public void collectValueIndexesToCache(final BitSet valueIndexes) {
        this.keyResult.collectValueIndexesToCache(valueIndexes);
        this.valueResult.collectValueIndexesToCache(valueIndexes);
    }
    
    private static class EntryDomainResultAssembler<K, V, R> implements DomainResultAssembler<R>
    {
        private final JavaType<R> javaType;
        private final DomainResultAssembler<K> keyAssembler;
        private final DomainResultAssembler<V> valueAssembler;
        
        public EntryDomainResultAssembler(final JavaType<R> javaType, final DomainResultAssembler<K> keyAssembler, final DomainResultAssembler<V> valueAssembler) {
            this.javaType = javaType;
            this.keyAssembler = keyAssembler;
            this.valueAssembler = valueAssembler;
        }
        
        @Override
        public R assemble(final RowProcessingState rowProcessingState) {
            final K key = this.keyAssembler.assemble(rowProcessingState);
            final V value = this.valueAssembler.assemble(rowProcessingState);
            return (R)Map.entry(key, value);
        }
        
        @Override
        public JavaType<R> getAssembledJavaType() {
            return this.javaType;
        }
        
        @Override
        public <X> void forEachResultAssembler(final BiConsumer<Initializer<?>, X> consumer, final X arg) {
            this.keyAssembler.forEachResultAssembler(consumer, arg);
            this.valueAssembler.forEachResultAssembler(consumer, arg);
        }
        
        @Override
        public void resolveState(final RowProcessingState rowProcessingState) {
            this.keyAssembler.resolveState(rowProcessingState);
            this.valueAssembler.resolveState(rowProcessingState);
        }
    }
}
