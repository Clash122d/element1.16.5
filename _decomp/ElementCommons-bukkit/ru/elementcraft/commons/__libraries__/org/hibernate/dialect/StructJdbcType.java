// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.dialect;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.DiscriminatedAssociationAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.PluralAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.BasicValuedMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ForeignKeyDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.ToOneAttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.JdbcMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.MappingType;
import java.sql.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.ValuedModelPart;
import java.sql.ResultSet;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicExtractor;
import java.sql.PreparedStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.BasicBinder;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueBinder;
import java.sql.Struct;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.WrapperOptions;
import java.sql.SQLException;
import java.sql.CallableStatement;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.naming.Identifier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.RuntimeModelCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.UnknownBasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.ValueExtractor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.AggregateJdbcType;

public class StructJdbcType implements ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.StructJdbcType
{
    public static final AggregateJdbcType INSTANCE;
    private final String typeName;
    private final int[] orderMapping;
    private final int[] inverseOrderMapping;
    private final EmbeddableMappingType embeddableMappingType;
    private final ValueExtractor<Object[]> objectArrayExtractor;
    
    private StructJdbcType() {
        this(null, null, null);
    }
    
    public StructJdbcType(final EmbeddableMappingType embeddableMappingType, final String typeName, final int[] orderMapping) {
        this.embeddableMappingType = embeddableMappingType;
        this.typeName = typeName;
        this.orderMapping = orderMapping;
        if (orderMapping == null) {
            this.inverseOrderMapping = null;
        }
        else {
            final int[] inverseOrderMapping = new int[orderMapping.length];
            for (int i = 0; i < orderMapping.length; ++i) {
                inverseOrderMapping[orderMapping[i]] = i;
            }
            this.inverseOrderMapping = inverseOrderMapping;
        }
        this.objectArrayExtractor = (ValueExtractor<Object[]>)this.createBasicExtractor(new UnknownBasicJavaType<Object>((Class<Object>)Object[].class));
    }
    
    @Override
    public int getJdbcTypeCode() {
        return 2002;
    }
    
    @Override
    public String getStructTypeName() {
        return this.typeName;
    }
    
    @Override
    public AggregateJdbcType resolveAggregateJdbcType(final EmbeddableMappingType mappingType, final String sqlType, final RuntimeModelCreationContext creationContext) {
        return new StructJdbcType(mappingType, sqlType, creationContext.getBootModel().getDatabase().getDefaultNamespace().locateUserDefinedType(Identifier.toIdentifier(sqlType)).getOrderMapping());
    }
    
    @Override
    public EmbeddableMappingType getEmbeddableMappingType() {
        return this.embeddableMappingType;
    }
    
    @Override
    public <T> JavaType<T> getJdbcRecommendedJavaTypeMapping(final Integer precision, final Integer scale, final TypeConfiguration typeConfiguration) {
        if (this.embeddableMappingType == null) {
            return typeConfiguration.getJavaTypeRegistry().getDescriptor(Object[].class);
        }
        return (JavaType<T>)this.embeddableMappingType.getMappedJavaType();
    }
    
    @Override
    public void registerOutParameter(final CallableStatement callableStatement, final String name) throws SQLException {
        callableStatement.registerOutParameter(name, this.getJdbcTypeCode(), this.typeName);
    }
    
    @Override
    public void registerOutParameter(final CallableStatement callableStatement, final int index) throws SQLException {
        callableStatement.registerOutParameter(index, this.getJdbcTypeCode(), this.typeName);
    }
    
    @Override
    public Object createJdbcValue(final Object domainValue, final WrapperOptions options) throws SQLException {
        final Object[] jdbcValues = StructHelper.getJdbcValues(this.embeddableMappingType, this.orderMapping, domainValue, options);
        return options.getSession().getJdbcCoordinator().getLogicalConnection().getPhysicalConnection().createStruct(this.typeName, jdbcValues);
    }
    
