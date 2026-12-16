// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import org.bukkit.entity.WaterMob;
import org.bukkit.entity.Squid;
import org.bukkit.entity.Entity;
import net.citizensnpcs.api.util.SpigotUtil;
import org.bukkit.Material;
import org.bukkit.block.Block;
import org.bukkit.util.Vector;
import net.citizensnpcs.api.npc.NPC;

public class SwimmingExaminer implements BlockExaminer
{
    private boolean canSwimInLava;
    private final NPC npc;
    private static final Vector UP;
    
    public SwimmingExaminer(final NPC npc) {
        this.npc = npc;
    }
    
    public boolean canSwimInLava() {
        return this.canSwimInLava;
    }
    
    @Override
    public float getCost(final BlockSource source, final PathPoint point) {
        if (isWaterMob(this.npc.getEntity()) && !MinecraftBlockExaminer.isLiquidOrInLiquid(source.getBlockAt(point.getVector()))) {
            return 1.0f;
        }
        return 0.0f;
    }
    
    @Override
    public PassableState isPassable(final BlockSource source, final PathPoint point) {
        final Vector vector = point.getVector();
        if (!MinecraftBlockExaminer.isLiquidOrInLiquid(source.getWorld().getBlockAt(vector.getBlockX(), vector.getBlockY(), vector.getBlockZ()))) {
            return PassableState.IGNORE;
        }
        if (isWaterMob(this.npc.getEntity())) {
            return PassableState.PASSABLE;
        }
        final Block block = source.getBlockAt(vector.clone().add(SwimmingExaminer.UP));
        return (this.isSwimmableLiquid(block.getType()) || MinecraftBlockExaminer.canStandIn(block)) ? PassableState.PASSABLE : PassableState.UNPASSABLE;
    }
    
    private boolean isSwimmableLiquid(final Material material) {
        if (material == Material.LAVA || (!SpigotUtil.isUsing1_13API() && material == Material.valueOf("STATIONARY_LAVA"))) {
            return this.canSwimInLava();
        }
        return material == Material.WATER || (!SpigotUtil.isUsing1_13API() && material == Material.valueOf("STATIONARY_WATER"));
    }
    
    public void setCanSwimInLava(final boolean canSwimInLava) {
        this.canSwimInLava = canSwimInLava;
    }
    
    public static boolean isWaterMob(final Entity entity) {
        if (entity == null) {
            return false;
        }
        if (!SpigotUtil.isUsing1_13API()) {
            return entity instanceof Squid;
        }
        return entity instanceof WaterMob || entity.getType().name().equals("TURTLE") || entity.getType().name().equals("FROG") || entity.getType().name().equals("AXOLOTL");
    }
    
    static {
        UP = new Vector(0, 1, 0);
    }
}
