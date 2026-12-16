// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform;

import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.world.gamemode.GameModes;
import com.sk89q.worldedit.world.gamemode.GameMode;
import com.sk89q.worldedit.util.auth.AuthorizationException;
import com.sk89q.worldedit.internal.cui.CUIEvent;
import com.fastasyncworldedit.core.util.TaskManager;
import com.fastasyncworldedit.core.configuration.Caption;
import java.io.File;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.regions.RegionSelector;
import com.sk89q.worldedit.regions.selector.CuboidRegionSelector;
import com.sk89q.worldedit.regions.selector.Polygonal2DRegionSelector;
import com.sk89q.worldedit.regions.Polygonal2DRegion;
import com.sk89q.worldedit.regions.selector.CylinderRegionSelector;
import com.sk89q.worldedit.regions.CylinderRegion;
import com.sk89q.worldedit.regions.selector.ConvexPolyhedralRegionSelector;
import com.sk89q.worldedit.regions.ConvexPolyhedralRegion;
import com.fastasyncworldedit.core.util.WEManager;
import com.fastasyncworldedit.core.regions.FaweMaskManager;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.util.TargetBlock;
import javax.annotation.Nullable;
import com.sk89q.worldedit.function.mask.Mask;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.MaxChangedBlocksException;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.block.BlockCategories;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.world.block.BlockState;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.item.ItemType;
import com.sk89q.worldedit.world.item.ItemTypes;
import com.sk89q.worldedit.util.HandSide;
import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.extent.Extent;
import java.util.concurrent.ConcurrentHashMap;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.WorldEditException;
import com.fastasyncworldedit.core.util.task.AsyncNotifyQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.Map;
import com.sk89q.worldedit.entity.Player;

public abstract class AbstractPlayerActor implements Actor, Player, Cloneable
{
    private final Map<String, Object> meta;
    private final AtomicInteger runningCount;
    private final AsyncNotifyQueue asyncNotifyQueue;
    
    public AbstractPlayerActor(final Map<String, Object> meta) {
        this.runningCount = new AtomicInteger();
        this.asyncNotifyQueue = new AsyncNotifyQueue((thread, throwable) -> {
            while (throwable.getCause() != null) {
                throwable = throwable.getCause();
            }
            if (throwable instanceof WorldEditException) {
                this.printError(TextComponent.of(throwable.getLocalizedMessage()));
            }
            else {
                final FaweException fe = FaweException.get(throwable);
                if (fe != null) {
                    this.printError(fe.getComponent());
                }
                else {
                    throwable.printStackTrace();
                }
            }
            return;
        });
        this.meta = meta;
    }
    
    public AbstractPlayerActor() {
        this(new ConcurrentHashMap<String, Object>());
    }
    
    @Override
    public final Extent getExtent() {
        return this.getWorld();
    }
    
    private static Direction getDirection(final double rot) {
        if (0.0 <= rot && rot < 22.5) {
            return Direction.SOUTH;
        }
        if (22.5 <= rot && rot < 67.5) {
            return Direction.SOUTHWEST;
        }
        if (67.5 <= rot && rot < 112.5) {
            return Direction.WEST;
        }
        if (112.5 <= rot && rot < 157.5) {
            return Direction.NORTHWEST;
        }
        if (157.5 <= rot && rot < 202.5) {
            return Direction.NORTH;
        }
        if (202.5 <= rot && rot < 247.5) {
            return Direction.NORTHEAST;
        }
        if (247.5 <= rot && rot < 292.5) {
            return Direction.EAST;
        }
        if (292.5 <= rot && rot < 337.5) {
            return Direction.SOUTHEAST;
        }
        if (337.5 <= rot && rot < 360.0) {
            return Direction.SOUTH;
        }
        return null;
    }
    
    @Override
    public Map<String, Object> getRawMeta() {
        return this.meta;
    }
    
