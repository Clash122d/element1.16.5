// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import net.citizensnpcs.api.ai.event.CancelReason;
import net.citizensnpcs.api.ai.event.NavigatorCallback;
import net.citizensnpcs.api.npc.MetadataStore;
import org.bukkit.World;
import java.util.List;
import net.citizensnpcs.api.npc.NPC;
import java.util.Collection;
import com.google.common.collect.Lists;
import java.util.EnumSet;
import org.bukkit.block.data.BlockData;
import org.bukkit.block.data.Waterlogged;
import java.util.function.Function;
import java.util.Random;
import org.bukkit.Location;
import org.bukkit.block.BlockFace;
import org.bukkit.block.data.type.TrapDoor;
import org.bukkit.block.data.type.Slab;
import org.bukkit.block.Block;
import net.citizensnpcs.api.util.SpigotUtil;
import org.bukkit.util.Vector;
import org.bukkit.Material;
import java.util.Set;

public class MinecraftBlockExaminer implements BlockExaminer
{
    private static final Set<Material> CLIMBABLE;
    private static final Set<Material> LIQUIDS;
    private static final Set<Material> NOT_JUMPABLE;
    private static boolean SUPPORT_WATERLOGGED;
    private static final Set<Material> UNWALKABLE;
    private static Material WEB;
    
    @Override
    public float getCost(final BlockSource source, final PathPoint point) {
        final Vector pos = point.getVector();
        final Material above = source.getMaterialAt(pos.getBlockX(), pos.getBlockY() + 1, pos.getBlockZ());
        final Material below = source.getMaterialAt(pos.getBlockX(), pos.getBlockY() - 1, pos.getBlockZ());
        final Material in = source.getMaterialAt(pos);
        if (above == MinecraftBlockExaminer.WEB || in == MinecraftBlockExaminer.WEB) {
            return 1.0f;
        }
        if (below == Material.SOUL_SAND || below == Material.ICE) {
            return 1.0f;
        }
        if (!isLiquidOrInLiquid(source.getWorld().getBlockAt(pos.getBlockX(), pos.getBlockY(), pos.getBlockZ()))) {
            return 0.0f;
        }
        if (in == Material.LAVA) {
            return 2.0f;
        }
        return 1.0f;
    }
    
    private boolean isClimbable(final Material mat) {
        return MinecraftBlockExaminer.CLIMBABLE.contains(mat);
    }
    
    @Override
    public PassableState isPassable(final BlockSource source, final PathPoint point) {
        final Vector pos = point.getVector();
        if (!SpigotUtil.checkYSafe(pos.getBlockY(), source.getWorld())) {
            return PassableState.UNPASSABLE;
        }
        final Block above = source.getBlockAt(pos.getBlockX(), pos.getBlockY() + 1, pos.getBlockZ());
        final Material below = source.getMaterialAt(pos.getBlockX(), pos.getBlockY() - 1, pos.getBlockZ());
        final Block in = source.getBlockAt(pos);
        final boolean canStand = canStandOn(below) || isLiquid(in.getType(), below) || this.isClimbable(below);
        if (!canStand) {
            return PassableState.UNPASSABLE;
        }
        if (this.isClimbable(in.getType()) && (this.isClimbable(above.getType()) || this.isClimbable(below))) {
            point.addCallback(new LadderClimber());
        }
        else if (!canStandIn(above) || !canStandIn(in)) {
            return PassableState.UNPASSABLE;
        }
        if (!canJumpOn(below)) {
            if (point.getParentPoint() == null) {
                return PassableState.UNPASSABLE;
            }
            final Vector parentPos = point.getParentPoint().getVector();
            if ((parentPos.getX() != pos.getX() || parentPos.getZ() != pos.getZ()) && pos.clone().subtract(point.getParentPoint().getVector()).getY() == 1.0) {
                return PassableState.UNPASSABLE;
            }
        }
        return PassableState.PASSABLE;
    }
    
    private static boolean canJumpOn(final Material mat) {
        return !MinecraftBlockExaminer.NOT_JUMPABLE.contains(mat);
    }
    
    public static boolean canStandIn(final Block... blocks) {
        boolean passable = true;
        for (final Block block : blocks) {
            passable &= !block.getType().isSolid();
            if (SpigotUtil.isUsing1_13API()) {
                if (block.getBlockData() instanceof Slab) {
                    final Slab slab = (Slab)block.getBlockData();
                    if (slab.getType() != Slab.Type.BOTTOM) {
                        passable = false;
                    }
                }
                else if (block.getBlockData() instanceof TrapDoor) {
                    final TrapDoor trapdoor = (TrapDoor)block.getBlockData();
                    passable &= trapdoor.isOpen();
                }
            }
        }
        return passable;
    }
    
    public static boolean canStandIn(final Material... mat) {
        boolean passable = true;
        for (final Material m : mat) {
            passable &= !m.isSolid();
        }
        return passable;
    }
    
