// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.unsafe;

import java.net.URL;
import java.io.File;
import org.bukkit.plugin.Plugin;

public interface PluginClasspathUtil
{
    void addUrl(final Plugin p0, final File p1);
    
    void addUrl(final Plugin p0, final URL p1);
    
    Class<?> defineClass(final Plugin p0, final String p1, final byte[] p2, final int p3, final int p4);
}
