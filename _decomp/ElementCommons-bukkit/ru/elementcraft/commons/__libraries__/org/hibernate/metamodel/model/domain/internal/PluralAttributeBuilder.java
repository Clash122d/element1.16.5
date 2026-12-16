// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SimpleDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.AttributeFactory;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.MetadataContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.PluralAttributeMetadata;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.AttributeClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public class PluralAttributeBuilder<D, C, E, K>
{
    private final JavaType<C> collectionJtd;
    private final boolean isGeneric;
    private final AttributeClassification attributeClassification;
    private final CollectionClassification collectionClassification;
    private final DomainType<E> elementType;
    private final DomainType<K> listIndexOrMapKeyType;
    private final ManagedDomainType<D> declaringType;
    private final Property property;
    private final Member member;
    
    public PluralAttributeBuilder(final JavaType<C> collectionJtd, final boolean isGeneric, final AttributeClassification attributeClassification, final CollectionClassification collectionClassification, final DomainType<E> elementType, final DomainType<K> listIndexOrMapKeyType, final ManagedDomainType<D> declaringType, final Property property, final Member member) {
        this.collectionJtd = collectionJtd;
        this.isGeneric = isGeneric;
        this.attributeClassification = attributeClassification;
        this.collectionClassification = collectionClassification;
        this.elementType = elementType;
        this.listIndexOrMapKeyType = listIndexOrMapKeyType;
        this.declaringType = declaringType;
        this.property = property;
        this.member = member;
    }
    
    public static <Y, X> PersistentAttribute<X, Y> build(final PluralAttributeMetadata<?, Y, ?> attributeMetadata, final boolean isGeneric, final MetadataContext metadataContext) {
        final JavaType<Y> attributeJtd = metadataContext.getTypeConfiguration().getJavaTypeRegistry().getDescriptor(attributeMetadata.getJavaType());
        final PluralAttributeBuilder builder = new PluralAttributeBuilder((JavaType<C>)attributeJtd, isGeneric, attributeMetadata.getAttributeClassification(), attributeMetadata.getCollectionClassification(), AttributeFactory.determineSimpleType(attributeMetadata.getElementValueContext(), metadataContext), (DomainType<K>)determineListIndexOrMapKeyType(attributeMetadata, metadataContext), (ManagedDomainType<D>)attributeMetadata.getOwnerType(), attributeMetadata.getPropertyMapping(), attributeMetadata.getMember());
        if (Map.class.equals(attributeJtd.getJavaTypeClass())) {
            return (PersistentAttribute<X, Y>)new MapAttributeImpl(builder, metadataContext);
        }
        if (Set.class.equals(attributeJtd.getJavaTypeClass())) {
            return (PersistentAttribute<X, Y>)new SetAttributeImpl(builder, metadataContext);
        }
        if (List.class.equals(attributeJtd.getJavaTypeClass())) {
            return (PersistentAttribute<X, Y>)new ListAttributeImpl(builder, metadataContext);
        }
        if (Collection.class.equals(attributeJtd.getJavaTypeClass())) {
            return (PersistentAttribute<X, Y>)new BagAttributeImpl(builder, metadataContext);
        }
        if (attributeJtd.getJavaTypeClass().isArray()) {
            return (PersistentAttribute<X, Y>)new ListAttributeImpl(builder, metadataContext);
        }
        if (Map.class.isAssignableFrom(attributeJtd.getJavaTypeClass())) {
            return (PersistentAttribute<X, Y>)new MapAttributeImpl(builder, metadataContext);
        }
        if (Set.class.isAssignableFrom(attributeJtd.getJavaTypeClass())) {
            return (PersistentAttribute<X, Y>)new SetAttributeImpl(builder, metadataContext);
        }
        if (List.class.isAssignableFrom(attributeJtd.getJavaTypeClass())) {
            return (PersistentAttribute<X, Y>)new ListAttributeImpl(builder, metadataContext);
        }
        if (Collection.class.isAssignableFrom(attributeJtd.getJavaTypeClass())) {
            return (PersistentAttribute<X, Y>)new BagAttributeImpl(builder, metadataContext);
        }
        throw new UnsupportedMappingException("Unknown collection: " + attributeJtd.getJavaType());
    }
    
    private static SimpleDomainType<?> determineListIndexOrMapKeyType(final PluralAttributeMetadata<?, ?, ?> attributeMetadata, final MetadataContext metadataContext) {
        if (Map.class.isAssignableFrom(attributeMetadata.getJavaType())) {
            return (SimpleDomainType)AttributeFactory.determineSimpleType(attributeMetadata.getMapKeyValueContext(), metadataContext);
        }
        if (List.class.isAssignableFrom(attributeMetadata.getJavaType()) || attributeMetadata.getJavaType().isArray()) {
            return metadataContext.getTypeConfiguration().getBasicTypeRegistry().getRegisteredType(Integer.class);
        }
        return null;
    }
    
    public ManagedDomainType<D> getDeclaringType() {
        return this.declaringType;
    }
    
    public AttributeClassification getAttributeClassification() {
        return this.attributeClassification;
    }
    
    public CollectionClassification getCollectionClassification() {
        return this.collectionClassification;
    }
    
    public DomainType<K> getListIndexOrMapKeyType() {
        return this.listIndexOrMapKeyType;
    }
    
    public JavaType<C> getCollectionJavaType() {
        return this.collectionJtd;
    }
    
    public boolean isGeneric() {
        return this.isGeneric;
    }
    
    public DomainType<E> getValueType() {
        return this.elementType;
    }
    
    public Property getProperty() {
        return this.property;
    }
    
    public Member getMember() {
        return this.member;
    }
}
