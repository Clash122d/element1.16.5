// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.type.types.chunk;

import com.viaversion.viaversion.api.type.types.VarIntType;
import com.viaversion.viaversion.util.MathUtil;
import java.util.function.IntToLongFunction;
import com.viaversion.viaversion.util.BiIntConsumer;
import com.viaversion.viaversion.util.CompactArrayUtil;
import java.util.Objects;
import com.viaversion.viaversion.api.type.Types;
import com.viaversion.viaversion.api.minecraft.chunks.DataPaletteImpl;
import io.netty.buffer.ByteBuf;
import com.viaversion.viaversion.api.minecraft.chunks.PaletteType;
import com.viaversion.viaversion.api.minecraft.chunks.DataPalette;
import com.viaversion.viaversion.api.type.Type;

public final class PaletteType1_18 extends Type<DataPalette>
{
    private final int globalPaletteBits;
    private final PaletteType type;
    
    public PaletteType1_18(final PaletteType type, final int globalPaletteBits) {
        super(DataPalette.class);
        this.globalPaletteBits = globalPaletteBits;
        this.type = type;
    }
    
    @Override
    public DataPalette read(final ByteBuf buffer) {
        int bitsPerValue = buffer.readByte();
        if (bitsPerValue == 0) {
            final DataPaletteImpl palette = new DataPaletteImpl(this.type.size(), 1);
            palette.addId(Types.VAR_INT.readPrimitive(buffer));
            Types.LONG_ARRAY_PRIMITIVE.read(buffer);
            return palette;
        }
        if (bitsPerValue < 0 || bitsPerValue > this.type.highestBitsPerValue()) {
            bitsPerValue = this.globalPaletteBits;
        }
        else if (this.type == PaletteType.BLOCKS && bitsPerValue < 4) {
            bitsPerValue = 4;
        }
        DataPaletteImpl palette;
        if (bitsPerValue != this.globalPaletteBits) {
            final int paletteLength = Types.VAR_INT.readPrimitive(buffer);
            palette = new DataPaletteImpl(this.type.size(), paletteLength);
            for (int i = 0; i < paletteLength; ++i) {
                palette.addId(Types.VAR_INT.readPrimitive(buffer));
            }
        }
        else {
            palette = new DataPaletteImpl(this.type.size());
        }
        final long[] values = Types.LONG_ARRAY_PRIMITIVE.read(buffer);
        if (values.length > 0) {
            final int valuesPerLong = (char)(64 / bitsPerValue);
            final int expectedLength = (this.type.size() + valuesPerLong - 1) / valuesPerLong;
            if (values.length == expectedLength) {
                final int bitsPerEntry = bitsPerValue;
                final int size = this.type.size();
                final long[] data = values;
                BiIntConsumer consumer;
                if (bitsPerValue == this.globalPaletteBits) {
                    final DataPaletteImpl obj = palette;
                    Objects.requireNonNull(obj);
                    consumer = obj::setIdAt;
                }
                else {
                    final DataPaletteImpl obj2 = palette;
                    Objects.requireNonNull(obj2);
                    consumer = obj2::setPaletteIndexAt;
                }
                CompactArrayUtil.iterateCompactArrayWithPadding(bitsPerEntry, size, data, consumer);
            }
        }
        return palette;
    }
    
    @Override
    public void write(final ByteBuf buffer, final DataPalette palette) {
        final int size = palette.size();
        if (size == 1) {
            buffer.writeByte(0);
            Types.VAR_INT.writePrimitive(buffer, palette.idByIndex(0));
            Types.VAR_INT.writePrimitive(buffer, 0);
            return;
        }
        final int bitsPerValue = this.bitsPerValue(size);
        buffer.writeByte(bitsPerValue);
        if (bitsPerValue != this.globalPaletteBits) {
            Types.VAR_INT.writePrimitive(buffer, size);
            for (int i = 0; i < size; ++i) {
                Types.VAR_INT.writePrimitive(buffer, palette.idByIndex(i));
            }
        }
        final Type<long[]> long_ARRAY_PRIMITIVE = Types.LONG_ARRAY_PRIMITIVE;
        final int bitsPerEntry = bitsPerValue;
        final int size2 = this.type.size();
        IntToLongFunction valueGetter;
        if (bitsPerValue == this.globalPaletteBits) {
            Objects.requireNonNull(palette);
            valueGetter = palette::idAt;
        }
        else {
            Objects.requireNonNull(palette);
            valueGetter = palette::paletteIndexAt;
        }
        long_ARRAY_PRIMITIVE.write(buffer, CompactArrayUtil.createCompactArrayWithPadding(bitsPerEntry, size2, valueGetter));
    }
    
    private int bitsPerValue(final int size) {
        final int min = (this.type == PaletteType.BLOCKS) ? 4 : 1;
        int bitsPerValue = Math.max(min, MathUtil.ceilLog2(size));
        if (bitsPerValue > this.type.highestBitsPerValue()) {
            bitsPerValue = this.globalPaletteBits;
        }
        return bitsPerValue;
    }
    
    public int serializedSize(final DataPalette palette) {
        final int size = palette.size();
        final int bitsPerValue = this.bitsPerValue(size);
        int serializedTypesSize = 0;
        int serializedValuesSize = 1;
        if (size == 1) {
            serializedTypesSize = VarIntType.varIntLength(palette.idByIndex(0));
        }
        else {
            if (bitsPerValue != this.globalPaletteBits) {
                serializedTypesSize = VarIntType.varIntLength(size);
                for (int i = 0; i < size; ++i) {
                    serializedTypesSize += VarIntType.varIntLength(palette.idByIndex(i));
                }
            }
            final int valuesPerLong = 64 / bitsPerValue;
            final int values = (this.type.size() + valuesPerLong - 1) / valuesPerLong;
            serializedValuesSize = VarIntType.varIntLength(values) + 8 * values;
        }
        return 1 + serializedTypesSize + serializedValuesSize;
    }
}
