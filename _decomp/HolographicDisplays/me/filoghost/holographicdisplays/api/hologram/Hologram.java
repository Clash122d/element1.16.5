// 
// Decompiled by Procyon v0.6.0
// 

package me.filoghost.holographicdisplays.api.hologram;

import org.bukkit.Location;
import org.bukkit.World;
import me.filoghost.holographicdisplays.api.Position;
import org.jetbrains.annotations.NotNull;

public interface Hologram
{
    @NotNull
    HologramLines getLines();
    
    @NotNull
    VisibilitySettings getVisibilitySettings();
    
    @NotNull
    Position getPosition();
    
    void setPosition(@NotNull final Position p0);
    
    void setPosition(@NotNull final String p0, final double p1, final double p2, final double p3);
    
    void setPosition(@NotNull final World p0, final double p1, final double p2, final double p3);
    
    void setPosition(@NotNull final Location p0);
    
    @NotNull
    PlaceholderSetting getPlaceholderSetting();
    
    void setPlaceholderSetting(@NotNull final PlaceholderSetting p0);
    
    void delete();
    
    boolean isDeleted();
}
