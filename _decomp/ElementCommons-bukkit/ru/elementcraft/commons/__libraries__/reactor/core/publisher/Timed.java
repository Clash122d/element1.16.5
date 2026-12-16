// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.reactor.core.publisher;

import java.time.Instant;
import java.time.Duration;
import java.util.function.Supplier;

public interface Timed<T> extends Supplier<T>
{
    T get();
    
    Duration elapsed();
    
    Duration elapsedSinceSubscription();
    
    Instant timestamp();
}
