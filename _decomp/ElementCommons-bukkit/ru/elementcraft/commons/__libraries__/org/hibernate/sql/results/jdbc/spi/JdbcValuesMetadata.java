// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.sql.results.jdbc.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public interface JdbcValuesMetadata
{
    int getColumnCount();
    
    int resolveColumnPosition(final String p0);
    
    String resolveColumnName(final int p0);
    
    default <J> BasicType<J> resolveType(final int position, final JavaType<J> explicitJavaType, final SessionFactoryImplementor sessionFactory) {
        return this.resolveType(position, explicitJavaType, sessionFactory.getTypeConfiguration());
    }
    
     <J> BasicType<J> resolveType(final int p0, final JavaType<J> p1, final TypeConfiguration p2);
}
