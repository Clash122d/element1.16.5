// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history;

import com.sk89q.worldedit.internal.util.LogManagerCompat;
import java.io.OutputStream;
import java.io.IOException;
import com.fastasyncworldedit.core.database.RollbackDatabase;
import com.fastasyncworldedit.core.database.DBHandler;
import com.sk89q.worldedit.math.BlockVector3;
import com.fastasyncworldedit.core.history.changeset.SimpleChangeSetSummary;
import com.sk89q.worldedit.regions.CuboidRegion;
import java.util.UUID;
import com.sk89q.worldedit.world.World;
import org.apache.logging.log4j.Logger;

public class RollbackOptimizedHistory extends DiskStorageHistory
{
    private static final Logger LOGGER;
    private long time;
    private int minX;
    private int maxX;
    private int minY;
    private int maxY;
    private int minZ;
    private int maxZ;
    private String command;
    
    public RollbackOptimizedHistory(final World world, final UUID uuid, final int index) {
        super(world, uuid, index);
        this.time = System.currentTimeMillis();
    }
    
    public RollbackOptimizedHistory(final World world, final UUID uuid) {
        super(world, uuid);
        this.time = System.currentTimeMillis();
    }
    
    public RollbackOptimizedHistory(final World world, final UUID uuid, final int index, final long time, final long size, final CuboidRegion region, final String command) {
        super(world, uuid, index);
        this.time = time;
        this.minX = region.getMinimumX();
        this.minY = region.getMinimumY();
        this.minZ = region.getMinimumZ();
        this.maxX = region.getMaximumX();
        this.maxY = region.getMaximumY();
        this.maxZ = region.getMaximumZ();
        this.blockSize = (int)size;
        this.command = command;
        this.closed = true;
        RollbackOptimizedHistory.LOGGER.info("Size: {}", (Object)size);
    }
    
    public long getTime() {
        return this.time;
    }
    
    @Override
    protected SimpleChangeSetSummary summarizeShallow() {
        final SimpleChangeSetSummary summary = super.summarizeShallow();
        summary.minX = this.minX;
        summary.minZ = this.minZ;
        summary.maxX = this.maxX;
        summary.maxZ = this.maxZ;
        return summary;
    }
    
    public void setCommand(final String command) {
        this.command = command;
    }
    
    public String getCommand() {
        return this.command;
    }
    
    public void setDimensions(final BlockVector3 pos1, final BlockVector3 pos2) {
        this.minX = pos1.getBlockX();
        this.minY = pos1.getBlockY();
        this.minZ = pos1.getBlockZ();
        this.maxX = pos2.getBlockX();
        this.maxY = pos2.getBlockY();
        this.maxZ = pos2.getBlockZ();
    }
    
    public void setTime(final long time) {
        this.time = time;
    }
    
    @Override
    public void close() throws IOException {
        super.close();
        final RollbackDatabase db = DBHandler.dbHandler().getDatabase(this.getWorld());
        if (db != null) {
            db.logEdit(this);
        }
    }
    
    @Override
    public void add(final int x, final int y, final int z, final int combinedFrom, final int combinedTo) {
        super.add(x, y, z, combinedFrom, combinedTo);
        if (x < this.minX) {
            this.minX = x;
        }
        else if (x > this.maxX) {
            this.maxX = x;
        }
        if (y < this.minY) {
            this.minY = y;
        }
        else if (y > this.maxY) {
            this.maxY = y;
        }
        if (z < this.minZ) {
            this.minZ = z;
        }
        else if (z > this.maxZ) {
            this.maxZ = z;
        }
    }
    
    @Override
    public void writeHeader(final OutputStream os, final int x, final int y, final int z) throws IOException {
        this.minX = x;
        this.maxX = x;
        this.minY = y;
        this.maxY = y;
        this.minZ = z;
        super.writeHeader(os, x, y, this.maxZ = z);
    }
    
    public BlockVector3 getMinimumPoint() {
        return BlockVector3.at(this.minX, this.minY, this.minZ);
    }
    
    public BlockVector3 getMaximumPoint() {
        return BlockVector3.at(this.maxX, this.maxY, this.maxZ);
    }
    
    static {
        LOGGER = LogManagerCompat.getLogger();
    }
}
