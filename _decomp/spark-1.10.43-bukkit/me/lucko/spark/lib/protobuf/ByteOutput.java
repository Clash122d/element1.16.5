// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.lib.protobuf;

import java.nio.ByteBuffer;
import java.io.IOException;

public abstract class ByteOutput
{
    public abstract void write(final byte p0) throws IOException;
    
    public abstract void write(final byte[] p0, final int p1, final int p2) throws IOException;
    
    public abstract void writeLazy(final byte[] p0, final int p1, final int p2) throws IOException;
    
    public abstract void write(final ByteBuffer p0) throws IOException;
    
    public abstract void writeLazy(final ByteBuffer p0) throws IOException;
}
