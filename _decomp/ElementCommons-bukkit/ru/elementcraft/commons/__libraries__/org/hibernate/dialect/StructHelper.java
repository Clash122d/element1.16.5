// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.SelectableMapping;
import java.sql.NClob;
import java.sql.Clob;
import java.sql.Blob;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.DiscriminatedAssociationAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableInstantiator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.ValueAccess;
import ru.elementcraft.commons.__libraries__.org.hibernate.engine.spi.SessionFactoryImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import java.sql.SQLException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Internal;

@Internal
public class StructHelper
{
    public static StructAttributeValues getAttributeValues(final EmbeddableMappingType embeddableMappingType, final Object[] rawJdbcValues, final WrapperOptions options) throws SQLException {
        final int numberOfAttributeMappings = embeddableMappingType.getNumberOfAttributeMappings();
        final int size = numberOfAttributeMappings + (embeddableMappingType.isPolymorphic() ? 1 : 0);
        final StructAttributeValues attributeValues = new StructAttributeValues(numberOfAttributeMappings, rawJdbcValues);
        int jdbcIndex = 0;
        for (int i = 0; i < size; ++i) {
            jdbcIndex += injectAttributeValue(getEmbeddedPart(embeddableMappingType, i), attributeValues, i, rawJdbcValues, jdbcIndex, options);
        }
        return attributeValues;
    }
    
    private static int injectAttributeValue(final ValuedModelPart modelPart, final StructAttributeValues attributeValues, final int attributeIndex, final Object[] rawJdbcValues, final int jdbcIndex, final WrapperOptions options) throws SQLException {
        final MappingType mappedType = modelPart.getMappedType();
        final Object rawJdbcValue = rawJdbcValues[jdbcIndex];
        int jdbcValueCount;
        if (mappedType instanceof EmbeddableMappingType) {
            final EmbeddableMappingType embeddableMappingType = (EmbeddableMappingType)mappedType;
            if (embeddableMappingType.getAggregateMapping() != null) {
                jdbcValueCount = 1;
                attributeValues.setAttributeValue(attributeIndex, rawJdbcValue);
            }
            else {
                jdbcValueCount = embeddableMappingType.getJdbcValueCount();
                final Object[] subJdbcValues = new Object[jdbcValueCount];
                System.arraycopy(rawJdbcValues, jdbcIndex, subJdbcValues, 0, subJdbcValues.length);
                final StructAttributeValues subValues = getAttributeValues(embeddableMappingType, subJdbcValues, options);
                attributeValues.setAttributeValue(attributeIndex, instantiate(embeddableMappingType, subValues, options.getSessionFactory()));
            }
        }
        else {
            assert modelPart.getJdbcTypeCount() == 1;
            jdbcValueCount = 1;
            final JdbcMapping jdbcMapping = modelPart.getSingleJdbcMapping();
            final Object jdbcValue = jdbcMapping.getJdbcJavaType().wrap(rawJdbcValue, options);
            attributeValues.setAttributeValue(attributeIndex, jdbcMapping.convertToDomainValue(jdbcValue));
        }
        return jdbcValueCount;
    }
    
    public static Object[] getJdbcValues(final EmbeddableMappingType embeddableMappingType, final int[] orderMapping, final Object domainValue, final WrapperOptions options) throws SQLException {
        final int jdbcValueCount = embeddableMappingType.getJdbcValueCount();
        final int valueCount = jdbcValueCount + (embeddableMappingType.isPolymorphic() ? 1 : 0);
        final Object[] values = embeddableMappingType.getValues(domainValue);
        Object[] jdbcValues;
        if (valueCount != values.length || orderMapping != null) {
            jdbcValues = new Object[valueCount];
        }
        else {
            jdbcValues = values;
        }
        injectJdbcValues(embeddableMappingType, values, jdbcValues, 0, options);
        if (orderMapping != null) {
            final Object[] originalJdbcValues = jdbcValues.clone();
            for (int i = 0; i < orderMapping.length; ++i) {
                jdbcValues[i] = originalJdbcValues[orderMapping[i]];
            }
        }
        return jdbcValues;
    }
    
    private static int injectJdbcValues(final EmbeddableMappingType embeddableMappingType, final Object domainValue, final Object[] jdbcValues, final int jdbcIndex, final WrapperOptions options) throws SQLException {
        return injectJdbcValues(embeddableMappingType, (Object[])((domainValue == null) ? null : embeddableMappingType.getValues(domainValue)), jdbcValues, jdbcIndex, options);
    }
    
    private static int injectJdbcValues(final EmbeddableMappingType embeddableMappingType, final Object[] values, final Object[] jdbcValues, final int jdbcIndex, final WrapperOptions options) throws SQLException {
        final int jdbcValueCount = embeddableMappingType.getJdbcValueCount();
        final int valueCount = jdbcValueCount + (embeddableMappingType.isPolymorphic() ? 1 : 0);
        if (values == null) {
            return valueCount;
        }
        int offset = 0;
        for (int i = 0; i < values.length; ++i) {
            offset += injectJdbcValue(getEmbeddedPart(embeddableMappingType, i), values, i, jdbcValues, jdbcIndex + offset, options);
        }
        assert offset == valueCount;
        return offset;
    }
    
    public static Object instantiate(final EmbeddableMappingType embeddableMappingType, final StructAttributeValues attributeValues, final SessionFactoryImplementor sessionFactory) {
        final EmbeddableRepresentationStrategy representationStrategy = embeddableMappingType.getRepresentationStrategy();
        EmbeddableInstantiator instantiator;
        if (!embeddableMappingType.isPolymorphic()) {
            instantiator = representationStrategy.getInstantiator();
        }
        else {
            instantiator = representationStrategy.getInstantiatorForClass(((Class)attributeValues.getDiscriminator()).getName());
        }
        return instantiator.instantiate(attributeValues, sessionFactory);
    }
    
