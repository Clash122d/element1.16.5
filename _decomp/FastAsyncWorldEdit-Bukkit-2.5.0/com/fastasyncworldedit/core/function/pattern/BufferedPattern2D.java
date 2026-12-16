// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.function.pattern;

import com.sk89q.worldedit.math.BlockVector3;
import javax.annotation.Nullable;
import com.sk89q.worldedit.regions.Region;
import com.sk89q.worldedit.function.pattern.Pattern;
import com.sk89q.worldedit.extension.platform.Actor;

public class BufferedPattern2D extends BufferedPattern
{
    public BufferedPattern2D(final Actor actor, final Pattern parent) {
        super(actor, parent, null);
    }
    
    public BufferedPattern2D(final Actor actor, final Pattern parent, @Nullable final Region region) {
        super(actor, parent, region);
    }
    
    @Override
    public boolean set(final BlockVector3 pos) {
        return this.set.add(pos.getBlockX(), 0, pos.getBlockY());
    }
}
