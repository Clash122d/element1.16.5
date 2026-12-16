// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.util.task;

import java.util.function.Consumer;

public abstract class DelegateConsumer<T> implements Consumer<T>
{
    private final Consumer<T> parent;
    
    public DelegateConsumer(final Consumer<T> parent) {
        this.parent = parent;
    }
    
    @Override
    public void accept(final T o) {
        this.parent.accept(o);
    }
}
