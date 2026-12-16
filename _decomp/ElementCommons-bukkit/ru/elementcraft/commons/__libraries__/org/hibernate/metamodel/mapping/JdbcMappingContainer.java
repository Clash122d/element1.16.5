// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.IndexedConsumer;

public interface JdbcMappingContainer
{
    default int getJdbcTypeCount() {
        return this.forEachJdbcType((index, jdbcMapping) -> {});
    }
    
    JdbcMapping getJdbcMapping(final int p0);
    
    default JdbcMapping getSingleJdbcMapping() {
        assert this.getJdbcTypeCount() == 1;
        return this.getJdbcMapping(0);
    }
    
    default int forEachJdbcType(final IndexedConsumer<JdbcMapping> action) {
        return this.forEachJdbcType(0, action);
    }
    
    int forEachJdbcType(final int p0, final IndexedConsumer<JdbcMapping> p1);
    
    default static {
        if (JdbcMappingContainer$1.$assertionsDisabled) {}
    }
}