    public static boolean canStandOn(final Block block) {
        final Block up = block.getRelative(BlockFace.UP);
        boolean standable = canStandOn(block.getType());
        if (SpigotUtil.isUsing1_13API() && block.getBlockData() instanceof TrapDoor) {
            final TrapDoor trapdoor = (TrapDoor)block.getBlockData();
            standable = !trapdoor.isOpen();
        }
        return standable && canStandIn(up, up.getRelative(BlockFace.UP));
    }
    
    public static boolean canStandOn(final Material mat) {
        return !MinecraftBlockExaminer.UNWALKABLE.contains(mat) && mat.isSolid();
    }
    
    public static Location findRandomValidLocation(final Location base, final int xrange, final int yrange) {
        return findRandomValidLocation(base, xrange, yrange, null, new Random());
    }
    
    public static Location findRandomValidLocation(final Location base, final int xrange, final int yrange, final Function<Block, Boolean> filter) {
        return findRandomValidLocation(base, xrange, yrange, filter, new Random());
    }
    
    public static Location findRandomValidLocation(final Location base, final int xrange, final int yrange, final Function<Block, Boolean> filter, final Random random) {
        for (int i = 0; i < 10; ++i) {
            final int x = base.getBlockX() + random.nextInt(2 * xrange + 1) - xrange;
            final int y = base.getBlockY() + random.nextInt(2 * yrange + 1) - yrange;
            final int z = base.getBlockZ() + random.nextInt(2 * xrange + 1) - xrange;
            if (base.getWorld().isChunkLoaded(x >> 4, z >> 4)) {
                final Block block = base.getWorld().getBlockAt(x, y, z);
                if (canStandOn(block)) {
                    if (filter == null || filter.apply(block)) {
                        return block.getLocation().add(0.0, 1.0, 0.0);
                    }
                }
            }
        }
        return null;
    }
    
    public static Location findValidLocation(final Location location, final int radius) {
        return findValidLocation(location, radius, radius);
    }
    
    public static Location findValidLocation(final Location location, final int xradius, final int yradius) {
        return findValidLocation(location, xradius, yradius, b -> true);
    }
    
    public static Location findValidLocation(final Location location, final int xradius, final int yradius, final Function<Block, Boolean> filter) {
        final Block base = location.getBlock();
        if (filter.apply(base) && canStandOn(base.getRelative(BlockFace.DOWN))) {
            return location;
        }
        for (int y = -yradius; y <= yradius; ++y) {
            for (int x = -xradius; x <= xradius; ++x) {
                for (int z = -xradius; z <= xradius; ++z) {
                    if (base.getWorld().isChunkLoaded(base.getX() + x >> 4, base.getZ() + z >> 4)) {
                        final Block relative = base.getRelative(x, y, z);
                        if (filter.apply(relative) && canStandOn(relative.getRelative(BlockFace.DOWN))) {
                            return relative.getLocation();
                        }
                    }
                }
            }
        }
        return location;
    }
    
    public static Location findValidLocationAbove(final Location location, final int radius) {
        final Block base = location.getBlock();
        if (canStandOn(base.getRelative(BlockFace.DOWN))) {
            return location;
        }
        for (int y = 0; y <= radius; ++y) {
            final Block relative = base.getRelative(0, y, 0);
            if (canStandOn(relative.getRelative(BlockFace.DOWN))) {
                return relative.getLocation();
            }
        }
        return location;
    }
    
    public static boolean isDoor(final Material in) {
        return in.name().contains("DOOR") && !in.name().contains("TRAPDOOR");
    }
    
    public static boolean isGate(final Material in) {
        return in.name().contains("GATE") && !in.name().contains("GATEWAY");
    }
    
    public static boolean isLiquid(final Material... materials) {
        for (final Material mat : materials) {
            if (MinecraftBlockExaminer.LIQUIDS.contains(mat)) {
                return true;
            }
        }
        return false;
    }
    
    public static boolean isLiquidOrInLiquid(final Block block) {
        if (isLiquid(block.getType())) {
            return true;
        }
        if (!MinecraftBlockExaminer.SUPPORT_WATERLOGGED) {
            return false;
        }
        try {
            final BlockData data = block.getBlockData();
            return data instanceof Waterlogged && ((Waterlogged)data).isWaterlogged();
        }
        catch (final Throwable t) {
            return MinecraftBlockExaminer.SUPPORT_WATERLOGGED = false;
        }
    }
    
