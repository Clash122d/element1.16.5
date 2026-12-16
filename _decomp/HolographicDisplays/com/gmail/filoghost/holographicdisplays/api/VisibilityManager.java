// 
// Decompiled by Procyon v0.6.0
// 

package com.gmail.filoghost.holographicdisplays.api;

import org.bukkit.entity.Player;

@Deprecated
public interface VisibilityManager
{
    @Deprecated
    boolean isVisibleByDefault();
    
    @Deprecated
    void setVisibleByDefault(final boolean p0);
    
    @Deprecated
    void showTo(final Player p0);
    
    @Deprecated
    void hideTo(final Player p0);
    
    @Deprecated
    boolean isVisibleTo(final Player p0);
    
    @Deprecated
    void resetVisibility(final Player p0);
    
    @Deprecated
    void resetVisibilityAll();
}
