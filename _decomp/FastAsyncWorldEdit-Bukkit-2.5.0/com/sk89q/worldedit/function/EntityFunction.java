// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function;

import com.sk89q.worldedit.WorldEditException;
import com.sk89q.worldedit.entity.Entity;

public interface EntityFunction
{
    boolean apply(final Entity entity) throws WorldEditException;
}
