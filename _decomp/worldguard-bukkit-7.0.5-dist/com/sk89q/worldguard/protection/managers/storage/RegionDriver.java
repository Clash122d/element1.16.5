// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldguard.protection.managers.storage;

import java.util.List;

public interface RegionDriver
{
    RegionDatabase get(final String p0);
    
    List<RegionDatabase> getAll() throws StorageException;
}
