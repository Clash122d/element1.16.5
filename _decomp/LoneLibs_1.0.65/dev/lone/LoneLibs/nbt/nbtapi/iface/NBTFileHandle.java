// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.LoneLibs.nbt.nbtapi.iface;

import java.io.File;
import java.io.IOException;

public interface NBTFileHandle extends ReadWriteNBT
{
    void save() throws IOException;
    
    File getFile();
}
