// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.promise;

import me.lucko.helper.internal.LoaderUtils;

public enum ThreadContext
{
    SYNC, 
    ASYNC;
    
    public static ThreadContext forCurrentThread() {
        return forThread(Thread.currentThread());
    }
    
    public static ThreadContext forThread(final Thread thread) {
        return (thread == LoaderUtils.getMainThread()) ? ThreadContext.SYNC : ThreadContext.ASYNC;
    }
}
