// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.kotlin.reflect.jvm.internal.impl.storage;

class SingleThreadValue<T>
{
    private final T value;
    private final Thread thread;
    
    SingleThreadValue(final T value) {
        this.value = value;
        this.thread = Thread.currentThread();
    }
    
    public boolean hasValue() {
        return this.thread == Thread.currentThread();
    }
    
    public T getValue() {
        if (!this.hasValue()) {
            throw new IllegalStateException("No value in this thread (hasValue should be checked before)");
        }
        return this.value;
    }
}
