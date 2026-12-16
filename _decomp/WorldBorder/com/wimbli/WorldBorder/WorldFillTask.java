// 
// Decompiled by Procyon v0.6.0
// 

package com.wimbli.WorldBorder;

import com.wimbli.WorldBorder.Events.WorldBorderFillFinishedEvent;
import org.bukkit.Chunk;
import org.bukkit.event.Event;
import com.wimbli.WorldBorder.Events.WorldBorderFillStartEvent;
import org.bukkit.Bukkit;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import java.util.List;
import org.bukkit.entity.Player;
import org.bukkit.World;
import org.bukkit.Server;

public class WorldFillTask implements Runnable
{
    private transient Server server;
    private transient World world;
    private transient BorderData border;
    private transient WorldFileData worldData;
    private transient boolean readyToGo;
    private transient boolean paused;
    private transient boolean pausedForMemory;
    private transient int taskID;
    private transient Player notifyPlayer;
    private transient int chunksPerRun;
    private transient boolean continueNotice;
    private transient boolean forceLoad;
    private transient int fillDistance;
    private transient int tickFrequency;
    private transient int refX;
    private transient int lastLegX;
    private transient int refZ;
    private transient int lastLegZ;
    private transient int refLength;
    private transient int refTotal;
    private transient int lastLegTotal;
    private transient int x;
    private transient int z;
    private transient boolean isZLeg;
    private transient boolean isNeg;
    private transient int length;
    private transient int current;
    private transient boolean insideBorder;
    private final List<CoordXZ> storedChunks;
    private final Set<CoordXZ> originalChunks;
    private final transient CoordXZ lastChunk;
    private transient long lastReport;
    private transient long lastAutosave;
    private transient int reportTarget;
    private transient int reportTotal;
    private transient int reportNum;
    
    public WorldFillTask(final Server theServer, final Player player, final String worldName, final int fillDistance, final int chunksPerRun, final int tickFrequency, final boolean forceLoad) {
        this.server = null;
        this.world = null;
        this.border = null;
        this.worldData = null;
        this.readyToGo = false;
        this.paused = false;
        this.pausedForMemory = false;
        this.taskID = -1;
        this.notifyPlayer = null;
        this.chunksPerRun = 1;
        this.continueNotice = false;
        this.forceLoad = false;
        this.fillDistance = 208;
        this.tickFrequency = 1;
        this.refX = 0;
        this.lastLegX = 0;
        this.refZ = 0;
        this.lastLegZ = 0;
        this.refLength = -1;
        this.refTotal = 0;
        this.lastLegTotal = 0;
        this.x = 0;
        this.z = 0;
        this.isZLeg = false;
        this.isNeg = false;
        this.length = -1;
        this.current = 0;
        this.insideBorder = true;
        this.storedChunks = new LinkedList<CoordXZ>();
        this.originalChunks = new HashSet<CoordXZ>();
        this.lastChunk = new CoordXZ(0, 0);
        this.lastReport = Config.Now();
        this.lastAutosave = Config.Now();
        this.reportTarget = 0;
        this.reportTotal = 0;
        this.reportNum = 0;
        this.server = theServer;
        this.notifyPlayer = player;
        this.fillDistance = fillDistance;
        this.tickFrequency = tickFrequency;
        this.chunksPerRun = chunksPerRun;
        this.forceLoad = forceLoad;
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
        this.worldData = WorldFileData.create(this.world, this.notifyPlayer);
        if (this.worldData == null) {
            this.stop();
            return;
        }
        this.border.setRadiusX(this.border.getRadiusX() + fillDistance);
        this.border.setRadiusZ(this.border.getRadiusZ() + fillDistance);
        this.x = CoordXZ.blockToChunk((int)this.border.getX());
        this.z = CoordXZ.blockToChunk((int)this.border.getZ());
        final int chunkWidthX = (int)Math.ceil((this.border.getRadiusX() + 16) * 2 / 16.0);
        final int chunkWidthZ = (int)Math.ceil((this.border.getRadiusZ() + 16) * 2 / 16.0);
        final int biggerWidth = Math.max(chunkWidthX, chunkWidthZ);
        this.reportTarget = biggerWidth * biggerWidth + biggerWidth + 1;
        final Chunk[] loadedChunks;
        final Chunk[] originals = loadedChunks = this.world.getLoadedChunks();
        for (final Chunk original : loadedChunks) {
            this.originalChunks.add(new CoordXZ(original.getX(), original.getZ()));
        }
        this.readyToGo = true;
        Bukkit.getServer().getPluginManager().callEvent((Event)new WorldBorderFillStartEvent(this));
    }
    
