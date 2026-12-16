// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.misc;

import java.util.Arrays;
import java.util.Objects;

public final class HashValue
{
    public static final HashValue EMPTY;
    private final long[] value;
    
    public HashValue(final long[] hash) {
        this.value = hash;
    }
    
    public long[] getValue() {
        return this.value;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final HashValue hashValue = (HashValue)o;
        return Objects.deepEquals(this.value, hashValue.value);
    }
    
    @Override
    public int hashCode() {
        return Arrays.hashCode(this.value);
    }
    
    static {
        EMPTY = new HashValue(new long[0]);
    }
}
