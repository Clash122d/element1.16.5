// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage;

import org.jetbrains.annotations.NotNull;

public final class EmptySimpleLock implements SimpleLock
{
    @NotNull
    public static final EmptySimpleLock INSTANCE;
    
    private EmptySimpleLock() {
    }
    
    @Override
    public void lock() {
    }
    
    @Override
    public void unlock() {
    }
    
    static {
        INSTANCE = new EmptySimpleLock();
    }
}
