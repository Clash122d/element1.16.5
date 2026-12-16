// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain;

import java.lang.invoke.CallSite;
import java.lang.reflect.UndeclaredThrowableException;
import java.lang.invoke.MethodHandle;
import java.lang.invoke.StringConcatFactory;
import java.lang.invoke.MethodType;
import java.lang.invoke.MethodHandles;
import java.util.HashMap;
import java.io.ObjectStreamException;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.MapAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ListAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SetAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.CollectionAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import java.util.Iterator;
import java.util.Collections;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.CollectionHelper;
import java.util.HashSet;
import java.util.LinkedHashSet;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import java.util.Set;
import java.util.function.Consumer;
import java.util.Collection;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.util.List;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal.AttributeContainer;

public abstract class AbstractManagedType<J> extends AbstractDomainType<J> implements ManagedDomainType<J>, AttributeContainer<J>, Serializable
{
    private final String hibernateTypeName;
    private final ManagedDomainType<? super J> superType;
    private final RepresentationMode representationMode;
    private final JpaMetamodelImplementor metamodel;
    private final Map<String, SingularPersistentAttribute<J, ?>> declaredSingularAttributes;
    private volatile Map<String, PluralPersistentAttribute<J, ?, ?>> declaredPluralAttributes;
    private volatile Map<String, PersistentAttribute<J, ?>> declaredConcreteGenericAttributes;
    private final List<ManagedDomainType<? extends J>> subTypes;
    private transient InFlightAccess<J> inFlightAccess;
    
    protected AbstractManagedType(final String hibernateTypeName, final JavaType<J> javaType, final ManagedDomainType<? super J> superType, final JpaMetamodelImplementor metamodel) {
        super(javaType);
        this.declaredSingularAttributes = new LinkedHashMap<String, SingularPersistentAttribute<J, ?>>();
        this.subTypes = new ArrayList<ManagedDomainType<? extends J>>();
        this.hibernateTypeName = hibernateTypeName;
        this.superType = superType;
        this.metamodel = metamodel;
        if (superType != null) {
            superType.addSubType((ManagedDomainType<? extends J>)this);
        }
        this.representationMode = RepresentationMode.POJO;
        this.inFlightAccess = this.createInFlightAccess();
    }
    
    protected InFlightAccess<J> createInFlightAccess() {
        return new InFlightAccessImpl();
    }
    
    @Override
    public ManagedDomainType<? super J> getSuperType() {
        return this.superType;
    }
    
    @Override
    public Collection<? extends ManagedDomainType<? extends J>> getSubTypes() {
        return this.subTypes;
    }
    
    @Override
    public void addSubType(final ManagedDomainType<? extends J> subType) {
        this.subTypes.add(subType);
    }
    
    @Override
    public RepresentationMode getRepresentationMode() {
        return this.representationMode;
    }
    
    @Override
    public void visitAttributes(final Consumer<? super PersistentAttribute<? super J, ?>> action) {
        this.visitDeclaredAttributes(action);
        if (this.getSuperType() != null) {
            this.getSuperType().visitAttributes(action);
        }
    }
    
    @Override
    public void visitDeclaredAttributes(final Consumer<? super PersistentAttribute<J, ?>> action) {
        this.declaredSingularAttributes.values().forEach(action);
        if (this.declaredPluralAttributes != null) {
            this.declaredPluralAttributes.values().forEach(action);
        }
    }
    
    @Override
    public Set<Attribute<? super J, ?>> getAttributes() {
        final HashSet<Attribute<? super J, ?>> attributes = new LinkedHashSet<Attribute<? super J, ?>>(this.getDeclaredAttributes());
        if (this.getSuperType() != null) {
            attributes.addAll((Collection<?>)this.getSuperType().getAttributes());
        }
        return attributes;
    }
    
