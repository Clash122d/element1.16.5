// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard;

import java.util.Iterator;
import com.sk89q.worldedit.WorldEditException;
import com.fastasyncworldedit.core.history.change.MutableTileChange;
import com.sk89q.worldedit.world.block.BlockState;
import com.fastasyncworldedit.core.history.change.MutableBlockChange;
import com.sk89q.worldedit.history.change.Change;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.extent.clipboard.BlockArrayClipboard;
import com.sk89q.worldedit.regions.CuboidRegion;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.extent.clipboard.Clipboard;
import com.sk89q.worldedit.world.World;
import com.fastasyncworldedit.core.history.MemoryOptimizedHistory;

public class ResizableClipboardBuilder extends MemoryOptimizedHistory
{
    private int minX;
    private int minY;
    private int minZ;
    private int maxX;
    private int maxY;
    private int maxZ;
    
    public ResizableClipboardBuilder(final World world) {
        super(world);
        this.minX = Integer.MAX_VALUE;
        this.minY = Integer.MAX_VALUE;
        this.minZ = Integer.MAX_VALUE;
        this.maxX = Integer.MIN_VALUE;
        this.maxY = Integer.MIN_VALUE;
        this.maxZ = Integer.MIN_VALUE;
    }
    
    @Override
    public void add(final int x, final int y, final int z, final int combinedFrom, final int combinedTo) {
        super.add(x, y, z, combinedFrom, combinedTo);
        if (x < this.minX) {
            if (this.maxX == Integer.MIN_VALUE) {
                this.maxX = x;
            }
            this.minX = x;
        }
        else if (x > this.maxX) {
            this.maxX = x;
        }
        if (y < this.minY) {
            if (this.maxY == Integer.MIN_VALUE) {
                this.maxY = y;
            }
            this.minY = y;
        }
        else if (y > this.maxY) {
            this.maxY = y;
        }
        if (z < this.minZ) {
            if (this.maxZ == Integer.MIN_VALUE) {
                this.maxZ = z;
            }
            this.minZ = z;
        }
        else if (z > this.maxZ) {
            this.maxZ = z;
        }
    }
    
    public Clipboard build() {
        final BlockVector3 pos1 = BlockVector3.at(this.minX, this.minY, this.minZ);
        final BlockVector3 pos2 = BlockVector3.at(this.maxX, this.maxY, this.maxZ);
        final CuboidRegion region = new CuboidRegion(pos1, pos2);
        final BlockArrayClipboard clipboard = new BlockArrayClipboard(region);
        final Iterator<Change> iterator = this.getIterator(true);
        try {
            while (iterator.hasNext()) {
                final Change change = iterator.next();
                if (change instanceof final MutableBlockChange blockChange) {
                    final BlockState block = BlockState.getFromOrdinal(blockChange.ordinal);
                    clipboard.setBlock(blockChange.x, blockChange.y, blockChange.z, block);
                }
                else {
                    if (!(change instanceof MutableTileChange)) {
                        continue;
                    }
                    final MutableTileChange tileChange = (MutableTileChange)change;
                    final int x = tileChange.tag.getInt("x");
                    final int y = tileChange.tag.getInt("y");
                    final int z = tileChange.tag.getInt("z");
                    clipboard.setTile(x, y, z, tileChange.tag);
                }
            }
        }
        catch (final WorldEditException e) {
            e.printStackTrace();
        }
        return clipboard;
    }
}
