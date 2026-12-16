// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.IdentifiableType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.IdentifiableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SimpleDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.RepresentationMode;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.MapAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ListAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SetAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.CollectionAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import java.util.HashSet;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;
import java.util.function.Consumer;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import java.util.Iterator;
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Collections;
import java.util.Collection;
import java.util.TreeSet;
import java.util.function.Function;
import java.util.Comparator;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import java.util.Map;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;

public class SqmPolymorphicRootDescriptor<T> implements EntityDomainType<T>
{
    private final Set<EntityDomainType<? extends T>> implementors;
    private final Map<String, PersistentAttribute<? super T, ?>> commonAttributes;
    private final JavaType<T> polymorphicJavaType;
    
    public SqmPolymorphicRootDescriptor(final JavaType<T> polymorphicJavaType, final Set<EntityDomainType<? extends T>> implementors) {
        this.polymorphicJavaType = polymorphicJavaType;
        final TreeSet<EntityDomainType<? extends T>> treeSet = new TreeSet<EntityDomainType<? extends T>>(Comparator.comparing((Function<? super EntityDomainType<? extends T>, ? extends Comparable>)ManagedDomainType::getTypeName));
        treeSet.addAll(implementors);
        this.implementors = treeSet;
        this.commonAttributes = Collections.unmodifiableMap((Map<? extends String, ? extends PersistentAttribute<? super T, ?>>)this.inferCommonAttributes(implementors));
    }
    
    private Map<String, PersistentAttribute<? super T, ?>> inferCommonAttributes(final Set<EntityDomainType<? extends T>> implementors) {
        final Map<String, PersistentAttribute<? super T, ?>> workMap = new HashMap<String, PersistentAttribute<? super T, ?>>();
        final ArrayList<EntityDomainType<?>> implementorsList = new ArrayList<EntityDomainType<?>>(implementors);
        final EntityDomainType<?> firstImplementor = implementorsList.get(0);
        if (implementorsList.size() == 1) {
            firstImplementor.visitAttributes(attribute -> workMap.put(attribute.getName(), this.promote(attribute)));
        }
        else {
            final List<EntityDomainType<?>> subList = implementorsList.subList(1, implementors.size() - 1);
            firstImplementor.visitAttributes(attribute -> {
                if (isACommonAttribute(subList, attribute)) {
                    workMap.put(attribute.getName(), this.promote(attribute));
                }
                return;
            });
        }
        return workMap;
    }
    
    private PersistentAttribute<? super T, ?> promote(final PersistentAttribute<?, ?> attribute) {
        return (PersistentAttribute<? super T, ?>)attribute;
    }
    
    private static boolean isACommonAttribute(final List<EntityDomainType<?>> subList, final PersistentAttribute<?, ?> attribute) {
        for (final EntityDomainType<?> navigable : subList) {
            if (navigable.findAttribute(attribute.getName()) == null) {
                return false;
            }
        }
        return true;
    }
    
    public Set<EntityDomainType<? extends T>> getImplementors() {
        return this.implementors;
    }
    
    @Override
    public String getName() {
        return this.polymorphicJavaType.getTypeName();
    }
    
    @Override
    public String getHibernateEntityName() {
        return this.getName();
    }
    
    @Override
    public String getTypeName() {
        return this.getName();
    }
    
    @Override
    public String getPathName() {
        return this.getName();
    }
    
    @Override
    public DomainType<T> getSqmPathType() {
        return this;
    }
    
    @Override
    public Bindable.BindableType getBindableType() {
        return Bindable.BindableType.ENTITY_TYPE;
    }
    
    @Override
    public Class<T> getBindableJavaType() {
        return this.polymorphicJavaType.getJavaTypeClass();
    }
    
    @Override
    public Type.PersistenceType getPersistenceType() {
        return Type.PersistenceType.ENTITY;
    }
    
    @Override
    public Class<T> getJavaType() {
        return this.getBindableJavaType();
    }
    
    @Override
    public JavaType<T> getExpressibleJavaType() {
        return this.polymorphicJavaType;
    }
    
    @Override
    public PersistentAttribute<? super T, ?> findAttribute(final String name) {
        return this.commonAttributes.get(name);
    }
    
    @Override
    public PersistentAttribute<?, ?> findSubTypesAttribute(final String name) {
        return this.commonAttributes.get(name);
    }
    
