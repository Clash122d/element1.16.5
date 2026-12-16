// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import java.util.Set;
import java.util.List;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import java.lang.reflect.WildcardType;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.Type;
import java.lang.reflect.ParameterizedType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.ValueClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.AttributeClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;

class PluralAttributeMetadataImpl<X, Y, E> extends BaseAttributeMetadata<X, Y> implements PluralAttributeMetadata<X, Y, E>
{
    private final CollectionClassification collectionClassification;
    private final AttributeClassification elementClassification;
    private final AttributeClassification listIndexOrMapKeyClassification;
    private final Class<?> elementJavaType;
    private final Class<?> keyJavaType;
    private final ValueContext elementValueContext;
    private final ValueContext keyValueContext;
    
    PluralAttributeMetadataImpl(final Property propertyMapping, final ManagedDomainType<X> ownerType, final Member member, final AttributeClassification attributeClassification, final AttributeClassification elementClassification, final AttributeClassification listIndexOrMapKeyClassification, final MetadataContext metadataContext) {
        super(propertyMapping, ownerType, member, attributeClassification, metadataContext);
        this.collectionClassification = determineCollectionType(this.getJavaType(), propertyMapping);
        this.elementClassification = elementClassification;
        this.listIndexOrMapKeyClassification = listIndexOrMapKeyClassification;
        final ParameterizedType signatureType = AttributeFactory.getSignatureType(member);
        switch (this.collectionClassification) {
            case MAP:
            case SORTED_MAP:
            case ORDERED_MAP: {
                this.keyJavaType = ((signatureType != null) ? this.getClassFromGenericArgument(signatureType.getActualTypeArguments()[0]) : Object.class);
                this.elementJavaType = ((signatureType != null) ? this.getClassFromGenericArgument(signatureType.getActualTypeArguments()[1]) : Object.class);
                break;
            }
            case ARRAY:
            case LIST: {
                this.keyJavaType = Integer.class;
                this.elementJavaType = ((signatureType != null) ? this.getClassFromGenericArgument(signatureType.getActualTypeArguments()[0]) : Object.class);
                break;
            }
            default: {
                this.elementJavaType = ((signatureType != null) ? this.getClassFromGenericArgument(signatureType.getActualTypeArguments()[0]) : Object.class);
                this.keyJavaType = null;
                break;
            }
        }
        this.elementValueContext = new ValueContext() {
            @Override
            public Value getHibernateValue() {
                return ((Collection)PluralAttributeMetadataImpl.this.getPropertyMapping().getValue()).getElement();
            }
            
            @Override
            public Class<?> getJpaBindableType() {
                return PluralAttributeMetadataImpl.this.elementJavaType;
            }
            
            @Override
            public ValueClassification getValueClassification() {
                return PluralAttributeMetadataImpl.toValueClassification(PluralAttributeMetadataImpl.this.elementClassification);
            }
            
            @Override
            public AttributeMetadata<X, Y> getAttributeMetadata() {
                return PluralAttributeMetadataImpl.this;
            }
        };
        if (listIndexOrMapKeyClassification != null) {
            this.keyValueContext = new ValueContext() {
                @Override
                public Value getHibernateValue() {
                    return ((Map)PluralAttributeMetadataImpl.this.getPropertyMapping().getValue()).getIndex();
                }
                
                @Override
                public Class<?> getJpaBindableType() {
                    return PluralAttributeMetadataImpl.this.keyJavaType;
                }
                
                @Override
                public ValueClassification getValueClassification() {
                    return PluralAttributeMetadataImpl.toValueClassification(PluralAttributeMetadataImpl.this.listIndexOrMapKeyClassification);
                }
                
                @Override
                public AttributeMetadata<X, Y> getAttributeMetadata() {
                    return PluralAttributeMetadataImpl.this;
                }
            };
        }
        else {
            this.keyValueContext = null;
        }
    }
    
    private static ValueClassification toValueClassification(final AttributeClassification classification) {
        switch (classification) {
            case EMBEDDED: {
                return ValueClassification.EMBEDDABLE;
            }
            case BASIC: {
                return ValueClassification.BASIC;
            }
            default: {
                return ValueClassification.ENTITY;
            }
        }
    }
    
    private Class<?> getClassFromGenericArgument(final Type type) {
        if (type instanceof Class) {
            return (Class)type;
        }
        if (type instanceof TypeVariable) {
            final Type upperBound = ((TypeVariable)type).getBounds()[0];
            return this.getClassFromGenericArgument(upperBound);
        }
        if (type instanceof ParameterizedType) {
            final Type rawType = ((ParameterizedType)type).getRawType();
            return this.getClassFromGenericArgument(rawType);
        }
        if (type instanceof WildcardType) {
            final Type upperBound = ((WildcardType)type).getUpperBounds()[0];
            return this.getClassFromGenericArgument(upperBound);
        }
        throw new AssertionFailure("Fail to process type argument in a generic declaration. Member : " + this.getMemberDescription() + " Type: " + type.getClass());
    }
    
    public static CollectionClassification determineCollectionType(final Class<?> javaType, final Property property) {
        final Collection collection = (Collection)property.getValue();
        if (List.class.isAssignableFrom(javaType)) {
            return CollectionClassification.LIST;
        }
        if (Set.class.isAssignableFrom(javaType)) {
            if (collection.isSorted()) {
                return CollectionClassification.SORTED_SET;
            }
            if (collection.hasOrder()) {
                return CollectionClassification.ORDERED_SET;
            }
            return CollectionClassification.SET;
        }
        else if (java.util.Map.class.isAssignableFrom(javaType)) {
            if (collection.isSorted()) {
                return CollectionClassification.SORTED_MAP;
            }
            if (collection.hasOrder()) {
                return CollectionClassification.ORDERED_MAP;
            }
            return CollectionClassification.MAP;
        }
        else if (java.util.Collection.class.isAssignableFrom(javaType)) {
            if (collection.isIdentified()) {
                return CollectionClassification.ID_BAG;
            }
            return CollectionClassification.BAG;
        }
        else {
            if (javaType.isArray()) {
                return CollectionClassification.ARRAY;
            }
            throw new IllegalArgumentException("Expecting collection type [" + javaType.getName());
        }
    }
    
    @Override
    public ValueContext getElementValueContext() {
        return this.elementValueContext;
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return this.collectionClassification;
    }
    
    @Override
    public ValueContext getMapKeyValueContext() {
        return this.keyValueContext;
    }
}
