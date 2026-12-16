// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal.EnumHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;

public class NativeEnumDdlTypeImpl implements DdlType
{
    private final Dialect dialect;
    
    public NativeEnumDdlTypeImpl(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    @Override
    public int getSqlTypeCode() {
        return 6000;
    }
    
    @Override
    public String getTypeName(final Size columnSize, final Type type, final DdlTypeRegistry ddlTypeRegistry) {
        return this.dialect.getEnumTypeDeclaration(type.getReturnedClass().getSimpleName(), EnumHelper.getEnumeratedValues(type));
    }
    
    @Override
    public String getRawTypeName() {
        return "enum";
    }
    
    @Override
    public String getTypeName(final Long size, final Integer precision, final Integer scale) {
        return "varchar(" + size;
    }
    
    @Override
    public String getCastTypeName(final JdbcType jdbcType, final JavaType<?> javaType) {
        return "varchar";
    }
    
    @Override
    public String getCastTypeName(final JdbcType jdbcType, final JavaType<?> javaType, final Long length, final Integer precision, final Integer scale) {
        return this.getTypeName(length, precision, scale);
    }
}
