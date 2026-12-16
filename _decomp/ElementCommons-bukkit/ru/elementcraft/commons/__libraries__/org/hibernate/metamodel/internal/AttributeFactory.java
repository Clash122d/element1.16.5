// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.internal.HEMLogging;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.AttributeMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.PropertyNotFoundException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CompositeIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableMappingType;
import java.util.function.Supplier;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.spi.EmbeddableRepresentationStrategy;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EmbeddableValuedModelPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.spi.CompositeTypeImplementor;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.ManyToMany;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Method;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.OneToOne;
import java.lang.reflect.Field;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.List;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.ComponentType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.OneToMany;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.CollectionType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.AttributeClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.MappedSuperclassTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.model.convert.spi.ConverterDescriptor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.ValueClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Value;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.AggregateColumn;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.spi.EmbeddableAggregateJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.BasicPluralType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.SimpleValue;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.AnyMappingDomainTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Any;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.AnyType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EntityTypeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.EntityType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.AttributeContainer;
import java.util.Iterator;
import java.util.Map;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.MappedSuperclassDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.boot.registry.classloading.spi.ClassLoaderService;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.EmbeddableTypeImpl;
import java.lang.reflect.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Component;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.AssertionFailure;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SimpleDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.IdentifiableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.SingularAttributeImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.PluralAttributeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityVersionMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.spi.Getter;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Property;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.EntityPersister;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.MapMember;
import ru.elementcraft.commons.__libraries__.org.hibernate.property.access.internal.PropertyAccessMapImpl;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.AbstractIdentifiableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.EntityManagerMessageLogger;

public class AttributeFactory
{
    private static final EntityManagerMessageLogger LOG;
    private final MetadataContext context;
    private static final MemberResolver embeddedMemberResolver;
    private static final MemberResolver virtualIdentifierMemberResolver;
    private static final MemberResolver normalMemberResolver;
    private final MemberResolver identifierMemberResolver;
    private final MemberResolver versionMemberResolver;
    static final /* synthetic */ boolean $assertionsDisabled;
    
    public AttributeFactory(final MetadataContext context) {
        this.identifierMemberResolver = ((attributeContext, metadataContext) -> {
            final AbstractIdentifiableType identifiableType = (AbstractIdentifiableType)attributeContext.getOwnerType();
            final EntityPersister declaringEntityMapping = getDeclaringEntity(identifiableType, metadataContext);
            final EntityIdentifierMapping identifierMapping = declaringEntityMapping.getIdentifierMapping();
            final Property propertyMapping = attributeContext.getPropertyMapping();
            if (!propertyMapping.getName().equals(identifierMapping.getAttributeName())) {
                return AttributeFactory.virtualIdentifierMemberResolver.resolveMember(attributeContext, metadataContext);
            }
            else {
                final Getter getter = getter(declaringEntityMapping, propertyMapping);
                if (getter instanceof PropertyAccessMapImpl.GetterImpl) {
                    return new MapMember(identifierMapping.getAttributeName(), identifierMapping.getJavaType().getJavaTypeClass());
                }
                else {
                    return getter.getMember();
                }
            }
        });
        this.versionMemberResolver = ((attributeContext, metadataContext) -> {
            final AbstractIdentifiableType identifiableType2 = (AbstractIdentifiableType)attributeContext.getOwnerType();
            final EntityPersister entityPersister = getDeclaringEntity(identifiableType2, metadataContext);
            final EntityVersionMapping versionMapping = entityPersister.getVersionMapping();
            if (!AttributeFactory.$assertionsDisabled && !entityPersister.isVersioned()) {
                throw new AssertionError();
            }
            else if (!AttributeFactory.$assertionsDisabled && versionMapping == null) {
                throw new AssertionError();
            }
            else {
                final String versionPropertyName = attributeContext.getPropertyMapping().getName();
                if (!versionPropertyName.equals(versionMapping.getVersionAttribute().getAttributeName())) {
                    throw new IllegalArgumentException("Given property did not match declared version property");
                }
                else {
                    final Getter getter2 = getter(entityPersister, attributeContext.getPropertyMapping());
                    if (getter2 instanceof PropertyAccessMapImpl.GetterImpl) {
                        return new MapMember(versionPropertyName, versionMapping.getJavaType().getJavaTypeClass());
                    }
                    else {
                        return getter2.getMember();
                    }
                }
            }
        });
        this.context = context;
    }
    
