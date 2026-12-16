// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.util.promise;

import ru.elementcraft.commons.__libraries__.org.osgi.util.function.Function;
import ru.elementcraft.commons.__libraries__.org.osgi.util.function.Predicate;
import java.lang.reflect.InvocationTargetException;
import ru.elementcraft.commons.__libraries__.org.osgi.annotation.versioning.ProviderType;

@ProviderType
public interface Promise<T>
{
    boolean isDone();
    
    T getValue() throws InvocationTargetException, InterruptedException;
    
    Throwable getFailure() throws InterruptedException;
    
    Promise<T> onResolve(final Runnable p0);
    
     <R> Promise<R> then(final Success<? super T, ? extends R> p0, final Failure p1);
    
     <R> Promise<R> then(final Success<? super T, ? extends R> p0);
    
    Promise<T> filter(final Predicate<? super T> p0);
    
     <R> Promise<R> map(final Function<? super T, ? extends R> p0);
    
     <R> Promise<R> flatMap(final Function<? super T, Promise<? extends R>> p0);
    
    Promise<T> recover(final Function<Promise<?>, ? extends T> p0);
    
    Promise<T> recoverWith(final Function<Promise<?>, Promise<? extends T>> p0);
    
    Promise<T> fallbackTo(final Promise<? extends T> p0);
}
