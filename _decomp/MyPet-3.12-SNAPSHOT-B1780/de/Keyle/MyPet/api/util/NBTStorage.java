// 
// Decompiled by Procyon v0.6.0
// 

package de.Keyle.MyPet.api.util;

import de.Keyle.MyPet.util.nbt.TagCompound;

public interface NBTStorage
{
    TagCompound save();
    
    void load(final TagCompound p0);
}
