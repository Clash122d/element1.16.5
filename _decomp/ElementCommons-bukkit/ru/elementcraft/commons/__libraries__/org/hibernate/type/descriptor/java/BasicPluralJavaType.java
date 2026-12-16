// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import java.io.Serializable;

@Incubating
public interface BasicPluralJavaType<T> extends Serializable
{
    JavaType<T> getElementJavaType();
    
    BasicType<?> resolveType(final TypeConfiguration p0, final Dialect p1, final BasicType<T> p2, final ColumnTypeInformation p3, final JdbcTypeIndicators p4);
}
