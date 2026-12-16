// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

import java.nio.ByteBuffer;

public interface Output
{
    void writeInt32(final int p0, final int p1, final boolean p2);
    
    void writeUInt32(final int p0, final int p1, final boolean p2);
    
    void writeSInt32(final int p0, final int p1, final boolean p2);
    
    void writeFixed32(final int p0, final int p1, final boolean p2);
    
    void writeSFixed32(final int p0, final int p1, final boolean p2);
    
    void writeInt64(final int p0, final long p1, final boolean p2);
    
    void writeUInt64(final int p0, final long p1, final boolean p2);
    
    void writeSInt64(final int p0, final long p1, final boolean p2);
    
    void writeFixed64(final int p0, final long p1, final boolean p2);
    
    void writeSFixed64(final int p0, final long p1, final boolean p2);
    
    void writeFloat(final int p0, final float p1, final boolean p2);
    
    void writeDouble(final int p0, final double p1, final boolean p2);
    
    void writeBool(final int p0, final boolean p1, final boolean p2);
    
    void writeEnum(final int p0, final int p1, final boolean p2);
    
    void writeString(final int p0, final CharSequence p1, final boolean p2);
    
    void writeBytes(final int p0, final ByteString p1, final boolean p2);
    
    void writeByteArray(final int p0, final byte[] p1, final boolean p2);
    
    void writeByteRange(final boolean p0, final int p1, final byte[] p2, final int p3, final int p4, final boolean p5);
    
     <T> void writeObject(final int p0, final T p1, final Schema<T> p2, final boolean p3);
    
    void writeBytes(final int p0, final ByteBuffer p1, final boolean p2);
}
