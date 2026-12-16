// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.commonjs.module;

import java.net.URI;
import org.mozilla.javascript.Script;
import java.io.Serializable;

public class ModuleScript implements Serializable
{
    private static final long serialVersionUID = 1L;
    private final Script script;
    private final URI uri;
    private final URI base;
    
    public ModuleScript(final Script script, final URI uri, final URI base) {
        this.script = script;
        this.uri = uri;
        this.base = base;
    }
    
    public Script getScript() {
        return this.script;
    }
    
    public URI getUri() {
        return this.uri;
    }
    
    public URI getBase() {
        return this.base;
    }
    
    public boolean isSandboxed() {
        return this.base != null && this.uri != null && !this.base.relativize(this.uri).isAbsolute();
    }
}
