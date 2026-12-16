// 
// Decompiled by Procyon v0.6.0
// 

package com.onarandombox.MultiverseCore.api;

import com.onarandombox.MultiverseCore.MultiverseCore;

public interface MVPlugin extends LoggablePlugin
{
    @Deprecated
    String dumpVersionInfo(final String p0);
    
    MultiverseCore getCore();
    
    void setCore(final MultiverseCore p0);
    
    int getProtocolVersion();
}
