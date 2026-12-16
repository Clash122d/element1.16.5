// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.function.mask;

import com.sk89q.worldedit.math.BlockVector2;

public interface Mask2D
{
    boolean test(final BlockVector2 vector);
    
    Mask2D copy2D();
}
