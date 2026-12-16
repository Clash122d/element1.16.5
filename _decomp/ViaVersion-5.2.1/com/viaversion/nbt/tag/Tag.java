// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.nbt.tag;

import java.io.IOException;
import java.io.DataOutput;

public interface Tag
{
    Object getValue();
    
    String asRawString();
    
    void write(final DataOutput p0) throws IOException;
    
    int getTagId();
    
    Tag copy();
}