    public WorldFillTask(final Server theServer, final Player player, final String worldName, final int fillDistance, final int chunksPerRun, final int tickFrequency) {
        this(theServer, player, worldName, fillDistance, chunksPerRun, tickFrequency, false);
    }
    
    public void setTaskID(final int ID) {
        if (ID == -1) {
            this.stop();
        }
        this.taskID = ID;
    }
    
    @Override
    public void run() {
        if (this.continueNotice) {
            this.continueNotice = false;
            this.sendMessage("World map generation task automatically continuing.");
            this.sendMessage("Reminder: you can cancel at any time with \"wb fill cancel\", or pause/unpause with \"wb fill pause\".");
        }
        if (this.pausedForMemory) {
            if (Config.AvailableMemoryTooLow()) {
                return;
            }
            this.pausedForMemory = false;
            this.readyToGo = true;
            this.sendMessage("Available memory is sufficient, automatically continuing.");
        }
        if (this.server == null || !this.readyToGo || this.paused) {
            return;
        }
        this.readyToGo = false;
        final long loopStartTime = Config.Now();
        for (int loop = 0; loop < this.chunksPerRun; ++loop) {
            if (this.paused || this.pausedForMemory) {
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
            while (!this.border.insideBorder(CoordXZ.chunkToBlock(this.x) + 8, CoordXZ.chunkToBlock(this.z) + 8)) {
                if (!this.moveToNext()) {
                    return;
                }
            }
            this.insideBorder = true;
            if (!this.forceLoad) {
                while (this.worldData.isChunkFullyGenerated(this.x, this.z)) {
                    this.insideBorder = true;
                    if (!this.moveToNext()) {
                        return;
                    }
                }
            }
            this.world.loadChunk(this.x, this.z, true);
            this.worldData.chunkExistsNow(this.x, this.z);
            final int popX = this.isZLeg ? (this.x + (this.isNeg ? -1 : 1)) : this.x;
            final int popZ = this.isZLeg ? this.z : (this.z + (this.isNeg ? 1 : -1));
            this.world.loadChunk(popX, popZ, false);
            if (!this.storedChunks.contains(this.lastChunk) && !this.originalChunks.contains(this.lastChunk)) {
                this.world.loadChunk(this.lastChunk.x, this.lastChunk.z, false);
                this.storedChunks.add(new CoordXZ(this.lastChunk.x, this.lastChunk.z));
            }
            this.storedChunks.add(new CoordXZ(popX, popZ));
            this.storedChunks.add(new CoordXZ(this.x, this.z));
            while (this.storedChunks.size() > 8) {
                final CoordXZ coord = this.storedChunks.remove(0);
                if (!this.originalChunks.contains(coord)) {
                    this.world.unloadChunkRequest(coord.x, coord.z);
                }
            }
            if (!this.moveToNext()) {
                return;
            }
        }
        this.readyToGo = true;
    }
    
    public boolean moveToNext() {
        if (this.paused || this.pausedForMemory) {
            return false;
        }
        ++this.reportNum;
        if (!this.isNeg && this.current == 0 && this.length > 3) {
            if (!this.isZLeg) {
                this.lastLegX = this.x;
                this.lastLegZ = this.z;
                this.lastLegTotal = this.reportTotal + this.reportNum;
            }
            else {
                this.refX = this.lastLegX;
                this.refZ = this.lastLegZ;
                this.refTotal = this.lastLegTotal;
                this.refLength = this.length - 1;
            }
        }
        if (this.current < this.length) {
            ++this.current;
        }
        else {
            this.current = 0;
            this.isZLeg ^= true;
            if (this.isZLeg) {
                this.isNeg ^= true;
                ++this.length;
            }
        }
        this.lastChunk.x = this.x;
        this.lastChunk.z = this.z;
        if (this.isZLeg) {
            this.z += (this.isNeg ? -1 : 1);
        }
        else {
            this.x += (this.isNeg ? -1 : 1);
        }
        if (this.isZLeg && this.isNeg && this.current == 0) {
            if (!this.insideBorder) {
                this.finish();
                return false;
            }
            this.insideBorder = false;
        }
        return true;
    }
    
    public void finish() {
        this.paused = true;
        this.reportProgress();
        this.world.save();
        Bukkit.getServer().getPluginManager().callEvent((Event)new WorldBorderFillFinishedEvent(this.world, this.reportTotal));
        this.sendMessage("task successfully completed for world \"" + this.refWorld() + "\"!");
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
        while (!this.storedChunks.isEmpty()) {
            final CoordXZ coord = this.storedChunks.remove(0);
            if (!this.originalChunks.contains(coord)) {
                this.world.unloadChunkRequest(coord.x, coord.z);
            }
        }
    }
    
    public boolean valid() {
        return this.server != null;
    }
    
    public void pause() {
        if (this.pausedForMemory) {
            this.pause(false);
        }
        else {
            this.pause(!this.paused);
        }
    }
    
    public void pause(final boolean pause) {
        if (this.pausedForMemory && !pause) {
            this.pausedForMemory = false;
        }
        else {
            this.paused = pause;
        }
        if (this.paused) {
            Config.StoreFillTask();
            this.reportProgress();
        }
        else {
            Config.UnStoreFillTask();
        }
    }
    
    public boolean isPaused() {
        return this.paused || this.pausedForMemory;
    }
    
    private void reportProgress() {
        this.lastReport = Config.Now();
        double perc = this.getPercentageCompleted();
        if (perc > 100.0) {
            perc = 100.0;
        }
        this.sendMessage(this.reportNum + " more chunks processed (" + (this.reportTotal + this.reportNum) + " total, ~" + Config.coord.format(perc) + "%)");
        this.reportTotal += this.reportNum;
        this.reportNum = 0;
        if (Config.FillAutosaveFrequency() > 0 && this.lastAutosave + Config.FillAutosaveFrequency() * 1000L < this.lastReport) {
            this.lastAutosave = this.lastReport;
            this.sendMessage("Saving the world to disk, just to be on the safe side.");
            this.world.save();
        }
    }
    
    private void sendMessage(String text) {
        final int availMem = Config.AvailableMemory();
        Config.log("[Fill] " + text + " (free mem: " + availMem + " MB)");
        if (this.notifyPlayer != null) {
            this.notifyPlayer.sendMessage("[Fill] " + text);
        }
        if (availMem < 200) {
            this.pausedForMemory = true;
            Config.StoreFillTask();
            text = "Available memory is very low, task is pausing. A cleanup will be attempted now, and the task will automatically continue if/when sufficient memory is freed up.\n Alternatively, if you restart the server, this task will automatically continue once the server is back up.";
            Config.log("[Fill] " + text);
            if (this.notifyPlayer != null) {
                this.notifyPlayer.sendMessage("[Fill] " + text);
            }
            System.gc();
        }
    }
    
    public void continueProgress(final int x, final int z, final int length, final int totalDone) {
        this.x = x;
        this.z = z;
        this.length = length;
        this.reportTotal = totalDone;
        this.continueNotice = true;
    }
    
    public int refX() {
        return this.refX;
    }
    
    public int refZ() {
        return this.refZ;
    }
    
    public int refLength() {
        return this.refLength;
    }
    
    public int refTotal() {
        return this.refTotal;
    }
    
    public int refFillDistance() {
        return this.fillDistance;
    }
    
    public int refTickFrequency() {
        return this.tickFrequency;
    }
    
    public int refChunksPerRun() {
        return this.chunksPerRun;
    }
    
    public String refWorld() {
        return this.world.getName();
    }
    
    public boolean refForceLoad() {
        return this.forceLoad;
    }
    
    public double getPercentageCompleted() {
        return (this.reportTotal + this.reportNum) / (double)this.reportTarget * 100.0;
    }
    
    public int getChunksCompleted() {
        return this.reportTotal;
    }
    
    public int getChunksTotal() {
        return this.reportTarget;
    }
}
