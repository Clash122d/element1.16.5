// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.api.hologram;

import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public interface VisibilitySettings
{
    @NotNull
    Visibility getGlobalVisibility();
    
    void setGlobalVisibility(@NotNull final Visibility p0);
    
    void setIndividualVisibility(@NotNull final Player p0, @NotNull final Visibility p1);
    
    void removeIndividualVisibility(@NotNull final Player p0);
    
    void clearIndividualVisibilities();
    
    boolean isVisibleTo(@NotNull final Player p0);
    
    public enum Visibility
    {
        VISIBLE, 
        HIDDEN;
    }
}
