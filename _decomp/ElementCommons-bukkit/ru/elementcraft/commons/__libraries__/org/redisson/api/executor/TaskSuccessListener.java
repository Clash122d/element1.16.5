// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api.executor;

@FunctionalInterface
public interface TaskSuccessListener extends TaskListener
{
     <T> void onSucceeded(final String p0, final T p1);
}
