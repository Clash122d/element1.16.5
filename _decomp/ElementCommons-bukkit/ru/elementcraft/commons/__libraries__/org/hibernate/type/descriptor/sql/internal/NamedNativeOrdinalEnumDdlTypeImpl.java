// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;

public class NamedNativeOrdinalEnumDdlTypeImpl implements DdlType
{
    private final Dialect dialect;
    
    public NamedNativeOrdinalEnumDdlTypeImpl(final Dialect dialect) {
        this.dialect = dialect;
    }
    
    @Override
    public int getSqlTypeCode() {
        return 6003;
    }
    
    @Override
    public String getTypeName(final Size columnSize, final Type type, final DdlTypeRegistry ddlTypeRegistry) {
        return this.dialect.getEnumTypeDeclaration((Class<? extends Enum<?>>)type.getReturnedClass());
    }
    
    @Override
    public String getRawTypeName() {
        return "enum";
    }
    
    @Override
    public String getTypeName(final Long size, final Integer precision, final Integer scale) {
        throw new UnsupportedOperationException("native enum type");
    }
    
    @Override
    public String getCastTypeName(final JdbcType jdbcType, final JavaType<?> javaType) {
        return this.dialect.getEnumTypeDeclaration((Class<? extends Enum<?>>)javaType.getJavaType());
    }
    
    @Override
    public String getCastTypeName(final JdbcType jdbcType, final JavaType<?> javaType, final Long length, final Integer precision, final Integer scale) {
        return this.dialect.getEnumTypeDeclaration((Class<? extends Enum<?>>)javaType.getJavaType());
    }
}
