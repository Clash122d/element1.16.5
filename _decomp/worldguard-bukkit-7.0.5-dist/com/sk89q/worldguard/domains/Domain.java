// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.domains;

import java.util.UUID;
import com.sk89q.worldguard.LocalPlayer;

public interface Domain
{
    boolean contains(final LocalPlayer p0);
    
    boolean contains(final UUID p0);
    
    @Deprecated
    boolean contains(final String p0);
    
    int size();
    
    void clear();
}
