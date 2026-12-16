// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util.inventory.meta;

import de.Keyle.MyPet.util.nbt.TagCompound;

public interface IconMeta extends Cloneable
{
    void applyTo(final TagCompound p0);
    
    IconMeta clone();
}
