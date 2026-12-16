// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.history.changeset;

import javax.annotation.Nullable;
import com.fastasyncworldedit.core.history.changeset.ChangeSetSummary;
import com.sk89q.worldedit.regions.Region;
import java.io.IOException;
import java.util.Iterator;
import com.sk89q.worldedit.history.change.Change;
import java.io.Closeable;

public interface ChangeSet extends Closeable
{
    void add(final Change change);
    
    boolean isRecordingChanges();
    
    void setRecordChanges(final boolean recordChanges);
    
    Iterator<Change> backwardIterator();
    
    Iterator<Change> forwardIterator();
    
    int size();
    
    default void close() throws IOException {
    }
    
    default void delete() {
    }
    
    @Nullable
    default ChangeSetSummary summarize(final Region region, final boolean shallow) {
        return null;
    }
    
    default boolean isEmpty() {
        return this.size() == 0;
    }
}
