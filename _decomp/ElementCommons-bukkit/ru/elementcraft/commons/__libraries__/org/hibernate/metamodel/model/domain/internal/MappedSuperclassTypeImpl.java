// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityIdentifierMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.mapping.MappedSuperclass;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.IdentifiableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.MappedSuperclassDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.AbstractIdentifiableType;

public class MappedSuperclassTypeImpl<J> extends AbstractIdentifiableType<J> implements MappedSuperclassDomainType<J>
{
    public MappedSuperclassTypeImpl(final String name, final boolean hasIdClass, final boolean hasIdProperty, final boolean hasVersion, final JavaType<J> javaType, final IdentifiableDomainType<? super J> superType, final JpaMetamodelImplementor jpaMetamodel) {
        super(name, javaType, superType, hasIdClass, hasIdProperty, hasVersion, jpaMetamodel);
    }
    
    public MappedSuperclassTypeImpl(final JavaType<J> javaType, final MappedSuperclass mappedSuperclass, final IdentifiableDomainType<? super J> superType, final JpaMetamodelImplementor jpaMetamodel) {
        this(javaType.getTypeName(), mappedSuperclass.getDeclaredIdentifierMapper() != null || (superType != null && superType.hasIdClass()), mappedSuperclass.hasIdentifierProperty(), mappedSuperclass.isVersioned(), javaType, superType, jpaMetamodel);
    }
    
    @Override
    public String getPathName() {
        return this.getTypeName();
    }
    
    @Override
    public MappedSuperclassDomainType<J> getSqmPathType() {
        return this;
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        final PersistentAttribute<?, ?> attribute = this.findAttribute(name);
        if (attribute != null) {
            return (SqmPathSource)attribute;
        }
        if ("id".equalsIgnoreCase(name) && this.hasIdClass()) {
            return this.getIdentifierDescriptor();
        }
        return null;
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
        return Type.PersistenceType.MAPPED_SUPERCLASS;
    }
    
    @Override
    protected boolean isIdMappingRequired() {
        return false;
    }
    
    @Override
    public SqmPath<J> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        throw new UnsupportedMappingException("MappedSuperclassType cannot be used to create an SqmPath - that would be an SqmFrom which are created directly");
    }
}
