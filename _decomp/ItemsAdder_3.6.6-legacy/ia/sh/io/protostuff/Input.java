// 
// Decompiled by Procyon v0.6.0
// 

package ia.sh.io.protostuff;

import java.nio.ByteBuffer;

public interface Input
{
     <T> void handleUnknownField(final int p0, final Schema<T> p1);
    
     <T> int readFieldNumber(final Schema<T> p0);
    
    int readInt32();
    
    int readUInt32();
    
    int readSInt32();
    
    int readFixed32();
    
    int readSFixed32();
    
    long readInt64();
    
    long readUInt64();
    
    long readSInt64();
    
    long readFixed64();
    
    long readSFixed64();
    
    float readFloat();
    
    double readDouble();
    
    boolean readBool();
    
    int readEnum();
    
    String readString();
    
    ByteString readBytes();
    
    void readBytes(final ByteBuffer p0);
    
    byte[] readByteArray();
    
    ByteBuffer readByteBuffer();
    
     <T> T mergeObject(final T p0, final Schema<T> p1);
    
    void transferByteRangeTo(final Output p0, final boolean p1, final int p2, final boolean p3);
}
