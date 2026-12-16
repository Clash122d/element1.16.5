// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import java.io.ObjectStreamException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.JpaMetamodel;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import java.util.Collection;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.PathException;
import java.util.Locale;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.PersistentClass;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.DiscriminatorMetadata;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityMappingType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.StandardBasicTypes;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.persister.entity.Queryable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.IdentifiableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.AbstractIdentifiableType;

public class EntityTypeImpl<J> extends AbstractIdentifiableType<J> implements EntityDomainType<J>, Serializable
{
    private final String jpaEntityName;
    private final JpaMetamodelImplementor metamodel;
    private final SqmPathSource<?> discriminatorPathSource;
    
    public EntityTypeImpl(final String entityName, final String jpaEntityName, final boolean hasIdClass, final boolean hasIdProperty, final boolean hasVersion, final JavaType<J> javaType, final IdentifiableDomainType<? super J> superType, final JpaMetamodelImplementor metamodel) {
        super(entityName, javaType, superType, hasIdClass, hasIdProperty, hasVersion, metamodel);
        this.jpaEntityName = jpaEntityName;
        this.metamodel = metamodel;
        final Queryable entityDescriptor = (Queryable)metamodel.getMappingMetamodel().getEntityDescriptor(this.getHibernateEntityName());
        final DiscriminatorMetadata discriminatorMetadata = entityDescriptor.getTypeDiscriminatorMetadata();
        DomainType discriminatorType;
        if (discriminatorMetadata != null) {
            discriminatorType = (DomainType)discriminatorMetadata.getResolutionType();
        }
        else {
            discriminatorType = metamodel.getTypeConfiguration().getBasicTypeRegistry().resolve(StandardBasicTypes.STRING);
        }
        this.discriminatorPathSource = ((discriminatorType == null) ? null : new EntityDiscriminatorSqmPathSource<Object>(discriminatorType, this, entityDescriptor));
    }
    
    public EntityTypeImpl(final JavaType<J> javaType, final IdentifiableDomainType<? super J> superType, final PersistentClass persistentClass, final JpaMetamodelImplementor metamodel) {
        this(persistentClass.getEntityName(), persistentClass.getJpaEntityName(), persistentClass.getDeclaredIdentifierMapper() != null || (superType != null && superType.hasIdClass()), persistentClass.hasIdentifierProperty(), persistentClass.isVersioned(), javaType, superType, metamodel);
    }
    
    public EntityTypeImpl(final JavaType<J> javaTypeDescriptor, final JpaMetamodelImplementor metamodel) {
        super(javaTypeDescriptor.getJavaTypeClass().getName(), javaTypeDescriptor, null, false, false, false, metamodel);
        this.jpaEntityName = javaTypeDescriptor.getJavaTypeClass().getName();
        this.metamodel = metamodel;
        this.discriminatorPathSource = null;
    }
    
    @Override
    public String getName() {
        return this.jpaEntityName;
    }
    
    @Override
    public String getHibernateEntityName() {
        return super.getTypeName();
    }
    
    @Override
    public String getPathName() {
        return this.getHibernateEntityName();
    }
    
    @Override
    public EntityDomainType<J> getSqmPathType() {
        return this;
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        final PersistentAttribute<? super J, ?> attribute = this.findAttribute(name);
        if (attribute != null) {
            return (SqmPathSource)attribute;
        }
        if (EntityIdentifierMapping.matchesRoleName(name)) {
            return this.hasSingleIdAttribute() ? this.findIdAttribute() : this.getIdentifierDescriptor();
        }
        if (EntityDiscriminatorMapping.matchesRoleName(name)) {
            return this.discriminatorPathSource;
        }
        return null;
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name, final JpaMetamodelImplementor metamodel) {
        final PersistentAttribute<? super J, ?> attribute = super.findAttribute(name);
        if (attribute != null) {
            return (SqmPathSource)attribute;
        }
        final PersistentAttribute<?, ?> subtypeAttribute = this.findSubtypeAttribute(name, metamodel);
        if (subtypeAttribute != null) {
            return (SqmPathSource)subtypeAttribute;
        }
        if (EntityIdentifierMapping.matchesRoleName(name)) {
            return this.hasSingleIdAttribute() ? this.findIdAttribute() : this.getIdentifierDescriptor();
        }
        if (EntityDiscriminatorMapping.matchesRoleName(name)) {
            return this.discriminatorPathSource;
        }
        return null;
    }
    
    private PersistentAttribute<?, ?> findSubtypeAttribute(final String name, final JpaMetamodelImplementor metamodel) {
        PersistentAttribute<?, ?> subtypeAttribute = null;
        for (final ManagedDomainType<?> subtype : this.getSubTypes()) {
            final PersistentAttribute<?, ?> candidate = subtype.findSubTypesAttribute(name);
            if (candidate != null) {
                if (subtypeAttribute != null && !DomainModelHelper.isCompatible(subtypeAttribute, candidate, metamodel)) {
                    throw new PathException(String.format(Locale.ROOT, "Could not resolve attribute '%s' of '%s' due to the attribute being declared in multiple subtypes '%s' and '%s'", name, this.getTypeName(), subtypeAttribute.getDeclaringType().getTypeName(), candidate.getDeclaringType().getTypeName()));
                }
                subtypeAttribute = candidate;
            }
        }
        return subtypeAttribute;
    }
    
    @Override
    public PersistentAttribute<? super J, ?> findAttribute(final String name) {
        final PersistentAttribute<? super J, ?> attribute = super.findAttribute(name);
        if (attribute != null) {
            return attribute;
        }
        if (EntityIdentifierMapping.matchesRoleName(name)) {
            return this.findIdAttribute();
        }
        return null;
    }
    
    @Override
    public Bindable.BindableType getBindableType() {
        return Bindable.BindableType.ENTITY_TYPE;
    }
    
    @Override
    public Type.PersistenceType getPersistenceType() {
        return Type.PersistenceType.ENTITY;
    }
    
    @Override
    public IdentifiableDomainType<? super J> getSuperType() {
        return super.getSuperType();
    }
    
    @Override
    public Collection<? extends EntityDomainType<? extends J>> getSubTypes() {
        return (Collection<? extends EntityDomainType<? extends J>>)super.getSubTypes();
    }
    
    @Override
    public String toString() {
        return this.getName();
    }
    
    @Override
    public SqmPath<J> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        throw new UnsupportedMappingException("EntityType cannot be used to create an SqmPath - that would be an SqmFrom which are created directly");
    }
    
    @Override
    protected Object writeReplace() throws ObjectStreamException {
        return new SerialForm(this.metamodel, this.getHibernateEntityName());
    }
    
    private static class SerialForm implements Serializable
    {
        private final JpaMetamodel jpaMetamodel;
        private final String hibernateEntityName;
        
        public SerialForm(final JpaMetamodel jpaMetamodel, final String hibernateEntityName) {
            this.jpaMetamodel = jpaMetamodel;
            this.hibernateEntityName = hibernateEntityName;
        }
        
        private Object readResolve() {
            return this.jpaMetamodel.entity(this.hibernateEntityName);
        }
    }
}
