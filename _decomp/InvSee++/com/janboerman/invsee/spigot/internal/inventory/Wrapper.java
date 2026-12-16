// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.internal.inventory;

public interface Wrapper<NMS extends ShallowCopy<NMS>, Self extends Wrapper<NMS, Self>> extends ShallowCopy<Self>
{
    NMS getInventory();
    
    default void shallowCopyFrom(final Self from) {
        this.getInventory().shallowCopyFrom((ShallowCopy<ShallowCopy<ShallowCopy<NMS>>>)((Wrapper<ShallowCopy<ShallowCopy>, Self>)from).getInventory());
    }
    
    default int defaultMaxStack() {
        return this.getInventory().defaultMaxStack();
    }
}
