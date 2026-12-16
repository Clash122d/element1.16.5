// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.wrappers;

import com.sk89q.worldedit.util.Direction;
import com.sk89q.worldedit.util.TargetBlock;
import com.sk89q.worldedit.LocalSession;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.math.Vector3;
import com.sk89q.worldedit.session.SessionOwner;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.world.block.BlockTypes;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.math.MutableBlockVector3;
import com.fastasyncworldedit.core.util.task.RunnableVal;
import com.fastasyncworldedit.core.util.TaskManager;
import com.sk89q.worldedit.util.Location;
import com.sk89q.worldedit.world.World;
import com.sk89q.worldedit.entity.Player;
import com.sk89q.worldedit.extension.platform.PlayerProxy;

public class AsyncPlayer extends PlayerProxy
{
    public AsyncPlayer(final Player parent) {
        super(parent);
    }
    
    public static AsyncPlayer wrap(final Player parent) {
        if (parent instanceof final AsyncPlayer asyncPlayer) {
            return asyncPlayer;
        }
        return new AsyncPlayer(parent);
    }
    
    @Override
    public World getWorld() {
        return WorldWrapper.wrap(super.getWorld());
    }
    
    @Override
    public void findFreePosition(final Location searchPos) {
        TaskManager.taskManager().sync((RunnableVal<Object>)new RunnableVal<Boolean>() {
            @Override
            public void run(final Boolean value) {
                AsyncPlayer.this.getBasePlayer().findFreePosition(searchPos);
            }
        });
    }
    
    @Override
    public void setOnGround(final Location searchPos) {
        TaskManager.taskManager().sync((RunnableVal<Object>)new RunnableVal<Boolean>() {
            @Override
            public void run(final Boolean value) {
                AsyncPlayer.this.getBasePlayer().setOnGround(searchPos);
            }
        });
    }
    
    @Override
    public void findFreePosition() {
        TaskManager.taskManager().sync((RunnableVal<Object>)new RunnableVal<Boolean>() {
            @Override
            public void run(final Boolean value) {
                AsyncPlayer.this.getBasePlayer().findFreePosition();
            }
        });
    }
    
    @Override
    public boolean ascendLevel() {
        return TaskManager.taskManager().sync(() -> this.getBasePlayer().ascendLevel());
    }
    
    @Override
    public boolean descendLevel() {
        return TaskManager.taskManager().sync(() -> this.getBasePlayer().descendLevel());
    }
    
    @Override
    public boolean ascendToCeiling(final int clearance) {
        return this.ascendToCeiling(clearance, true);
    }
    
    @Override
    public boolean ascendToCeiling(final int clearance, final boolean alwaysGlass) {
        final Location pos = this.getBlockLocation();
        final int x = pos.getBlockX();
        final int initialY = Math.max(this.getWorld().getMinY(), pos.getBlockY());
        int y = Math.max(this.getWorld().getMinY(), pos.getBlockY() + 2);
        final int z = pos.getBlockZ();
        final Extent world = this.getLocation().getExtent();
        final MutableBlockVector3 mutable = new MutableBlockVector3();
        if (!world.getBlock(mutable.setComponents(x, y, z)).getBlockType().getMaterial().isAir()) {
            return false;
        }
        while (y <= world.getMaximumPoint().getY()) {
            if (world.getBlock(mutable.mutY(y)).getBlockType().getMaterial().isMovementBlocker()) {
                final int platformY = Math.max(initialY, y - 3 - clearance);
                this.floatAt(x, platformY + 1, z, alwaysGlass);
                return true;
            }
            ++y;
        }
        return false;
    }
    
    @Override
    public boolean ascendUpwards(final int distance) {
        return this.ascendUpwards(distance, true);
    }
    
    @Override
    public boolean ascendUpwards(final int distance, final boolean alwaysGlass) {
        final Location pos = this.getBlockLocation();
        final int x = pos.getBlockX();
        final int initialY = Math.max(this.getWorld().getMinY(), pos.getBlockY());
        int y = Math.max(this.getWorld().getMinY(), pos.getBlockY() + 1);
        final int z = pos.getBlockZ();
        final int maxY = Math.min(this.getWorld().getMaxY() + 1, initialY + distance);
        final Extent world = this.getLocation().getExtent();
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
            RuntimeException caught = null;
            try {
                final EditSession edit = WorldEdit.getInstance().newEditSessionBuilder().world(WorldWrapper.unwrap(this.getWorld())).actor(PlayerProxy.unwrap(this.getBasePlayer())).build();
                edit.setBlock(BlockVector3.at(x, y - 1, z), (Pattern)BlockTypes.GLASS);
                edit.flushQueue();
                final LocalSession session = Fawe.instance().getWorldEdit().getSessionManager().get(this);
                if (session != null) {
                    session.remember(edit, true, this.getBasePlayer().getLimit().MAX_HISTORY);
                }
            }
            catch (final RuntimeException e) {
                caught = e;
            }
            if (caught != null) {
                throw caught;
            }
        }
        else {
            this.setFlying(true);
        }
        this.trySetPosition(Vector3.at(x + 0.5, y, z + 0.5));
    }
    
    @Override
    public void setPosition(final Vector3 pos, final float pitch, final float yaw) {
        Fawe.instance().getQueueHandler().sync(() -> super.setPosition(pos, pitch, yaw));
    }
    
    @Override
    public Location getBlockTrace(final int range, final boolean useLastBlock) {
        return TaskManager.taskManager().sync(() -> {
            final TargetBlock tb = new TargetBlock(this, range, 0.2);
            return useLastBlock ? tb.getAnyTargetBlock() : tb.getTargetBlock();
        });
    }
    
    @Override
    public Location getBlockTraceFace(final int range, final boolean useLastBlock) {
        return TaskManager.taskManager().sync(() -> {
            final TargetBlock tb = new TargetBlock(this, range, 0.2);
            return useLastBlock ? tb.getAnyTargetBlockFace() : tb.getTargetBlockFace();
        });
    }
    
    @Override
    public Location getSolidBlockTrace(final int range) {
        return TaskManager.taskManager().sync(() -> {
            final TargetBlock tb = new TargetBlock(this, range, 0.2);
            return tb.getSolidTargetBlock();
        });
    }
    
    @Override
    public Direction getCardinalDirection() {
        return this.getBasePlayer().getCardinalDirection();
    }
    
    @Override
    public boolean passThroughForwardWall(final int range) {
        return TaskManager.taskManager().sync(() -> {
            int searchDist = 0;
            final TargetBlock hitBlox = new TargetBlock(this, range, 0.2);
            final Extent world = this.getLocation().getExtent();
            boolean firstBlock = true;
            int freeToFind = 2;
            boolean inFree = false;
            final MutableBlockVector3 mutable = new MutableBlockVector3();
            while (true) {
                final Location block = hitBlox.getNextBlock();
                final Object o;
                if (o != null) {
                    final boolean free = !world.getBlock(mutable.setComponents(block.getBlockX(), block.getBlockY(), block.getBlockZ())).getBlockType().getMaterial().isMovementBlocker();
                    if (firstBlock) {
                        firstBlock = false;
                        if (!free) {
                            --freeToFind;
                            continue;
                        }
                    }
                    if (++searchDist > 20) {
                        return false;
                    }
                    else {
                        if (inFree != free && free) {
                            --freeToFind;
                        }
                        if (freeToFind == 0) {
                            this.setOnGround(block);
                            return true;
                        }
                        else {
                            inFree = free;
                        }
                    }
                }
                else {
                    return false;
                }
            }
        });
    }
}
