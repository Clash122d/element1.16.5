// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.derived;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.ManagedType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Type;
import java.lang.reflect.Member;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Attribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.AttributeClassification;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.ManagedDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSingularJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SimpleDomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SingularPersistentAttribute;

@Incubating
public class AnonymousTupleSqmAssociationPathSource<O, J> extends AnonymousTupleSqmPathSource<J> implements SingularPersistentAttribute<O, J>
{
    private final SimpleDomainType<J> domainType;
    
    public AnonymousTupleSqmAssociationPathSource(final String localPathName, final SqmPath<J> path, final SimpleDomainType<J> domainType) {
        super(localPathName, path);
        this.domainType = domainType;
    }
    
    @Override
    public SqmJoin<O, J> createSqmJoin(final SqmFrom<?, O> lhs, final SqmJoinType joinType, final String alias, final boolean fetched, final SqmCreationState creationState) {
        return new SqmSingularJoin<O, J>(lhs, this, alias, joinType, fetched, creationState.getCreationContext().getNodeBuilder());
    }
    
    @Override
    public SimpleDomainType<J> getType() {
        return this.domainType;
    }
    
    @Override
    public ManagedDomainType<O> getDeclaringType() {
        return null;
    }
    
    @Override
    public SqmPathSource<J> getPathSource() {
        return this;
    }
    
    @Override
    public boolean isId() {
        return false;
    }
    
    @Override
    public boolean isVersion() {
        return false;
    }
    
    @Override
    public boolean isOptional() {
        return true;
    }
    
    @Override
    public JavaType<J> getAttributeJavaType() {
        return this.domainType.getExpressibleJavaType();
    }
    
    @Override
    public AttributeClassification getAttributeClassification() {
        return AttributeClassification.MANY_TO_ONE;
    }
    
    @Override
    public SimpleDomainType<?> getKeyGraphType() {
        return this.domainType;
    }
    
    @Override
    public String getName() {
        return this.getPathName();
    }
    
    @Override
    public Attribute.PersistentAttributeType getPersistentAttributeType() {
        return Attribute.PersistentAttributeType.MANY_TO_ONE;
    }
    
    @Override
    public Member getJavaMember() {
        return null;
    }
    
    @Override
    public boolean isAssociation() {
        return true;
    }
    
    @Override
    public boolean isCollection() {
        return false;
    }
}
