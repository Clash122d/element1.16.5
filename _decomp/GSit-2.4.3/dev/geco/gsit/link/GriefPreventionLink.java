// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.link;

import java.util.logging.Level;
import me.ryanhamshire.GriefPrevention.Claim;
import me.ryanhamshire.GriefPrevention.GriefPrevention;
import org.bukkit.entity.Player;
import org.bukkit.Location;
import dev.geco.gsit.GSitMain;

public class GriefPreventionLink
{
    private final GSitMain gSitMain;
    
    public GriefPreventionLink(final GSitMain gSitMain) {
        this.gSitMain = gSitMain;
    }
    
    public boolean canUseInLocation(final Location location, final Player player) {
        try {
            final Claim claim = GriefPrevention.instance.dataStore.getClaimAt(location, false, (Claim)null);
            return claim == null || claim.canSiege(player);
        }
        catch (final Throwable e) {
            this.gSitMain.getLogger().log(Level.SEVERE, "Could not check GriefPrevention location!", e);
            return true;
        }
    }
}