    @Override
    public boolean isHoldingPickAxe() {
        final ItemType item = this.getItemInHand(HandSide.MAIN_HAND).getType();
        return item == ItemTypes.IRON_PICKAXE || item == ItemTypes.WOODEN_PICKAXE || item == ItemTypes.STONE_PICKAXE || item == ItemTypes.DIAMOND_PICKAXE || item == ItemTypes.GOLDEN_PICKAXE || item == ItemTypes.NETHERITE_PICKAXE;
    }
    
    @Override
    public void findFreePosition(final Location searchPos) {
        final Extent world = searchPos.getExtent();
        final int worldMinY = world.getMinimumPoint().getY();
        final int worldMaxY = world.getMaximumPoint().getY();
        final int x = searchPos.getBlockX();
        final int origY;
        int y = origY = Math.max(worldMinY, searchPos.getBlockY());
        final int z = searchPos.getBlockZ();
        final int yPlusSearchHeight = y + WorldEdit.getInstance().getConfiguration().defaultVerticalHeight;
        final int maxY = Math.min(worldMaxY, yPlusSearchHeight) + 2;
        byte free = 0;
        final BlockVector3 mutablePos = new MutableBlockVector3();
        while (y <= maxY) {
            if (!world.getBlock(mutablePos.setComponents(x, y, z)).getBlockType().getMaterial().isMovementBlocker()) {
                ++free;
            }
            else {
                free = 0;
            }
            if (free == 2) {
                boolean worked = true;
                if (y - 1 != origY) {
                    worked = this.trySetPosition(Vector3.at(x + 0.5, y - 2 + 1, z + 0.5));
                }
                if (worked) {
                    return;
                }
            }
            ++y;
        }
    }
    
    @Override
    public void setOnGround(final Location searchPos) {
        final Extent world = searchPos.getExtent();
        final int worldMinY = world.getMinimumPoint().getY();
        final int x = searchPos.getBlockX();
        int y = Math.max(worldMinY, searchPos.getBlockY());
        final int z = searchPos.getBlockZ();
        final int yLessSearchHeight = y - WorldEdit.getInstance().getConfiguration().defaultVerticalHeight;
        final int minY = Math.min(worldMinY, yLessSearchHeight) + 2;
        final MutableBlockVector3 mutable = new MutableBlockVector3(x, y, z);
        while (y >= minY) {
            final BlockState id = world.getBlock(mutable.mutY(y));
            if (id.getBlockType().getMaterial().isMovementBlocker() && this.trySetPosition(Vector3.at(x + 0.5, y + 1, z + 0.5))) {
                return;
            }
            --y;
        }
    }
    
    @Override
    public void findFreePosition() {
        this.findFreePosition(this.getBlockLocation());
    }
    
    private boolean isPlayerHarmingBlock(final BlockVector3 location) {
        final BlockType type = this.getWorld().getBlock(location).getBlockType();
        return type.getMaterial().isMovementBlocker() || type == BlockTypes.LAVA || BlockCategories.FIRE.contains(type);
    }
    
    private boolean isLocationGoodForStanding(final BlockVector3 location) {
        return !this.isPlayerHarmingBlock(location.add(0, 1, 0)) && !this.isPlayerHarmingBlock(location) && this.getWorld().getBlock(location.add(0, -1, 0)).getBlockType().getMaterial().isMovementBlocker();
    }
    
    @Override
    public boolean ascendLevel() {
        final World world = this.getWorld();
        final Location pos = this.getBlockLocation();
        final int x = pos.getBlockX();
        int y = Math.max(world.getMinY(), pos.getBlockY() + 1);
        final int z = pos.getBlockZ();
        final int yPlusSearchHeight = y + WorldEdit.getInstance().getConfiguration().defaultVerticalHeight;
        final int maxY = Math.min(world.getMaxY(), yPlusSearchHeight) + 2;
        final MutableBlockVector3 mutable = new MutableBlockVector3(x, y, z);
        while (y <= maxY) {
            if (this.isLocationGoodForStanding(mutable.mutY(y)) && this.trySetPosition(Vector3.at(x + 0.5, y, z + 0.5))) {
                return true;
            }
            ++y;
        }
        return false;
    }
    
