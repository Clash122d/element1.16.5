// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform;

import com.fastasyncworldedit.core.util.TaskManager;
import java.util.Map;
import com.sk89q.worldedit.internal.cui.CUIEvent;
import java.io.File;
import com.fastasyncworldedit.core.internal.exception.FaweException;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.util.formatting.text.TextComponent;
import com.sk89q.worldedit.WorldEditException;
import com.fastasyncworldedit.core.util.task.AsyncNotifyQueue;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.ConcurrentHashMap;

public abstract class AbstractNonPlayerActor implements Actor
{
    private final ConcurrentHashMap<String, Object> meta;
    private final AtomicInteger runningCount;
    private final AsyncNotifyQueue asyncNotifyQueue;
    
    public AbstractNonPlayerActor() {
        this.meta = new ConcurrentHashMap<String, Object>();
        this.runningCount = new AtomicInteger();
        this.asyncNotifyQueue = new AsyncNotifyQueue((thread, throwable) -> {
            while (throwable.getCause() != null) {
                throwable = throwable.getCause();
            }
            if (throwable instanceof WorldEditException) {
                this.printError(TextComponent.of(throwable.getLocalizedMessage()));
            }
            else {
                final FaweException fe = FaweException.get(throwable);
                if (fe != null) {
                    this.printError(fe.getComponent());
                }
                else {
                    throwable.printStackTrace();
                }
            }
        });
    }
    
    @Override
    public boolean canDestroyBedrock() {
        return true;
    }
    
    @Override
    public boolean isPlayer() {
        return false;
    }
    
    @Override
    public File openFileOpenDialog(final String[] extensions) {
        return null;
    }
    
    @Override
    public File openFileSaveDialog(final String[] extensions) {
        return null;
    }
    
    @Override
    public void dispatchCUIEvent(final CUIEvent event) {
    }
    
    @Override
    public Map<String, Object> getRawMeta() {
        return this.meta;
    }
    
    @Override
    public boolean runAction(final Runnable ifFree, final boolean checkFree, final boolean async) {
        if (checkFree && this.runningCount.get() != 0) {
            return false;
        }
        final Runnable wrapped = () -> {
            try {
                this.runningCount.addAndGet(1);
                ifFree.run();
            }
            finally {
                this.runningCount.decrementAndGet();
            }
            return;
        };
        if (async) {
            this.asyncNotifyQueue.run(wrapped);
        }
        else {
            TaskManager.taskManager().taskNow(wrapped, false);
        }
        return true;
    }
}
