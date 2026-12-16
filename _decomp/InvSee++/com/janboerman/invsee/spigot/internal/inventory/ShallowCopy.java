// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal.inventory;

public interface ShallowCopy<Self>
{
    int defaultMaxStack();
    
    void shallowCopyFrom(final Self from);
}
