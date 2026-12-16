// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;

public class Immutability implements MutabilityPlan<Object>
{
    public static final Immutability INSTANCE;
    
    public static <X> MutabilityPlan<X> instance() {
        return (MutabilityPlan<X>)Immutability.INSTANCE;
    }
    
    @Override
    public boolean isMutable() {
        return false;
    }
    
    @Override
    public Object deepCopy(final Object value) {
        return value;
    }
    
    @Override
    public Serializable disassemble(final Object value, final SharedSessionContract session) {
        return (Serializable)value;
    }
    
    @Override
    public Object assemble(final Serializable cached, final SharedSessionContract session) {
        return cached;
    }
    
    static {
        INSTANCE = new Immutability();
    }
}
