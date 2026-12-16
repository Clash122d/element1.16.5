// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.commonjs.module.provider;

import org.mozilla.javascript.commonjs.module.ModuleScript;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class StrongCachingModuleScriptProvider extends CachingModuleScriptProviderBase
{
    private static final long serialVersionUID = 1L;
    private final Map<String, CachedModuleScript> modules;
    
    public StrongCachingModuleScriptProvider(final ModuleSourceProvider moduleSourceProvider) {
        super(moduleSourceProvider);
        this.modules = new ConcurrentHashMap<String, CachedModuleScript>(16, 0.75f, CachingModuleScriptProviderBase.getConcurrencyLevel());
    }
    
    @Override
    protected CachedModuleScript getLoadedModule(final String moduleId) {
        return this.modules.get(moduleId);
    }
    
    @Override
    protected void putLoadedModule(final String moduleId, final ModuleScript moduleScript, final Object validator) {
        this.modules.put(moduleId, new CachedModuleScript(moduleScript, validator));
    }
}