    @Override
    public boolean descendLevel() {
        final World world = this.getWorld();
        final Location pos = this.getBlockLocation();
        final int x = pos.getBlockX();
        int y = Math.max(world.getMinY(), pos.getBlockY() - 1);
        final int z = pos.getBlockZ();
        final int yLessSearchHeight = y - WorldEdit.getInstance().getConfiguration().defaultVerticalHeight;
        final int minY = Math.min(world.getMinY() + 1, yLessSearchHeight);
        final MutableBlockVector3 mutable = new MutableBlockVector3(x, y, z);
        while (y >= minY) {
            if (this.isLocationGoodForStanding(mutable.mutY(y)) && this.trySetPosition(Vector3.at(x + 0.5, y, z + 0.5))) {
                return true;
            }
            --y;
        }
        return false;
    }
    
    @Override
    public boolean ascendToCeiling(final int clearance) {
        return this.ascendToCeiling(clearance, true);
    }
    
    @Override
    public boolean ascendToCeiling(final int clearance, final boolean alwaysGlass) {
        final World world = this.getWorld();
        final Location pos = this.getBlockLocation();
        final int x = pos.getBlockX();
        final int initialY = Math.max(world.getMinY(), pos.getBlockY());
        int y = Math.max(world.getMinY(), pos.getBlockY() + 2);
        final int z = pos.getBlockZ();
        final MutableBlockVector3 mutable = new MutableBlockVector3(x, y, z);
        if (!world.getBlock(mutable).getBlockType().getMaterial().isAir()) {
            return false;
        }
        final int yPlusSearchHeight = y + WorldEdit.getInstance().getConfiguration().defaultVerticalHeight;
        final int maxY = Math.min(world.getMaxY(), yPlusSearchHeight);
        while (y <= maxY) {
            if (world.getBlock(mutable.mutY(y)).getBlockType().getMaterial().isMovementBlocker()) {
                final int platformY = Math.max(initialY, y - 3 - clearance);
                if (platformY < initialY) {
                    return false;
                }
                if (platformY == initialY) {
                    return false;
                }
                this.floatAt(x, platformY + 1, z, alwaysGlass);
                return true;
            }
            else {
                ++y;
            }
        }
        return false;
    }
    
    @Override
    public boolean ascendUpwards(final int distance) {
        return this.ascendUpwards(distance, true);
    }
    
    @Override
    public boolean ascendUpwards(final int distance, final boolean alwaysGlass) {
        final World world = this.getWorld();
        final Location pos = this.getBlockLocation();
        final int x = pos.getBlockX();
        final int initialY = Math.max(world.getMinY(), pos.getBlockY());
        int y = Math.max(world.getMinY(), pos.getBlockY() + 1);
        final int z = pos.getBlockZ();
        final int maxY = Math.min(world.getMaxY() + 1, initialY + distance);
        final MutableBlockVector3 mutable = new MutableBlockVector3(x, y, z);
        while (y <= world.getMaxY() + 2) {
            if (world.getBlock(mutable.mutY(y)).getBlockType().getMaterial().isMovementBlocker()) {
                break;
            }
            if (y > maxY + 1) {
                break;
            }
            if (y == maxY + 1) {
                this.floatAt(x, y - 1, z, alwaysGlass);
                return true;
            }
            ++y;
        }
        return false;
    }
    
    @Override
    public void floatAt(final int x, final int y, final int z, final boolean alwaysGlass) {
        if (alwaysGlass || !this.isAllowedToFly()) {
            final BlockVector3 spot = BlockVector3.at(x, y - 1, z);
            final World world = this.getWorld();
            if (!world.getBlock(spot).getBlockType().getMaterial().isMovementBlocker()) {
                try (final EditSession session = WorldEdit.getInstance().newEditSession(this)) {
                    session.setBlock(spot, BlockTypes.GLASS.getDefaultState());
                }
                catch (final MaxChangedBlocksException ex) {}
            }
        }
        else {
            this.setFlying(true);
        }
        this.trySetPosition(Vector3.at(x + 0.5, y, z + 0.5));
    }
    
    protected boolean isAllowedToFly() {
        return false;
    }
    
