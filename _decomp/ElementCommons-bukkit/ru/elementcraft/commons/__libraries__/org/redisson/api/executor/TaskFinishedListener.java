// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.executor;

@FunctionalInterface
public interface TaskFinishedListener extends TaskListener
{
    void onFinished(final String p0);
}
