// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

import com.google.common.base.Objects;

public class KeyValue<T, U>
{
    T key;
    U value;
    
    public KeyValue(final T key, final U value) {
        this.key = key;
        this.value = value;
    }
    
    public T getKey() {
        return this.key;
    }
    
    public U getValue() {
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
        final KeyValue<?, ?> keyValue = (KeyValue<?, ?>)o;
        return Objects.equal((Object)this.key, (Object)keyValue.key);
    }
    
    @Override
    public int hashCode() {
        return Objects.hashCode(new Object[] { this.key });
    }
}
