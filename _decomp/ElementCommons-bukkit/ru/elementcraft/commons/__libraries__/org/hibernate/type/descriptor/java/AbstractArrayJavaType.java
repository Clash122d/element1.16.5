// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicArrayType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ConvertedBasicArrayType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.internal.ArrayConverter;
import java.lang.reflect.Type;
import java.lang.reflect.Array;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.dialect.Dialect;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.TypeConfiguration;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.tool.schema.extract.spi.ColumnTypeInformation;
import ru.elementcraft.commons.__libraries__.org.hibernate.MappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.UnknownBasicJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.jdbc.JdbcTypeIndicators;

public abstract class AbstractArrayJavaType<T, E> extends AbstractClassJavaType<T> implements BasicPluralJavaType<E>
{
    private final JavaType<E> componentJavaType;
    
    public AbstractArrayJavaType(final Class<T> clazz, final JavaType<E> baseDescriptor, final MutabilityPlan<T> mutabilityPlan) {
        super(clazz, mutabilityPlan);
        this.componentJavaType = baseDescriptor;
    }
    
    @Override
    public JavaType<E> getElementJavaType() {
        return this.componentJavaType;
    }
    
    @Override
    public JdbcType getRecommendedJdbcType(final JdbcTypeIndicators indicators) {
        if (this.componentJavaType instanceof UnknownBasicJavaType) {
            throw new MappingException("Basic array has element type '" + this.componentJavaType.getTypeName() + "' which is not a known basic type (attribute is not annotated '@ElementCollection', '@OneToMany', or '@ManyToMany')");
        }
        return indicators.getTypeConfiguration().getJdbcTypeRegistry().resolveTypeConstructorDescriptor(indicators.getPreferredSqlTypeCodeForArray(), indicators.getTypeConfiguration().getBasicTypeRegistry().resolve(this.componentJavaType, this.componentJavaType.getRecommendedJdbcType(indicators)), ColumnTypeInformation.EMPTY);
    }
    
    @Override
    public boolean isWider(final JavaType<?> javaType) {
        return this == javaType || this.componentJavaType == javaType;
    }
    
    @Override
    public BasicType<?> resolveType(final TypeConfiguration typeConfiguration, final Dialect dialect, final BasicType<E> elementType, final ColumnTypeInformation columnTypeInformation, final JdbcTypeIndicators stdIndicators) {
        final Class<?> elementJavaTypeClass = elementType.getJavaTypeDescriptor().getJavaTypeClass();
        if (elementType instanceof BasicPluralType || (elementJavaTypeClass != null && elementJavaTypeClass.isArray())) {
            return null;
        }
        final BasicValueConverter<E, ?> valueConverter = elementType.getValueConverter();
        return (valueConverter == null) ? this.resolveType(typeConfiguration, dialect, this, elementType, columnTypeInformation, stdIndicators) : this.createTypeUsingConverter(typeConfiguration, dialect, elementType, columnTypeInformation, stdIndicators, valueConverter);
    }
    
     <F> BasicType<T> createTypeUsingConverter(final TypeConfiguration typeConfiguration, final Dialect dialect, final BasicType<E> elementType, final ColumnTypeInformation columnTypeInformation, final JdbcTypeIndicators stdIndicators, final BasicValueConverter<E, F> valueConverter) {
        final Class<F> convertedElementClass = valueConverter.getRelationalJavaType().getJavaTypeClass();
        final Class<?> convertedArrayClass = Array.newInstance(convertedElementClass, 0).getClass();
        final JavaType<?> relationalJavaType = typeConfiguration.getJavaTypeRegistry().getDescriptor(convertedArrayClass);
        return (BasicType<T>)new ConvertedBasicArrayType((BasicType<Object>)elementType, typeConfiguration.getJdbcTypeRegistry().resolveTypeConstructorDescriptor(stdIndicators.getExplicitJdbcTypeCode(), elementType, columnTypeInformation), (JavaType<Object>)this, new ArrayConverter<Object, Object, Object, Object>(valueConverter, (JavaType<Object>)this, (JavaType<Object>)relationalJavaType));
    }
    
    BasicType<T> resolveType(final TypeConfiguration typeConfiguration, final Dialect dialect, final AbstractArrayJavaType<T, E> arrayJavaType, final BasicType<E> elementType, final ColumnTypeInformation columnTypeInformation, final JdbcTypeIndicators stdIndicators) {
        final JdbcType arrayJdbcType = typeConfiguration.getJdbcTypeRegistry().resolveTypeConstructorDescriptor(stdIndicators.getExplicitJdbcTypeCode(), elementType, columnTypeInformation);
        return typeConfiguration.getBasicTypeRegistry().resolve((JavaType<T>)arrayJavaType, arrayJdbcType, () -> new BasicArrayType(elementType, arrayJdbcType, arrayJavaType));
    }
}
