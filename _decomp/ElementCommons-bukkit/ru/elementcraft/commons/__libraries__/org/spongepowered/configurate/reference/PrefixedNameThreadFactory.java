// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.spongepowered.configurate.reference;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.ThreadFactory;

class PrefixedNameThreadFactory implements ThreadFactory
{
    private final String name;
    private final boolean daemon;
    private final AtomicInteger counter;
    
    PrefixedNameThreadFactory(final String prefix, final boolean daemon) {
        this.counter = new AtomicInteger();
        this.name = (prefix.endsWith("-") ? prefix : (prefix + "-"));
        this.daemon = daemon;
    }
    
    @Override
    public Thread newThread(final Runnable runnable) {
        final Thread ret = new Thread(runnable, this.name + this.counter.getAndIncrement());
        ret.setDaemon(this.daemon);
        return ret;
    }
}
