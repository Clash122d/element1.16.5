// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.CharacterJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.StringJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.DiscriminatorHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.DiscriminatorValueDetailsImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.MappingMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.NavigableRole;
import java.util.Map;

public class MappedDiscriminatorConverter<O, R> extends DiscriminatorConverter<O, R>
{
    private final Map<Object, DiscriminatorValueDetails> discriminatorValueToEntityNameMap;
    private final Map<String, DiscriminatorValueDetails> entityNameToDiscriminatorValueMap;
    
    public static <O, R> MappedDiscriminatorConverter<O, R> fromValueMappings(final NavigableRole role, final JavaType<O> domainJavaType, final BasicType<R> underlyingJdbcMapping, final Map<Object, String> valueMappings, final MappingMetamodelImplementor mappingMetamodel) {
        final List<DiscriminatorValueDetails> valueDetailsList = (List<DiscriminatorValueDetails>)CollectionHelper.arrayList(valueMappings.size());
        valueMappings.forEach((value, entityName) -> {
            final DiscriminatorValueDetails valueDetails = new DiscriminatorValueDetailsImpl(value, mappingMetamodel.getEntityDescriptor(entityName));
            valueDetailsList.add(valueDetails);
            return;
        });
        return new MappedDiscriminatorConverter<O, R>(role, domainJavaType, underlyingJdbcMapping.getJavaTypeDescriptor(), valueDetailsList);
    }
    
    public MappedDiscriminatorConverter(final NavigableRole discriminatorRole, final JavaType<O> domainJavaType, final JavaType<R> relationalJavaType, final List<DiscriminatorValueDetails> valueMappings) {
        super(discriminatorRole.getFullPath(), domainJavaType, relationalJavaType);
        this.discriminatorValueToEntityNameMap = (Map<Object, DiscriminatorValueDetails>)CollectionHelper.concurrentMap(valueMappings.size());
        this.entityNameToDiscriminatorValueMap = (Map<String, DiscriminatorValueDetails>)CollectionHelper.concurrentMap(valueMappings.size());
        valueMappings.forEach(valueDetails -> {
            this.discriminatorValueToEntityNameMap.put(valueDetails.getValue(), valueDetails);
            this.entityNameToDiscriminatorValueMap.put(valueDetails.getIndicatedEntityName(), valueDetails);
        });
    }
    
    @Override
    public DiscriminatorValueDetails getDetailsForRelationalForm(final R relationalForm) {
        return this.getDetailsForDiscriminatorValue(relationalForm);
    }
    
    @Override
    public DiscriminatorValueDetails getDetailsForEntityName(final String entityName) {
        final DiscriminatorValueDetails valueDetails = this.entityNameToDiscriminatorValueMap.get(entityName);
        if (valueDetails != null) {
            return valueDetails;
        }
        throw new AssertionFailure("Unrecognized entity name: " + entityName);
    }
    
    @Override
    public DiscriminatorValueDetails getDetailsForDiscriminatorValue(final Object value) {
        if (value == null) {
            return this.discriminatorValueToEntityNameMap.get(DiscriminatorHelper.NULL_DISCRIMINATOR);
        }
        final DiscriminatorValueDetails valueMatch = this.discriminatorValueToEntityNameMap.get(value);
        if (valueMatch != null) {
            return valueMatch;
        }
        final DiscriminatorValueDetails notNullMatch = this.discriminatorValueToEntityNameMap.get(DiscriminatorHelper.NOT_NULL_DISCRIMINATOR);
        if (notNullMatch != null) {
            return notNullMatch;
        }
        if (value.getClass().isEnum()) {
            Object enumValue;
            if (this.getRelationalJavaType() instanceof StringJavaType) {
                enumValue = ((Enum)value).name();
            }
            else if (this.getRelationalJavaType() instanceof CharacterJavaType) {
                enumValue = ((Enum)value).name().charAt(0);
            }
            else {
                enumValue = ((Enum)value).ordinal();
            }
            final DiscriminatorValueDetails enumMatch = this.discriminatorValueToEntityNameMap.get(enumValue);
            if (enumMatch != null) {
                return enumMatch;
            }
        }
        throw new HibernateException("Unrecognized discriminator value: " + value);
    }
    
    @Override
    public void forEachValueDetail(final Consumer<DiscriminatorValueDetails> consumer) {
        this.discriminatorValueToEntityNameMap.forEach((value, detail) -> consumer.accept(detail));
    }
    
    @Override
    public <X> X fromValueDetails(final Function<DiscriminatorValueDetails, X> handler) {
        for (final DiscriminatorValueDetails detail : this.discriminatorValueToEntityNameMap.values()) {
            final X result = handler.apply(detail);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
}
