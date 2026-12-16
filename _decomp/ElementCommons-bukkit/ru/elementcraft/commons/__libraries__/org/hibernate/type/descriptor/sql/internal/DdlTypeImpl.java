// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.StringHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.CharacterJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;

public class DdlTypeImpl implements DdlType
{
    private final int sqlTypeCode;
    private final boolean isLob;
    private final String typeNamePattern;
    private final String castTypeNamePattern;
    private final String castTypeName;
    private final boolean castTypeNameIsStatic;
    final Dialect dialect;
    
    public DdlTypeImpl(final int sqlTypeCode, final String typeNamePattern, final Dialect dialect) {
        this(sqlTypeCode, typeNamePattern, typeNamePattern, typeNamePattern, dialect);
    }
    
    public DdlTypeImpl(final int sqlTypeCode, final String typeNamePattern, final String castTypeName, final Dialect dialect) {
        this(sqlTypeCode, typeNamePattern, null, castTypeName, dialect);
    }
    
    public DdlTypeImpl(final int sqlTypeCode, final boolean isLob, final String typeNamePattern, final String castTypeName, final Dialect dialect) {
        this(sqlTypeCode, isLob, typeNamePattern, null, castTypeName, dialect);
    }
    
    public DdlTypeImpl(final int sqlTypeCode, final String typeNamePattern, final String castTypeNamePattern, final String castTypeName, final Dialect dialect) {
        this(sqlTypeCode, JdbcType.isLob(sqlTypeCode), typeNamePattern, castTypeNamePattern, castTypeName, dialect);
    }
    
    public DdlTypeImpl(final int sqlTypeCode, final boolean isLob, final String typeNamePattern, final String castTypeNamePattern, final String castTypeName, final Dialect dialect) {
        this.sqlTypeCode = sqlTypeCode;
        this.isLob = isLob;
        this.typeNamePattern = typeNamePattern;
        this.castTypeNamePattern = castTypeNamePattern;
        this.castTypeName = castTypeName;
        this.castTypeNameIsStatic = (!castTypeName.contains("$s") && !castTypeName.contains("$p") && !castTypeName.contains("$l"));
        this.dialect = dialect;
    }
    
    @Override
    public int getSqlTypeCode() {
        return this.sqlTypeCode;
    }
    
    @Override
    public String getRawTypeName() {
        final int paren = this.typeNamePattern.indexOf(40);
        if (paren > 0) {
            final int parenEnd = this.typeNamePattern.lastIndexOf(41);
            return (parenEnd + 1 == this.typeNamePattern.length()) ? this.typeNamePattern.substring(0, paren) : (this.typeNamePattern.substring(0, paren) + this.typeNamePattern.substring(parenEnd + 1));
        }
        return this.typeNamePattern;
    }
    
    @Override
    public boolean isLob(final Size size) {
        return this.isLob;
    }
    
    @Override
    public String getTypeName(final Long size, final Integer precision, final Integer scale) {
        return replace(this.typeNamePattern, size, precision, scale);
    }
    
    @Override
    public String getCastTypeName(final JdbcType jdbcType, final JavaType<?> javaType, final Long length, final Integer precision, final Integer scale) {
        if (length == null && precision == null) {
            return this.getCastTypeName(jdbcType, javaType);
        }
        final Size size = this.dialect.getSizeStrategy().resolveSize(jdbcType, javaType, precision, scale, length);
        if (size.getPrecision() != null && size.getScale() == null) {
            size.setScale(javaType.getDefaultSqlScale(this.dialect, jdbcType));
        }
        return (this.castTypeNamePattern == null) ? this.getTypeName(size.getLength(), size.getPrecision(), size.getScale()) : replace(this.castTypeNamePattern, size.getLength(), size.getPrecision(), size.getScale());
    }
    
    @Override
    public String getCastTypeName(final JdbcType jdbcType, final JavaType<?> javaType) {
        if (javaType instanceof CharacterJavaType && jdbcType.isString()) {
            return this.getCastTypeName(jdbcType, javaType, 1L, null, null);
        }
        if (this.castTypeNameIsStatic) {
            return this.castTypeName;
        }
        final Size size = this.dialect.getSizeStrategy().resolveSize(jdbcType, javaType, null, null, this.defaultLength(jdbcType));
        return replace(this.castTypeName, size.getLength(), size.getPrecision(), size.getScale());
    }
    
    private Long defaultLength(final JdbcType jdbcType) {
        switch (jdbcType.getDdlTypeCode()) {
            case 12: {
                return (long)this.dialect.getMaxVarcharLength();
            }
            case -9: {
                return (long)this.dialect.getMaxNVarcharLength();
            }
            case -3: {
                return (long)this.dialect.getMaxVarbinaryLength();
            }
            default: {
                return null;
            }
        }
    }
    
    public static String replace(String type, final Long size, final Integer precision, final Integer scale) {
        if (scale != null) {
            type = StringHelper.replaceOnce(type, "$s", scale.toString());
        }
        if (size != null) {
            type = StringHelper.replaceOnce(type, "$l", size.toString());
        }
        if (precision != null) {
            type = StringHelper.replaceOnce(type, "$p", precision.toString());
        }
        return type;
    }
}
