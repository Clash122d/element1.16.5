// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.block.replacer.type;

import org.bukkit.Material;

public interface ReplaceBlock
{
    Material getType();
    
    ReplaceBlock withPlaceFlag(final int p0);
    
    int getFlag();
}