    @Override
    public Set<Attribute<J, ?>> getDeclaredAttributes() {
        final boolean isDeclaredSingularAttributesEmpty = CollectionHelper.isEmpty(this.declaredSingularAttributes);
        final boolean isDeclaredPluralAttributes = CollectionHelper.isEmpty(this.declaredPluralAttributes);
        if (isDeclaredSingularAttributesEmpty && isDeclaredPluralAttributes) {
            return Collections.emptySet();
        }
        if (!isDeclaredSingularAttributesEmpty) {
            final HashSet<Attribute<J, ?>> attributes = new LinkedHashSet<Attribute<J, ?>>(this.declaredSingularAttributes.values());
            if (!isDeclaredPluralAttributes) {
                attributes.addAll((Collection<?>)this.declaredPluralAttributes.values());
            }
            return attributes;
        }
        return new LinkedHashSet<Attribute<J, ?>>(this.declaredPluralAttributes.values());
    }
    
    @Override
    public PersistentAttribute<? super J, ?> getAttribute(final String name) {
        final PersistentAttribute<? super J, ?> attribute = this.findAttribute(name);
        this.checkNotNull("Attribute", attribute, name);
        return attribute;
    }
    
    @Override
    public PersistentAttribute<? super J, ?> findAttribute(final String name) {
        final PersistentAttribute<J, ?> attribute = this.findDeclaredAttribute(name);
        if (attribute != null) {
            return attribute;
        }
        if (this.getSuperType() != null) {
            return this.getSuperType().findAttributeInSuperTypes(name);
        }
        return null;
    }
    
    @Override
    public PersistentAttribute<? super J, ?> findAttributeInSuperTypes(final String name) {
        final PersistentAttribute<J, ?> local = this.findDeclaredAttribute(name);
        if (local != null) {
            return local;
        }
        if (this.superType != null) {
            return this.superType.findAttributeInSuperTypes(name);
        }
        return null;
    }
    
    @Override
    public PersistentAttribute<?, ?> findSubTypesAttribute(final String name) {
        final PersistentAttribute<J, ?> attribute = this.findDeclaredAttribute(name);
        if (attribute != null) {
            return attribute;
        }
        for (final ManagedDomainType<? extends J> subType : this.subTypes) {
            final PersistentAttribute<?, ?> subTypeAttribute = subType.findSubTypesAttribute(name);
            if (subTypeAttribute != null) {
                return subTypeAttribute;
            }
        }
        return null;
    }
    
    @Override
    public PersistentAttribute<J, ?> findDeclaredAttribute(final String name) {
        final PersistentAttribute<J, ?> attribute = this.declaredSingularAttributes.get(name);
        if (attribute != null) {
            return attribute;
        }
        if (this.declaredPluralAttributes != null) {
            return this.declaredPluralAttributes.get(name);
        }
        return null;
    }
    
    @Override
    public PersistentAttribute<J, ?> getDeclaredAttribute(final String name) {
        final PersistentAttribute<J, ?> attr = this.findDeclaredAttribute(name);
        this.checkNotNull("Attribute", attr, name);
        return attr;
    }
    
    private void checkNotNull(final String attributeType, final Attribute<?, ?> attribute, final String name) {
        if (attribute == null) {
            throw new IllegalArgumentException(String.format("Unable to locate %s with the given name [%s] on this ManagedType [%s]", attributeType, name, this.getTypeName()));
        }
    }
    
    @Override
    public String getTypeName() {
        return this.hibernateTypeName;
    }
    
    @Override
    public Set<SingularAttribute<? super J, ?>> getSingularAttributes() {
        final HashSet<SingularAttribute<? super J, ?>> attributes = new HashSet<SingularAttribute<? super J, ?>>(this.declaredSingularAttributes.values());
        if (this.getSuperType() != null) {
            attributes.addAll((Collection<?>)this.getSuperType().getSingularAttributes());
        }
        return attributes;
    }
    
    @Override
    public Set<SingularAttribute<J, ?>> getDeclaredSingularAttributes() {
        return new HashSet<SingularAttribute<J, ?>>(this.declaredSingularAttributes.values());
    }
    
    @Override
    public SingularPersistentAttribute<? super J, ?> getSingularAttribute(final String name) {
        final SingularPersistentAttribute<? super J, ?> attribute = this.findSingularAttribute(name);
        this.checkNotNull("SingularAttribute", attribute, name);
        return attribute;
    }
    
