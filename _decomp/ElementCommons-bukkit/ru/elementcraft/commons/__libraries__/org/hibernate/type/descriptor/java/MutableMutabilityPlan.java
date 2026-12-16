// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.hibernate.type.descriptor.java;

import java.io.Serializable;
import ru.elementcraft.commons.__libraries__.org.hibernate.SharedSessionContract;

public abstract class MutableMutabilityPlan<T> implements MutabilityPlan<T>
{
    public static final MutableMutabilityPlan<Object> INSTANCE;
    
    @Override
    public boolean isMutable() {
        return true;
    }
    
    @Override
    public Serializable disassemble(final T value, final SharedSessionContract session) {
        return this.deepCopy((Serializable)value);
    }
    
    @Override
    public T assemble(final Serializable cached, final SharedSessionContract session) {
        return (T)this.deepCopy(cached);
    }
    
    @Override
    public final T deepCopy(final T value) {
        return (T)((value == null) ? null : this.deepCopyNotNull(value));
    }
    
    protected abstract T deepCopyNotNull(final T p0);
    
    static {
        INSTANCE = new MutableMutabilityPlan<Object>() {
            @Override
            protected Object deepCopyNotNull(final Object value) {
                return value;
            }
        };
    }
}
