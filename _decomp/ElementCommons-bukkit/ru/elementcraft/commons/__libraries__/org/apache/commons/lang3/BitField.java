// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.org.apache.commons.lang3;

public class BitField
{
    private final int mask;
    private final int shiftCount;
    
    public BitField(final int mask) {
        this.mask = mask;
        this.shiftCount = ((mask == 0) ? 0 : Integer.numberOfTrailingZeros(mask));
    }
    
    public int clear(final int holder) {
        return holder & ~this.mask;
    }
    
    public byte clearByte(final byte holder) {
        return (byte)this.clear(holder);
    }
    
    public short clearShort(final short holder) {
        return (short)this.clear(holder);
    }
    
    public int getRawValue(final int holder) {
        return holder & this.mask;
    }
    
    public short getShortRawValue(final short holder) {
        return (short)this.getRawValue(holder);
    }
    
    public short getShortValue(final short holder) {
        return (short)this.getValue(holder);
    }
    
    public int getValue(final int holder) {
        return this.getRawValue(holder) >> this.shiftCount;
    }
    
    public boolean isAllSet(final int holder) {
        return (holder & this.mask) == this.mask;
    }
    
    public boolean isSet(final int holder) {
        return (holder & this.mask) != 0x0;
    }
    
    public int set(final int holder) {
        return holder | this.mask;
    }
    
    public int setBoolean(final int holder, final boolean flag) {
        return flag ? this.set(holder) : this.clear(holder);
    }
    
    public byte setByte(final byte holder) {
        return (byte)this.set(holder);
    }
    
    public byte setByteBoolean(final byte holder, final boolean flag) {
        return flag ? this.setByte(holder) : this.clearByte(holder);
    }
    
    public short setShort(final short holder) {
        return (short)this.set(holder);
    }
    
    public short setShortBoolean(final short holder, final boolean flag) {
        return flag ? this.setShort(holder) : this.clearShort(holder);
    }
    
    public short setShortValue(final short holder, final short value) {
        return (short)this.setValue(holder, value);
    }
    
    public int setValue(final int holder, final int value) {
        return (holder & ~this.mask) | (value << this.shiftCount & this.mask);
    }
}
