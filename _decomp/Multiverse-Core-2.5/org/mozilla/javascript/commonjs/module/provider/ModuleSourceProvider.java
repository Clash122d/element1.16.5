// 
// Decompiled by Procyon v0.6.0
// 

package org.mozilla.javascript.commonjs.module.provider;

import java.net.URISyntaxException;
import java.io.IOException;
import org.mozilla.javascript.Scriptable;
import java.net.URI;
import java.io.Reader;

public interface ModuleSourceProvider
{
    public static final ModuleSource NOT_MODIFIED = new ModuleSource(null, null, null, null, null);
    
    ModuleSource loadSource(final String p0, final Scriptable p1, final Object p2) throws IOException, URISyntaxException;
    
    ModuleSource loadSource(final URI p0, final URI p1, final Object p2) throws IOException, URISyntaxException;
}
