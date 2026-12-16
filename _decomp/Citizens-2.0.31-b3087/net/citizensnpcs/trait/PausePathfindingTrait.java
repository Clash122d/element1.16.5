// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import net.citizensnpcs.api.CitizensAPI;
import org.bukkit.Bukkit;
import org.bukkit.event.EventHandler;
import net.citizensnpcs.api.event.NPCRightClickEvent;
import net.citizensnpcs.api.persistence.Persist;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("pausepathfinding")
public class PausePathfindingTrait extends Trait
{
    @Persist("pauseticks")
    private int pauseTicks;
    @Persist("playerrange")
    private double playerRange;
    @Persist("rightclick")
    private boolean rightclick;
    private int unpauseTaskId;
    
    public PausePathfindingTrait() {
        super("pausepathfinding");
        this.playerRange = -1.0;
        this.unpauseTaskId = -1;
    }
    
    @EventHandler(ignoreCancelled = true)
    public void onInteract(final NPCRightClickEvent event) {
        if (!this.rightclick || event.getNPC() != this.npc) {
            return;
        }
        this.pause();
        event.setDelayedCancellation(true);
    }
    
    private void pause() {
        if (this.unpauseTaskId != -1) {
            Bukkit.getScheduler().cancelTask(this.unpauseTaskId);
        }
        this.npc.getNavigator().cancelNavigation();
        this.npc.getNavigator().setPaused(true);
        this.unpauseTaskId = Bukkit.getScheduler().scheduleSyncDelayedTask(CitizensAPI.getPlugin(), () -> this.npc.getNavigator().setPaused(false), (this.pauseTicks <= 0) ? 20L : ((long)this.pauseTicks));
    }
    
    @Override
    public void run() {
        if (this.playerRange == -1.0 || !this.npc.isSpawned()) {
            return;
        }
        if (this.unpauseTaskId == -1 && !this.npc.getNavigator().isNavigating()) {
            return;
        }
        if (CitizensAPI.getLocationLookup().getNearbyPlayers(this.npc.getStoredLocation(), this.playerRange).iterator().hasNext()) {
            this.pause();
        }
    }
    
    public void setPauseTicks(final int pauseTicks) {
        this.pauseTicks = pauseTicks;
    }
    
    public void setPlayerRangeBlocks(final double range) {
        this.playerRange = range;
    }
    
    public void setRightClick(final boolean rightclick) {
        this.rightclick = rightclick;
    }
}
