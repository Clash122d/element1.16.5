// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.link;

import com.plotsquared.core.plot.Plot;
import com.plotsquared.core.plot.PlotArea;
import com.plotsquared.core.player.PlotPlayer;
import java.util.logging.Level;
import com.plotsquared.core.PlotAPI;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import dev.geco.gsit.GSitMain;

public class PlotSquaredLink
{
    private final GSitMain gSitMain;
    
    public PlotSquaredLink(final GSitMain gSitMain) {
        this.gSitMain = gSitMain;
    }
    
    public boolean canUseSitInLocation(final Location Location, final Player Player) {
        return this.gSitMain.getEntityUtil().isSitLocationValid(Location) && this.canUseInLocation(Location, Player);
    }
    
    public boolean canUsePlayerSitInLocation(final Location Location, final Player Player) {
        return this.gSitMain.getEntityUtil().isPlayerSitLocationValid(Location) && this.canUseInLocation(Location, Player);
    }
    
    public boolean canUseInLocation(final Location Location, final Player Player) {
        try {
            final PlotAPI plotAPI = new PlotAPI();
            final PlotPlayer<?> plotPlayer = (PlotPlayer<?>)plotAPI.wrapPlayer(Player.getUniqueId());
            if (plotPlayer == null) {
                return true;
            }
            final com.plotsquared.core.location.Location location = com.plotsquared.core.location.Location.at(plotPlayer.getLocation().getWorld(), Location.getBlockX(), Location.getBlockY(), Location.getBlockZ());
            final PlotArea plotArea = plotAPI.getPlotSquared().getPlotAreaManager().getApplicablePlotArea(location);
            if (plotArea == null) {
                return true;
            }
            final Plot plot = plotArea.getOwnedPlot(location);
            return plot == null || (!plot.isDenied(Player.getUniqueId()) && plot.isAdded(Player.getUniqueId()));
        }
        catch (final Throwable e) {
            this.gSitMain.getLogger().log(Level.SEVERE, "Could not check PlotSquared location!", e);
            return true;
        }
    }
    
    public boolean isPlotSquaredVersionSupported() {
        try {
            new PlotAPI();
            return true;
        }
        catch (final Throwable t) {
            return false;
        }
    }
}