    public <X, Y> PersistentAttribute<X, Y> buildAttribute(final ManagedDomainType<X> ownerType, final Property property) {
        return buildAttribute(ownerType, property, this.context);
    }
    
    public static <X, Y> PersistentAttribute<X, Y> buildAttribute(final ManagedDomainType<X> ownerType, final Property property, final MetadataContext metadataContext) {
        if (property.isSynthetic()) {
            AttributeFactory.LOG.tracef("Skipping synthetic property %s(%s)", ownerType.getTypeName(), property.getName());
            return null;
        }
        AttributeFactory.LOG.tracef("Building attribute [%s.%s]", ownerType.getTypeName(), property.getName());
        final AttributeContext<X> attributeContext = wrap(ownerType, property);
        final AttributeMetadata<X, Y> attributeMetadata = determineAttributeMetadata(attributeContext, AttributeFactory.normalMemberResolver, metadataContext);
        if (attributeMetadata instanceof PluralAttributeMetadata) {
            return PluralAttributeBuilder.build((PluralAttributeMetadata<?, Y, ?>)(PluralAttributeMetadata)attributeMetadata, property.isGeneric(), metadataContext);
        }
        final ValueContext valueContext = ((SingularAttributeMetadata)attributeMetadata).getValueContext();
        final DomainType<Y> metaModelType = determineSimpleType(valueContext, metadataContext);
        final JavaType<?> relationalJavaType = determineRelationalJavaType(valueContext, metaModelType, metadataContext);
        return (PersistentAttribute<X, Y>)new SingularAttributeImpl((ManagedDomainType<Object>)ownerType, attributeMetadata.getName(), attributeMetadata.getAttributeClassification(), (DomainType<Object>)metaModelType, relationalJavaType, attributeMetadata.getMember(), false, false, property.isOptional(), property.isGeneric(), metadataContext);
    }
    
    private static <X> AttributeContext<X> wrap(final ManagedDomainType<X> ownerType, final Property property) {
        return new AttributeContext<X>() {
            @Override
            public ManagedDomainType<X> getOwnerType() {
                return ownerType;
            }
            
            @Override
            public Property getPropertyMapping() {
                return property;
            }
        };
    }
    
    public <X, Y> SingularPersistentAttribute<X, Y> buildIdAttribute(final IdentifiableDomainType<X> ownerType, final Property property) {
        AttributeFactory.LOG.tracef("Building identifier attribute [%s.%s]", ownerType.getTypeName(), property.getName());
        final AttributeMetadata<X, Y> attributeMetadata = this.determineAttributeMetadata((AttributeContext<X>)wrap((ManagedDomainType<X>)ownerType, property), this.identifierMemberResolver);
        final SingularAttributeMetadata<X, Y> singularAttributeMetadata = (SingularAttributeMetadata)attributeMetadata;
        final DomainType<Y> domainType = this.determineSimpleType(singularAttributeMetadata.getValueContext());
        return new SingularAttributeImpl.Identifier<X, Y>(ownerType, property.getName(), (SimpleDomainType)domainType, attributeMetadata.getMember(), attributeMetadata.getAttributeClassification(), property.isGeneric(), this.context);
    }
    
    public <X, Y> SingularAttributeImpl<X, Y> buildVersionAttribute(final IdentifiableDomainType<X> ownerType, final Property property) {
        AttributeFactory.LOG.tracef("Building version attribute [%s.%s]", ownerType.getTypeName(), property.getName());
        final AttributeMetadata<X, Y> attributeMetadata = this.determineAttributeMetadata((AttributeContext<X>)wrap((ManagedDomainType<X>)ownerType, property), this.versionMemberResolver);
        final SingularAttributeMetadata<X, Y> singularAttributeMetadata = (SingularAttributeMetadata)attributeMetadata;
        final DomainType<Y> domainType = this.determineSimpleType(singularAttributeMetadata.getValueContext());
        return new SingularAttributeImpl.Version<X, Y>(ownerType, property.getName(), attributeMetadata.getAttributeClassification(), (SimpleDomainType)domainType, attributeMetadata.getMember(), this.context);
    }
    
