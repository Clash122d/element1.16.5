// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.hql.spi;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.cte.SqmCteStatement;
import ru.elementcraft.commons.__libraries__.org.hibernate.internal.util.collections.Stack;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.spi.SqmCreationContext;
import ru.elementcraft.commons.__libraries__.org.hibernate.Incubating;

@Incubating
public interface SqmCreationState
{
    SqmCreationContext getCreationContext();
    
    SqmCreationOptions getCreationOptions();
    
    Stack<SqmCreationProcessingState> getProcessingStateStack();
    
    default SqmCreationProcessingState getCurrentProcessingState() {
        return this.getProcessingStateStack().getCurrent();
    }
    
    SqmCteStatement<?> findCteStatement(final String p0);
}
