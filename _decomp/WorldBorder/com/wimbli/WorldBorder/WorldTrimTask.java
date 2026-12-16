// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder;

import com.wimbli.WorldBorder.Events.WorldBorderTrimFinishedEvent;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.io.File;
import org.bukkit.event.Event;
import com.wimbli.WorldBorder.Events.WorldBorderTrimStartEvent;
import org.bukkit.Bukkit;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.World;
import org.bukkit.Server;

public class WorldTrimTask implements Runnable
{
    private transient Server server;
    private transient World world;
    private transient WorldFileData worldData;
    private transient BorderData border;
    private transient boolean readyToGo;
    private transient boolean paused;
    private transient int taskID;
    private transient Player notifyPlayer;
    private transient int chunksPerRun;
    private transient int currentRegion;
    private transient int regionX;
    private transient int regionZ;
    private transient int currentChunk;
    private transient List<CoordXZ> regionChunks;
    private transient List<CoordXZ> trimChunks;
    private transient int counter;
    private transient long lastReport;
    private transient int reportTarget;
    private transient int reportTotal;
    private transient int reportTrimmedRegions;
    private transient int reportTrimmedChunks;
    
    public WorldTrimTask(final Server theServer, final Player player, final String worldName, final int trimDistance, final int chunksPerRun) {
        this.server = null;
        this.world = null;
        this.worldData = null;
        this.border = null;
        this.readyToGo = false;
        this.paused = false;
        this.taskID = -1;
        this.notifyPlayer = null;
        this.chunksPerRun = 1;
        this.currentRegion = -1;
        this.regionX = 0;
        this.regionZ = 0;
        this.currentChunk = 0;
        this.regionChunks = new ArrayList<CoordXZ>(1024);
        this.trimChunks = new ArrayList<CoordXZ>(1024);
        this.counter = 0;
        this.lastReport = Config.Now();
        this.reportTarget = 0;
        this.reportTotal = 0;
        this.reportTrimmedRegions = 0;
        this.reportTrimmedChunks = 0;
        this.server = theServer;
        this.notifyPlayer = player;
        this.chunksPerRun = chunksPerRun;
        this.world = this.server.getWorld(worldName);
        if (this.world == null) {
            if (worldName.isEmpty()) {
                this.sendMessage("You must specify a world!");
            }
            else {
                this.sendMessage("World \"" + worldName + "\" not found!");
            }
            this.stop();
            return;
        }
        this.border = ((Config.Border(worldName) == null) ? null : Config.Border(worldName).copy());
        if (this.border == null) {
            this.sendMessage("No border found for world \"" + worldName + "\"!");
            this.stop();
            return;
        }
        this.border.setRadiusX(this.border.getRadiusX() + trimDistance);
        this.border.setRadiusZ(this.border.getRadiusZ() + trimDistance);
        this.worldData = WorldFileData.create(this.world, this.notifyPlayer);
        if (this.worldData == null) {
            this.stop();
            return;
        }
        this.reportTarget = this.worldData.regionFileCount() * 3072;
        if (!this.nextFile()) {
            return;
        }
        this.readyToGo = true;
        Bukkit.getServer().getPluginManager().callEvent((Event)new WorldBorderTrimStartEvent(this));
    }
    
    public void setTaskID(final int ID) {
        this.taskID = ID;
    }
    
