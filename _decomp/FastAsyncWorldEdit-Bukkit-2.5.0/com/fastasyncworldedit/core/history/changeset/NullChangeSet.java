// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.history.changeset;

import java.util.Collections;
import com.sk89q.worldedit.history.change.Change;
import java.util.Iterator;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.World;

public class NullChangeSet extends AbstractChangeSet
{
    public NullChangeSet(final World world) {
        super(world);
    }
    
    @Override
    public final void close() {
    }
    
    @Override
    public final void add(final int x, final int y, final int z, final int combinedFrom, final int combinedTo) {
    }
    
    @Override
    public final void addTileCreate(final CompoundTag tag) {
    }
    
    @Override
    public final void addTileRemove(final CompoundTag tag) {
    }
    
    @Override
    public final void addEntityRemove(final CompoundTag tag) {
    }
    
    @Override
    public final void addEntityCreate(final CompoundTag tag) {
    }
    
    @Override
    public void addBiomeChange(final int x, final int y, final int z, final BiomeType from, final BiomeType to) {
    }
    
    @Override
    public Iterator<Change> getIterator(final BlockBag blockBag, final int mode, final boolean redo) {
        return this.getIterator(redo);
    }
    
    @Override
    public final Iterator<Change> getIterator(final boolean undo) {
        return Collections.emptyIterator();
    }
    
    @Override
    public final int size() {
        return 0;
    }
    
    @Override
    public boolean isRecordingChanges() {
        return false;
    }
    
    @Override
    public void setRecordChanges(final boolean recordChanges) {
    }
}
