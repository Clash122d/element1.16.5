// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationHelper;
import ru.elementcraft.commons.__libraries__.org.hibernate.spi.NavigablePath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmJoin;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi.SqmCreationState;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmJoinType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.from.SqmFrom;

public interface SqmJoinable<O, E>
{
    SqmJoin<O, E> createSqmJoin(final SqmFrom<?, O> p0, final SqmJoinType p1, final String p2, final boolean p3, final SqmCreationState p4);
    
    String getName();
    
    default NavigablePath createNavigablePath(final SqmPath<?> parent, final String alias) {
        return SqmCreationHelper.buildSubNavigablePath(parent, this.getName(), alias);
    }
}
