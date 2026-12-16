// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.osgi.util.promise;

public class Deferred<T>
{
    private final PromiseImpl<T> promise;
    
    public Deferred() {
        this.promise = new PromiseImpl<T>();
    }
    
    public Promise<T> getPromise() {
        return this.promise;
    }
    
    public void resolve(final T value) {
        this.promise.resolve(value, null);
    }
    
    public void fail(final Throwable failure) {
        this.promise.resolve(null, PromiseImpl.requireNonNull(failure));
    }
    
    public Promise<Void> resolveWith(final Promise<? extends T> with) {
        return this.promise.resolveWith(with);
    }
}
