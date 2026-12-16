// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.scheduler.builder;

import java.util.concurrent.Callable;
import me.lucko.helper.promise.Promise;
import javax.annotation.Nonnull;
import java.util.function.Supplier;

public interface ContextualPromiseBuilder
{
    @Nonnull
     <T> Promise<T> supply(@Nonnull final Supplier<T> p0);
    
    @Nonnull
     <T> Promise<T> call(@Nonnull final Callable<T> p0);
    
    @Nonnull
    Promise<Void> run(@Nonnull final Runnable p0);
}
