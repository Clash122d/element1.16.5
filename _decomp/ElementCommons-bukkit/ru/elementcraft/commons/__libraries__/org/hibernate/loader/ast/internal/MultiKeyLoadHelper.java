// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.loader.ast.internal;

import java.util.Arrays;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.JavaTypeRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.BasicPluralJavaType;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;

public class MultiKeyLoadHelper
{
    private MultiKeyLoadHelper() {
    }
    
    public static boolean supportsSqlArrayType(final Dialect dialect) {
        return dialect.useArrayForMultiValuedParameters();
    }
    
    public static JdbcMapping resolveArrayJdbcMapping(final BasicType<?> arrayBasicType, final JdbcMapping keyMapping, final Class<?> arrayClass, final SessionFactoryImplementor sessionFactory) {
        if (arrayBasicType != null) {
            return arrayBasicType;
        }
        final TypeConfiguration typeConfiguration = sessionFactory.getTypeConfiguration();
        final JavaTypeRegistry javaTypeRegistry = typeConfiguration.getJavaTypeRegistry();
        final JavaType<Object> rawArrayJavaType = javaTypeRegistry.resolveDescriptor(arrayClass);
        if (!(rawArrayJavaType instanceof BasicPluralJavaType)) {
            throw new IllegalArgumentException("Expecting BasicPluralJavaType for array class `" + arrayClass.getName() + "`, but got `" + rawArrayJavaType);
        }
        final BasicPluralJavaType<?> arrayJavaType = (BasicPluralJavaType)rawArrayJavaType;
        return arrayJavaType.resolveType(typeConfiguration, sessionFactory.getJdbcServices().getDialect(), (BasicType<?>)keyMapping, null, typeConfiguration.getCurrentBaseSqlTypeIndicators());
    }
    
    static int countIds(final Object[] ids) {
        int count = 0;
        for (int i = 1; i < ids.length; ++i) {
            if (ids[i] != null) {
                ++count;
            }
        }
        return count;
    }
    
    static boolean hasSingleId(final Object[] ids) {
        for (int i = 1; i < ids.length; ++i) {
            if (ids[i] != null) {
                return false;
            }
        }
        return true;
    }
    
    static Object[] trimIdBatch(final int length, final Object[] keysToInitialize) {
        int newLength;
        for (newLength = length; newLength > 1 && keysToInitialize[newLength - 1] == null; --newLength) {}
        return (newLength < length) ? Arrays.copyOf(keysToInitialize, newLength) : keysToInitialize;
    }
}