    @Override
    public SingularPersistentAttribute<? super J, ?> findSingularAttribute(final String name) {
        SingularPersistentAttribute<? super J, ?> attribute = this.findDeclaredSingularAttribute(name);
        if (attribute == null && this.getSuperType() != null) {
            attribute = this.getSuperType().findSingularAttribute(name);
        }
        return attribute;
    }
    
    @Override
    public <Y> SingularPersistentAttribute<? super J, Y> getSingularAttribute(final String name, final Class<Y> type) {
        return this.checkTypeForSingleAttribute(this.findSingularAttribute(name), name, type);
    }
    
    @Override
    public SingularAttribute<J, ?> getDeclaredSingularAttribute(final String name) {
        final SingularAttribute<J, ?> attr = this.findDeclaredSingularAttribute(name);
        this.checkNotNull("SingularAttribute", attr, name);
        return attr;
    }
    
    @Override
    public SingularPersistentAttribute<J, ?> findDeclaredSingularAttribute(final String name) {
        return this.declaredSingularAttributes.get(name);
    }
    
    @Override
    public <Y> SingularPersistentAttribute<J, Y> getDeclaredSingularAttribute(final String name, final Class<Y> javaType) {
        return this.checkTypeForSingleAttribute(this.findDeclaredSingularAttribute(name), name, javaType);
    }
    
    private <K, Y> SingularPersistentAttribute<K, Y> checkTypeForSingleAttribute(final SingularPersistentAttribute<K, ?> attribute, final String name, final Class<Y> javaType) {
        if (attribute == null || !this.hasMatchingReturnType(attribute, javaType)) {
            throw new IllegalArgumentException("SingularAttribute named " + name + ((javaType != null) ? /* invokedynamic(!) */ProcyonInvokeDynamicHelper_2.invoke(javaType.getName()) : "") + " is not present");
        }
        final SingularPersistentAttribute<K, Y> narrowed = (SingularPersistentAttribute<K, Y>)attribute;
        return narrowed;
    }
    
    private <T, Y> boolean hasMatchingReturnType(final SingularAttribute<T, ?> attribute, final Class<Y> javaType) {
        return javaType == null || attribute.getBindableJavaType().equals(javaType) || this.isPrimitiveVariant(attribute, javaType);
    }
    
    protected <Y> boolean isPrimitiveVariant(final SingularAttribute<?, ?> attribute, final Class<Y> javaType) {
        if (attribute == null) {
            return false;
        }
        final Class<?> declaredType = attribute.getBindableJavaType();
        if (declaredType.isPrimitive()) {
            return (Boolean.class.equals(javaType) && Boolean.TYPE.equals(declaredType)) || (Character.class.equals(javaType) && Character.TYPE.equals(declaredType)) || (Byte.class.equals(javaType) && Byte.TYPE.equals(declaredType)) || (Short.class.equals(javaType) && Short.TYPE.equals(declaredType)) || (Integer.class.equals(javaType) && Integer.TYPE.equals(declaredType)) || (Long.class.equals(javaType) && Long.TYPE.equals(declaredType)) || (Float.class.equals(javaType) && Float.TYPE.equals(declaredType)) || (Double.class.equals(javaType) && Double.TYPE.equals(declaredType));
        }
        return javaType.isPrimitive() && ((Boolean.class.equals(declaredType) && Boolean.TYPE.equals(javaType)) || (Character.class.equals(declaredType) && Character.TYPE.equals(javaType)) || (Byte.class.equals(declaredType) && Byte.TYPE.equals(javaType)) || (Short.class.equals(declaredType) && Short.TYPE.equals(javaType)) || (Integer.class.equals(declaredType) && Integer.TYPE.equals(javaType)) || (Long.class.equals(declaredType) && Long.TYPE.equals(javaType)) || (Float.class.equals(declaredType) && Float.TYPE.equals(javaType)) || (Double.class.equals(declaredType) && Double.TYPE.equals(javaType)));
    }
    
