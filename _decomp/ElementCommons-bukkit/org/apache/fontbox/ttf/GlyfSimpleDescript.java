// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.fontbox.ttf;

import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.LogFactory;
import java.io.IOException;
import ru.elementcraft.commons.__libraries__.org.apache.commons.logging.Log;

public class GlyfSimpleDescript extends GlyfDescript
{
    private static final Log LOG;
    private int[] endPtsOfContours;
    private byte[] flags;
    private short[] xCoordinates;
    private short[] yCoordinates;
    private final int pointCount;
    
    GlyfSimpleDescript(final short numberOfContours, final TTFDataStream bais, final short x0) throws IOException {
        super(numberOfContours, bais);
        if (numberOfContours == 0) {
            this.pointCount = 0;
            return;
        }
        this.endPtsOfContours = bais.readUnsignedShortArray(numberOfContours);
        final int lastEndPt = this.endPtsOfContours[numberOfContours - 1];
        if (numberOfContours == 1 && lastEndPt == 65535) {
            this.pointCount = 0;
            return;
        }
        this.pointCount = lastEndPt + 1;
        this.flags = new byte[this.pointCount];
        this.xCoordinates = new short[this.pointCount];
        this.yCoordinates = new short[this.pointCount];
        final int instructionCount = bais.readUnsignedShort();
        this.readInstructions(bais, instructionCount);
        this.readFlags(this.pointCount, bais);
        this.readCoords(this.pointCount, bais, x0);
    }
    
    @Override
    public int getEndPtOfContours(final int i) {
        return this.endPtsOfContours[i];
    }
    
    @Override
    public byte getFlags(final int i) {
        return this.flags[i];
    }
    
    @Override
    public short getXCoordinate(final int i) {
        return this.xCoordinates[i];
    }
    
    @Override
    public short getYCoordinate(final int i) {
        return this.yCoordinates[i];
    }
    
    @Override
    public boolean isComposite() {
        return false;
    }
    
    @Override
    public int getPointCount() {
        return this.pointCount;
    }
    
    private void readCoords(final int count, final TTFDataStream bais, final short x0) throws IOException {
        short x = x0;
        short y = 0;
        for (int i = 0; i < count; ++i) {
            if ((this.flags[i] & 0x10) != 0x0) {
                if ((this.flags[i] & 0x2) != 0x0) {
                    x += (short)bais.readUnsignedByte();
                }
            }
            else if ((this.flags[i] & 0x2) != 0x0) {
                x += (short)(-(short)bais.readUnsignedByte());
            }
            else {
                x += bais.readSignedShort();
            }
            this.xCoordinates[i] = x;
        }
        for (int i = 0; i < count; ++i) {
            if ((this.flags[i] & 0x20) != 0x0) {
                if ((this.flags[i] & 0x4) != 0x0) {
                    y += (short)bais.readUnsignedByte();
                }
            }
            else if ((this.flags[i] & 0x4) != 0x0) {
                y += (short)(-(short)bais.readUnsignedByte());
            }
            else {
                y += bais.readSignedShort();
            }
            this.yCoordinates[i] = y;
        }
    }
    
    private void readFlags(final int flagCount, final TTFDataStream bais) throws IOException {
        for (int index = 0; index < flagCount; ++index) {
            this.flags[index] = (byte)bais.readUnsignedByte();
            if ((this.flags[index] & 0x8) != 0x0) {
                final int repeats = bais.readUnsignedByte();
                for (int i = 1; i <= repeats && index + i < this.flags.length; ++i) {
                    this.flags[index + i] = this.flags[index];
                }
                index += repeats;
            }
        }
    }
    
    static {
        LOG = LogFactory.getLog(GlyfSimpleDescript.class);
    }
}
