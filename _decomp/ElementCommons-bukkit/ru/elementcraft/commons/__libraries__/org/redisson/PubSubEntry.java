// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson;

import java.util.concurrent.CompletableFuture;

public interface PubSubEntry<E>
{
    void acquire();
    
    int release();
    
    CompletableFuture<E> getPromise();
}
