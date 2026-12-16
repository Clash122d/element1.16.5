// 
// Decompiled by Procyon v0.6.0
// 

package net.skinsrestorer.shadow.injector;

import net.skinsrestorer.shadow.injector.utils.InjectorUtils;
import java.util.Collection;
import java.util.ArrayList;
import net.skinsrestorer.shadow.injector.handlers.Handler;
import java.util.List;

public class InjectorConfig
{
    private List<Handler> handlers;
    
    protected InjectorConfig() {
        this.handlers = new ArrayList<Handler>();
    }
    
    public void addHandlers(final Collection<? extends Handler> handlers) {
        InjectorUtils.checkNotNull(handlers, null);
        this.handlers.addAll(handlers);
    }
    
    public List<Handler> getHandlers() {
        return this.handlers;
    }
}
