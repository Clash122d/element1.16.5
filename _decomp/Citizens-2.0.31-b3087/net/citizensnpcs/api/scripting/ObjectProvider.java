// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.scripting;

import com.google.common.util.concurrent.Callables;
import com.google.common.base.Preconditions;
import java.util.concurrent.Callable;

public class ObjectProvider implements ContextProvider
{
    private final String name;
    private final Callable<Object> provider;
    
    public ObjectProvider(final String name, final Callable<Object> provider) {
        Preconditions.checkNotNull((Object)provider, (Object)"provider cannot be null");
        Preconditions.checkNotNull((Object)name, (Object)"name cannot be null");
        this.name = name;
        this.provider = provider;
    }
    
    public ObjectProvider(final String name, final Object obj) {
        Preconditions.checkNotNull(obj, (Object)"provided object cannot be null");
        Preconditions.checkNotNull((Object)name, (Object)"name cannot be null");
        this.name = name;
        this.provider = Callables.returning(obj);
    }
    
    @Override
    public void provide(final Script script) {
        Object res = null;
        try {
            res = this.provider.call();
        }
        catch (final Exception e) {
            e.printStackTrace();
        }
        if (res == null) {
            return;
        }
        script.setAttribute(this.name, res);
    }
}
