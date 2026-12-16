// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc;

import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;

public interface AggregateJdbcType extends JdbcType
{
    AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType p0, final String p1, final RuntimeModelCreationContext p2);
    
    EmbeddableMappingType getEmbeddableMappingType();
    
    Object createJdbcValue(final Object p0, final WrapperOptions p1) throws SQLException;
    
    Object[] extractJdbcValues(final Object p0, final WrapperOptions p1) throws SQLException;
}