    protected void setFlying(final boolean flying) {
    }
    
    @Override
    public Location getBlockOn() {
        final Location location = this.getLocation();
        return location.setPosition(location.setY(location.getY() - 1.0).toVector().floor());
    }
    
    @Override
    public Location getBlockTrace(final int range, final boolean useLastBlock) {
        return this.getBlockTrace(range, useLastBlock, null);
    }
    
    @Override
    public Location getBlockTraceFace(final int range, final boolean useLastBlock) {
        return this.getBlockTraceFace(range, useLastBlock, null);
    }
    
    @Override
    public Location getBlockTrace(final int range, final boolean useLastBlock, @Nullable final Mask stopMask) {
        final TargetBlock tb = new TargetBlock(this, range, 0.2);
        if (stopMask != null) {
            tb.setStopMask(stopMask);
        }
        return useLastBlock ? tb.getAnyTargetBlock() : tb.getTargetBlock();
    }
    
    @Override
    public Location getBlockTraceFace(final int range, final boolean useLastBlock, @Nullable final Mask stopMask) {
        final TargetBlock tb = new TargetBlock(this, range, 0.2);
        if (stopMask != null) {
            tb.setStopMask(stopMask);
        }
        return useLastBlock ? tb.getAnyTargetBlockFace() : tb.getTargetBlockFace();
    }
    
    @Override
    public Location getBlockTrace(final int range) {
        return this.getBlockTrace(range, false);
    }
    
    @Override
    public Location getSolidBlockTrace(final int range) {
        final TargetBlock tb = new TargetBlock(this, range, 0.2);
        return tb.getSolidTargetBlock();
    }
    
    @Override
    public Direction getCardinalDirection() {
        return this.getCardinalDirection(0);
    }
    
    @Override
    public Region[] getAllowedRegions() {
        return this.getAllowedRegions(FaweMaskManager.MaskType.getDefaultMaskType());
    }
    
    @Override
    public Region[] getAllowedRegions(final FaweMaskManager.MaskType type) {
        return WEManager.weManager().getMask(this, type, true);
    }
    
    @Override
    public Region[] getDisallowedRegions() {
        return this.getDisallowedRegions(FaweMaskManager.MaskType.getDefaultMaskType());
    }
    
    @Override
    public Region[] getDisallowedRegions(final FaweMaskManager.MaskType type) {
        return WEManager.weManager().getMask(this, type, false);
    }
    
    @Override
    public Region getLargestRegion() {
        long area = 0L;
        Region max = null;
        for (final Region region : this.getAllowedRegions()) {
            final long tmp = region.getVolume();
            if (tmp > area) {
                area = tmp;
                max = region;
            }
        }
        return max;
    }
    
    @Override
    public void setSelection(final Region region) {
        RegionSelector selector;
        if (region instanceof final ConvexPolyhedralRegion convexPolyhedralRegion) {
            selector = new ConvexPolyhedralRegionSelector(convexPolyhedralRegion);
        }
        else if (region instanceof final CylinderRegion cylinderRegion) {
            selector = new CylinderRegionSelector(cylinderRegion);
        }
        else if (region instanceof final Polygonal2DRegion polygonal2DRegion) {
            selector = new Polygonal2DRegionSelector(polygonal2DRegion);
        }
        else {
            selector = new CuboidRegionSelector(null, region.getMinimumPoint(), region.getMaximumPoint());
        }
        selector.setWorld(region.getWorld());
        this.getSession().setRegionSelector(this.getWorld(), selector);
    }
    
    @Override
    public Direction getCardinalDirection(final int yawOffset) {
        final Location location = this.getLocation();
        if (location.getPitch() > 67.5) {
            return Direction.DOWN;
        }
        if (location.getPitch() < -67.5) {
            return Direction.UP;
        }
        double rot = (location.getYaw() + yawOffset) % 360.0f;
        if (rot < 0.0) {
            rot += 360.0;
        }
        return getDirection(rot);
    }
    
