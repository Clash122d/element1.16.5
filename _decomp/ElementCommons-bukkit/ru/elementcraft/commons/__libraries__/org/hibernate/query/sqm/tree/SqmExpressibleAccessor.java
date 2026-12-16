// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree;

import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;

public interface SqmExpressibleAccessor<T>
{
    default JavaType<T> getNodeJavaType() {
        final SqmExpressible<T> nodeType = this.getExpressible();
        return (nodeType != null) ? nodeType.getExpressibleJavaType() : null;
    }
    
    SqmExpressible<T> getExpressible();
}
