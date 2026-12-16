// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.operation;

import com.sk89q.worldedit.WorldEditException;
import com.fastasyncworldedit.core.history.changeset.AbstractChangeSet;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.extent.inventory.BlockBag;
import com.sk89q.worldedit.history.changeset.ChangeSet;
import com.sk89q.worldedit.history.UndoContext;
import com.sk89q.worldedit.history.change.Change;
import java.util.Iterator;

public class ChangeSetExecutor implements Operation
{
    private final Iterator<Change> iterator;
    private final Type type;
    private final UndoContext context;
    
    private ChangeSetExecutor(final ChangeSet changeSet, final Type type, final UndoContext context, final BlockBag blockBag, final int inventory) {
        Preconditions.checkNotNull((Object)changeSet);
        Preconditions.checkNotNull((Object)type);
        Preconditions.checkNotNull((Object)context);
        this.type = type;
        this.context = context;
        if (changeSet instanceof AbstractChangeSet) {
            this.iterator = ((AbstractChangeSet)changeSet).getIterator(blockBag, inventory, type == Type.REDO);
        }
        else if (type == Type.UNDO) {
            this.iterator = changeSet.backwardIterator();
        }
        else {
            this.iterator = changeSet.forwardIterator();
        }
    }
    
    @Override
    public Operation resume(final RunContext run) throws WorldEditException {
        while (this.iterator.hasNext()) {
            final Change change = this.iterator.next();
            this.type.perform(change, this.context);
        }
        return null;
    }
    
    @Override
    public void cancel() {
    }
    
    public static ChangeSetExecutor create(final ChangeSet changeSet, final UndoContext context, final Type type, final BlockBag blockBag, final int inventory) {
        return new ChangeSetExecutor(changeSet, type, context, blockBag, inventory);
    }
    
    public static ChangeSetExecutor createUndo(final ChangeSet changeSet, final UndoContext context) {
        return new ChangeSetExecutor(changeSet, Type.UNDO, context, null, 0);
    }
    
    public static ChangeSetExecutor createRedo(final ChangeSet changeSet, final UndoContext context) {
        return new ChangeSetExecutor(changeSet, Type.REDO, context, null, 0);
    }
    
    public enum Type permits ChangeSetExecutor$Type$1, ChangeSetExecutor$Type$2
    {
        UNDO {
            @Override
            public void perform(final Change change, final UndoContext context) {
                change.undo(context);
            }
        }, 
        REDO {
            @Override
            public void perform(final Change change, final UndoContext context) {
                change.redo(context);
            }
        };
        
        public void perform(final Change change, final UndoContext context) {
        }
    }
}
