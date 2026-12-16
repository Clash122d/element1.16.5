// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.xmlgraphics.image.codec.png;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.DataInputStream;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class PNGChunk
{
    int length;
    int type;
    byte[] data;
    int crc;
    String typeString;
    protected static final Log log;
    
    public PNGChunk(final int length, final int type, final byte[] data, final int crc) {
        this.length = length;
        this.type = type;
        this.data = data;
        this.crc = crc;
        this.typeString = typeIntToString(this.type);
    }
    
    public int getLength() {
        return this.length;
    }
    
    public int getType() {
        return this.type;
    }
    
    public String getTypeString() {
        return this.typeString;
    }
    
    public byte[] getData() {
        return this.data;
    }
    
    public byte getByte(final int offset) {
        return this.data[offset];
    }
    
    public int getInt1(final int offset) {
        return this.data[offset] & 0xFF;
    }
    
    public int getInt2(final int offset) {
        return (this.data[offset] & 0xFF) << 8 | (this.data[offset + 1] & 0xFF);
    }
    
    public int getInt4(final int offset) {
        return (this.data[offset] & 0xFF) << 24 | (this.data[offset + 1] & 0xFF) << 16 | (this.data[offset + 2] & 0xFF) << 8 | (this.data[offset + 3] & 0xFF);
    }
    
    public String getString4(final int offset) {
        return "" + (char)this.data[offset] + (char)this.data[offset + 1] + (char)this.data[offset + 2] + (char)this.data[offset + 3];
    }
    
    public boolean isType(final String typeName) {
        return this.typeString.equals(typeName);
    }
    
    public static PNGChunk readChunk(final DataInputStream distream) {
        try {
            final int length = distream.readInt();
            final int type = distream.readInt();
            final byte[] data = new byte[length];
            distream.readFully(data);
            final int crc = distream.readInt();
            return new PNGChunk(length, type, data, crc);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    public static String getChunkType(final DataInputStream distream) {
        try {
            distream.mark(8);
            distream.readInt();
            final int type = distream.readInt();
            distream.reset();
            return typeIntToString(type);
        }
        catch (final Exception e) {
            e.printStackTrace();
            return null;
        }
    }
    
    private static String typeIntToString(final int type) {
        String typeString = "";
        typeString += (char)(type >> 24);
        typeString += (char)(type >> 16 & 0xFF);
        typeString += (char)(type >> 8 & 0xFF);
        typeString += (char)(type & 0xFF);
        return typeString;
    }
    
    public static boolean skipChunk(final DataInputStream distream) {
        try {
            final int length = distream.readInt();
            distream.readInt();
            final int skipped = distream.skipBytes(length);
            distream.readInt();
            if (skipped != length) {
                PNGChunk.log.warn("Incorrect number of bytes skipped.");
                return false;
            }
            return true;
        }
        catch (final Exception e) {
            PNGChunk.log.warn(e.getMessage());
            return false;
        }
    }
    
    static {
        log = LogFactory.getLog(PNGChunk.class);
    }
    
    public enum ChunkType
    {
        IHDR, 
        PLTE, 
        IDAT, 
        IEND, 
        bKGD, 
        cHRM, 
        gAMA, 
        hIST, 
        iCCP, 
        iTXt, 
        pHYs, 
        sBIT, 
        sPLT, 
        sRGB, 
        sTER, 
        tEXt, 
        tIME, 
        tRNS, 
        zTXt;
    }
}
