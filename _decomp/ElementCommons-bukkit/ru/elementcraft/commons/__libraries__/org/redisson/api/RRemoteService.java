// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.ExecutorService;

public interface RRemoteService
{
    int getFreeWorkers(final Class<?> p0);
    
    int getPendingInvocations(final Class<?> p0);
    
    RFuture<Integer> getPendingInvocationsAsync(final Class<?> p0);
    
     <T> void register(final Class<T> p0, final T p1);
    
     <T> void register(final Class<T> p0, final T p1, final int p2);
    
     <T> void register(final Class<T> p0, final T p1, final int p2, final ExecutorService p3);
    
     <T> void deregister(final Class<T> p0);
    
     <T> boolean tryExecute(final Class<T> p0, final T p1, final long p2, final TimeUnit p3) throws InterruptedException;
    
     <T> boolean tryExecute(final Class<T> p0, final T p1, final ExecutorService p2, final long p3, final TimeUnit p4) throws InterruptedException;
    
     <T> RFuture<Boolean> tryExecuteAsync(final Class<T> p0, final T p1);
    
     <T> RFuture<Boolean> tryExecuteAsync(final Class<T> p0, final T p1, final long p2, final TimeUnit p3);
    
     <T> RFuture<Boolean> tryExecuteAsync(final Class<T> p0, final T p1, final ExecutorService p2, final long p3, final TimeUnit p4);
    
     <T> T get(final Class<T> p0);
    
     <T> T get(final Class<T> p0, final long p1, final TimeUnit p2);
    
     <T> T get(final Class<T> p0, final long p1, final TimeUnit p2, final long p3, final TimeUnit p4);
    
     <T> T get(final Class<T> p0, final RemoteInvocationOptions p1);
}
