// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.tree.select;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.DynamicInstantiationNature;
import ru.elementcraft.commons.__libraries__.org.hibernate.query.sqm.SqmExpressible;

public interface SqmDynamicInstantiationTarget<T> extends SqmExpressible<T>
{
    DynamicInstantiationNature getNature();
    
    JavaType<T> getTargetTypeDescriptor();
    
    default Class getJavaType() {
        return this.getTargetTypeDescriptor().getJavaTypeClass();
    }
}
