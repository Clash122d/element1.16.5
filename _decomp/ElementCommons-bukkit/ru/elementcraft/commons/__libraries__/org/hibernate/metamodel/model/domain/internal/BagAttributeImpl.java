// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.internal;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmBagJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmAttributeJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.metamodel.PluralAttribute;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.internal.MetadataContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.BagPersistentAttribute;
import java.util.Collection;

public class BagAttributeImpl<X, E> extends AbstractPluralAttribute<X, Collection<E>, E> implements BagPersistentAttribute<X, E>
{
    public BagAttributeImpl(final PluralAttributeBuilder<X, Collection<E>, E, ?> xceBuilder, final MetadataContext metadataContext) {
        super(xceBuilder, metadataContext);
    }
    
    @Override
    public PluralAttribute.CollectionType getCollectionType() {
        return PluralAttribute.CollectionType.COLLECTION;
    }
    
    @Override
    public SqmAttributeJoin<X, E> createSqmJoin(final SqmFrom<?, X> lhs, final SqmJoinType joinType, final String alias, final boolean fetched, final SqmCreationState creationState) {
        return (SqmAttributeJoin<X, E>)new SqmBagJoin((SqmFrom<?, Object>)lhs, (BagPersistentAttribute<Object, Object>)this, alias, joinType, fetched, creationState.getCreationContext().getNodeBuilder());
    }
}
