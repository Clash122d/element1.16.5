// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reactive;

@FunctionalInterface
public interface Subscriber<V>
{
    void submit(final V item);
    
    default void onError(final Throwable thrown) {
        final Thread t = Thread.currentThread();
        t.getUncaughtExceptionHandler().uncaughtException(t, thrown);
    }
    
    default void onClose() {
    }
}
