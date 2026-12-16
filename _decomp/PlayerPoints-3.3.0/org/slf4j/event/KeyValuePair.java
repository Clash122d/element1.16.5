// 
// Decompiled by Procyon v0.6.0
// 

package org.slf4j.event;

import java.util.Objects;

public class KeyValuePair
{
    public final String key;
    public final Object value;
    
    public KeyValuePair(final String key, final Object value) {
        this.key = key;
        this.value = value;
    }
    
    @Override
    public String toString() {
        return String.valueOf(this.key) + "=\"" + String.valueOf(this.value) + "\"";
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final KeyValuePair that = (KeyValuePair)o;
        return Objects.equals(this.key, that.key) && Objects.equals(this.value, that.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.key, this.value);
    }
}
