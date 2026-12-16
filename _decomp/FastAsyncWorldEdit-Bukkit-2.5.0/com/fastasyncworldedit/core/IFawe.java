// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core;

import com.fastasyncworldedit.core.queue.implementation.preloader.Preloader;
import com.fastasyncworldedit.core.queue.implementation.QueueHandler;
import java.util.UUID;
import com.fastasyncworldedit.core.util.image.ImageViewer;
import com.sk89q.worldedit.entity.Player;
import com.fastasyncworldedit.core.regions.FaweMaskManager;
import java.util.Collection;
import com.fastasyncworldedit.core.util.TaskManager;
import java.io.File;

public interface IFawe
{
    File getDirectory();
    
    TaskManager getTaskManager();
    
    Collection<FaweMaskManager> getMaskManagers();
    
    default ImageViewer getImageViewer(final Player player) {
        return null;
    }
    
    String getPlatform();
    
    UUID getUUID(final String name);
    
    String getName(final UUID uuid);
    
    default String getDebugInfo() {
        return "";
    }
    
    QueueHandler getQueueHandler();
    
    Preloader getPreloader(final boolean initialise);
    
    default boolean isChunksStretched() {
        return true;
    }
    
    FAWEPlatformAdapterImpl getPlatformAdapter();
}
