// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPluralValuedSimplePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SimpleDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmMappingModelHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.MetadataContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.CollectionClassification;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;

public abstract class AbstractPluralAttribute<D, C, E> extends AbstractAttribute<D, C, E> implements PluralPersistentAttribute<D, C, E>, Serializable
{
    private final CollectionClassification classification;
    private final SqmPathSource<E> elementPathSource;
    
    protected AbstractPluralAttribute(final PluralAttributeBuilder<D, C, E, ?> builder, final MetadataContext metadataContext) {
        super(builder.getDeclaringType(), builder.getProperty().getName(), builder.getCollectionJavaType(), builder.getAttributeClassification(), builder.getValueType(), builder.getMember(), metadataContext);
        this.classification = builder.getCollectionClassification();
        this.elementPathSource = SqmMappingModelHelper.resolveSqmPathSource(CollectionPart.Nature.ELEMENT.getName(), builder.getValueType(), Bindable.BindableType.PLURAL_ATTRIBUTE, builder.isGeneric());
    }
    
    @Override
    public String getPathName() {
        return this.getName();
    }
    
    @Override
    public CollectionClassification getCollectionClassification() {
        return this.classification;
    }
    
    @Override
    public SqmPathSource<E> getElementPathSource() {
        return this.elementPathSource;
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        if (CollectionPart.Nature.ELEMENT.getName().equals(name)) {
            return this.elementPathSource;
        }
        return this.elementPathSource.findSubPathSource(name);
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name, final JpaMetamodelImplementor metamodel) {
        if (CollectionPart.Nature.ELEMENT.getName().equals(name)) {
            return this.elementPathSource;
        }
        return this.elementPathSource.findSubPathSource(name, metamodel);
    }
    
    @Override
    public SqmPathSource<?> getIntermediatePathSource(final SqmPathSource<?> pathSource) {
        return pathSource.getPathName().equals(this.elementPathSource.getPathName()) ? null : this.elementPathSource;
    }
    
    @Override
    public PluralAttribute.CollectionType getCollectionType() {
        return this.getCollectionClassification().toJpaClassification();
    }
    
    @Override
    public JavaType<E> getExpressibleJavaType() {
        return this.getElementType().getExpressibleJavaType();
    }
    
    @Override
    public SimpleDomainType<E> getElementType() {
        return this.getValueGraphType();
    }
    
    @Override
    public Class<C> getJavaType() {
        return this.getAttributeJavaType().getJavaTypeClass();
    }
    
    @Override
    public SimpleDomainType<E> getValueGraphType() {
        return (SimpleDomainType)super.getValueGraphType();
    }
    
    @Override
    public SimpleDomainType<?> getKeyGraphType() {
        return null;
    }
    
    @Override
    public boolean isAssociation() {
        return this.getPersistentAttributeType() == Attribute.PersistentAttributeType.ONE_TO_MANY || this.getPersistentAttributeType() == Attribute.PersistentAttributeType.MANY_TO_MANY;
    }
    
    @Override
    public boolean isCollection() {
        return true;
    }
    
    @Override
    public Bindable.BindableType getBindableType() {
        return Bindable.BindableType.PLURAL_ATTRIBUTE;
    }
    
    @Override
    public Class<E> getBindableJavaType() {
        return this.getElementType().getJavaType();
    }
    
    @Override
    public SqmPath<E> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        return new SqmPluralValuedSimplePath<E>(PathHelper.append(lhs, this, intermediatePathSource), (PluralPersistentAttribute<?, E, ?>)this, lhs, lhs.nodeBuilder());
    }
    
    @Override
    public NavigablePath createNavigablePath(final SqmPath<?> parent, final String alias) {
        if (parent == null) {
            throw new IllegalArgumentException("`lhs` cannot be null for a sub-navigable reference - " + this.getName());
        }
        final SqmPathSource<?> parentPathSource = parent.getResolvedModel();
        NavigablePath navigablePath = parent.getNavigablePath();
        if (parentPathSource instanceof PluralPersistentAttribute) {
            navigablePath = navigablePath.append(CollectionPart.Nature.ELEMENT.getName());
        }
        final DomainType<?> parentType = parentPathSource.getSqmPathType();
        if (parentType != this.getDeclaringType() && parentType instanceof EntityDomainType && ((EntityDomainType)parentType).findPluralAttribute(this.getName()) == null) {
            navigablePath = navigablePath.treatAs(this.getDeclaringType().getTypeName());
        }
        return SqmCreationHelper.buildSubNavigablePath(navigablePath, this.getName(), alias);
    }
    
    @Override
    public boolean isGeneric() {
        return this.elementPathSource.isGeneric();
    }
}
