// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import java.io.Serializable;

public interface DdlType extends Serializable
{
    int getSqlTypeCode();
    
    default String getTypeName(final Size columnSize, final Type type, final DdlTypeRegistry ddlTypeRegistry) {
        return this.getTypeName(columnSize);
    }
    
    @Deprecated(since = "6.3")
    String getRawTypeName();
    
    @Incubating
    @Deprecated(since = "6.3")
    default String[] getRawTypeNames() {
        return new String[] { this.getRawTypeName() };
    }
    
    @Deprecated(since = "6.3")
    default String getTypeName(final Size size) {
        return this.getTypeName(size.getLength(), size.getPrecision(), size.getScale());
    }
    
    @Deprecated(since = "6.3")
    String getTypeName(final Long p0, final Integer p1, final Integer p2);
    
    default boolean isLob(final Size size) {
        return JdbcType.isLobOrLong(this.getSqlTypeCode());
    }
    
    default String getCastTypeName(final Size columnSize, final SqlExpressible type, final DdlTypeRegistry ddlTypeRegistry) {
        return this.getCastTypeName(type, columnSize.getLength(), columnSize.getPrecision(), columnSize.getScale());
    }
    
    @Deprecated(forRemoval = true)
    String getCastTypeName(final JdbcType p0, final JavaType<?> p1);
    
    @Deprecated(forRemoval = true)
    default String getCastTypeName(final SqlExpressible type, final Long length, final Integer precision, final Integer scale) {
        return this.getCastTypeName(type.getJdbcMapping().getJdbcType(), type.getJdbcMapping().getJavaTypeDescriptor(), length, precision, scale);
    }
    
    @Deprecated(forRemoval = true)
    String getCastTypeName(final JdbcType p0, final JavaType<?> p1, final Long p2, final Integer p3, final Integer p4);
}
