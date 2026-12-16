// 
// Decompiled by Procyon v0.6.0
// 

package com.gmail.filoghost.holographicdisplays.api;

import org.bukkit.World;
import org.bukkit.Location;
import com.gmail.filoghost.holographicdisplays.api.line.HologramLine;
import com.gmail.filoghost.holographicdisplays.api.line.ItemLine;
import org.bukkit.inventory.ItemStack;
import com.gmail.filoghost.holographicdisplays.api.line.TextLine;

@Deprecated
public interface Hologram
{
    @Deprecated
    TextLine appendTextLine(final String p0);
    
    @Deprecated
    ItemLine appendItemLine(final ItemStack p0);
    
    @Deprecated
    TextLine insertTextLine(final int p0, final String p1);
    
    @Deprecated
    ItemLine insertItemLine(final int p0, final ItemStack p1);
    
    @Deprecated
    HologramLine getLine(final int p0);
    
    @Deprecated
    void removeLine(final int p0);
    
    @Deprecated
    void clearLines();
    
    @Deprecated
    int size();
    
    @Deprecated
    double getHeight();
    
    @Deprecated
    void teleport(final Location p0);
    
    @Deprecated
    void teleport(final World p0, final double p1, final double p2, final double p3);
    
    @Deprecated
    Location getLocation();
    
    @Deprecated
    double getX();
    
    @Deprecated
    double getY();
    
    @Deprecated
    double getZ();
    
    @Deprecated
    World getWorld();
    
    @Deprecated
    VisibilityManager getVisibilityManager();
    
    @Deprecated
    long getCreationTimestamp();
    
    @Deprecated
    boolean isAllowPlaceholders();
    
    @Deprecated
    void setAllowPlaceholders(final boolean p0);
    
    @Deprecated
    void delete();
    
    @Deprecated
    boolean isDeleted();
}