    @Override
    public BaseBlock getBlockInHand(final HandSide handSide) throws WorldEditException {
        final ItemType typeId = this.getItemInHand(handSide).getType();
        if (typeId.hasBlockType()) {
            return typeId.getBlockType().getDefaultState().toBaseBlock();
        }
        return BlockTypes.AIR.getDefaultState().toBaseBlock();
    }
    
    private boolean canPassThroughBlock(final Location curBlock) {
        final BlockVector3 blockPos = curBlock.toVector().toBlockPoint();
        final BlockState block = curBlock.getExtent().getBlock(blockPos);
        return !block.getBlockType().getMaterial().isMovementBlocker();
    }
    
    private boolean advanceToWall(final TargetBlock hitBlox) {
        Location curBlock;
        while ((curBlock = hitBlox.getCurrentBlock()) != null) {
            if (!this.canPassThroughBlock(curBlock)) {
                return true;
            }
            hitBlox.getNextBlock();
        }
        return false;
    }
    
    private boolean advanceToFree(final TargetBlock hitBlox) {
        Location curBlock;
        while ((curBlock = hitBlox.getCurrentBlock()) != null) {
            if (this.canPassThroughBlock(curBlock)) {
                return true;
            }
            hitBlox.getNextBlock();
        }
        return false;
    }
    
    @Override
    public boolean passThroughForwardWall(final int range) {
        final TargetBlock hitBlox = new TargetBlock(this, range, 0.2);
        if (!this.advanceToWall(hitBlox)) {
            return false;
        }
        if (!this.advanceToFree(hitBlox)) {
            return false;
        }
        final Location foundBlock = hitBlox.getCurrentBlock();
        if (foundBlock != null) {
            this.setOnGround(foundBlock);
            return true;
        }
        return false;
    }
    
    @Override
    public boolean trySetPosition(final Vector3 pos) {
        final Location location = this.getLocation();
        return this.trySetPosition(pos, location.getPitch(), location.getYaw());
    }
    
    @Override
    public File openFileOpenDialog(final String[] extensions) {
        this.print(Caption.of("worldedit.platform.no-file-dialog", new Object[0]));
        return null;
    }
    
    @Override
    public File openFileSaveDialog(final String[] extensions) {
        this.print(Caption.of("worldedit.platform.no-file-dialog", new Object[0]));
        return null;
    }
    
    @Override
    public boolean runAction(final Runnable ifFree, final boolean checkFree, final boolean async) {
        if (checkFree && this.runningCount.get() != 0) {
            return false;
        }
        final Runnable wrapped = () -> {
            try {
                this.runningCount.addAndGet(1);
                ifFree.run();
            }
            finally {
                this.runningCount.decrementAndGet();
            }
            return;
        };
        if (async) {
            this.asyncNotifyQueue.run(wrapped);
        }
        else {
            TaskManager.taskManager().taskNow(wrapped, false);
        }
        return true;
    }
    
    @Override
    public boolean canDestroyBedrock() {
        return this.hasPermission("worldedit.override.bedrock");
    }
    
    @Override
    public void dispatchCUIEvent(final CUIEvent event) {
    }
    
    @Override
    public boolean equals(final Object other) {
        if (!(other instanceof Player)) {
            return false;
        }
        final Player other2 = (Player)other;
        return other2.getName().equals(this.getName());
    }
    
    @Override
    public int hashCode() {
        return this.getName().hashCode();
    }
    
    @Override
    public void checkPermission(final String permission) throws AuthorizationException {
        if (!this.hasPermission(permission)) {
            throw new AuthorizationException();
        }
    }
    
    @Override
    public boolean isPlayer() {
        return true;
    }
    
    @Override
    public GameMode getGameMode() {
        return GameModes.SURVIVAL;
    }
    
    @Override
    public void setGameMode(final GameMode gameMode) {
    }
    
    public Object clone() throws CloneNotSupportedException {
        throw new CloneNotSupportedException("Not supported");
    }
    
    @Override
    public boolean remove() {
        return false;
    }
    
    @Override
    public <B extends BlockStateHolder<B>> void sendFakeBlock(final BlockVector3 pos, final B block) {
    }
}