    @Override
    public void run() {
        if (this.server == null || !this.readyToGo || this.paused) {
            return;
        }
        this.readyToGo = false;
        final long loopStartTime = Config.Now();
        this.counter = 0;
        while (this.counter <= this.chunksPerRun) {
            if (this.paused) {
                return;
            }
            final long now = Config.Now();
            if (now > this.lastReport + 5000L) {
                this.reportProgress();
            }
            if (now > loopStartTime + 45L) {
                this.readyToGo = true;
                return;
            }
            if (this.regionChunks.isEmpty()) {
                this.addCornerChunks();
            }
            else if (this.currentChunk == 4) {
                if (this.trimChunks.isEmpty()) {
                    this.counter += 4;
                    this.nextFile();
                    continue;
                }
                this.addEdgeChunks();
                this.addInnerChunks();
            }
            else {
                if (this.currentChunk == 124 && this.trimChunks.size() == 124) {
                    this.counter += 16;
                    this.trimChunks = this.regionChunks;
                    this.unloadChunks();
                    ++this.reportTrimmedRegions;
                    final File regionFile = this.worldData.regionFile(this.currentRegion);
                    if (!regionFile.delete()) {
                        this.sendMessage("Error! Region file which is outside the border could not be deleted: " + regionFile.getName());
                        this.wipeChunks();
                    }
                    this.nextFile();
                    continue;
                }
                if (this.currentChunk == 1024) {
                    this.counter += 32;
                    this.unloadChunks();
                    this.wipeChunks();
                    this.nextFile();
                    continue;
                }
            }
            final CoordXZ chunk = this.regionChunks.get(this.currentChunk);
            if (!this.isChunkInsideBorder(chunk)) {
                this.trimChunks.add(chunk);
            }
            ++this.currentChunk;
            ++this.counter;
        }
        this.reportTotal += this.counter;
        this.readyToGo = true;
    }
    
    private boolean nextFile() {
        this.reportTotal = this.currentRegion * 3072;
        ++this.currentRegion;
        final int regionX = 0;
        this.currentChunk = regionX;
        this.regionZ = regionX;
        this.regionX = regionX;
        this.regionChunks = new ArrayList<CoordXZ>(1024);
        this.trimChunks = new ArrayList<CoordXZ>(1024);
        if (this.currentRegion >= this.worldData.regionFileCount()) {
            this.paused = true;
            this.readyToGo = false;
            this.finish();
            return false;
        }
        this.counter += 16;
        final CoordXZ coord = this.worldData.regionFileCoordinates(this.currentRegion);
        if (coord == null) {
            return false;
        }
        this.regionX = coord.x;
        this.regionZ = coord.z;
        return true;
    }
    
    private void addCornerChunks() {
        this.regionChunks.add(new CoordXZ(CoordXZ.regionToChunk(this.regionX), CoordXZ.regionToChunk(this.regionZ)));
        this.regionChunks.add(new CoordXZ(CoordXZ.regionToChunk(this.regionX) + 31, CoordXZ.regionToChunk(this.regionZ)));
        this.regionChunks.add(new CoordXZ(CoordXZ.regionToChunk(this.regionX), CoordXZ.regionToChunk(this.regionZ) + 31));
        this.regionChunks.add(new CoordXZ(CoordXZ.regionToChunk(this.regionX) + 31, CoordXZ.regionToChunk(this.regionZ) + 31));
    }
    
    private void addEdgeChunks() {
        int chunkX = 0;
        for (int chunkZ = 1; chunkZ < 31; ++chunkZ) {
            this.regionChunks.add(new CoordXZ(CoordXZ.regionToChunk(this.regionX) + chunkX, CoordXZ.regionToChunk(this.regionZ) + chunkZ));
        }
        chunkX = 31;
        for (int chunkZ = 1; chunkZ < 31; ++chunkZ) {
            this.regionChunks.add(new CoordXZ(CoordXZ.regionToChunk(this.regionX) + chunkX, CoordXZ.regionToChunk(this.regionZ) + chunkZ));
        }
        int chunkZ = 0;
        for (chunkX = 1; chunkX < 31; ++chunkX) {
            this.regionChunks.add(new CoordXZ(CoordXZ.regionToChunk(this.regionX) + chunkX, CoordXZ.regionToChunk(this.regionZ) + chunkZ));
        }
        chunkZ = 31;
        for (chunkX = 1; chunkX < 31; ++chunkX) {
            this.regionChunks.add(new CoordXZ(CoordXZ.regionToChunk(this.regionX) + chunkX, CoordXZ.regionToChunk(this.regionZ) + chunkZ));
        }
        this.counter += 4;
    }
    
