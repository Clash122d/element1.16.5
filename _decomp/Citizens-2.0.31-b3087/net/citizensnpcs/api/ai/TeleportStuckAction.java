// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.ai;

import org.bukkit.block.Block;
import org.bukkit.Location;
import org.bukkit.event.player.PlayerTeleportEvent;
import net.citizensnpcs.api.astar.pathfinder.MinecraftBlockExaminer;
import org.bukkit.block.BlockFace;
import net.citizensnpcs.api.npc.NPC;

public class TeleportStuckAction implements StuckAction
{
    public static TeleportStuckAction INSTANCE;
    private static final int MAX_ITERATIONS = 10;
    
    private TeleportStuckAction() {
    }
    
    @Override
    public boolean run(final NPC npc, final Navigator navigator) {
        if (!npc.isSpawned()) {
            return false;
        }
        final Location base = navigator.getTargetAsLocation();
        if (base == null || base.getWorld() != npc.getEntity().getWorld()) {
            return true;
        }
        Block block = base.getBlock().getRelative(BlockFace.DOWN);
        int iterations = 0;
        while (!MinecraftBlockExaminer.canStandOn(block)) {
            if (iterations++ >= 10) {
                block = base.getBlock().getRelative(BlockFace.DOWN);
                break;
            }
            block = block.getRelative(BlockFace.UP);
        }
        npc.teleport(block.getRelative(BlockFace.UP).getLocation(), PlayerTeleportEvent.TeleportCause.PLUGIN);
        return false;
    }
    
    @Override
    public String toString() {
        return "TeleportStuckAction";
    }
    
    static {
        TeleportStuckAction.INSTANCE = new TeleportStuckAction();
    }
}