    @Override
    public Set<PluralAttribute<? super J, ?, ?>> getPluralAttributes() {
        final Set<PluralAttribute<? super J, ?, ?>> attributes = (this.declaredPluralAttributes == null) ? new HashSet<PluralAttribute<? super J, ?, ?>>() : new HashSet<PluralAttribute<? super J, ?, ?>>(this.declaredPluralAttributes.values());
        if (this.getSuperType() != null) {
            attributes.addAll(this.getSuperType().getPluralAttributes());
        }
        return attributes;
    }
    
    @Override
    public Set<PluralAttribute<J, ?, ?>> getDeclaredPluralAttributes() {
        return (this.declaredPluralAttributes == null) ? Collections.emptySet() : new HashSet<PluralAttribute<J, ?, ?>>(this.declaredPluralAttributes.values());
    }
    
    @Override
    public PluralPersistentAttribute<? super J, ?, ?> findPluralAttribute(final String name) {
        final PluralPersistentAttribute<? super J, ?, ?> attribute = this.findDeclaredPluralAttribute(name);
        if (attribute != null) {
            return attribute;
        }
        if (this.getSuperType() != null) {
            return this.getSuperType().findPluralAttribute(name);
        }
        return null;
    }
    
    @Override
    public PluralPersistentAttribute<J, ?, ?> findDeclaredPluralAttribute(final String name) {
        return (this.declaredPluralAttributes == null) ? null : this.declaredPluralAttributes.get(name);
    }
    
    private <E> void checkTypeForPluralAttributes(final String attributeType, final PluralAttribute<?, ?, ?> attribute, final String name, final Class<E> elementType, final PluralAttribute.CollectionType collectionType) {
        if (attribute == null || (elementType != null && !attribute.getBindableJavaType().equals(elementType)) || attribute.getCollectionType() != collectionType) {
            throw new IllegalArgumentException(attributeType + " named " + name + ((elementType != null) ? /* invokedynamic(!) */ProcyonInvokeDynamicHelper_3.invoke(elementType) : "") + " is not present");
        }
    }
    
    @Override
    public PersistentAttribute<? super J, ?> findConcreteGenericAttribute(final String name) {
        PersistentAttribute<? super J, ?> attribute = this.findDeclaredConcreteGenericAttribute(name);
        if (attribute == null && this.getSuperType() != null) {
            attribute = this.getSuperType().findDeclaredConcreteGenericAttribute(name);
        }
        return attribute;
    }
    
    @Override
    public PersistentAttribute<J, ?> findDeclaredConcreteGenericAttribute(final String name) {
        return (this.declaredConcreteGenericAttributes == null) ? null : this.declaredConcreteGenericAttributes.get(name);
    }
    
    @Override
    public BagPersistentAttribute<? super J, ?> getCollection(final String name) {
        PluralPersistentAttribute<? super J, ?, ?> attribute = this.findPluralAttribute(name);
        if (attribute == null && this.getSuperType() != null) {
            attribute = this.getSuperType().findPluralAttribute(name);
        }
        this.basicCollectionCheck(attribute, name);
        return (BagPersistentAttribute)attribute;
    }
    
    private void basicCollectionCheck(final PluralAttribute<? super J, ?, ?> attribute, final String name) {
        this.checkNotNull("CollectionAttribute", attribute, name);
        if (!BagPersistentAttribute.class.isAssignableFrom(attribute.getClass())) {
            throw new IllegalArgumentException(name + " is not a CollectionAttribute: " + attribute.getClass());
        }
    }
    
    @Override
    public CollectionAttribute<J, ?> getDeclaredCollection(final String name) {
        final PluralPersistentAttribute<? super J, ?, ?> attribute = this.findDeclaredPluralAttribute(name);
        this.basicCollectionCheck(attribute, name);
        return (CollectionAttribute)attribute;
    }
    
    @Override
    public <E> BagPersistentAttribute<? super J, E> getCollection(final String name, final Class<E> elementType) {
        final PluralAttribute<? super J, ?, ?> attribute = this.findPluralAttribute(name);
        this.checkCollectionElementType(attribute, name, elementType);
        return (BagPersistentAttribute)attribute;
    }
    
    private <E> void checkCollectionElementType(final PluralAttribute<?, ?, ?> attribute, final String name, final Class<E> elementType) {
        this.checkTypeForPluralAttributes("CollectionAttribute", attribute, name, elementType, PluralAttribute.CollectionType.COLLECTION);
    }
    
