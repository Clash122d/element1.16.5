// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import oracle.sql.TIMESTAMPTZ;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;

public class OracleStructJdbcType extends OracleBaseStructJdbcType
{
    public OracleStructJdbcType() {
        this(null, null, null);
    }
    
    private OracleStructJdbcType(final EmbeddableMappingType embeddableMappingType, final String typeName, final int[] orderMapping) {
        super(embeddableMappingType, typeName, orderMapping);
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new OracleStructJdbcType(mappingType, sqlType, creationContext.getBootModel().getDatabase().getDefaultNamespace().locateUserDefinedType(Identifier.toIdentifier(sqlType)).getOrderMapping());
    }
    
    @Override
    protected Object transformRawJdbcValue(final Object rawJdbcValue, final WrapperOptions options) {
        if (rawJdbcValue.getClass() == TIMESTAMPTZ.class) {
            try {
                return ((TIMESTAMPTZ)rawJdbcValue).offsetDateTimeValue(options.getSession().getJdbcCoordinator().getLogicalConnection().getPhysicalConnection());
            }
            catch (final Exception e) {
                throw new HibernateException("Could not transform the raw jdbc value", e);
            }
        }
        return rawJdbcValue;
    }
}
