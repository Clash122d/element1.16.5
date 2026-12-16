// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xml.security.stax.impl.util;

public class KeyValue<E, K>
{
    private E key;
    private K value;
    
    public KeyValue(final E key, final K value) {
        this.key = key;
        this.value = value;
    }
    
    public E getKey() {
        return this.key;
    }
    
    public K getValue() {
        return this.value;
    }
}
