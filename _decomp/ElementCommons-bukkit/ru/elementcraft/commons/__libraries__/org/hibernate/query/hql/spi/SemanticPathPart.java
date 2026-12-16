// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.domain.SqmPath;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression.SqmExpression;

public interface SemanticPathPart
{
    SemanticPathPart resolvePathPart(final String p0, final boolean p1, final SqmCreationState p2);
    
    SqmPath<?> resolveIndexedAccess(final SqmExpression<?> p0, final boolean p1, final SqmCreationState p2);
}