    private <Y> DomainType<Y> determineSimpleType(final ValueContext typeContext) {
        return determineSimpleType(typeContext, this.context);
    }
    
    public static <Y> DomainType<Y> determineSimpleType(final ValueContext typeContext, final MetadataContext context) {
        switch (typeContext.getValueClassification()) {
            case BASIC: {
                return (DomainType<Y>)basicDomainType(typeContext, context);
            }
            case ENTITY: {
                return (DomainType<Y>)entityDomainType(typeContext, context);
            }
            case EMBEDDABLE: {
                return (DomainType<Y>)embeddableDomainType(typeContext, context);
            }
            default: {
                throw new AssertionFailure("Unknown type : " + typeContext.getValueClassification());
            }
        }
    }
    
    private static <Y> EmbeddableDomainType<Y> embeddableDomainType(final ValueContext typeContext, final MetadataContext context) {
        final Component component = (Component)typeContext.getHibernateValue();
        if (component.isDynamic()) {
            return (EmbeddableDomainType<Y>)dynamicEmbeddableType(context, component);
        }
        return classEmbeddableType(context, component);
    }
    
    private static <Y> EmbeddableDomainType<Y> classEmbeddableType(final MetadataContext context, final Component component) {
        assert component.getComponentClassName() != null;
        final Class<Y> embeddableClass = (Class<Y>)component.getComponentClass();
        if (!component.isGeneric()) {
            final EmbeddableDomainType<Y> cached = context.locateEmbeddable(embeddableClass, component);
            if (cached != null) {
                return cached;
            }
        }
        final MappedSuperclass mappedSuperclass = component.getMappedSuperclass();
        MappedSuperclassDomainType<? super Y> superType;
        if (mappedSuperclass != null) {
            superType = (MappedSuperclassDomainType<? super Y>)context.locateMappedSuperclassType(mappedSuperclass);
        }
        else {
            superType = null;
        }
        final DomainType<?> discriminatorType = component.isPolymorphic() ? component.getDiscriminatorType() : null;
        final EmbeddableTypeImpl<Y> embeddableType = new EmbeddableTypeImpl<Y>(context.getJavaTypeRegistry().resolveManagedTypeDescriptor(embeddableClass), superType, discriminatorType, false, context.getJpaMetamodel());
        context.registerEmbeddableType(embeddableType, component);
        if (component.isPolymorphic()) {
            final Collection<String> embeddableSubclasses = component.getDiscriminatorValues().values();
            final Map<String, EmbeddableTypeImpl<?>> domainTypes = new HashMap<String, EmbeddableTypeImpl<?>>();
            domainTypes.put(embeddableType.getTypeName(), embeddableType);
            final ClassLoaderService cls = context.getJpaMetamodel().getServiceRegistry().requireService(ClassLoaderService.class);
            for (final String subclassName : embeddableSubclasses) {
                if (domainTypes.containsKey(subclassName)) {
                    assert subclassName.equals(embeddableType.getTypeName());
                    continue;
                }
                else {
                    final Class<?> subclass = cls.classForName(subclassName);
                    final EmbeddableTypeImpl<?> subType = new EmbeddableTypeImpl<Object>(context.getJavaTypeRegistry().resolveManagedTypeDescriptor(subclass), domainTypes.get(component.getSuperclass(subclassName)), discriminatorType, false, context.getJpaMetamodel());
                    domainTypes.put(subclassName, subType);
                    context.registerEmbeddableType(subType, component);
                }
            }
        }
        return embeddableType;
    }
    
