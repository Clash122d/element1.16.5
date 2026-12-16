// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3.concurrent;

import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Callable;

public class CallableBackgroundInitializer<T> extends BackgroundInitializer<T>
{
    private final Callable<T> callable;
    
    public CallableBackgroundInitializer(final Callable<T> call) {
        this.checkCallable(call);
        this.callable = call;
    }
    
    public CallableBackgroundInitializer(final Callable<T> call, final ExecutorService exec) {
        super(exec);
        this.checkCallable(call);
        this.callable = call;
    }
    
    private void checkCallable(final Callable<T> callable) {
        Objects.requireNonNull(callable, "callable");
    }
    
    @Override
    protected Exception getTypedException(final Exception e) {
        return new Exception(e);
    }
    
    @Override
    protected T initialize() throws Exception {
        return this.callable.call();
    }
}
