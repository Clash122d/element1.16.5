// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.redisson.api;

import java.util.concurrent.CompletionStage;

public interface AsyncIterator<V>
{
    CompletionStage<Boolean> hasNext();
    
    CompletionStage<V> next();
}