    @Override
    public <E> CollectionAttribute<J, E> getDeclaredCollection(final String name, final Class<E> elementType) {
        final PluralAttribute<? super J, ?, ?> attribute = this.findDeclaredPluralAttribute(name);
        this.checkCollectionElementType(attribute, name, elementType);
        return (CollectionAttribute)attribute;
    }
    
    @Override
    public SetPersistentAttribute<? super J, ?> getSet(final String name) {
        final PluralAttribute<? super J, ?, ?> attribute = this.findPluralAttribute(name);
        this.basicSetCheck(attribute, name);
        return (SetPersistentAttribute)attribute;
    }
    
    private void basicSetCheck(final PluralAttribute<? super J, ?, ?> attribute, final String name) {
        this.checkNotNull("SetAttribute", attribute, name);
        if (!SetPersistentAttribute.class.isAssignableFrom(attribute.getClass())) {
            throw new IllegalArgumentException(name + " is not a SetAttribute: " + attribute.getClass());
        }
    }
    
    @Override
    public SetPersistentAttribute<J, ?> getDeclaredSet(final String name) {
        final PluralPersistentAttribute<? super J, ?, ?> attribute = this.findDeclaredPluralAttribute(name);
        this.basicSetCheck(attribute, name);
        return (SetPersistentAttribute)attribute;
    }
    
    @Override
    public <E> SetAttribute<? super J, E> getSet(final String name, final Class<E> elementType) {
        final PluralAttribute<? super J, ?, ?> attribute = this.findPluralAttribute(name);
        this.checkSetElementType(attribute, name, elementType);
        return (SetAttribute)attribute;
    }
    
    private <E> void checkSetElementType(final PluralAttribute<? super J, ?, ?> attribute, final String name, final Class<E> elementType) {
        this.checkTypeForPluralAttributes("SetAttribute", attribute, name, elementType, PluralAttribute.CollectionType.SET);
    }
    
    @Override
    public <E> SetAttribute<J, E> getDeclaredSet(final String name, final Class<E> elementType) {
        final PluralAttribute<? super J, ?, ?> attribute = this.findDeclaredPluralAttribute(name);
        this.checkSetElementType(attribute, name, elementType);
        return (SetAttribute)attribute;
    }
    
    @Override
    public ListPersistentAttribute<? super J, ?> getList(final String name) {
        final PluralAttribute<? super J, ?, ?> attribute = this.findPluralAttribute(name);
        this.basicListCheck(attribute, name);
        return (ListPersistentAttribute)attribute;
    }
    
    private void basicListCheck(final PluralAttribute<? super J, ?, ?> attribute, final String name) {
        this.checkNotNull("ListAttribute", attribute, name);
        if (!ListPersistentAttribute.class.isAssignableFrom(attribute.getClass())) {
            throw new IllegalArgumentException(name + " is not a ListAttribute: " + attribute.getClass());
        }
    }
    
    @Override
    public ListPersistentAttribute<J, ?> getDeclaredList(final String name) {
        final PluralPersistentAttribute<? super J, ?, ?> attribute = this.findDeclaredPluralAttribute(name);
        this.basicListCheck(attribute, name);
        return (ListPersistentAttribute)attribute;
    }
    
    @Override
    public <E> ListAttribute<? super J, E> getList(final String name, final Class<E> elementType) {
        final PluralAttribute<? super J, ?, ?> attribute = this.findPluralAttribute(name);
        this.checkListElementType(attribute, name, elementType);
        return (ListAttribute)attribute;
    }
    
    private <E> void checkListElementType(final PluralAttribute<? super J, ?, ?> attribute, final String name, final Class<E> elementType) {
        this.checkTypeForPluralAttributes("ListAttribute", attribute, name, elementType, PluralAttribute.CollectionType.LIST);
    }
    
    @Override
    public <E> ListAttribute<J, E> getDeclaredList(final String name, final Class<E> elementType) {
        final PluralAttribute<? super J, ?, ?> attribute = this.findDeclaredPluralAttribute(name);
        this.checkListElementType(attribute, name, elementType);
        return (ListAttribute)attribute;
    }
    
