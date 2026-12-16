// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.commonjs.module;

import org.mozilla.javascript.Scriptable;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Script;
import java.io.Serializable;

public class RequireBuilder implements Serializable
{
    private static final long serialVersionUID = 1L;
    private boolean sandboxed;
    private ModuleScriptProvider moduleScriptProvider;
    private Script preExec;
    private Script postExec;
    
    public RequireBuilder() {
        this.sandboxed = true;
    }
    
    public RequireBuilder setModuleScriptProvider(final ModuleScriptProvider moduleScriptProvider) {
        this.moduleScriptProvider = moduleScriptProvider;
        return this;
    }
    
    public RequireBuilder setPostExec(final Script postExec) {
        this.postExec = postExec;
        return this;
    }
    
    public RequireBuilder setPreExec(final Script preExec) {
        this.preExec = preExec;
        return this;
    }
    
    public RequireBuilder setSandboxed(final boolean sandboxed) {
        this.sandboxed = sandboxed;
        return this;
    }
    
    public Require createRequire(final Context cx, final Scriptable globalScope) {
        return new Require(cx, globalScope, this.moduleScriptProvider, this.preExec, this.postExec, this.sandboxed);
    }
}