    @Override
    public PersistentAttribute<? super T, ?> findAttributeInSuperTypes(final String name) {
        return null;
    }
    
    @Override
    public void visitAttributes(final Consumer<? super PersistentAttribute<? super T, ?>> action) {
        this.commonAttributes.values().forEach(action);
    }
    
    @Override
    public void visitDeclaredAttributes(final Consumer<? super PersistentAttribute<T, ?>> action) {
    }
    
    @Override
    public PersistentAttribute<? super T, ?> getAttribute(final String name) {
        final PersistentAttribute<? super T, ?> attribute = this.findAttribute(name);
        if (attribute == null) {
            throw new IllegalArgumentException();
        }
        return attribute;
    }
    
    @Override
    public PersistentAttribute<T, ?> getDeclaredAttribute(final String name) {
        throw new IllegalArgumentException();
    }
    
    @Override
    public SingularPersistentAttribute<? super T, ?> findSingularAttribute(final String name) {
        return (SingularPersistentAttribute)this.findAttribute(name);
    }
    
    @Override
    public PluralPersistentAttribute<? super T, ?, ?> findPluralAttribute(final String name) {
        return (PluralPersistentAttribute)this.findAttribute(name);
    }
    
    @Override
    public PersistentAttribute<? super T, ?> findConcreteGenericAttribute(final String name) {
        return null;
    }
    
    @Override
    public PersistentAttribute<T, ?> findDeclaredAttribute(final String name) {
        return null;
    }
    
    @Override
    public SingularPersistentAttribute<T, ?> findDeclaredSingularAttribute(final String name) {
        return null;
    }
    
    @Override
    public PluralPersistentAttribute<T, ?, ?> findDeclaredPluralAttribute(final String name) {
        return null;
    }
    
    @Override
    public PersistentAttribute<T, ?> findDeclaredConcreteGenericAttribute(final String name) {
        return null;
    }
    
    @Override
    public Set<Attribute<? super T, ?>> getAttributes() {
        return new HashSet<Attribute<? super T, ?>>(this.commonAttributes.values());
    }
    
    @Override
    public Set<Attribute<T, ?>> getDeclaredAttributes() {
        return Collections.emptySet();
    }
    
    @Override
    public <Y> SingularAttribute<? super T, Y> getSingularAttribute(final String name, final Class<Y> type) {
        return (SingularAttribute)this.getAttribute(name);
    }
    
    @Override
    public <Y> SingularAttribute<T, Y> getDeclaredSingularAttribute(final String name, final Class<Y> type) {
        return (SingularAttribute)this.getDeclaredAttribute(name);
    }
    
    @Override
    public Set<SingularAttribute<? super T, ?>> getSingularAttributes() {
        final Set<SingularAttribute<? super T, ?>> singularAttributes = new HashSet<SingularAttribute<? super T, ?>>();
        for (final PersistentAttribute<? super T, ?> attribute : this.commonAttributes.values()) {
            if (attribute instanceof SingularAttribute) {
                singularAttributes.add((SingularPersistentAttribute)attribute);
            }
        }
        return singularAttributes;
    }
    
    @Override
    public Set<SingularAttribute<T, ?>> getDeclaredSingularAttributes() {
        return Collections.emptySet();
    }
    
    @Override
    public <E> CollectionAttribute<? super T, E> getCollection(final String name, final Class<E> elementType) {
        return (CollectionAttribute)this.getAttribute(name);
    }
    
    @Override
    public <E> CollectionAttribute<T, E> getDeclaredCollection(final String name, final Class<E> elementType) {
        throw new IllegalArgumentException();
    }
    
    @Override
    public <E> SetAttribute<? super T, E> getSet(final String name, final Class<E> elementType) {
        return (SetAttribute)this.getAttribute(name);
    }
    
    @Override
    public <E> SetAttribute<T, E> getDeclaredSet(final String name, final Class<E> elementType) {
        throw new IllegalArgumentException();
    }
    
    @Override
    public <E> ListAttribute<? super T, E> getList(final String name, final Class<E> elementType) {
        return (ListAttribute)this.getAttribute(name);
    }
    
    @Override
    public <E> ListAttribute<T, E> getDeclaredList(final String name, final Class<E> elementType) {
        throw new IllegalArgumentException();
    }
    
