// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.util.sentry.context;

public class SingletonContextManager implements ContextManager
{
    private final Context context;
    
    public SingletonContextManager() {
        this.context = new Context();
    }
    
    @Override
    public Context getContext() {
        return this.context;
    }
    
    @Override
    public void clear() {
        this.context.clear();
    }
}