    @Override
    public MapPersistentAttribute<? super J, ?, ?> getMap(final String name) {
        final PluralAttribute<? super J, ?, ?> attribute = this.findPluralAttribute(name);
        this.basicMapCheck(attribute, name);
        return (MapPersistentAttribute)attribute;
    }
    
    private void basicMapCheck(final PluralAttribute<? super J, ?, ?> attribute, final String name) {
        this.checkNotNull("MapAttribute", attribute, name);
        if (!MapAttribute.class.isAssignableFrom(attribute.getClass())) {
            throw new IllegalArgumentException(name + " is not a MapAttribute: " + attribute.getClass());
        }
    }
    
    @Override
    public MapPersistentAttribute<J, ?, ?> getDeclaredMap(final String name) {
        final PluralPersistentAttribute<? super J, ?, ?> attribute = this.findDeclaredPluralAttribute(name);
        this.basicMapCheck(attribute, name);
        return (MapPersistentAttribute)attribute;
    }
    
    @Override
    public <K, V> MapAttribute<? super J, K, V> getMap(final String name, final Class<K> keyType, final Class<V> valueType) {
        final PluralAttribute<? super J, ?, ?> attribute = this.findPluralAttribute(name);
        this.checkMapValueType(attribute, name, valueType);
        final MapAttribute<? super J, K, V> mapAttribute = (MapAttribute)attribute;
        this.checkMapKeyType(mapAttribute, name, keyType);
        return mapAttribute;
    }
    
    private <V> void checkMapValueType(final PluralAttribute<? super J, ?, ?> attribute, final String name, final Class<V> valueType) {
        this.checkTypeForPluralAttributes("MapAttribute", attribute, name, valueType, PluralAttribute.CollectionType.MAP);
    }
    
    private <K, V> void checkMapKeyType(final MapAttribute<? super J, K, V> mapAttribute, final String name, final Class<K> keyType) {
        if (mapAttribute.getKeyJavaType() != keyType) {
            throw new IllegalArgumentException("MapAttribute named " + name + " does not support a key of type " + keyType);
        }
    }
    
    @Override
    public <K, V> MapAttribute<J, K, V> getDeclaredMap(final String name, final Class<K> keyType, final Class<V> valueType) {
        final PluralPersistentAttribute<? super J, ?, ?> attribute = this.findDeclaredPluralAttribute(name);
        this.checkMapValueType(attribute, name, valueType);
        final MapAttribute<J, K, V> mapAttribute = (MapAttribute)attribute;
        this.checkMapKeyType(mapAttribute, name, keyType);
        return mapAttribute;
    }
    
    protected Object writeReplace() throws ObjectStreamException {
        return new SerialForm(this.metamodel, this.getJavaType());
    }
    
    @Override
    public InFlightAccess<J> getInFlightAccess() {
        if (this.inFlightAccess == null) {
            throw new IllegalStateException("Type has been locked");
        }
        return this.inFlightAccess;
    }
    
    @Override
    public String toString() {
        return this.getClass().getSimpleName() + "[" + this.hibernateTypeName;
    }
    
    private static class SerialForm implements Serializable
    {
        private final JpaMetamodel jpaMetamodel;
        private final Class<?> typeClass;
        
        public SerialForm(final JpaMetamodel jpaMetamodel, final Class<?> typeClass) {
            this.jpaMetamodel = jpaMetamodel;
            this.typeClass = typeClass;
        }
        
        private Object readResolve() {
            return this.jpaMetamodel.managedType(this.typeClass);
        }
    }
    
    protected class InFlightAccessImpl implements InFlightAccess<J>
    {
        @Override
        public void addAttribute(final PersistentAttribute<J, ?> attribute) {
            if (attribute instanceof SingularPersistentAttribute) {
                AbstractManagedType.this.declaredSingularAttributes.put(attribute.getName(), (SingularPersistentAttribute)attribute);
            }
            else {
                if (!(attribute instanceof PluralPersistentAttribute)) {
                    throw new IllegalArgumentException("Unable to classify attribute as singular or plural [" + attribute + "] for `" + this);
                }
                if (AbstractManagedType.this.declaredPluralAttributes == null) {
                    AbstractManagedType.this.declaredPluralAttributes = new HashMap<String, PluralPersistentAttribute<J, ?, ?>>();
                }
                AbstractManagedType.this.declaredPluralAttributes.put(attribute.getName(), (PluralPersistentAttribute)attribute);
            }
        }
        