    @Override
    public <K, V> MapAttribute<? super T, K, V> getMap(final String name, final Class<K> keyType, final Class<V> valueType) {
        return (MapAttribute)this.getAttribute(name);
    }
    
    @Override
    public <K, V> MapAttribute<T, K, V> getDeclaredMap(final String name, final Class<K> keyType, final Class<V> valueType) {
        throw new IllegalArgumentException();
    }
    
    @Override
    public Set<PluralAttribute<? super T, ?, ?>> getPluralAttributes() {
        final Set<PluralAttribute<? super T, ?, ?>> pluralAttributes = new HashSet<PluralAttribute<? super T, ?, ?>>();
        for (final PersistentAttribute<? super T, ?> attribute : this.commonAttributes.values()) {
            if (attribute instanceof PluralAttribute) {
                pluralAttributes.add((PluralPersistentAttribute)attribute);
            }
        }
        return pluralAttributes;
    }
    
    @Override
    public Set<PluralAttribute<T, ?, ?>> getDeclaredPluralAttributes() {
        return Collections.emptySet();
    }
    
    @Override
    public SingularAttribute<? super T, ?> getSingularAttribute(final String name) {
        return (SingularPersistentAttribute)this.getAttribute(name);
    }
    
    @Override
    public SingularAttribute<T, ?> getDeclaredSingularAttribute(final String name) {
        throw new IllegalArgumentException();
    }
    
    @Override
    public CollectionAttribute<? super T, ?> getCollection(final String name) {
        return (CollectionAttribute)this.getAttribute(name);
    }
    
    @Override
    public CollectionAttribute<T, ?> getDeclaredCollection(final String name) {
        throw new IllegalArgumentException();
    }
    
    @Override
    public SetAttribute<? super T, ?> getSet(final String name) {
        return (SetAttribute)this.getAttribute(name);
    }
    
    @Override
    public SetAttribute<T, ?> getDeclaredSet(final String name) {
        throw new IllegalArgumentException();
    }
    
    @Override
    public ListAttribute<? super T, ?> getList(final String name) {
        return (ListAttribute)this.getAttribute(name);
    }
    
    @Override
    public ListAttribute<T, ?> getDeclaredList(final String name) {
        throw new IllegalArgumentException();
    }
    
    @Override
    public MapAttribute<? super T, ?, ?> getMap(final String name) {
        return (MapAttribute)this.getAttribute(name);
    }
    
    @Override
    public MapAttribute<T, ?, ?> getDeclaredMap(final String name) {
        throw new IllegalArgumentException();
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        return (SqmPathSource)this.findAttribute(name);
    }
    
    @Override
    public SqmPath<T> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public RepresentationMode getRepresentationMode() {
        return RepresentationMode.POJO;
    }
    
    @Override
    public SqmPathSource<?> getIdentifierDescriptor() {
        return null;
    }
    
    @Override
    public <Y> SingularPersistentAttribute<? super T, Y> getId(final Class<Y> type) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <Y> SingularPersistentAttribute<T, Y> getDeclaredId(final Class<Y> type) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <Y> SingularPersistentAttribute<? super T, Y> getVersion(final Class<Y> type) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public <Y> SingularPersistentAttribute<T, Y> getDeclaredVersion(final Class<Y> type) {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Set<SingularAttribute<? super T, ?>> getIdClassAttributes() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public SimpleDomainType<?> getIdType() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public IdentifiableDomainType<? super T> getSupertype() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean hasIdClass() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public SingularPersistentAttribute<? super T, ?> findIdAttribute() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void visitIdClassAttributes(final Consumer<SingularPersistentAttribute<? super T, ?>> action) {
    }
    
    @Override
    public SingularPersistentAttribute<? super T, ?> findVersionAttribute() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public List<? extends SingularPersistentAttribute<? super T, ?>> findNaturalIdAttributes() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean hasSingleIdAttribute() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public boolean hasVersionAttribute() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public ManagedDomainType<? super T> getSuperType() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public Collection<? extends EntityDomainType<? extends T>> getSubTypes() {
        throw new UnsupportedOperationException();
    }
    
    @Override
    public void addSubType(final ManagedDomainType<? extends T> subType) {
        throw new UnsupportedOperationException();
    }
}
