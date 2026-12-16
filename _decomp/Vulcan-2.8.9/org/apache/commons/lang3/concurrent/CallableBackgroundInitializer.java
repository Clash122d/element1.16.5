// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.commons.lang3.concurrent;

import org.apache.commons.lang3.Validate;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Callable;

public class CallableBackgroundInitializer<T> extends BackgroundInitializer<T>
{
    private final Callable<T> callable;
    
    public CallableBackgroundInitializer(final Callable<T> callable) {
        this.checkCallable(callable);
        this.callable = callable;
    }
    
    public CallableBackgroundInitializer(final Callable<T> callable, final ExecutorService executorService) {
        super(executorService);
        this.checkCallable(callable);
        this.callable = callable;
    }
    
    @Override
    protected T initialize() {
        return this.callable.call();
    }
    
    private void checkCallable(final Callable<T> callable) {
        Validate.notNull(callable, "callable", new Object[0]);
    }
}
