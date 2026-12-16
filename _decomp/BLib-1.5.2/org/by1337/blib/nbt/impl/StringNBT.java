// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.nbt.impl;

import java.util.Objects;
import org.by1337.blib.nbt.NbtType;
import org.by1337.blib.nbt.NBT;

public class StringNBT extends NBT
{
    private final String value;
    
    public StringNBT(final String value) {
        this.value = value;
    }
    
    @Override
    public NbtType getType() {
        return NbtType.STRING;
    }
    
    public String getValue() {
        return this.value;
    }
    
    @Override
    public Object getAsObject() {
        return this.value;
    }
    
    @Override
    public StringNBT copy() {
        return this;
    }
    
    @Override
    public boolean equals(final Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || this.getClass() != o.getClass()) {
            return false;
        }
        final StringNBT stringNBT = (StringNBT)o;
        return Objects.equals(this.value, stringNBT.value);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(this.value);
    }
}
