// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping;

import java.util.function.Function;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.converter.spi.BasicValueConverter;

public abstract class DiscriminatorConverter<O, R> implements BasicValueConverter<O, R>
{
    private final String discriminatorName;
    private final JavaType<O> domainJavaType;
    private final JavaType<R> relationalJavaType;
    
    public DiscriminatorConverter(final String discriminatorName, final JavaType<O> domainJavaType, final JavaType<R> relationalJavaType) {
        this.discriminatorName = discriminatorName;
        this.domainJavaType = domainJavaType;
        this.relationalJavaType = relationalJavaType;
    }
    
    public String getDiscriminatorName() {
        return this.discriminatorName;
    }
    
    @Override
    public JavaType<O> getDomainJavaType() {
        return this.domainJavaType;
    }
    
    @Override
    public JavaType<R> getRelationalJavaType() {
        return this.relationalJavaType;
    }
    
    public DiscriminatorValueDetails getDetailsForRelationalForm(final R relationalForm) {
        return this.getDetailsForDiscriminatorValue(relationalForm);
    }
    
    @Override
    public O toDomainValue(final R relationalForm) {
        assert !(!this.relationalJavaType.isInstance(relationalForm));
        final DiscriminatorValueDetails matchingValueDetails = this.getDetailsForRelationalForm(relationalForm);
        if (matchingValueDetails == null) {
            throw new IllegalStateException("Could not resolve discriminator value");
        }
        final EntityMappingType indicatedEntity = matchingValueDetails.getIndicatedEntity();
        return (O)((indicatedEntity.getRepresentationStrategy().getMode() == RepresentationMode.POJO && indicatedEntity.getEntityName().equals(indicatedEntity.getJavaType().getJavaTypeClass().getName())) ? indicatedEntity.getJavaType().getJavaTypeClass() : indicatedEntity.getEntityName());
    }
    
    @Override
    public R toRelationalValue(final O domainForm) {
        assert !(!(domainForm instanceof Class));
        if (domainForm == null) {
            return null;
        }
        String entityName;
        if (domainForm instanceof Class) {
            entityName = ((Class)domainForm).getName();
        }
        else {
            entityName = (String)domainForm;
        }
        final DiscriminatorValueDetails discriminatorValueDetails = this.getDetailsForEntityName(entityName);
        return (R)discriminatorValueDetails.getValue();
    }
    
    public abstract DiscriminatorValueDetails getDetailsForDiscriminatorValue(final Object p0);
    
    public abstract DiscriminatorValueDetails getDetailsForEntityName(final String p0);
    
    @Override
    public String toString() {
        return "DiscriminatorConverter(" + this.discriminatorName;
    }
    
    public abstract void forEachValueDetail(final Consumer<DiscriminatorValueDetails> p0);
    
    public abstract <X> X fromValueDetails(final Function<DiscriminatorValueDetails, X> p0);
}
