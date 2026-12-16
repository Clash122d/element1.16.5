// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public interface SqmTypedNode<T> extends SqmNode, SqmExpressibleAccessor<T>, SqmVisitableNode
{
    default JavaType<T> getNodeJavaType() {
        final SqmExpressible<T> nodeType = this.getNodeType();
        return (nodeType != null) ? nodeType.getExpressibleJavaType() : null;
    }
    
    default SqmExpressible<T> getExpressible() {
        return this.getNodeType();
    }
    
    SqmExpressible<T> getNodeType();
    
    SqmTypedNode<T> copy(final SqmCopyContext p0);
}
