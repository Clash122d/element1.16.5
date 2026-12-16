// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.commonjs.module.provider;

import org.mozilla.javascript.commonjs.module.ModuleScript;
import org.mozilla.javascript.Scriptable;
import java.net.URI;
import org.mozilla.javascript.Context;
import java.util.Iterator;
import java.util.List;
import java.util.LinkedList;
import org.mozilla.javascript.commonjs.module.ModuleScriptProvider;

public class MultiModuleScriptProvider implements ModuleScriptProvider
{
    private final ModuleScriptProvider[] providers;
    
    public MultiModuleScriptProvider(final Iterable<? extends ModuleScriptProvider> providers) {
        final List<ModuleScriptProvider> l = new LinkedList<ModuleScriptProvider>();
        for (final ModuleScriptProvider provider : providers) {
            l.add(provider);
        }
        this.providers = l.toArray(new ModuleScriptProvider[l.size()]);
    }
    
    @Override
    public ModuleScript getModuleScript(final Context cx, final String moduleId, final URI uri, final URI base, final Scriptable paths) throws Exception {
        ModuleScriptProvider[] providers;
        for (int length = (providers = this.providers).length, i = 0; i < length; ++i) {
            final ModuleScriptProvider provider = providers[i];
            final ModuleScript script = provider.getModuleScript(cx, moduleId, uri, base, paths);
            if (script != null) {
                return script;
            }
        }
        return null;
    }
}
