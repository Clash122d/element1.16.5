// 
// Decompiled by Procyon v0.6.0
// 

package com.twelvemonkeys.imageio.metadata;

public interface CompoundDirectory extends Directory
{
    Directory getDirectory(final int p0);
    
    int directoryCount();
}