    private static <Y> EmbeddableTypeImpl<Y> dynamicEmbeddableType(final MetadataContext context, final Component component) {
        final EmbeddableTypeImpl<Y> embeddableType = new EmbeddableTypeImpl<Y>(context.getJavaTypeRegistry().getDescriptor(Map.class), null, null, true, context.getJpaMetamodel());
        context.registerComponentByEmbeddable(embeddableType, component);
        final AttributeContainer.InFlightAccess<Y> inFlightAccess = embeddableType.getInFlightAccess();
        for (final Property property : component.getProperties()) {
            final PersistentAttribute<Y, Y> attribute = buildAttribute(embeddableType, property, context);
            if (attribute != null) {
                inFlightAccess.addAttribute(attribute);
            }
        }
        inFlightAccess.finishUp();
        return embeddableType;
    }
    
    private static <Y> DomainType<Y> entityDomainType(final ValueContext typeContext, final MetadataContext context) {
        final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type type = typeContext.getHibernateValue().getType();
        if (type instanceof EntityType) {
            final EntityType entityType = (EntityType)type;
            final IdentifiableDomainType<Y> domainType = context.locateIdentifiableType(entityType.getAssociatedEntityName());
            if (domainType == null) {
                final JavaType<Y> domainJavaType = context.getJavaTypeRegistry().resolveDescriptor(typeContext.getJpaBindableType());
                return new EntityTypeImpl<Y>(domainJavaType, context.getJpaMetamodel());
            }
            return domainType;
        }
        else {
            assert type instanceof AnyType;
            final AnyType anyType = (AnyType)type;
            return new AnyMappingDomainTypeImpl<Y>((Any)typeContext.getHibernateValue(), anyType, context.getTypeConfiguration().getJavaTypeRegistry().resolveDescriptor(anyType.getReturnedClass()), context.getRuntimeModelCreationContext().getSessionFactory().getMappingMetamodel());
        }
    }
    
    private static <Y> DomainType<Y> basicDomainType(final ValueContext typeContext, final MetadataContext context) {
        final Value hibernateValue = typeContext.getHibernateValue();
        if (typeContext.getJpaBindableType().isPrimitive() && ((SimpleValue)hibernateValue).getJpaAttributeConverterDescriptor() == null) {
            final Class<Y> type = (Class<Y>)typeContext.getJpaBindableType();
            return context.resolveBasicType(type);
        }
        final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type type2 = hibernateValue.getType();
        if (type2 instanceof BasicPluralType) {
            final JavaType<?> javaTypeDescriptor = ((BasicPluralType)type2).getElementType().getJavaTypeDescriptor();
            if (javaTypeDescriptor instanceof EmbeddableAggregateJavaType) {
                final AggregateColumn aggregateColumn = hibernateValue.getColumns().get(0);
                classEmbeddableType(context, aggregateColumn.getComponent());
            }
        }
        return (DomainType)type2;
    }
    
    private static JavaType<?> determineRelationalJavaType(final ValueContext typeContext, final DomainType<?> metaModelType, final MetadataContext context) {
        if (typeContext.getValueClassification() == ValueClassification.BASIC) {
            final ConverterDescriptor descriptor = ((SimpleValue)typeContext.getHibernateValue()).getJpaAttributeConverterDescriptor();
            if (descriptor != null) {
                return context.getJavaTypeRegistry().resolveDescriptor(descriptor.getRelationalValueResolvedType().getErasedType());
            }
        }
        return metaModelType.getExpressibleJavaType();
    }
    
    private static EntityPersister getDeclaringEntity(final AbstractIdentifiableType<?> ownerType, final MetadataContext metadataContext) {
        return getDeclarerEntityPersister(ownerType, metadataContext);
    }
    
    private static EntityPersister getDeclarerEntityPersister(final AbstractIdentifiableType<?> ownerType, final MetadataContext metadataContext) {
        final ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType persistenceType = ownerType.getPersistenceType();
        if (persistenceType == ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.ENTITY) {
            return metadataContext.getMetamodel().getEntityDescriptor(ownerType.getTypeName());
        }
        if (persistenceType == ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.MAPPED_SUPERCLASS) {
            final PersistentClass persistentClass = metadataContext.getPersistentClassHostingProperties((MappedSuperclassTypeImpl)ownerType);
            return (persistentClass != null) ? metadataContext.getMetamodel().findEntityDescriptor(persistentClass.getClassName()) : null;
        }
        throw new AssertionFailure("Cannot get the metamodel for PersistenceType: " + persistenceType);
    }
    
