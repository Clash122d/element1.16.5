// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.extension.platform;

import com.sk89q.worldedit.world.DataFixer;
import java.util.Collections;
import com.sk89q.worldedit.world.World;
import java.util.List;
import com.sk89q.worldedit.util.io.WorldEditResourceLoader;
import com.sk89q.worldedit.WorldEdit;
import com.sk89q.worldedit.util.io.ResourceLoader;

public abstract class AbstractPlatform implements Platform
{
    private final ResourceLoader resourceLoader;
    
    public AbstractPlatform() {
        this.resourceLoader = new WorldEditResourceLoader(WorldEdit.getInstance());
    }
    
    @Override
    public ResourceLoader getResourceLoader() {
        return this.resourceLoader;
    }
    
    @Override
    public int schedule(final long delay, final long period, final Runnable task) {
        return -1;
    }
    
    @Override
    public List<? extends World> getWorlds() {
        return Collections.emptyList();
    }
    
    @Override
    public DataFixer getDataFixer() {
        return null;
    }
}
