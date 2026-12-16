// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config;

@Deprecated
public enum ValueType
{
    SCALAR, 
    MAP, 
    LIST, 
    NULL;
    
    public boolean canHaveChildren() {
        return this == ValueType.MAP || this == ValueType.LIST;
    }
}