    private <X, Y> AttributeMetadata<X, Y> determineAttributeMetadata(final AttributeContext<X> attributeContext, final MemberResolver memberResolver) {
        return determineAttributeMetadata(attributeContext, memberResolver, this.context);
    }
    
    private static <X, Y> AttributeMetadata<X, Y> determineAttributeMetadata(final AttributeContext<X> attributeContext, final MemberResolver memberResolver, final MetadataContext context) {
        final Property propertyMapping = attributeContext.getPropertyMapping();
        final String propertyName = propertyMapping.getName();
        AttributeFactory.LOG.tracef("Starting attribute metadata determination [%s]", propertyName);
        final Member member = memberResolver.resolveMember(attributeContext, context);
        AttributeFactory.LOG.tracef("    Determined member [%s]", member);
        final Value value = propertyMapping.getValue();
        final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type type = value.getType();
        AttributeFactory.LOG.tracef("    Determined type [name=%s, class=%s]", type.getName(), type.getClass().getName());
        if (type instanceof AnyType) {
            return new SingularAttributeMetadataImpl<X, Y>(propertyMapping, attributeContext.getOwnerType(), member, AttributeClassification.ANY, context);
        }
        if (type instanceof EntityType) {
            return new SingularAttributeMetadataImpl<X, Y>(propertyMapping, attributeContext.getOwnerType(), member, determineSingularAssociationClassification(member), context);
        }
        if (type instanceof CollectionType) {
            if (value instanceof ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection) {
                final ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection collValue = (ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Collection)value;
                final Value elementValue = collValue.getElement();
                final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type elementType = elementValue.getType();
                final boolean isManyToMany = isManyToMany(member);
                return (AttributeMetadata<X, Y>)new PluralAttributeMetadataImpl(propertyMapping, (ManagedDomainType<Object>)attributeContext.getOwnerType(), member, collectionClassification(elementType, elementValue, isManyToMany), elementClassification(elementType, elementValue, isManyToMany), indexClassification(value), context);
            }
            if (value instanceof OneToMany) {
                throw new AssertionFailure("Unexpected OneToMany");
            }
            throw new UnsupportedMappingException("oops, we are missing something: " + propertyMapping);
        }
        else {
            if (type instanceof ComponentType) {
                return new SingularAttributeMetadataImpl<X, Y>(propertyMapping, attributeContext.getOwnerType(), member, AttributeClassification.EMBEDDED, context);
            }
            assert type instanceof BasicType;
            return new SingularAttributeMetadataImpl<X, Y>(propertyMapping, attributeContext.getOwnerType(), member, AttributeClassification.BASIC, context);
        }
    }
    
    private static AttributeClassification indexClassification(final Value value) {
        if (value instanceof ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map) {
            final Value keyValue = ((ru.elementcraft.commons.__libraries__.org.hibernate.mapping.Map)value).getIndex();
            return keyClassification(keyValue.getType(), keyValue);
        }
        if (value instanceof List) {
            return AttributeClassification.BASIC;
        }
        return null;
    }
    
    private static AttributeClassification elementClassification(final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type elementType, final Value elementValue, final boolean isManyToMany) {
        if (elementType instanceof AnyType) {
            return AttributeClassification.ANY;
        }
        if (elementType instanceof ComponentType) {
            return AttributeClassification.EMBEDDED;
        }
        if (elementType instanceof EntityType) {
            return isManyToMany ? AttributeClassification.MANY_TO_MANY : AttributeClassification.ONE_TO_MANY;
        }
        return AttributeClassification.BASIC;
    }
    
    private static AttributeClassification collectionClassification(final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type elementType, final Value elementValue, final boolean isManyToMany) {
        if (elementType instanceof EntityType) {
            return isManyToMany ? AttributeClassification.MANY_TO_MANY : AttributeClassification.ONE_TO_MANY;
        }
        return AttributeClassification.ELEMENT_COLLECTION;
    }
    
