// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.core.unsafe;

import org.by1337.blib.unsafe.PluginClasspathUtil;
import org.by1337.blib.unsafe.BLibUnsafe;

public class BLibUnsafeImpl implements BLibUnsafe
{
    public static final BLibUnsafeImpl INSTANCE;
    private final PluginClasspathUtil pluginClasspathUtil;
    
    public BLibUnsafeImpl() {
        this.pluginClasspathUtil = new PluginClasspathUtilImpl();
    }
    
    @Override
    public PluginClasspathUtil getPluginClasspathUtil() {
        return this.pluginClasspathUtil;
    }
    
    static {
        INSTANCE = new BLibUnsafeImpl();
    }
}
