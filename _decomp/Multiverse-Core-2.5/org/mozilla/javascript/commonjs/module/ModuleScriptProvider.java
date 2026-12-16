// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.commonjs.module;

import org.mozilla.javascript.Scriptable;
import java.net.URI;
import org.mozilla.javascript.Context;

public interface ModuleScriptProvider
{
    ModuleScript getModuleScript(final Context p0, final String p1, final URI p2, final URI p3, final Scriptable p4) throws Exception;
}