    @Override
    public Object[] extractJdbcValues(final Object rawJdbcValue, final WrapperOptions options) throws SQLException {
        final Object[] jdbcValues = ((Struct)rawJdbcValue).getAttributes();
        if (this.orderMapping != null) {
            StructHelper.orderJdbcValues(this.embeddableMappingType, this.inverseOrderMapping, jdbcValues.clone(), jdbcValues);
        }
        this.wrapRawJdbcValues(this.embeddableMappingType, jdbcValues, 0, options);
        return jdbcValues;
    }
    
    @Override
    public <X> ValueBinder<X> getBinder(final JavaType<X> javaType) {
        return new BasicBinder<X>(javaType, this) {
            @Override
            protected void doBind(final PreparedStatement st, final X value, final int index, final WrapperOptions options) throws SQLException {
                st.setObject(index, StructJdbcType.this.createJdbcValue(value, options));
            }
            
            @Override
            protected void doBind(final CallableStatement st, final X value, final String name, final WrapperOptions options) throws SQLException {
                st.setObject(name, StructJdbcType.this.createJdbcValue(value, options));
            }
        };
    }
    
    @Override
    public <X> ValueExtractor<X> getExtractor(final JavaType<X> javaType) {
        if (javaType.getJavaTypeClass() == Object[].class) {
            return (ValueExtractor<X>)this.objectArrayExtractor;
        }
        return this.createBasicExtractor(javaType);
    }
    
