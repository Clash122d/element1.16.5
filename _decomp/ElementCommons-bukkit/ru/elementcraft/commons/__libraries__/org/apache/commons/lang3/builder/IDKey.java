// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.builder;

final class IDKey
{
    private final Object value;
    private final int id;
    
    IDKey(final Object value) {
        this.id = System.identityHashCode(value);
        this.value = value;
    }
    
    @Override
    public boolean equals(final Object other) {
        if (!(other instanceof IDKey)) {
            return false;
        }
        final IDKey idKey = (IDKey)other;
        return this.id == idKey.id && this.value == idKey.value;
    }
    
    @Override
    public int hashCode() {
        return this.id;
    }
}
