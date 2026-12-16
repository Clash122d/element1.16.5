// 
// Decompiled by Procyon v0.6.0
// 

package com.trafalcraft.antiRedstoneClock.util.plotSquared;

import org.bukkit.plugin.Plugin;
import org.bukkit.Bukkit;
import java.util.Objects;
import com.plotsquared.core.plot.Plot;
import com.plotsquared.core.plot.PlotArea;
import com.plotsquared.core.PlotSquared;
import org.bukkit.Location;
import com.plotsquared.core.plot.flag.PlotFlag;
import com.plotsquared.core.plot.flag.GlobalFlagContainer;
import com.trafalcraft.antiRedstoneClock.util.plotSquared.flag5.AntiRedstoneClockFlag;

class PlotSquared_5 implements IPlotSquared
{
    @Override
    public void init() {
        final AntiRedstoneClockFlag antiRedstoneClockFlag = new AntiRedstoneClockFlag(true);
        GlobalFlagContainer.getInstance().addFlag((PlotFlag)antiRedstoneClockFlag);
    }
    
    @Override
    public boolean isAllowedPlot(final Location location) {
        final com.plotsquared.core.location.Location plotSquaredLocation = new com.plotsquared.core.location.Location(location.getWorld().getName(), location.getBlockX(), 1, location.getBlockZ());
        final PlotArea applicablePlotArea = PlotSquared.get().getPlotAreaManager().getPlotArea(plotSquaredLocation);
        return this.checkFlag(plotSquaredLocation, applicablePlotArea);
    }
    
    private boolean checkFlag(final com.plotsquared.core.location.Location plotSquaredLocation, final PlotArea applicablePlotArea) {
        try {
            return !(boolean)((AntiRedstoneClockFlag)Objects.requireNonNull(applicablePlotArea.getPlot(plotSquaredLocation)).getFlagContainer().getFlag((Class)AntiRedstoneClockFlag.class)).getValue();
        }
        catch (final NullPointerException npe) {
            return false;
        }
    }
    
    @Override
    public String getVersion() {
        final Plugin plugin = Bukkit.getServer().getPluginManager().getPlugin("PlotSquared");
        return plugin.getDescription().getVersion().split("\\.")[0];
    }
}
