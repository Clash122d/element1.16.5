// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history.changeset;

import java.util.concurrent.Future;
import java.io.IOException;
import com.sk89q.worldedit.world.block.BaseBlock;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.history.change.BlockChange;
import com.sk89q.worldedit.history.change.EntityRemove;
import com.sk89q.worldedit.history.change.EntityCreate;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extension.platform.Actor;
import com.sk89q.worldedit.history.change.Change;
import java.util.Iterator;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.World;

public class AbstractDelegateChangeSet extends AbstractChangeSet
{
    public final AbstractChangeSet parent;
    
    public AbstractDelegateChangeSet(final AbstractChangeSet parent) {
        super(parent.getWorld());
        this.parent = parent;
        this.waitingCombined = parent.waitingCombined;
        this.waitingAsync = parent.waitingAsync;
    }
    
    public final AbstractChangeSet getParent() {
        return this.parent;
    }
    
    @Override
    public World getWorld() {
        return this.parent.getWorld();
    }
    
    @Override
    public void closeAsync() {
        this.parent.closeAsync();
    }
    
    @Override
    public void flush() {
        this.parent.flush();
    }
    
    @Override
    public void addTileCreate(final CompoundTag tag) {
        this.parent.addTileCreate(tag);
    }
    
    @Override
    public void addTileRemove(final CompoundTag tag) {
        this.parent.addTileRemove(tag);
    }
    
    @Override
    public void addEntityRemove(final CompoundTag tag) {
        this.parent.addEntityRemove(tag);
    }
    
    @Override
    public void addEntityCreate(final CompoundTag tag) {
        this.parent.addEntityCreate(tag);
    }
    
    @Override
    public void addBiomeChange(final int x, final int y, final int z, final BiomeType from, final BiomeType to) {
        this.parent.addBiomeChange(x, y, z, from, to);
    }
    
    @Override
    public Iterator<Change> getIterator(final BlockBag blockBag, final int mode, final boolean redo) {
        return this.parent.getIterator(blockBag, mode, redo);
    }
    
    @Override
    public Iterator<Change> getIterator(final boolean redo) {
        return this.parent.getIterator(redo);
    }
    
    @Override
    public EditSession toEditSession(final Actor actor) {
        return this.parent.toEditSession(actor);
    }
    
    @Override
    public EditSession toEditSession(final Actor actor, final Region[] regions) {
        return this.parent.toEditSession(actor, regions);
    }
    
    @Override
    public void add(final int x, final int y, final int z, final int combinedFrom, final int combinedTo) {
        this.parent.add(x, y, z, combinedFrom, combinedTo);
    }
    
    @Override
    public void add(final EntityCreate change) {
        this.parent.add(change);
    }
    
    @Override
    public void add(final EntityRemove change) {
        this.parent.add(change);
    }
    
    @Override
    public void add(final Change change) {
        this.parent.add(change);
    }
    
    @Override
    public void add(final BlockChange change) {
        this.parent.add(change);
    }
    
    @Override
    public void add(final BlockVector3 loc, final BaseBlock from, final BaseBlock to) {
        this.parent.add(loc, from, to);
    }
    
    @Override
    public void add(final int x, final int y, final int z, final BaseBlock from, final BaseBlock to) {
        this.parent.add(x, y, z, from, to);
    }
    
    @Override
    public void add(final int x, final int y, final int z, final int combinedFrom, final BaseBlock to) {
        this.parent.add(x, y, z, combinedFrom, to);
    }
    
    @Override
    public Iterator<Change> backwardIterator() {
        return this.parent.backwardIterator();
    }
    
    @Override
    public Iterator<Change> forwardIterator() {
        return this.parent.forwardIterator();
    }
    
    @Override
    public void close() throws IOException {
        this.parent.close();
    }
    
    @Override
    public boolean isEmpty() {
        return this.parent.isEmpty();
    }
    
    @Override
    public Future<?> addWriteTask(final Runnable writeTask) {
        return this.parent.addWriteTask(writeTask);
    }
    
    @Override
    public Future<?> addWriteTask(final Runnable writeTask, final boolean completeNow) {
        return this.parent.addWriteTask(writeTask, completeNow);
    }
    
    @Override
    public boolean isRecordingChanges() {
        return this.parent.isRecordingChanges();
    }
    
    @Override
    public void setRecordChanges(final boolean recordChanges) {
        this.parent.setRecordChanges(recordChanges);
    }
    
    @Override
    public int size() {
        return this.parent.size();
    }
    
    @Override
    public void delete() {
        this.parent.delete();
    }
    
    @Override
    public ChangeSetSummary summarize(final Region region, final boolean shallow) {
        return this.parent.summarize(region, shallow);
    }
}
