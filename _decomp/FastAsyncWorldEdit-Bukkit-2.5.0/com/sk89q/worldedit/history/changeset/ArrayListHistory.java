// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.history.changeset;

import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.history.change.BlockChange;
import com.fastasyncworldedit.core.history.changeset.SimpleChangeSetSummary;
import com.fastasyncworldedit.core.history.changeset.ChangeSetSummary;
import com.sk89q.worldedit.regions.Region;
import com.google.common.collect.Lists;
import java.util.Iterator;
import com.google.common.base.Preconditions;
import java.util.ArrayList;
import com.sk89q.worldedit.history.change.Change;
import java.util.List;

public class ArrayListHistory implements ChangeSet
{
    private final List<Change> changes;
    private boolean recordChanges;
    
    public ArrayListHistory() {
        this.changes = new ArrayList<Change>();
        this.recordChanges = true;
    }
    
    @Override
    public void add(final Change change) {
        Preconditions.checkNotNull((Object)change);
        if (this.recordChanges) {
            this.changes.add(change);
        }
    }
    
    @Override
    public boolean isRecordingChanges() {
        return this.recordChanges;
    }
    
    @Override
    public void setRecordChanges(final boolean recordChanges) {
        this.recordChanges = recordChanges;
    }
    
    @Override
    public Iterator<Change> backwardIterator() {
        return Lists.reverse((List)this.changes).iterator();
    }
    
    @Override
    public Iterator<Change> forwardIterator() {
        return this.changes.iterator();
    }
    
    @Override
    public int size() {
        return this.changes.size();
    }
    
    @Override
    public ChangeSetSummary summarize(final Region region, final boolean shallow) {
        final SimpleChangeSetSummary summary = new SimpleChangeSetSummary();
        for (final Change change : this.changes) {
            if (change instanceof final BlockChange blockChange) {
                final BlockVector3 pos = blockChange.getPosition();
                summary.add(pos.getX(), pos.getZ(), blockChange.getCurrent().getOrdinal());
            }
        }
        return summary;
    }
}
