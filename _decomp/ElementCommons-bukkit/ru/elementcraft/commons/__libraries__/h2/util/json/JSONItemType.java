// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.h2.util.json;

public enum JSONItemType
{
    VALUE, 
    ARRAY, 
    OBJECT, 
    SCALAR;
    
    public boolean includes(final JSONItemType jsonItemType) {
        if (jsonItemType == null) {
            throw new NullPointerException();
        }
        return this == JSONItemType.VALUE || this == jsonItemType;
    }
}
