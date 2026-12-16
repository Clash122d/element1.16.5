// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.client;

import ru.elementcraft.commons.__libraries__.org.mariadb.jdbc.MariaDbBlob;

public interface ReadableByteBuf
{
    int readableBytes();
    
    int pos();
    
    byte[] buf();
    
    void buf(final byte[] p0, final int p1, final int p2);
    
    void pos(final int p0);
    
    void skip();
    
    void skip(final int p0);
    
    void skipLengthEncoded();
    
    MariaDbBlob readBlob(final int p0);
    
    byte getByte();
    
    byte getByte(final int p0);
    
    short getUnsignedByte();
    
    long readLongLengthEncodedNotNull();
    
    int readIntLengthEncodedNotNull();
    
    int skipIdentifier();
    
    long atoll(final int p0);
    
    long atoull(final int p0);
    
    Integer readLength();
    
    byte readByte();
    
    short readUnsignedByte();
    
    short readShort();
    
    int readUnsignedShort();
    
    int readMedium();
    
    int readUnsignedMedium();
    
    int readInt();
    
    int readIntBE();
    
    long readUnsignedInt();
    
    long readLong();
    
    long readLongBE();
    
    void readBytes(final byte[] p0);
    
    byte[] readBytesNullEnd();
    
    ReadableByteBuf readLengthBuffer();
    
    String readString(final int p0);
    
    String readAscii(final int p0);
    
    String readStringNullEnd();
    
    String readStringEof();
    
    float readFloat();
    
    double readDouble();
    
    double readDoubleBE();
}
