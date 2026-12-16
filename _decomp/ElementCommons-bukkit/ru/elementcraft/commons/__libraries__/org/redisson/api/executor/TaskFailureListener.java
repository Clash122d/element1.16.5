// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.executor;

@FunctionalInterface
public interface TaskFailureListener extends TaskListener
{
    void onFailed(final String p0, final Throwable p1);
}
