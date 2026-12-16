// 
// Decompiled by Procyon v0.6.0
// 

package dev.geco.gsit.link.worldguard;

import dev.geco.gsit.object.IGCrawl;
import dev.geco.gsit.object.GStopReason;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.protection.association.RegionAssociable;
import dev.geco.gsit.link.WorldGuardLink;
import com.sk89q.worldguard.session.MoveType;
import com.sk89q.worldguard.protection.regions.ProtectedRegion;
import java.util.Set;
import com.sk89q.worldguard.protection.ApplicableRegionSet;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldguard.LocalPlayer;
import com.sk89q.worldguard.session.Session;
import com.sk89q.worldguard.protection.flags.StateFlag;
import dev.geco.gsit.GSitMain;
import com.sk89q.worldguard.session.handler.Handler;

public class RegionFlagHandler extends Handler
{
    public static final Factory FACTORY;
    private final GSitMain gSitMain;
    private StateFlag.State currentPlayerSitFlagState;
    private StateFlag.State currentCrawlFlagState;
    
    public RegionFlagHandler(final Session session) {
        super(session);
        this.currentPlayerSitFlagState = null;
        this.currentCrawlFlagState = null;
        this.gSitMain = GSitMain.getInstance();
    }
    
    public boolean onCrossBoundary(final LocalPlayer player, final Location from, final Location to, final ApplicableRegionSet toSet, final Set<ProtectedRegion> entered, final Set<ProtectedRegion> exited, final MoveType moveType) {
        final StateFlag.State playerSitFlagState = toSet.queryState((RegionAssociable)player, new StateFlag[] { WorldGuardLink.PLAYERSIT_FLAG });
        if (playerSitFlagState != this.currentPlayerSitFlagState) {
            this.currentPlayerSitFlagState = playerSitFlagState;
            this.handlePlayerSitFlagChange(player);
        }
        final StateFlag.State crawlFlagState = toSet.queryState((RegionAssociable)player, new StateFlag[] { WorldGuardLink.CRAWL_FLAG });
        if (crawlFlagState != this.currentCrawlFlagState) {
            this.currentCrawlFlagState = crawlFlagState;
            this.handleCrawlFlagChange(player);
        }
        return true;
    }
    
    private void handlePlayerSitFlagChange(final LocalPlayer localPlayer) {
        if (this.currentPlayerSitFlagState != StateFlag.State.DENY) {
            return;
        }
        this.gSitMain.getPlayerSitService().stopPlayerSit(BukkitAdapter.adapt((Player)localPlayer), GStopReason.REGION);
    }
    
    private void handleCrawlFlagChange(final LocalPlayer localPlayer) {
        if (this.currentCrawlFlagState != StateFlag.State.DENY) {
            return;
        }
        final IGCrawl crawl = this.gSitMain.getCrawlService().getCrawlByPlayer(BukkitAdapter.adapt((Player)localPlayer));
        if (crawl == null) {
            return;
        }
        this.gSitMain.getCrawlService().stopCrawl(crawl, GStopReason.REGION);
    }
    
    static {
        FACTORY = new Factory();
    }
    
    public static class Factory extends Handler.Factory<RegionFlagHandler>
    {
        public RegionFlagHandler create(final Session session) {
            return new RegionFlagHandler(session);
        }
    }
}
