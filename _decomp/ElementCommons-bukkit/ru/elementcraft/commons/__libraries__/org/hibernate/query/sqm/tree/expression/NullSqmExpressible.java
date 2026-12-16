// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.expression;

import ru.elementcraft.commons.__libraries__.org.hibernate.metamodel.model.domain.DomainType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public class NullSqmExpressible implements SqmExpressible<Object>
{
    public static final NullSqmExpressible NULL_SQM_EXPRESSIBLE;
    
    @Override
    public Class<Object> getBindableJavaType() {
        return null;
    }
    
    @Override
    public JavaType<Object> getExpressibleJavaType() {
        return null;
    }
    
    @Override
    public DomainType<Object> getSqmType() {
        return null;
    }
    
    static {
        NULL_SQM_EXPRESSIBLE = new NullSqmExpressible();
    }
}
