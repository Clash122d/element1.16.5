// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.panda_std;

import java.util.function.Supplier;

public class Lazy<T> implements Supplier<T>
{
    private Supplier<T> supplier;
    private boolean initialized;
    private T value;
    
    public Lazy(final T value) {
        this.initialized = true;
        this.value = value;
    }
    
    public Lazy(final Supplier<T> supplier) {
        this.supplier = supplier;
    }
    
    public static Lazy<Void> ofRunnable(final Runnable runnable) {
        return new Lazy<Void>(() -> {
            runnable.run();
            return null;
        });
    }
    
    @Override
    public synchronized T get() {
        if (this.initialized) {
            return this.value;
        }
        this.initialized = true;
        return this.value = this.supplier.get();
    }
    
    public boolean isInitialized() {
        return this.initialized;
    }
}
