// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

public final class IdentityValue<T>
{
    private final T value;
    
    public IdentityValue(final T value) {
        this.value = value;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final IdentityValue<?> that = (IdentityValue<?>)o;
        return this.value == that.value;
    }
    
    @Override
    public int hashCode() {
        return System.identityHashCode(this.value);
    }
}
