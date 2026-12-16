// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.UnsupportedMappingException;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.EntityDiscriminatorMapping;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import java.util.Collection;
import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.SingularAttribute;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EmbeddableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.AbstractManagedType;

public class EmbeddableTypeImpl<J> extends AbstractManagedType<J> implements EmbeddableDomainType<J>, Serializable
{
    private final boolean isDynamic;
    private final EmbeddedDiscriminatorSqmPathSource<?> discriminatorPathSource;
    
    public EmbeddableTypeImpl(final JavaType<J> javaType, final ManagedDomainType<? super J> superType, final DomainType<?> discriminatorType, final boolean isDynamic, final JpaMetamodelImplementor domainMetamodel) {
        super(javaType.getTypeName(), javaType, superType, domainMetamodel);
        this.isDynamic = isDynamic;
        if (discriminatorType == null) {
            this.discriminatorPathSource = null;
        }
        else {
            this.discriminatorPathSource = new EmbeddedDiscriminatorSqmPathSource<Object>(discriminatorType, this);
        }
    }
    
    @Override
    public Type.PersistenceType getPersistenceType() {
        return Type.PersistenceType.EMBEDDABLE;
    }
    
    @Override
    public int getTupleLength() {
        int count = 0;
        for (final SingularAttribute<? super J, ?> attribute : this.getSingularAttributes()) {
            count += ((DomainType)attribute.getType()).getTupleLength();
        }
        return count;
    }
    
    @Override
    public Collection<? extends EmbeddableDomainType<? extends J>> getSubTypes() {
        return (Collection<? extends EmbeddableDomainType<? extends J>>)super.getSubTypes();
    }
    
    @Override
    public String getPathName() {
        return this.getTypeName();
    }
    
    @Override
    public EmbeddableDomainType<J> getSqmPathType() {
        return this;
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        final PersistentAttribute<? super J, ?> attribute = this.getSqmPathType().findAttribute(name);
        if (attribute != null) {
            return (SqmPathSource)attribute;
        }
        final PersistentAttribute<?, ?> subtypeAttribute = this.findSubTypesAttribute(name);
        if (subtypeAttribute != null) {
            return (SqmPathSource)subtypeAttribute;
        }
        if (EntityDiscriminatorMapping.matchesRoleName(name)) {
            return this.discriminatorPathSource;
        }
        return null;
    }
    
    @Override
    public SqmPath<J> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        throw new UnsupportedMappingException("EmbeddableType cannot be used to create an SqmPath");
    }
    
    @Override
    public Bindable.BindableType getBindableType() {
        return Bindable.BindableType.SINGULAR_ATTRIBUTE;
    }
}
