// 
// Decompiled by Procyon v0.6.0
// 

package com.sekwah.advancedportals.core.util;

import com.sekwah.advancedportals.core.serializeddata.BlockLocation;
import java.nio.charset.StandardCharsets;
import com.sekwah.advancedportals.shadowed.netty.handler.codec.EncoderException;
import com.sekwah.advancedportals.shadowed.netty.buffer.Unpooled;
import com.sekwah.advancedportals.shadowed.netty.buffer.ByteBuf;

public class FriendlyDataOutput
{
    private final ByteBuf dataOutput;
    private static final int PACKED_X_LENGTH = 26;
    private static final int PACKED_Z_LENGTH = 26;
    public static final int PACKED_Y_LENGTH = 12;
    private static final long PACKED_X_MASK = 67108863L;
    private static final long PACKED_Y_MASK = 4095L;
    private static final long PACKED_Z_MASK = 67108863L;
    private static final int Z_OFFSET = 12;
    private static final int X_OFFSET = 38;
    
    public FriendlyDataOutput() {
        this.dataOutput = Unpooled.buffer();
    }
    
    public void writeBoolean(final boolean value) {
        this.dataOutput.writeBoolean(value);
    }
    
    public void writeByte(final byte value) {
        this.dataOutput.writeByte((int)value);
    }
    
    public void writeShort(final short value) {
        this.dataOutput.writeShort((int)value);
    }
    
    public void writeInt(final int value) {
        this.dataOutput.writeInt(value);
    }
    
    public void writeLong(final long value) {
        this.dataOutput.writeLong(value);
    }
    
    public void writeFloat(final float value) {
        this.dataOutput.writeFloat(value);
    }
    
    public void writeDouble(final double value) {
        this.dataOutput.writeDouble(value);
    }
    
    public void writeUtf(final String text) {
        this.writeUtf(text, 32767);
    }
    
    public void writeUtf(final String text, final int maxLength) {
        if (text.length() > maxLength) {
            throw new EncoderException("String too big (was " + text.length() + " characters, max " + maxLength);
        }
        final byte[] abyte = text.getBytes(StandardCharsets.UTF_8);
        final int i = getMaxEncodedUtfLength(maxLength);
        if (abyte.length > i) {
            throw new EncoderException("String too big (was " + abyte.length + " bytes encoded, max " + i);
        }
        this.writeVarInt(abyte.length);
        this.writeBytes(abyte);
    }
    
    public void writeVarInt(int p_130131_) {
        while ((p_130131_ & 0xFFFFFF80) != 0x0) {
            this.writeByte((p_130131_ & 0x7F) | 0x80);
            p_130131_ >>>= 7;
        }
        this.writeByte(p_130131_);
    }
    
    public void writeBytes(final byte[] p_130493_) {
        this.dataOutput.writeBytes(p_130493_);
    }
    
    public void writeByte(final int p_130470_) {
        this.dataOutput.writeByte(p_130470_);
    }
    
    private static int getMaxEncodedUtfLength(final int p_236871_) {
        return p_236871_ * 3;
    }
    
    public byte[] toByteArray() {
        if (this.dataOutput.readableBytes() <= 0) {
            return new byte[0];
        }
        final byte[] bytes = new byte[this.dataOutput.readableBytes()];
        this.dataOutput.readBytes(bytes);
        return bytes;
    }
    
    public void writeBlock(final BlockLocation blockLoc) {
        this.dataOutput.writeLong(this.blockAsLong(blockLoc));
    }
    
    private long blockAsLong(final BlockLocation blockLoc) {
        long i = 0L;
        i |= ((long)blockLoc.getPosX() & 0x3FFFFFFL) << 38;
        i |= ((long)blockLoc.getPosY() & 0xFFFL) << 0;
        return i | ((long)blockLoc.getPosZ() & 0x3FFFFFFL) << 12;
    }
}
