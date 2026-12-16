// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.query.criteria;

import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.EnumJavaType;
import ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java.JavaType;
import ru.elementcraft.commons.__libraries__.jakarta.persistence.TupleElement;

public interface JpaTupleElement<T> extends TupleElement<T>, JpaCriteriaNode
{
    JavaType<T> getJavaTypeDescriptor();
    
    default Class<? extends T> getJavaType() {
        return (Class<? extends T>)((this.getJavaTypeDescriptor() == null) ? null : this.getJavaTypeDescriptor().getJavaTypeClass());
    }
    
    default String getJavaTypeName() {
        return (this.getJavaTypeDescriptor() == null) ? null : this.getJavaTypeDescriptor().getTypeName();
    }
    
    default boolean isEnum() {
        return this.getJavaTypeDescriptor() instanceof EnumJavaType;
    }
}
