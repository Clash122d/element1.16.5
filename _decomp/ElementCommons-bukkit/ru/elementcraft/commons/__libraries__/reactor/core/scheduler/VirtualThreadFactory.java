// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.scheduler;

import ru.elementcraft.commons.__libraries__.reactor.util.annotation.NonNull;
import ru.elementcraft.commons.__libraries__.reactor.util.annotation.Nullable;
import java.util.function.BiConsumer;
import java.util.concurrent.ThreadFactory;

class VirtualThreadFactory implements ThreadFactory, Thread.UncaughtExceptionHandler
{
    VirtualThreadFactory(final String name, final boolean inheritThreadLocals, @Nullable final BiConsumer<Thread, Throwable> uncaughtExceptionHandler) {
        throw new UnsupportedOperationException("Virtual Threads are not supported in JVM lower than 21");
    }
    
    @Override
    public final Thread newThread(@NonNull final Runnable runnable) {
        throw new UnsupportedOperationException("Virtual Threads are not supported in JVM lower than 21");
    }
    
    @Override
    public void uncaughtException(final Thread t, final Throwable e) {
        throw new UnsupportedOperationException("Virtual Threads are not supported in JVM lower than 21");
    }
}
