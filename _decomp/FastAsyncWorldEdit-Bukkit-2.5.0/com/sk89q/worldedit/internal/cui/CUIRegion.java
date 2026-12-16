// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.internal.cui;

import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.LocalSession;

public interface CUIRegion
{
    void describeCUI(final LocalSession session, final Actor player);
    
    void describeLegacyCUI(final LocalSession session, final Actor player);
    
    int getProtocolVersion();
    
    String getTypeID();
    
    String getLegacyTypeID();
}
