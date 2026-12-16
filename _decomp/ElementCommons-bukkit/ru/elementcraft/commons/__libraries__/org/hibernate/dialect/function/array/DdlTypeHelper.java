// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect.function.array;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.ReturnableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.DdlType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.sql.spi.DdlTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.sql.ast.spi.AbstractSqlAstTranslator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SqlTypedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.jdbc.Size;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMappingContainer;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.internal.ParameterizedTypeImpl;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import java.lang.reflect.Type;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicPluralJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;

public class DdlTypeHelper
{
    public static BasicType<?> resolveArrayType(final DomainType<?> elementType, final TypeConfiguration typeConfiguration) {
        final BasicPluralJavaType<Object> arrayJavaType = (BasicPluralJavaType)typeConfiguration.getJavaTypeRegistry().getDescriptor(Array.newInstance(elementType.getBindableJavaType(), 0).getClass());
        final Dialect dialect = typeConfiguration.getCurrentBaseSqlTypeIndicators().getDialect();
        return arrayJavaType.resolveType(typeConfiguration, dialect, (BasicType)elementType, null, typeConfiguration.getCurrentBaseSqlTypeIndicators());
    }
    
    public static BasicType<?> resolveListType(final DomainType<?> elementType, final TypeConfiguration typeConfiguration) {
        final BasicPluralJavaType<Object> arrayJavaType = (BasicPluralJavaType)typeConfiguration.getJavaTypeRegistry().getDescriptor(List.class).createJavaType(new ParameterizedTypeImpl(List.class, new Type[] { elementType.getBindableJavaType() }, null), typeConfiguration);
        final Dialect dialect = typeConfiguration.getCurrentBaseSqlTypeIndicators().getDialect();
        return arrayJavaType.resolveType(typeConfiguration, dialect, (BasicType)elementType, null, typeConfiguration.getCurrentBaseSqlTypeIndicators());
    }
    
    public static String getTypeName(final BasicType<?> type, final TypeConfiguration typeConfiguration) {
        return getTypeName((JdbcMappingContainer)type, typeConfiguration);
    }
    
    public static String getTypeName(final BasicType<?> type, final Size size, final TypeConfiguration typeConfiguration) {
        return getTypeName((JdbcMappingContainer)type, size, typeConfiguration);
    }
    
    public static String getTypeName(final JdbcMappingContainer type, final TypeConfiguration typeConfiguration) {
        return getTypeName(type, Size.nil(), typeConfiguration);
    }
    
    public static String getTypeName(final JdbcMappingContainer type, final Size size, final TypeConfiguration typeConfiguration) {
        if (type instanceof SqlTypedMapping) {
            return AbstractSqlAstTranslator.getSqlTypeName((SqlTypedMapping)type, typeConfiguration);
        }
        final BasicType<?> basicType = (BasicType<?>)type.getSingleJdbcMapping();
        final DdlTypeRegistry ddlTypeRegistry = typeConfiguration.getDdlTypeRegistry();
        final DdlType ddlType = ddlTypeRegistry.getDescriptor(basicType.getJdbcType().getDdlTypeCode());
        return ddlType.getTypeName(size, basicType, ddlTypeRegistry);
    }
    
    public static String getTypeName(final ReturnableType<?> type, final TypeConfiguration typeConfiguration) {
        return getTypeName(type, Size.nil(), typeConfiguration);
    }
    
    public static String getTypeName(final ReturnableType<?> type, final Size size, final TypeConfiguration typeConfiguration) {
        if (type instanceof SqlTypedMapping) {
            return AbstractSqlAstTranslator.getSqlTypeName((SqlTypedMapping)type, typeConfiguration);
        }
        final BasicType<?> basicType = (BasicType<?>)((JdbcMappingContainer)type).getSingleJdbcMapping();
        final DdlTypeRegistry ddlTypeRegistry = typeConfiguration.getDdlTypeRegistry();
        final DdlType ddlType = ddlTypeRegistry.getDescriptor(basicType.getJdbcType().getDdlTypeCode());
        return ddlType.getTypeName(size, basicType, ddlTypeRegistry);
    }
    
    public static String getCastTypeName(final BasicType<?> type, final TypeConfiguration typeConfiguration) {
        return getCastTypeName((JdbcMappingContainer)type, typeConfiguration);
    }
    
    public static String getCastTypeName(final BasicType<?> type, final Size size, final TypeConfiguration typeConfiguration) {
        return getCastTypeName((JdbcMappingContainer)type, size, typeConfiguration);
    }
    
    public static String getCastTypeName(final JdbcMappingContainer type, final TypeConfiguration typeConfiguration) {
        return getCastTypeName(type, Size.nil(), typeConfiguration);
    }
    
    public static String getCastTypeName(final JdbcMappingContainer type, final Size size, final TypeConfiguration typeConfiguration) {
        if (type instanceof SqlTypedMapping) {
            return AbstractSqlAstTranslator.getCastTypeName((SqlTypedMapping)type, typeConfiguration);
        }
        final BasicType<?> basicType = (BasicType<?>)type.getSingleJdbcMapping();
        final DdlTypeRegistry ddlTypeRegistry = typeConfiguration.getDdlTypeRegistry();
        final DdlType ddlType = ddlTypeRegistry.getDescriptor(basicType.getJdbcType().getDdlTypeCode());
        return ddlType.getCastTypeName(size, basicType, ddlTypeRegistry);
    }
    
    public static String getCastTypeName(final ReturnableType<?> type, final TypeConfiguration typeConfiguration) {
        return getCastTypeName(type, Size.nil(), typeConfiguration);
    }
    
    public static String getCastTypeName(final ReturnableType<?> type, final Size size, final TypeConfiguration typeConfiguration) {
        if (type instanceof SqlTypedMapping) {
            return AbstractSqlAstTranslator.getCastTypeName((SqlTypedMapping)type, typeConfiguration);
        }
        final BasicType<?> basicType = (BasicType<?>)((JdbcMappingContainer)type).getSingleJdbcMapping();
        final DdlTypeRegistry ddlTypeRegistry = typeConfiguration.getDdlTypeRegistry();
        final DdlType ddlType = ddlTypeRegistry.getDescriptor(basicType.getJdbcType().getDdlTypeCode());
        return ddlType.getCastTypeName(size, basicType, ddlTypeRegistry);
    }
}
