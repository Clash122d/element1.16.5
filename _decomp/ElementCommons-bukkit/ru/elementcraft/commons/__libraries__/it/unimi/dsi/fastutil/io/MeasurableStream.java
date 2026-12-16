// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.io;

import java.io.IOException;

public interface MeasurableStream
{
    long length() throws IOException;
    
    long position() throws IOException;
}