    static {
        CLIMBABLE = EnumSet.of(Material.LADDER, Material.VINE);
        LIQUIDS = EnumSet.of(Material.WATER, Material.LAVA);
        NOT_JUMPABLE = EnumSet.of(Material.SPRUCE_FENCE, Material.BIRCH_FENCE, Material.JUNGLE_FENCE, Material.ACACIA_FENCE, Material.DARK_OAK_FENCE);
        MinecraftBlockExaminer.SUPPORT_WATERLOGGED = true;
        UNWALKABLE = EnumSet.of(Material.AIR, Material.CACTUS);
        MinecraftBlockExaminer.WEB = (SpigotUtil.isUsing1_13API() ? Material.COBWEB : Material.valueOf("WEB"));
        if (!SpigotUtil.isUsing1_13API()) {
            MinecraftBlockExaminer.LIQUIDS.add(Material.valueOf("STATIONARY_LAVA"));
            MinecraftBlockExaminer.LIQUIDS.add(Material.valueOf("STATIONARY_WATER"));
            MinecraftBlockExaminer.UNWALKABLE.add(Material.valueOf("STATIONARY_LAVA"));
            MinecraftBlockExaminer.NOT_JUMPABLE.addAll(Lists.newArrayList((Object[])new Material[] { Material.valueOf("FENCE"), Material.valueOf("IRON_FENCE"), Material.valueOf("NETHER_FENCE"), Material.valueOf("COBBLE_WALL") }));
        }
        else {
            try {
                MinecraftBlockExaminer.UNWALKABLE.add(Material.valueOf("CAMPFIRE"));
            }
            catch (final IllegalArgumentException ex) {}
            try {
                MinecraftBlockExaminer.CLIMBABLE.add(Material.valueOf("SCAFFOLDING"));
            }
            catch (final IllegalArgumentException ex2) {}
            MinecraftBlockExaminer.NOT_JUMPABLE.addAll(Lists.newArrayList((Object[])new Material[] { Material.valueOf("OAK_FENCE"), Material.valueOf("NETHER_BRICK_FENCE"), Material.valueOf("COBBLESTONE_WALL") }));
            try {
                MinecraftBlockExaminer.NOT_JUMPABLE.add(Material.valueOf("MANGROVE_FENCE"));
            }
            catch (final IllegalArgumentException ex3) {}
        }
    }
    
    private class LadderClimber implements PathPoint.PathCallback
    {
        boolean added;
        
        private LadderClimber() {
            this.added = false;
        }
        
        @Override
        public void run(final NPC npc, final Block point, final List<Block> path, final int index) {
            if (this.added || npc.data().get("running-ladder", false)) {
                this.added = true;
                return;
            }
            npc.getNavigator().getLocalParameters().addRunCallback(new Runnable() {
                Location dummy = new Location((World)null, 0.0, 0.0, 0.0);
                boolean sneakingForScaffolding;
                
                private boolean isScaffolding(final Material type) {
                    return type.name().contains("SCAFFOLDING");
                }
                
                @Override
                public void run() {
                    if (index + 1 >= path.size()) {
                        return;
                    }
                    final Location loc = npc.getEntity().getLocation(this.dummy);
                    final Material in = loc.getBlock().getType();
                    final Block next = path.get(index + 1);
                    final Block prev = path.get(index);
                    if (MinecraftBlockExaminer.this.isClimbable(in) || MinecraftBlockExaminer.this.isClimbable(loc.getBlock().getRelative(BlockFace.DOWN).getType()) || this.isScaffolding(next.getType())) {
                        if (next.getY() > prev.getY()) {
                            npc.getEntity().setVelocity(npc.getEntity().getVelocity().setY(0.3));
                            if (this.sneakingForScaffolding) {
                                final MetadataStore data = npc.data();
                                final NPC.Metadata sneaking = NPC.Metadata.SNEAKING;
                                final boolean b = false;
                                this.sneakingForScaffolding = b;
                                data.set(sneaking, b);
                            }
                        }
                        else if (this.isScaffolding(in) || this.isScaffolding(next.getType())) {
                            if (loc.distance(next.getLocation().add(0.5, 1.0, 0.5)) < 0.4) {
                                final MetadataStore data2 = npc.data();
                                final NPC.Metadata sneaking2 = NPC.Metadata.SNEAKING;
                                final boolean b2 = true;
                                this.sneakingForScaffolding = b2;
                                data2.set(sneaking2, b2);
                            }
                        }
                        else if (next.getY() < prev.getY()) {
                            npc.getEntity().setVelocity(npc.getEntity().getVelocity().setY(-0.2));
                        }
                    }
                    else if (this.sneakingForScaffolding) {
                        final MetadataStore data3 = npc.data();
                        final NPC.Metadata sneaking3 = NPC.Metadata.SNEAKING;
                        final boolean b3 = false;
                        this.sneakingForScaffolding = b3;
                        data3.set(sneaking3, b3);
                    }
                }
            });
            npc.getNavigator().getLocalParameters().addSingleUseCallback(new NavigatorCallback() {
                @Override
                public void onCompletion(final CancelReason cancelReason) {
                    npc.data().set("running-ladder", false);
                    npc.data().set(NPC.Metadata.SNEAKING, false);
                }
            });
            this.added = true;
        }
    }
}