    private static AttributeClassification keyClassification(final ru.elementcraft.commons.__libraries__.org.hibernate.type.Type keyType, final Value keyValue) {
        if (keyType instanceof AnyType) {
            return AttributeClassification.ANY;
        }
        if (keyType instanceof ComponentType) {
            return AttributeClassification.EMBEDDED;
        }
        if (keyType instanceof EntityType) {
            return AttributeClassification.MANY_TO_ONE;
        }
        return AttributeClassification.BASIC;
    }
    
    public static AttributeClassification determineSingularAssociationClassification(final Member member) {
        if (member instanceof Field) {
            return (((Field)member).getAnnotation(OneToOne.class) != null) ? AttributeClassification.ONE_TO_ONE : AttributeClassification.MANY_TO_ONE;
        }
        if (member instanceof MapMember) {
            return AttributeClassification.MANY_TO_ONE;
        }
        return (((Method)member).getAnnotation(OneToOne.class) != null) ? AttributeClassification.ONE_TO_ONE : AttributeClassification.MANY_TO_ONE;
    }
    
    public static ParameterizedType getSignatureType(final Member member) {
        Type type;
        if (member instanceof Field) {
            type = ((Field)member).getGenericType();
        }
        else if (member instanceof Method) {
            type = ((Method)member).getGenericReturnType();
        }
        else {
            type = ((MapMember)member).getType();
        }
        if (type instanceof Class) {
            return null;
        }
        return (ParameterizedType)type;
    }
    
    public static boolean isManyToMany(final Member member) {
        if (member instanceof Field) {
            return ((Field)member).getAnnotation(ManyToMany.class) != null;
        }
        return member instanceof Method && ((Method)member).getAnnotation(ManyToMany.class) != null;
    }
    
    private static Member resolveEmbeddedMember(final Property property, final EmbeddableDomainType<?> ownerType, final MetadataContext metadataContext) {
        final Component ownerBootDescriptor = metadataContext.getEmbeddableBootDescriptor(ownerType);
        final CompositeTypeImplementor ownerComponentType = (CompositeTypeImplementor)ownerBootDescriptor.getType();
        final EmbeddableValuedModelPart ownerMappingModelDescriptor = ownerComponentType.getMappingModelPart();
        final EmbeddableRepresentationStrategy ownerRepStrategy = ownerRepresentationStrategy(metadataContext, ownerMappingModelDescriptor, ownerBootDescriptor);
        if (ownerRepStrategy.getMode() == RepresentationMode.MAP) {
            return new MapMember(property.getName(), property.getType().getReturnedClass());
        }
        return ownerRepStrategy.resolvePropertyAccess(property).getGetter().getMember();
    }
    
    private static EmbeddableRepresentationStrategy ownerRepresentationStrategy(final MetadataContext metadataContext, final EmbeddableValuedModelPart ownerMappingModelDescriptor, final Component ownerBootDescriptor) {
        if (ownerMappingModelDescriptor == null) {
            return ownerBootDescriptor.getBuildingContext().getBootstrapContext().getRepresentationStrategySelector().resolveStrategy(ownerBootDescriptor, null, metadataContext.getRuntimeModelCreationContext());
        }
        return ownerMappingModelDescriptor.getEmbeddableTypeDescriptor().getRepresentationStrategy();
    }
    
    private static Member resolveVirtualIdentifierMember(final Property property, final EntityPersister entityPersister) {
        final EntityIdentifierMapping identifierMapping = entityPersister.getIdentifierMapping();
        if (identifierMapping.getNature() != EntityIdentifierMapping.Nature.VIRTUAL) {
            throw new IllegalArgumentException("expecting IdClass mapping");
        }
        final CompositeIdentifierMapping cid = (CompositeIdentifierMapping)identifierMapping;
        final EmbeddableMappingType embeddable = cid.getPartMappingType();
        final String attributeName = property.getName();
        final AttributeMapping attributeMapping = embeddable.findAttributeMapping(attributeName);
        if (attributeMapping == null) {
            throw new PropertyNotFoundException("Could not resolve attribute '" + attributeName + "' of '" + embeddable.getJavaType().getJavaTypeClass().getName());
        }
        final Getter getter = attributeMapping.getPropertyAccess().getGetter();
        return (getter instanceof PropertyAccessMapImpl.GetterImpl) ? new MapMember(attributeName, property.getType().getReturnedClass()) : getter.getMember();
    }
    
