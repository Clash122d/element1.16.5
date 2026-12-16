// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.spi.EntityIdentifierNavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.EntityDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.mapping.CollectionPart;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSingularJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.SemanticException;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.AnyMappingDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.spi.JpaMetamodelImplementor;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.IdentifiableDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SimpleDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.internal.SqmMappingModelHelper;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.MetadataContext;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.AttributeClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;

public class SingularAttributeImpl<D, J> extends AbstractAttribute<D, J, J> implements SingularPersistentAttribute<D, J>, Serializable
{
    private final boolean isIdentifier;
    private final boolean isVersion;
    private final boolean isOptional;
    private final SqmPathSource<J> sqmPathSource;
    
    public SingularAttributeImpl(final ManagedDomainType<D> declaringType, final String name, final AttributeClassification attributeClassification, final DomainType<J> attributeType, final JavaType<?> relationalJavaType, final Member member, final boolean isIdentifier, final boolean isVersion, final boolean isOptional, final boolean isGeneric, final MetadataContext metadataContext) {
        super(declaringType, name, attributeType.getExpressibleJavaType(), attributeClassification, attributeType, member, metadataContext);
        this.isIdentifier = isIdentifier;
        this.isVersion = isVersion;
        this.isOptional = isOptional;
        this.sqmPathSource = SqmMappingModelHelper.resolveSqmPathSource(name, this, attributeType, relationalJavaType, Bindable.BindableType.SINGULAR_ATTRIBUTE, isGeneric);
    }
    
    @Override
    public String getPathName() {
        return this.getName();
    }
    
    @Override
    public JavaType<J> getExpressibleJavaType() {
        return this.sqmPathSource.getExpressibleJavaType();
    }
    
    @Override
    public SimpleDomainType<J> getSqmPathType() {
        return (SimpleDomainType)this.sqmPathSource.getSqmPathType();
    }
    
    @Override
    public SimpleDomainType<J> getValueGraphType() {
        return this.getSqmPathType();
    }
    
    @Override
    public SimpleDomainType<?> getKeyGraphType() {
        final SimpleDomainType<?> attributeType = this.getType();
        return (attributeType instanceof IdentifiableDomainType) ? ((IdentifiableDomainType)attributeType).getIdType() : null;
    }
    
    @Override
    public SimpleDomainType<J> getType() {
        return this.getSqmPathType();
    }
    
    @Override
    public Class<J> getBindableJavaType() {
        return this.getJavaType();
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name) {
        return this.sqmPathSource.findSubPathSource(name);
    }
    
    @Override
    public SqmPathSource<?> findSubPathSource(final String name, final JpaMetamodelImplementor metamodel) {
        return this.sqmPathSource.findSubPathSource(name, metamodel);
    }
    
    @Override
    public SqmPathSource<J> getPathSource() {
        return this.sqmPathSource;
    }
    
    @Override
    public boolean isGeneric() {
        return this.sqmPathSource.isGeneric();
    }
    
    @Override
    public SqmAttributeJoin<D, J> createSqmJoin(final SqmFrom<?, D> lhs, final SqmJoinType joinType, final String alias, final boolean fetched, final SqmCreationState creationState) {
        if (this.getType() instanceof AnyMappingDomainType) {
            throw new SemanticException("An @Any attribute cannot be join fetched");
        }
        return new SqmSingularJoin<D, J>(lhs, this, alias, joinType, fetched, creationState.getCreationContext().getNodeBuilder());
    }
    
    @Override
    public NavigablePath createNavigablePath(final SqmPath<?> parent, final String alias) {
        if (parent == null) {
            throw new IllegalArgumentException("LHS cannot be null for a sub-navigable reference - " + this.getName());
        }
        final SqmPathSource<?> parentPathSource = parent.getResolvedModel();
        NavigablePath navigablePath = parent.getNavigablePath();
        if (parentPathSource instanceof PluralPersistentAttribute) {
            navigablePath = navigablePath.append(CollectionPart.Nature.ELEMENT.getName());
        }
        final DomainType<?> parentType = parentPathSource.getSqmPathType();
        if (parentType != this.getDeclaringType() && parentType instanceof EntityDomainType && ((EntityDomainType)parentType).findSingularAttribute(this.getName()) == null) {
            navigablePath = navigablePath.treatAs(this.getDeclaringType().getTypeName());
        }
        return SqmCreationHelper.buildSubNavigablePath(navigablePath, this.getName(), alias);
    }
    
    @Override
    public boolean isId() {
        return this.isIdentifier;
    }
    
    @Override
    public boolean isVersion() {
        return this.isVersion;
    }
    
    @Override
    public boolean isOptional() {
        return this.isOptional;
    }
    
    @Override
    public boolean isAssociation() {
        return this.getPersistentAttributeType() == Attribute.PersistentAttributeType.MANY_TO_ONE || this.getPersistentAttributeType() == Attribute.PersistentAttributeType.ONE_TO_ONE;
    }
    
    @Override
    public boolean isCollection() {
        return false;
    }
    
    @Override
    public Bindable.BindableType getBindableType() {
        return Bindable.BindableType.SINGULAR_ATTRIBUTE;
    }
    
    @Override
    public SqmPath<J> createSqmPath(final SqmPath<?> lhs, final SqmPathSource<?> intermediatePathSource) {
        return this.sqmPathSource.createSqmPath(lhs, intermediatePathSource);
    }
    
    @Override
    public JavaType<?> getRelationalJavaType() {
        return this.sqmPathSource.getRelationalJavaType();
    }
    
    public static class Identifier<D, J> extends SingularAttributeImpl<D, J>
    {
        public Identifier(final ManagedDomainType<D> declaringType, final String name, final SimpleDomainType<J> attributeType, final Member member, final AttributeClassification attributeClassification, final boolean isGeneric, final MetadataContext metadataContext) {
            super(declaringType, name, attributeClassification, attributeType, attributeType.getExpressibleJavaType(), member, true, false, false, isGeneric, metadataContext);
        }
        
        @Override
        public NavigablePath createNavigablePath(final SqmPath<?> parent, final String alias) {
            if (parent == null) {
                throw new IllegalArgumentException("LHS cannot be null for a sub-navigable reference - " + this.getName());
            }
            NavigablePath navigablePath = parent.getNavigablePath();
            if (parent.getResolvedModel() instanceof PluralPersistentAttribute) {
                navigablePath = navigablePath.append(CollectionPart.Nature.ELEMENT.getName());
            }
            if (this.getDeclaringType() instanceof IdentifiableDomainType) {
                final IdentifiableDomainType<?> declaringType = (IdentifiableDomainType)this.getDeclaringType();
                if (!declaringType.hasSingleIdAttribute()) {
                    return new EntityIdentifierNavigablePath(navigablePath, null).append(this.getName(), SqmCreationHelper.determineAlias(alias));
                }
            }
            return new EntityIdentifierNavigablePath(navigablePath, SqmCreationHelper.determineAlias(alias), this.getName());
        }
    }
    
    public static class Version<X, Y> extends SingularAttributeImpl<X, Y>
    {
        public Version(final ManagedDomainType<X> declaringType, final String name, final AttributeClassification attributeClassification, final SimpleDomainType<Y> attributeType, final Member member, final MetadataContext metadataContext) {
            super(declaringType, name, attributeClassification, attributeType, attributeType.getExpressibleJavaType(), member, false, true, false, false, metadataContext);
        }
    }
}
