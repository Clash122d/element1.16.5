// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.context;

public class ThreadLocalContextManager implements ContextManager
{
    private final ThreadLocal<Context> context;
    
    public ThreadLocalContextManager() {
        this.context = new ThreadLocal<Context>() {
            @Override
            protected Context initialValue() {
                return new Context();
            }
        };
    }
    
    @Override
    public Context getContext() {
        return this.context.get();
    }
    
    @Override
    public void clear() {
        this.context.remove();
    }
}