    private static Member resolveEntityMember(final Property property, final EntityPersister declaringEntity) {
        final String propertyName = property.getName();
        final AttributeMapping attributeMapping = declaringEntity.findAttributeMapping(propertyName);
        if (attributeMapping == null) {
            return resolveVirtualIdentifierMember(property, declaringEntity);
        }
        final Getter getter = getter(declaringEntity, property);
        return (getter instanceof PropertyAccessMapImpl.GetterImpl) ? new MapMember(propertyName, property.getType().getReturnedClass()) : getter.getMember();
    }
    
    private static Member resolveMappedSuperclassMember(final Property property, final MappedSuperclassDomainType<?> ownerType, final MetadataContext metadataContext) {
        final EntityPersister declaringEntity = getDeclaringEntity((AbstractIdentifiableType)ownerType, metadataContext);
        if (declaringEntity != null) {
            return resolveEntityMember(property, declaringEntity);
        }
        final ManagedDomainType<?> subType = (ManagedDomainType<?>)ownerType.getSubTypes().iterator().next();
        final ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType persistenceType = subType.getPersistenceType();
        if (persistenceType == ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.ENTITY) {
            return resolveEntityMember(property, getDeclaringEntity((AbstractIdentifiableType)subType, metadataContext));
        }
        if (persistenceType == ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.EMBEDDABLE) {
            return resolveEmbeddedMember(property, (EmbeddableDomainType)subType, metadataContext);
        }
        if (persistenceType == ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.MAPPED_SUPERCLASS) {
            return resolveMappedSuperclassMember(property, (MappedSuperclassDomainType)subType, metadataContext);
        }
        throw new IllegalArgumentException("Unexpected sub-type: " + persistenceType);
    }
    
    private static Getter getter(final EntityPersister declaringEntityMapping, final Property propertyMapping) {
        return declaringEntityMapping.getRepresentationStrategy().resolvePropertyAccess(propertyMapping).getGetter();
    }
    
    static {
        LOG = HEMLogging.messageLogger(AttributeFactory.class);
        embeddedMemberResolver = ((attributeContext, metadataContext) -> {
            final EmbeddableDomainType ownerType = (EmbeddableDomainType)attributeContext.getOwnerType();
            return resolveEmbeddedMember(attributeContext.getPropertyMapping(), ownerType, metadataContext);
        });
        virtualIdentifierMemberResolver = ((attributeContext, metadataContext) -> {
            final AbstractIdentifiableType identifiableType = (AbstractIdentifiableType)attributeContext.getOwnerType();
            final EntityPersister declaringEntity = getDeclaringEntity(identifiableType, metadataContext);
            return resolveVirtualIdentifierMember(attributeContext.getPropertyMapping(), declaringEntity);
        });
        normalMemberResolver = ((attributeContext, metadataContext) -> {
            final ManagedDomainType<?> ownerType2 = attributeContext.getOwnerType();
            final Property property = attributeContext.getPropertyMapping();
            final ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType persistenceType = ownerType2.getPersistenceType();
            if (ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.EMBEDDABLE == persistenceType) {
                return AttributeFactory.embeddedMemberResolver.resolveMember(attributeContext, metadataContext);
            }
            else if (ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.MAPPED_SUPERCLASS == persistenceType) {
                return resolveMappedSuperclassMember(property, (MappedSuperclassDomainType<?>)ownerType2, metadataContext);
            }
            else if (ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type.PersistenceType.ENTITY == persistenceType) {
                return resolveEntityMember(property, getDeclaringEntity((AbstractIdentifiableType<?>)ownerType2, metadataContext));
            }
            else {
                throw new IllegalArgumentException("Unexpected owner type : " + persistenceType);
            }
        });
    }
}
