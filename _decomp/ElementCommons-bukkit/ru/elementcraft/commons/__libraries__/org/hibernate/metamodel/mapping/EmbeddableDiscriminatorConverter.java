// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import java.util.Iterator;
import java.util.function.Function;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.HibernateException;
import java.util.HashMap;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.util.ArrayList;
import ru.elementcraft.commons.__libraries__.org.hibernate.service.ServiceRegistry;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.internal.EmbeddableDiscriminatorValueDetailsImpl;
import java.util.Map;

public class EmbeddableDiscriminatorConverter<O, R> extends DiscriminatorConverter<O, R>
{
    private final Map<Object, EmbeddableDiscriminatorValueDetailsImpl> discriminatorValueToDetailsMap;
    private final Map<String, EmbeddableDiscriminatorValueDetailsImpl> embeddableClassNameToDetailsMap;
    
    public static <O, R> EmbeddableDiscriminatorConverter<O, R> fromValueMappings(final String discriminatedType, final JavaType<O> domainJavaType, final BasicType<R> underlyingJdbcMapping, final Map<Object, String> valueMappings, final ServiceRegistry serviceRegistry) {
        final List<EmbeddableDiscriminatorValueDetailsImpl> valueDetailsList = new ArrayList<EmbeddableDiscriminatorValueDetailsImpl>(valueMappings.size());
        final ClassLoaderService cls = serviceRegistry.requireService(ClassLoaderService.class);
        valueMappings.forEach((value, embeddableClassName) -> valueDetailsList.add(new EmbeddableDiscriminatorValueDetailsImpl(value, cls.classForName(embeddableClassName))));
        return new EmbeddableDiscriminatorConverter<O, R>(discriminatedType, domainJavaType, underlyingJdbcMapping.getJavaTypeDescriptor(), valueDetailsList);
    }
    
    public EmbeddableDiscriminatorConverter(final String discriminatorName, final JavaType<O> domainJavaType, final JavaType<R> relationalJavaType, final List<EmbeddableDiscriminatorValueDetailsImpl> valueMappings) {
        super(discriminatorName, domainJavaType, relationalJavaType);
        this.discriminatorValueToDetailsMap = new HashMap<Object, EmbeddableDiscriminatorValueDetailsImpl>(valueMappings.size());
        this.embeddableClassNameToDetailsMap = new HashMap<String, EmbeddableDiscriminatorValueDetailsImpl>(valueMappings.size());
        valueMappings.forEach(valueDetails -> {
            this.discriminatorValueToDetailsMap.put(valueDetails.getValue(), valueDetails);
            this.embeddableClassNameToDetailsMap.put(valueDetails.getIndicatedEntityName(), valueDetails);
        });
    }
    
    @Override
    public O toDomainValue(final R relationalForm) {
        assert !(!this.getRelationalJavaType().isInstance(relationalForm));
        final EmbeddableDiscriminatorValueDetailsImpl matchingValueDetails = this.getDetailsForDiscriminatorValue(relationalForm);
        if (matchingValueDetails == null) {
            throw new IllegalStateException("Could not resolve discriminator value");
        }
        return (O)matchingValueDetails.getEmbeddableClass();
    }
    
    @Override
    public EmbeddableDiscriminatorValueDetailsImpl getDetailsForDiscriminatorValue(final Object value) {
        final EmbeddableDiscriminatorValueDetailsImpl valueMatch = this.discriminatorValueToDetailsMap.get(value);
        if (valueMatch != null) {
            return valueMatch;
        }
        throw new HibernateException("Unrecognized discriminator value: " + value);
    }
    
    @Override
    public DiscriminatorValueDetails getDetailsForEntityName(final String embeddableClassName) {
        final DiscriminatorValueDetails valueDetails = this.embeddableClassNameToDetailsMap.get(embeddableClassName);
        if (valueDetails != null) {
            return valueDetails;
        }
        throw new AssertionFailure("Unrecognized embeddable class: " + embeddableClassName);
    }
    
    @Override
    public void forEachValueDetail(final Consumer<DiscriminatorValueDetails> consumer) {
        this.discriminatorValueToDetailsMap.forEach((value, detail) -> consumer.accept(detail));
    }
    
    @Override
    public <X> X fromValueDetails(final Function<DiscriminatorValueDetails, X> handler) {
        for (final DiscriminatorValueDetails detail : this.discriminatorValueToDetailsMap.values()) {
            final X result = handler.apply(detail);
            if (result != null) {
                return result;
            }
        }
        return null;
    }
}
