// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte;

import java.util.Collection;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria.JpaCteContainer;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmNode;

public interface SqmCteContainer extends SqmNode, JpaCteContainer
{
    Collection<SqmCteStatement<?>> getCteStatements();
    
    SqmCteStatement<?> getCteStatement(final String p0);
}
