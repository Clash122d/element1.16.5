// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.queue.implementation.preloader;

import com.sk89q.worldedit.world.World;
import javax.annotation.Nonnull;
import com.sk89q.worldedit.extension.platform.Actor;

public interface Preloader
{
    void cancel();
    
    void cancel(@Nonnull final Actor actor);
    
    void update(@Nonnull final Actor actor, @Nonnull final World world);
}