    public static ValuedModelPart getEmbeddedPart(final EmbeddableMappingType embeddableMappingType, final int position) {
        return (ValuedModelPart)((position == embeddableMappingType.getNumberOfAttributeMappings()) ? embeddableMappingType.getDiscriminatorMapping() : embeddableMappingType.getAttributeMapping(position));
    }
    
    private static int injectJdbcValue(final ValuedModelPart attributeMapping, final Object[] attributeValues, final int attributeIndex, final Object[] jdbcValues, final int jdbcIndex, final WrapperOptions options) throws SQLException {
        int jdbcValueCount;
        if (attributeMapping instanceof ToOneAttributeMapping) {
            final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)attributeMapping;
            if (toOneAttributeMapping.getSideNature() == ForeignKeyDescriptor.Nature.TARGET) {
                return 0;
            }
            final ForeignKeyDescriptor foreignKeyDescriptor = toOneAttributeMapping.getForeignKeyDescriptor();
            final ValuedModelPart keyPart = foreignKeyDescriptor.getKeyPart();
            final Object foreignKeyValue = foreignKeyDescriptor.getAssociationKeyFromSide(attributeValues[attributeIndex], ForeignKeyDescriptor.Nature.TARGET, options.getSession());
            if (keyPart instanceof BasicValuedMapping) {
                jdbcValueCount = 1;
                jdbcValues[jdbcIndex] = foreignKeyValue;
            }
            else {
                if (!(keyPart instanceof EmbeddableValuedModelPart)) {
                    throw new UnsupportedOperationException("Unsupported foreign key part: " + keyPart);
                }
                final EmbeddableMappingType mappingType = ((EmbeddableValuedModelPart)keyPart).getEmbeddableTypeDescriptor();
                jdbcValueCount = injectJdbcValues(mappingType, foreignKeyValue, jdbcValues, jdbcIndex, options);
            }
        }
        else {
            if (attributeMapping instanceof PluralAttributeMapping) {
                return 0;
            }
            if (attributeMapping instanceof DiscriminatedAssociationAttributeMapping) {
                jdbcValueCount = attributeMapping.decompose(attributeValues[attributeIndex], jdbcIndex, jdbcValues, options, (valueIndex, objects, wrapperOptions, value, jdbcValueMapping) -> objects[valueIndex] = value, options.getSession());
            }
            else if (attributeMapping instanceof EmbeddableValuedModelPart) {
                final EmbeddableValuedModelPart embeddableValuedModelPart = (EmbeddableValuedModelPart)attributeMapping;
                final EmbeddableMappingType embeddableMappingType = embeddableValuedModelPart.getMappedType();
                if (embeddableMappingType.getAggregateMapping() != null) {
                    jdbcValueCount = 1;
                    jdbcValues[jdbcIndex] = embeddableMappingType.getAggregateMapping().getJdbcMapping().getJdbcValueBinder().getBindValue(attributeValues[attributeIndex], options);
                }
                else {
                    jdbcValueCount = injectJdbcValues(embeddableMappingType, attributeValues[attributeIndex], jdbcValues, jdbcIndex, options);
                }
            }
            else {
                assert attributeMapping.getJdbcTypeCount() == 1;
                jdbcValueCount = 1;
                final JdbcMapping jdbcMapping = attributeMapping.getSingleJdbcMapping();
                final Object relationalValue = jdbcMapping.convertToRelationalValue(attributeValues[attributeIndex]);
                if (relationalValue != null) {
                    switch (jdbcMapping.getJdbcType().getDefaultSqlTypeCode()) {
                        case 2004:
                        case 3004: {
                            jdbcValues[jdbcIndex] = jdbcMapping.getJdbcJavaType().unwrap(relationalValue, Blob.class, options);
                            break;
                        }
                        case 2005:
                        case 3005: {
                            jdbcValues[jdbcIndex] = jdbcMapping.getJdbcJavaType().unwrap(relationalValue, Clob.class, options);
                            break;
                        }
                        case 2011:
                        case 3006: {
                            jdbcValues[jdbcIndex] = jdbcMapping.getJdbcJavaType().unwrap(relationalValue, NClob.class, options);
                            break;
                        }
                        default: {
                            jdbcValues[jdbcIndex] = jdbcMapping.getJdbcValueBinder().getBindValue(relationalValue, options);
                            break;
                        }
                    }
                }
            }
        }
        return jdbcValueCount;
    }
    
    public static void orderJdbcValues(final EmbeddableMappingType embeddableMappingType, final int[] inverseMapping, final Object[] sourceJdbcValues, final Object[] targetJdbcValues) {
        for (int i = 0; i < inverseMapping.length; ++i) {
            targetJdbcValues[i] = sourceJdbcValues[inverseMapping[i]];
        }
    }
    
    public static int getJdbcValueCount(final MappingType mappedType) {
        int jdbcValueCount;
        if (mappedType instanceof EmbeddableMappingType) {
            final EmbeddableMappingType subMappingType = (EmbeddableMappingType)mappedType;
            if (subMappingType.getAggregateMapping() != null) {
                jdbcValueCount = 1;
            }
            else {
                jdbcValueCount = subMappingType.getJdbcValueCount();
            }
        }
        else {
            jdbcValueCount = 1;
        }
        return jdbcValueCount;
    }
}
