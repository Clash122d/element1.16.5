// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client.socket;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.HostAddress;
import java.io.IOException;

public interface Writer
{
    int pos();
    
    byte[] buf();
    
    void pos(final int p0) throws IOException;
    
    void writeByte(final int p0) throws IOException;
    
    void writeShort(final short p0) throws IOException;
    
    void writeInt(final int p0) throws IOException;
    
    void writeLong(final long p0) throws IOException;
    
    void writeDouble(final double p0) throws IOException;
    
    void writeFloat(final float p0) throws IOException;
    
    void writeBytes(final byte[] p0) throws IOException;
    
    void writeBytesAtPos(final byte[] p0, final int p1);
    
    void writeBytes(final byte[] p0, final int p1, final int p2) throws IOException;
    
    void writeLength(final long p0) throws IOException;
    
    void writeAscii(final String p0) throws IOException;
    
    void writeString(final String p0) throws IOException;
    
    void writeStringEscaped(final String p0, final boolean p1) throws IOException;
    
    void writeBytesEscaped(final byte[] p0, final int p1, final boolean p2) throws IOException;
    
    void writeEmptyPacket() throws IOException;
    
    void flush() throws IOException;
    
    void flushPipeline() throws IOException;
    
    boolean throwMaxAllowedLength(final int p0);
    
    long getCmdLength();
    
    void permitTrace(final boolean p0);
    
    void setServerThreadId(final Long p0, final HostAddress p1);
    
    void mark();
    
    boolean isMarked();
    
    boolean hasFlushed();
    
    void flushBufferStopAtMark() throws IOException;
    
    boolean bufIsDataAfterMark();
    
    byte[] resetMark();
    
    void initPacket();
    
    void close() throws IOException;
    
    byte getSequence();
}
