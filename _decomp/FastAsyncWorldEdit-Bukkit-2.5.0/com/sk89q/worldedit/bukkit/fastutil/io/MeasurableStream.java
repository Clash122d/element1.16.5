// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit.fastutil.io;

import java.io.IOException;

public interface MeasurableStream
{
    long length() throws IOException;
    
    long position() throws IOException;
}
