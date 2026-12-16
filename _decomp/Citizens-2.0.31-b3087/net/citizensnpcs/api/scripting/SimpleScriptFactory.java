// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.scripting;

import javax.script.ScriptException;
import com.google.common.base.Throwables;
import javax.script.CompiledScript;

public class SimpleScriptFactory implements ScriptFactory
{
    private final ContextProvider[] providers;
    private final CompiledScript src;
    
    SimpleScriptFactory(final CompiledScript src, ContextProvider... providers) {
        if (src == null) {
            throw new IllegalArgumentException("src cannot be null");
        }
        if (providers == null) {
            providers = new ContextProvider[0];
        }
        this.src = src;
        this.providers = providers;
    }
    
    @Override
    public Script newInstance() {
        try {
            return new SimpleScript(this.src, this.providers);
        }
        catch (final ScriptException e) {
            Throwables.getRootCause((Throwable)e).printStackTrace();
            return null;
        }
    }
}