    private void addInnerChunks() {
        for (int chunkX = 1; chunkX < 31; ++chunkX) {
            for (int chunkZ = 1; chunkZ < 31; ++chunkZ) {
                this.regionChunks.add(new CoordXZ(CoordXZ.regionToChunk(this.regionX) + chunkX, CoordXZ.regionToChunk(this.regionZ) + chunkZ));
            }
        }
        this.counter += 32;
    }
    
    private void unloadChunks() {
        for (final CoordXZ unload : this.trimChunks) {
            if (this.world.isChunkLoaded(unload.x, unload.z)) {
                this.world.unloadChunk(unload.x, unload.z, false);
            }
        }
        this.counter += this.trimChunks.size();
    }
    
    private void wipeChunks() {
        final File regionFile = this.worldData.regionFile(this.currentRegion);
        if (!regionFile.canWrite()) {
            if (!regionFile.setWritable(true)) {
                throw new RuntimeException();
            }
            if (!regionFile.canWrite()) {
                this.sendMessage("Error! region file is locked and can't be trimmed: " + regionFile.getName());
                return;
            }
        }
        final int offsetX = CoordXZ.regionToChunk(this.regionX);
        final int offsetZ = CoordXZ.regionToChunk(this.regionZ);
        long wipePos = 0L;
        int chunkCount = 0;
        try {
            final RandomAccessFile unChunk = new RandomAccessFile(regionFile, "rwd");
            for (final CoordXZ wipe : this.trimChunks) {
                if (!this.worldData.doesChunkExist(wipe.x, wipe.z)) {
                    continue;
                }
                wipePos = 4L * (wipe.x - offsetX + (wipe.z - offsetZ) * 32L);
                unChunk.seek(wipePos);
                unChunk.writeInt(0);
                ++chunkCount;
            }
            unChunk.close();
            this.reportTrimmedChunks += chunkCount;
        }
        catch (final FileNotFoundException ex) {
            this.sendMessage("Error! Could not open region file to wipe individual chunks: " + regionFile.getName());
        }
        catch (final IOException ex2) {
            this.sendMessage("Error! Could not modify region file to wipe individual chunks: " + regionFile.getName());
        }
        this.counter += this.trimChunks.size();
    }
    
    private boolean isChunkInsideBorder(final CoordXZ chunk) {
        return this.border.insideBorder(CoordXZ.chunkToBlock(chunk.x) + 8, CoordXZ.chunkToBlock(chunk.z) + 8);
    }
    
    public void finish() {
        this.reportTotal = this.reportTarget;
        this.reportProgress();
        Bukkit.getServer().getPluginManager().callEvent((Event)new WorldBorderTrimFinishedEvent(this.world, this.reportTotal));
        this.sendMessage("task successfully completed!");
        this.stop();
    }
    
    public void cancel() {
        this.stop();
    }
    
    private void stop() {
        if (this.server == null) {
            return;
        }
        this.readyToGo = false;
        if (this.taskID != -1) {
            this.server.getScheduler().cancelTask(this.taskID);
        }
        this.server = null;
    }
    
    public boolean valid() {
        return this.server != null;
    }
    
    public void pause() {
        this.pause(!this.paused);
    }
    
    public void pause(final boolean pause) {
        this.paused = pause;
        if (pause) {
            this.reportProgress();
        }
    }
    
    public boolean isPaused() {
        return this.paused;
    }
    
    private void reportProgress() {
        this.lastReport = Config.Now();
        final double perc = this.getPercentageCompleted();
        this.sendMessage(this.reportTrimmedRegions + " entire region(s) and " + this.reportTrimmedChunks + " individual chunk(s) trimmed so far (" + Config.coord.format(perc) + "% done)");
    }
    
    private void sendMessage(final String text) {
        Config.log("[Trim] " + text);
        if (this.notifyPlayer != null) {
            this.notifyPlayer.sendMessage("[Trim] " + text);
        }
    }
    
    public double getPercentageCompleted() {
        return this.reportTotal / (double)this.reportTarget * 100.0;
    }
    
    public int getChunksCompleted() {
        return this.reportTotal;
    }
    
    public int getChunksTotal() {
        return this.reportTarget;
    }
}