    private <X> BasicExtractor<X> createBasicExtractor(final JavaType<X> javaType) {
        return new BasicExtractor<X>(javaType, this) {
            @Override
            protected X doExtract(final ResultSet rs, final int paramIndex, final WrapperOptions options) throws SQLException {
                return this.getValue(rs.getObject(paramIndex), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final int index, final WrapperOptions options) throws SQLException {
                return this.getValue(statement.getObject(index), options);
            }
            
            @Override
            protected X doExtract(final CallableStatement statement, final String name, final WrapperOptions options) throws SQLException {
                return this.getValue(statement.getObject(name), options);
            }
            
            private X getValue(final Object object, final WrapperOptions options) throws SQLException {
                if (object == null) {
                    return null;
                }
                final Struct struct = (Struct)object;
                final Object[] jdbcValues = struct.getAttributes();
                final boolean jdbcRepresentation = this.getJavaType().getJavaTypeClass() == Object[].class;
                if (jdbcRepresentation) {
                    if (StructJdbcType.this.orderMapping != null) {
                        StructHelper.orderJdbcValues(StructJdbcType.this.embeddableMappingType, StructJdbcType.this.inverseOrderMapping, jdbcValues.clone(), jdbcValues);
                    }
                    StructJdbcType.this.wrapRawJdbcValues(StructJdbcType.this.embeddableMappingType, jdbcValues, 0, options);
                    return (X)jdbcValues;
                }
                assert StructJdbcType.this.embeddableMappingType != null && StructJdbcType.this.embeddableMappingType.getJavaType() == this.getJavaType();
                final StructAttributeValues attributeValues = StructJdbcType.this.getAttributeValues(StructJdbcType.this.embeddableMappingType, StructJdbcType.this.orderMapping, jdbcValues, options);
                return (X)StructHelper.instantiate(StructJdbcType.this.embeddableMappingType, attributeValues, options.getSessionFactory());
            }
        };
    }
    
    private StructAttributeValues getAttributeValues(final EmbeddableMappingType embeddableMappingType, final int[] orderMapping, final Object[] rawJdbcValues, final WrapperOptions options) throws SQLException {
        final int numberOfAttributeMappings = embeddableMappingType.getNumberOfAttributeMappings();
        final int size = numberOfAttributeMappings + (embeddableMappingType.isPolymorphic() ? 1 : 0);
        final StructAttributeValues attributeValues = new StructAttributeValues(numberOfAttributeMappings, (Object[])((orderMapping != null) ? null : rawJdbcValues));
        int jdbcIndex = 0;
        for (int i = 0; i < size; ++i) {
            int attributeIndex;
            if (orderMapping == null) {
                attributeIndex = i;
            }
            else {
                attributeIndex = orderMapping[i];
            }
            jdbcIndex += this.injectAttributeValue(StructHelper.getEmbeddedPart(embeddableMappingType, attributeIndex), attributeValues, attributeIndex, rawJdbcValues, jdbcIndex, options);
        }
        return attributeValues;
    }
    
    private int injectAttributeValue(final ValuedModelPart modelPart, final StructAttributeValues attributeValues, final int attributeIndex, final Object[] rawJdbcValues, final int jdbcIndex, final WrapperOptions options) throws SQLException {
        final MappingType mappedType = modelPart.getMappedType();
        final Object rawJdbcValue = rawJdbcValues[jdbcIndex];
        int jdbcValueCount;
        if (mappedType instanceof EmbeddableMappingType) {
            final EmbeddableMappingType embeddableMappingType = (EmbeddableMappingType)mappedType;
            if (embeddableMappingType.getAggregateMapping() != null) {
                jdbcValueCount = 1;
                if (rawJdbcValue == null) {
                    attributeValues.setAttributeValue(attributeIndex, null);
                }
                else {
                    final AggregateJdbcType aggregateJdbcType = (AggregateJdbcType)embeddableMappingType.getAggregateMapping().getJdbcMapping().getJdbcType();
                    StructAttributeValues subValues;
                    if (aggregateJdbcType instanceof StructJdbcType) {
                        subValues = this.getAttributeValues(embeddableMappingType, ((StructJdbcType)aggregateJdbcType).orderMapping, ((Struct)rawJdbcValue).getAttributes(), options);
                    }
                    else {
                        subValues = StructHelper.getAttributeValues(embeddableMappingType, aggregateJdbcType.extractJdbcValues(rawJdbcValue, options), options);
                    }
                    attributeValues.setAttributeValue(attributeIndex, StructHelper.instantiate(embeddableMappingType, subValues, options.getSessionFactory()));
                }
            }
            else {
                jdbcValueCount = embeddableMappingType.getJdbcValueCount();
                final Object[] jdbcValues = new Object[jdbcValueCount];
                System.arraycopy(rawJdbcValues, jdbcIndex, jdbcValues, 0, jdbcValues.length);
                final StructAttributeValues subValues = this.getAttributeValues(embeddableMappingType, null, jdbcValues, options);
                attributeValues.setAttributeValue(attributeIndex, StructHelper.instantiate(embeddableMappingType, subValues, options.getSessionFactory()));
            }
        }
        else {
            assert modelPart.getJdbcTypeCount() == 1;
            jdbcValueCount = 1;
            final JdbcMapping jdbcMapping = modelPart.getSingleJdbcMapping();
            Object jdbcValue = null;
            Label_0685: {
                if (rawJdbcValue == null) {
                    jdbcValue = null;
                }
                else {
                    switch (jdbcMapping.getJdbcType().getDefaultSqlTypeCode()) {
                        case 2014:
                        case 3003: {
                            jdbcValue = jdbcMapping.getJdbcJavaType().wrap(this.transformRawJdbcValue(rawJdbcValue, options), options);
                            break;
                        }
                        case 2003: {
                            final BasicType<?> elementType = ((BasicPluralType)jdbcMapping).getElementType();
                            final JdbcType elementJdbcType = elementType.getJdbcType();
                            switch (elementJdbcType.getDefaultSqlTypeCode()) {
                                case 2013:
                                case 2014:
                                case 3003:
                                case 3007: {
                                    final Object[] array = (Object[])((Array)rawJdbcValue).getArray();
                                    final Object[] newArray = new Object[array.length];
                                    for (int j = 0; j < array.length; ++j) {
                                        newArray[j] = elementType.getJdbcJavaType().wrap(this.transformRawJdbcValue(array[j], options), options);
                                    }
                                    jdbcValue = jdbcMapping.getJdbcJavaType().wrap(newArray, options);
                                    break Label_0685;
                                }
                                case 2002:
                                case 2009:
                                case 3001: {
                                    final Object[] array = (Object[])((Array)rawJdbcValue).getArray();
                                    final Object[] newArray = new Object[array.length];
                                    final AggregateJdbcType aggregateJdbcType2 = (AggregateJdbcType)elementJdbcType;
                                    final EmbeddableMappingType subEmbeddableMappingType = aggregateJdbcType2.getEmbeddableMappingType();
                                    for (int i = 0; i < array.length; ++i) {
                                        final StructAttributeValues subValues2 = StructHelper.getAttributeValues(subEmbeddableMappingType, aggregateJdbcType2.extractJdbcValues(array[i], options), options);
                                        newArray[i] = StructHelper.instantiate(subEmbeddableMappingType, subValues2, options.getSessionFactory());
                                    }
                                    jdbcValue = jdbcMapping.getJdbcJavaType().wrap(newArray, options);
                                    break Label_0685;
                                }
                                default: {
                                    jdbcValue = jdbcMapping.getJdbcJavaType().wrap(rawJdbcValue, options);
                                    break Label_0685;
                                }
                            }
                            break;
                        }
                        default: {
                            jdbcValue = jdbcMapping.getJdbcJavaType().wrap(rawJdbcValue, options);
                            break;
                        }
                    }
                }
            }
            attributeValues.setAttributeValue(attributeIndex, jdbcMapping.convertToDomainValue(jdbcValue));
        }
        return jdbcValueCount;
    }
    
    private int wrapRawJdbcValues(final EmbeddableMappingType embeddableMappingType, final Object[] jdbcValues, int jdbcIndex, final WrapperOptions options) throws SQLException {
        for (int numberOfAttributeMappings = embeddableMappingType.getNumberOfAttributeMappings(), i = 0; i < numberOfAttributeMappings + (embeddableMappingType.isPolymorphic() ? 1 : 0); ++i) {
            final ValuedModelPart attributeMapping = StructHelper.getEmbeddedPart(embeddableMappingType, i);
            if (attributeMapping instanceof ToOneAttributeMapping) {
                final ToOneAttributeMapping toOneAttributeMapping = (ToOneAttributeMapping)attributeMapping;
                if (toOneAttributeMapping.getSideNature() != ForeignKeyDescriptor.Nature.TARGET) {
                    final ForeignKeyDescriptor foreignKeyDescriptor = toOneAttributeMapping.getForeignKeyDescriptor();
                    final ValuedModelPart keyPart = foreignKeyDescriptor.getKeyPart();
                    if (keyPart instanceof BasicValuedMapping) {
                        this.wrapRawJdbcValue(keyPart.getSingleJdbcMapping(), jdbcValues, jdbcIndex, options);
                        ++jdbcIndex;
                    }
                    else {
                        if (!(keyPart instanceof EmbeddableValuedModelPart)) {
                            throw new UnsupportedOperationException("Unsupported foreign key part: " + keyPart);
                        }
                        final EmbeddableMappingType mappingType = ((EmbeddableValuedModelPart)keyPart).getEmbeddableTypeDescriptor();
                        jdbcIndex = this.wrapRawJdbcValues(mappingType, jdbcValues, jdbcIndex, options);
                    }
                }
            }
            else if (!(attributeMapping instanceof PluralAttributeMapping)) {
                if (attributeMapping instanceof DiscriminatedAssociationAttributeMapping) {
                    final DiscriminatedAssociationAttributeMapping discriminatedAssociationAttributeMapping = (DiscriminatedAssociationAttributeMapping)attributeMapping;
                    this.wrapRawJdbcValue(discriminatedAssociationAttributeMapping.getDiscriminatorPart().getSingleJdbcMapping(), jdbcValues, jdbcIndex, options);
                    ++jdbcIndex;
                    this.wrapRawJdbcValue(discriminatedAssociationAttributeMapping.getKeyPart().getSingleJdbcMapping(), jdbcValues, jdbcIndex, options);
                    ++jdbcIndex;
                }
                else if (attributeMapping instanceof EmbeddableValuedModelPart) {
                    final EmbeddableValuedModelPart embeddableValuedModelPart = (EmbeddableValuedModelPart)attributeMapping;
                    final EmbeddableMappingType embeddableType = embeddableValuedModelPart.getMappedType();
                    if (embeddableType.getAggregateMapping() != null) {
                        final AggregateJdbcType aggregateJdbcType = (AggregateJdbcType)embeddableType.getAggregateMapping().getJdbcMapping().getJdbcType();
                        final Object rawJdbcValue = jdbcValues[jdbcIndex];
                        jdbcValues[jdbcIndex] = aggregateJdbcType.extractJdbcValues(rawJdbcValue, options);
                        ++jdbcIndex;
                    }
                    else {
                        jdbcIndex = this.wrapRawJdbcValues(embeddableType, jdbcValues, jdbcIndex, options);
                    }
                }
                else {
                    assert attributeMapping.getJdbcTypeCount() == 1;
                    this.wrapRawJdbcValue(attributeMapping.getSingleJdbcMapping(), jdbcValues, jdbcIndex, options);
                    ++jdbcIndex;
                }
            }
        }
        return jdbcIndex;
    }
    
    private void wrapRawJdbcValue(final JdbcMapping jdbcMapping, final Object[] jdbcValues, final int jdbcIndex, final WrapperOptions options) throws SQLException {
        final Object rawJdbcValue = jdbcValues[jdbcIndex];
        if (rawJdbcValue == null) {
            return;
        }
        Label_0441: {
            switch (jdbcMapping.getJdbcType().getDefaultSqlTypeCode()) {
                case 2013:
                case 2014:
                case 3003:
                case 3007: {
                    jdbcValues[jdbcIndex] = jdbcMapping.getJdbcJavaType().wrap(this.transformRawJdbcValue(rawJdbcValue, options), options);
                    break;
                }
                case 2003: {
                    final BasicType<?> elementType = ((BasicPluralType)jdbcMapping).getElementType();
                    final JdbcType elementJdbcType = elementType.getJdbcType();
                    switch (elementJdbcType.getDefaultSqlTypeCode()) {
                        case 2013:
                        case 2014:
                        case 3003:
                        case 3007: {
                            final Object[] array = (Object[])((Array)rawJdbcValue).getArray();
                            final Object[] newArray = new Object[array.length];
                            for (int j = 0; j < array.length; ++j) {
                                newArray[j] = elementType.getJdbcJavaType().wrap(this.transformRawJdbcValue(array[j], options), options);
                            }
                            jdbcValues[jdbcIndex] = jdbcMapping.getJdbcJavaType().wrap(newArray, options);
                            break Label_0441;
                        }
                        case 2002:
                        case 2009:
                        case 3001: {
                            final Object[] array = (Object[])((Array)rawJdbcValue).getArray();
                            final Object[] newArray = new Object[array.length];
                            final AggregateJdbcType aggregateJdbcType = (AggregateJdbcType)elementJdbcType;
                            final EmbeddableMappingType subEmbeddableMappingType = aggregateJdbcType.getEmbeddableMappingType();
                            for (int i = 0; i < array.length; ++i) {
                                final StructAttributeValues subValues = StructHelper.getAttributeValues(subEmbeddableMappingType, aggregateJdbcType.extractJdbcValues(array[i], options), options);
                                newArray[i] = StructHelper.instantiate(subEmbeddableMappingType, subValues, options.getSessionFactory());
                            }
                            jdbcValues[jdbcIndex] = jdbcMapping.getJdbcJavaType().wrap(newArray, options);
                            break Label_0441;
                        }
                        default: {
                            jdbcValues[jdbcIndex] = jdbcMapping.getJdbcJavaType().wrap(rawJdbcValue, options);
                            break Label_0441;
                        }
                    }
                    break;
                }
                default: {
                    jdbcValues[jdbcIndex] = jdbcMapping.getJdbcJavaType().wrap(rawJdbcValue, options);
                    break;
                }
            }
        }
    }
    
    protected Object transformRawJdbcValue(final Object rawJdbcValue, final WrapperOptions options) {
        return rawJdbcValue;
    }
    
    static {
        INSTANCE = new StructJdbcType();
    }
}
