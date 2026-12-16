// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;
import java.io.Serializable;

public interface MutabilityPlan<T> extends Serializable
{
    boolean isMutable();
    
    T deepCopy(final T p0);
    
    Serializable disassemble(final T p0, final SharedSessionContract p1);
    
    T assemble(final Serializable p0, final SharedSessionContract p1);
}
