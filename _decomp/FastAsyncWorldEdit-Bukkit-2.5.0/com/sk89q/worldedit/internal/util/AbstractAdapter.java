// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.util;

import com.google.common.base.Preconditions;

public abstract class AbstractAdapter<E>
{
    private final E object;
    
    public AbstractAdapter(final E object) {
        Preconditions.checkNotNull((Object)object);
        this.object = object;
    }
    
    public E getHandle() {
        return this.object;
    }
}
