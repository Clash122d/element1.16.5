// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.mvstore.tx;

import ru.elementcraft.commons.__libraries__.h2.value.VersionedValue;

class VersionedValueCommitted<T> extends VersionedValue<T>
{
    public final T value;
    
    VersionedValueCommitted(final T value) {
        this.value = value;
    }
    
    static <X> VersionedValue<X> getInstance(final X x) {
        assert x != null;
        return (x instanceof VersionedValue) ? x : new VersionedValueCommitted<X>(x);
    }
    
    @Override
    public T getCurrentValue() {
        return this.value;
    }
    
    @Override
    public T getCommittedValue() {
        return this.value;
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.value);
    }
}
