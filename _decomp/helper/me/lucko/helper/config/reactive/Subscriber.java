// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.config.reactive;

@FunctionalInterface
public interface Subscriber<V>
{
    void submit(final V item);
    
    default void onError(final Throwable e) {
        final Thread t = Thread.currentThread();
        t.getUncaughtExceptionHandler().uncaughtException(t, e);
    }
    
    default void onClose() {
    }
}
