// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.NodeBuilder;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmPathSource;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;

public abstract class AbstractSqmJoin<O, T> extends AbstractSqmFrom<O, T> implements SqmJoin<O, T>
{
    private final SqmJoinType joinType;
    
    public AbstractSqmJoin(final NavigablePath navigablePath, final SqmPathSource<T> referencedNavigable, final SqmFrom<?, ?> lhs, final String alias, final SqmJoinType joinType, final NodeBuilder nodeBuilder) {
        super(navigablePath, referencedNavigable, lhs, alias, nodeBuilder);
        this.joinType = joinType;
    }
    
    @Override
    public SqmJoinType getSqmJoinType() {
        return this.joinType;
    }
}
