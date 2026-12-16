// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;

public class ImmutableMutabilityPlan<T> implements MutabilityPlan<T>
{
    public static final ImmutableMutabilityPlan INSTANCE;
    
    public static <X> ImmutableMutabilityPlan<X> instance() {
        return ImmutableMutabilityPlan.INSTANCE;
    }
    
    @Override
    public boolean isMutable() {
        return false;
    }
    
    @Override
    public T deepCopy(final T value) {
        return value;
    }
    
    @Override
    public Serializable disassemble(final T value, final SharedSessionContract session) {
        return (Serializable)value;
    }
    
    @Override
    public T assemble(final Serializable cached, final SharedSessionContract session) {
        return (T)cached;
    }
    
    static {
        INSTANCE = new ImmutableMutabilityPlan();
    }
}
