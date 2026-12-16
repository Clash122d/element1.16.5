// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.cache.MutableCacheKeyBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SharedSessionContractImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingModelExpressible;

public class TupleMappingModelExpressible implements MappingModelExpressible
{
    private final MappingModelExpressible<Object>[] components;
    private final JdbcMapping[] mappings;
    
    public TupleMappingModelExpressible(final MappingModelExpressible<?>[] components) {
        this.components = (MappingModelExpressible<Object>[])components;
        final ArrayList<JdbcMapping> results = new ArrayList<JdbcMapping>();
        this.forEachJdbcType(0, (index, jdbcMapping) -> results.add(jdbcMapping));
        this.mappings = results.toArray(new JdbcMapping[0]);
    }
    
    @Override
    public JdbcMapping getJdbcMapping(final int index) {
        return this.mappings[index];
    }
    
    @Override
    public int forEachJdbcType(final int offset, final IndexedConsumer<JdbcMapping> action) {
        int span = 0;
        for (int i = 0; i < this.components.length; ++i) {
            span += this.components[i].forEachJdbcType(offset + span, action);
        }
        return span;
    }
    
    @Override
    public Object disassemble(final Object value, final SharedSessionContractImplementor session) {
        if (value == null) {
            return null;
        }
        final Object[] disassembled = new Object[this.components.length];
        final Object[] array = (Object[])value;
        for (int i = 0; i < this.components.length; ++i) {
            disassembled[i] = this.components[i].disassemble(array[i], session);
        }
        return disassembled;
    }
    
    @Override
    public void addToCacheKey(final MutableCacheKeyBuilder cacheKey, final Object value, final SharedSessionContractImplementor session) {
        if (value == null) {
            for (int i = 0; i < this.components.length; ++i) {
                this.components[i].addToCacheKey(cacheKey, null, session);
            }
        }
        else {
            final Object[] array = (Object[])value;
            for (int j = 0; j < this.components.length; ++j) {
                this.components[j].addToCacheKey(cacheKey, array[j], session);
            }
        }
    }
    
    @Override
    public <X, Y> int forEachDisassembledJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        int span = 0;
        if (value == null) {
            for (int i = 0; i < this.components.length; ++i) {
                span += this.components[i].forEachDisassembledJdbcValue(null, span + offset, x, y, valuesConsumer, session);
            }
        }
        else {
            final Object[] values = (Object[])value;
            for (int j = 0; j < this.components.length; ++j) {
                span += this.components[j].forEachDisassembledJdbcValue(values[j], span + offset, x, y, valuesConsumer, session);
            }
        }
        return span;
    }
    
    @Override
    public <X, Y> int forEachJdbcValue(final Object value, final int offset, final X x, final Y y, final Bindable.JdbcValuesBiConsumer<X, Y> valuesConsumer, final SharedSessionContractImplementor session) {
        int span = 0;
        if (value == null) {
            for (int i = 0; i < this.components.length; ++i) {
                span += this.components[i].forEachDisassembledJdbcValue(this.components[i].disassemble(null, session), span + offset, x, y, valuesConsumer, session);
            }
        }
        else {
            final Object[] values = (Object[])value;
            for (int j = 0; j < this.components.length; ++j) {
                span += this.components[j].forEachDisassembledJdbcValue(this.components[j].disassemble(values[j], session), span + offset, x, y, valuesConsumer, session);
            }
        }
        return span;
    }
}
