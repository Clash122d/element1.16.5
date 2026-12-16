// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SemanticQueryWalker;

public interface SqmVisitableNode extends SqmNode
{
     <X> X accept(final SemanticQueryWalker<X> p0);
    
    void appendHqlString(final StringBuilder p0);
    
    default String toHqlString() {
        final StringBuilder sb = new StringBuilder();
        this.appendHqlString(sb);
        return sb.toString();
    }
}