        @Override
        public void addConcreteGenericAttribute(final PersistentAttribute<J, ?> attribute) {
            if (AbstractManagedType.this.declaredConcreteGenericAttributes == null) {
                AbstractManagedType.this.declaredConcreteGenericAttributes = new HashMap<String, PersistentAttribute<J, ?>>();
            }
            AbstractManagedType.this.declaredConcreteGenericAttributes.put(attribute.getName(), attribute);
        }
        
        @Override
        public void finishUp() {
            AbstractManagedType.this.inFlightAccess = null;
        }
    }
    
    // This helper class was generated by Procyon to approximate the behavior of an
    // 'invokedynamic' instruction that it doesn't know how to interpret.
    private static final class ProcyonInvokeDynamicHelper_2
    {
        private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
        private static MethodHandle handle;
        private static volatile int fence;
        
        private static MethodHandle handle() {
            final MethodHandle handle = ProcyonInvokeDynamicHelper_2.handle;
            if (handle != null)
                return handle;
            return ProcyonInvokeDynamicHelper_2.ensureHandle();
        }
        
        private static MethodHandle ensureHandle() {
            ProcyonInvokeDynamicHelper_2.fence = 0;
            MethodHandle handle = ProcyonInvokeDynamicHelper_2.handle;
            if (handle == null) {
                MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_2.LOOKUP;
                try {
                    handle = ((CallSite)StringConcatFactory.makeConcatWithConstants(lookup, "makeConcatWithConstants", MethodType.methodType(String.class, String.class), " and of type \u0001")).dynamicInvoker();
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
                ProcyonInvokeDynamicHelper_2.fence = 1;
                ProcyonInvokeDynamicHelper_2.handle = handle;
                ProcyonInvokeDynamicHelper_2.fence = 0;
            }
            return handle;
        }
        
        private static String invoke(String p0) {
            try {
                return ProcyonInvokeDynamicHelper_2.handle().invokeExact(p0);
            }
            catch (Throwable t) {
                throw new UndeclaredThrowableException(t);
            }
        }
    }
    
    // This helper class was generated by Procyon to approximate the behavior of an
    // 'invokedynamic' instruction that it doesn't know how to interpret.
    private static final class ProcyonInvokeDynamicHelper_3
    {
        private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
        private static MethodHandle handle;
        private static volatile int fence;
        
        private static MethodHandle handle() {
            final MethodHandle handle = ProcyonInvokeDynamicHelper_3.handle;
            if (handle != null)
                return handle;
            return ProcyonInvokeDynamicHelper_3.ensureHandle();
        }
        
        private static MethodHandle ensureHandle() {
            ProcyonInvokeDynamicHelper_3.fence = 0;
            MethodHandle handle = ProcyonInvokeDynamicHelper_3.handle;
            if (handle == null) {
                MethodHandles.Lookup lookup = ProcyonInvokeDynamicHelper_3.LOOKUP;
                try {
                    handle = ((CallSite)StringConcatFactory.makeConcatWithConstants(lookup, "makeConcatWithConstants", MethodType.methodType(String.class, Class.class), " and of element type \u0001")).dynamicInvoker();
                }
                catch (Throwable t) {
                    throw new UndeclaredThrowableException(t);
                }
                ProcyonInvokeDynamicHelper_3.fence = 1;
                ProcyonInvokeDynamicHelper_3.handle = handle;
                ProcyonInvokeDynamicHelper_3.fence = 0;
            }
            return handle;
        }
        
        private static String invoke(Class p0) {
            try {
                return ProcyonInvokeDynamicHelper_3.handle().invokeExact(p0);
            }
            catch (Throwable t) {
                throw new UndeclaredThrowableException(t);
            }
        }
    }
}
