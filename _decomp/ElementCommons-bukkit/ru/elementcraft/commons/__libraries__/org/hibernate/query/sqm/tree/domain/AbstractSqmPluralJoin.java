// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.Bindable;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmJoinable;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.PluralPersistentAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.criteria.PluralJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaJoin;

public abstract class AbstractSqmPluralJoin<O, C, E> extends AbstractSqmAttributeJoin<O, E> implements JpaJoin<O, E>, PluralJoin<O, C, E>
{
    public AbstractSqmPluralJoin(final SqmFrom<?, O> lhs, final PluralPersistentAttribute<O, C, E> joinedNavigable, final String alias, final SqmJoinType joinType, final boolean fetched, final NodeBuilder nodeBuilder) {
        super(lhs, joinedNavigable, alias, joinType, fetched, nodeBuilder);
    }
    
    protected AbstractSqmPluralJoin(final SqmFrom<?, O> lhs, final NavigablePath navigablePath, final PluralPersistentAttribute<O, C, E> joinedNavigable, final String alias, final SqmJoinType joinType, final boolean fetched, final NodeBuilder nodeBuilder) {
        super(lhs, navigablePath, joinedNavigable, alias, joinType, fetched, nodeBuilder);
    }
    
    @Override
    public PluralPersistentAttribute<O, C, E> getModel() {
        return (PluralPersistentAttribute)super.getNodeType();
    }
}
