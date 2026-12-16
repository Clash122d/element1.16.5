// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmSetJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.MetadataContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.SetPersistentAttribute;
import java.util.Set;

public class SetAttributeImpl<X, E> extends AbstractPluralAttribute<X, Set<E>, E> implements SetPersistentAttribute<X, E>
{
    public SetAttributeImpl(final PluralAttributeBuilder<X, Set<E>, E, ?> xceBuilder, final MetadataContext metadataContext) {
        super(xceBuilder, metadataContext);
    }
    
    @Override
    public PluralAttribute.CollectionType getCollectionType() {
        return PluralAttribute.CollectionType.SET;
    }
    
    @Override
    public SqmAttributeJoin<X, E> createSqmJoin(final SqmFrom<?, X> lhs, final SqmJoinType joinType, final String alias, final boolean fetched, final SqmCreationState creationState) {
        return (SqmAttributeJoin<X, E>)new SqmSetJoin((SqmFrom<?, Object>)lhs, (SetPersistentAttribute<Object, Object>)this, alias, joinType, fetched, creationState.getCreationContext().getNodeBuilder());
    }
}
