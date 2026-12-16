// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.SqmTypedNode;

public interface SqmAliasedNode<T> extends SqmTypedNode<T>
{
    SqmSelectableNode<T> getSelectableNode();
    
    String getAlias();
    
    default SqmExpressible<T> getNodeType() {
        return this.getSelectableNode().getNodeType();
    }
    
    default SqmExpressible<T> getExpressible() {
        return this.getSelectableNode().getExpressible();
    }
}
