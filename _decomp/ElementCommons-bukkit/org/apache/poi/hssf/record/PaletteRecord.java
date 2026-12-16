// 
// Decompiled by Procyon v0.6.0
// 

package org.apache.poi.hssf.record;

import org.apache.poi.common.usermodel.GenericRecord;
import org.apache.poi.common.Duplicatable;
import org.apache.poi.util.GenericRecordUtil;
import java.util.function.Supplier;
import java.util.Map;
import java.util.Iterator;
import org.apache.poi.util.LittleEndianOutput;
import java.util.function.Function;
import java.util.function.Consumer;
import java.util.function.IntFunction;
import java.util.Arrays;
import java.util.ArrayList;

public final class PaletteRecord extends StandardRecord
{
    public static final short sid = 146;
    public static final byte STANDARD_PALETTE_SIZE = 56;
    public static final short FIRST_COLOR_INDEX = 8;
    private static final int[] DEFAULT_COLORS;
    private final ArrayList<PColor> _colors;
    
    public PaletteRecord() {
        this._colors = new ArrayList<PColor>(100);
        Arrays.stream(PaletteRecord.DEFAULT_COLORS).mapToObj((IntFunction<?>)PColor::new).forEach(this._colors::add);
    }
    
    public PaletteRecord(final PaletteRecord other) {
        super(other);
        (this._colors = new ArrayList<PColor>(100)).ensureCapacity(other._colors.size());
        other._colors.stream().map((Function<? super Object, ?>)PColor::new).forEach(this._colors::add);
    }
    
    public PaletteRecord(final RecordInputStream in) {
        this._colors = new ArrayList<PColor>(100);
        final int field_1_numcolors = in.readShort();
        this._colors.ensureCapacity(field_1_numcolors);
        for (int k = 0; k < field_1_numcolors; ++k) {
            this._colors.add(new PColor(in));
        }
    }
    
    public void serialize(final LittleEndianOutput out) {
        out.writeShort(this._colors.size());
        for (final PColor color : this._colors) {
            color.serialize(out);
        }
    }
    
    @Override
    protected int getDataSize() {
        return 2 + this._colors.size() * 4;
    }
    
    @Override
    public short getSid() {
        return 146;
    }
    
    public byte[] getColor(final int byteIndex) {
        final int i = byteIndex - 8;
        if (i < 0 || i >= this._colors.size()) {
            return null;
        }
        return this._colors.get(i).getTriplet();
    }
    
    public void setColor(final short byteIndex, final byte red, final byte green, final byte blue) {
        final int i = byteIndex - 8;
        if (i < 0 || i >= 56) {
            return;
        }
        while (this._colors.size() <= i) {
            this._colors.add(new PColor(0, 0, 0));
        }
        final PColor custColor = new PColor(red, green, blue);
        this._colors.set(i, custColor);
    }
    
    @Override
    public PaletteRecord copy() {
        return new PaletteRecord(this);
    }
    
    @Override
    public HSSFRecordTypes getGenericRecordType() {
        return HSSFRecordTypes.PALETTE;
    }
    
    @Override
    public Map<String, Supplier<?>> getGenericProperties() {
        return GenericRecordUtil.getGenericProperties("colors", () -> this._colors);
    }
    
    static {
        DEFAULT_COLORS = new int[] { 0, 16777215, 16711680, 65280, 255, 16776960, 16711935, 65535, 8388608, 32768, 128, 8421376, 8388736, 32896, 12632256, 8421504, 10066431, 10040166, 16777164, 13434879, 6684774, 16744576, 26316, 13421823, 128, 16711935, 16776960, 65535, 8388736, 8388608, 32896, 255, 52479, 13434879, 13434828, 16777113, 10079487, 16751052, 13408767, 16764057, 3368703, 3394764, 10079232, 16763904, 16750848, 16737792, 6710937, 9868950, 13158, 3381606, 13056, 3355392, 10040064, 10040166, 3355545, 3355443 };
    }
    
    private static final class PColor implements GenericRecord
    {
        public static final short ENCODED_SIZE = 4;
        private final int _red;
        private final int _green;
        private final int _blue;
        
        PColor(final int rgb) {
            this._red = (rgb >>> 16 & 0xFF);
            this._green = (rgb >>> 8 & 0xFF);
            this._blue = (rgb & 0xFF);
        }
        
        PColor(final int red, final int green, final int blue) {
            this._red = red;
            this._green = green;
            this._blue = blue;
        }
        
        PColor(final PColor other) {
            this._red = other._red;
            this._green = other._green;
            this._blue = other._blue;
        }
        
        PColor(final RecordInputStream in) {
            this._red = in.readByte();
            this._green = in.readByte();
            this._blue = in.readByte();
            in.readByte();
        }
        
        byte[] getTriplet() {
            return new byte[] { (byte)this._red, (byte)this._green, (byte)this._blue };
        }
        
        void serialize(final LittleEndianOutput out) {
            out.writeByte(this._red);
            out.writeByte(this._green);
            out.writeByte(this._blue);
            out.writeByte(0);
        }
        
        @Override
        public Map<String, Supplier<?>> getGenericProperties() {
            return GenericRecordUtil.getGenericProperties("red", () -> this._red & 0xFF, "green", () -> this._green & 0xFF, "blue", () -> this._blue & 0xFF);
        }
    }
}
