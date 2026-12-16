// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface Bindable extends JdbcMappingContainer
{
    default int getJdbcTypeCount() {
        return this.forEachJdbcType((index, jdbcMapping) -> {});
    }
    
    default int forEachJdbcType(final IndexedConsumer<JdbcMapping> action) {
        return this.forEachJdbcType(0, action);
    }
    
    Object disassemble(final Object p0, final SharedSessionContractImplementor p1);
    
    void addToCacheKey(final MutableCacheKeyBuilder p0, final Object p1, final SharedSessionContractImplementor p2);
    
    default <X, Y> int forEachDisassembledJdbcValue(final Object value, final X x, final Y y, final JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.forEachDisassembledJdbcValue(value, 0, x, y, valuesConsumer, session);
    }
    
     <X, Y> int forEachDisassembledJdbcValue(final Object p0, final int p1, final X p2, final Y p3, final JdbcValuesBiConsumer<X, Y> p4, final SharedSessionContractImplementor p5);
    
    default int forEachDisassembledJdbcValue(final Object value, final JdbcValuesConsumer valuesConsumer, final SharedSessionContractImplementor session) {
        return this.forEachDisassembledJdbcValue(value, null, null, (JdbcValuesBiConsumer<Object, Object>)valuesConsumer, session);
    }
    
    default int forEachDisassembledJdbcValue(final Object value, final int offset, final JdbcValuesConsumer valuesConsumer, final SharedSessionContractImplementor session) {
        return this.forEachDisassembledJdbcValue(value, offset, null, null, (JdbcValuesBiConsumer<Object, Object>)valuesConsumer, session);
    }
    
    default <X, Y> int forEachJdbcValue(final Object value, final X x, final Y y, final JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.forEachJdbcValue(value, 0, x, y, valuesConsumer, session);
    }
    
    default <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        return this.forEachDisassembledJdbcValue(this.disassemble(value, session), offset, x, y, (JdbcValuesBiConsumer<Object, Object>)valuesConsumer, session);
    }
    
    default int forEachJdbcValue(final Object value, final JdbcValuesConsumer valuesConsumer, final SharedSessionContractImplementor session) {
        return this.forEachJdbcValue(value, null, null, (JdbcValuesBiConsumer<Object, Object>)valuesConsumer, session);
    }
    
    default int forEachJdbcValue(final Object value, final int offset, final JdbcValuesConsumer valuesConsumer, final SharedSessionContractImplementor session) {
        return this.forEachJdbcValue(value, offset, null, null, (JdbcValuesBiConsumer<Object, Object>)valuesConsumer, session);
    }
    
    @FunctionalInterface
    public interface JdbcValuesConsumer extends JdbcValuesBiConsumer<Object, Object>
    {
        default void consume(final int valueIndex, final Object o, final Object o2, final Object jdbcValue, final JdbcMapping jdbcMapping) {
            this.consume(valueIndex, jdbcValue, jdbcMapping);
        }
        
        void consume(final int p0, final Object p1, final JdbcMapping p2);
    }
    
    @FunctionalInterface
    public interface JdbcValuesBiConsumer<X, Y>
    {
        void consume(final int p0, final X p1, final Y p2, final Object p3, final JdbcMapping p4);
    }
}
