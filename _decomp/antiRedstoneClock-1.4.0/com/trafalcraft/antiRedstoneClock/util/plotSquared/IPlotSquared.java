// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.util.plotSquared;

import org.bukkit.Location;

public interface IPlotSquared
{
    void init();
    
    boolean isAllowedPlot(final Location p0);
    
    String getVersion();
}
