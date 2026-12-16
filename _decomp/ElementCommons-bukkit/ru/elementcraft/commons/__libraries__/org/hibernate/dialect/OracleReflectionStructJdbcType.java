// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import java.sql.Connection;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;

public class OracleReflectionStructJdbcType extends OracleBaseStructJdbcType
{
    public static final AggregateJdbcType INSTANCE;
    private static final ClassValue<Method> RAW_JDBC_TRANSFORMER;
    
    private OracleReflectionStructJdbcType() {
        this(null, null, null);
    }
    
    private OracleReflectionStructJdbcType(final EmbeddableMappingType embeddableMappingType, final String typeName, final int[] orderMapping) {
        super(embeddableMappingType, typeName, orderMapping);
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new OracleReflectionStructJdbcType(mappingType, sqlType, creationContext.getBootModel().getDatabase().getDefaultNamespace().locateUserDefinedType(Identifier.toIdentifier(sqlType)).getOrderMapping());
    }
    
    @Override
    protected Object transformRawJdbcValue(final Object rawJdbcValue, final WrapperOptions options) {
        final Method rawJdbcTransformer = OracleReflectionStructJdbcType.RAW_JDBC_TRANSFORMER.get(rawJdbcValue.getClass());
        if (rawJdbcTransformer == null) {
            return rawJdbcValue;
        }
        try {
            return rawJdbcTransformer.invoke(rawJdbcValue, options.getSession().getJdbcCoordinator().getLogicalConnection().getPhysicalConnection());
        }
        catch (final Exception e) {
            throw new HibernateException("Could not transform the raw jdbc value", e);
        }
    }
    
    static {
        INSTANCE = new OracleReflectionStructJdbcType();
        RAW_JDBC_TRANSFORMER = new ClassValue<Method>() {
            @Override
            protected Method computeValue(final Class<?> type) {
                if ("oracle.sql.TIMESTAMPTZ".equals(type.getName())) {
                    try {
                        return type.getMethod("offsetDateTimeValue", Connection.class);
                    }
                    catch (final NoSuchMethodException e) {
                        throw new RuntimeException(e);
                    }
                }
                return null;
            }
        };
    }
}
