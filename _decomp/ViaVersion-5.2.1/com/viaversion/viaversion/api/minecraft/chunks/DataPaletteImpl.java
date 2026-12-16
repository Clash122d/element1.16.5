// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.chunks;

import com.viaversion.viaversion.libs.fastutil.ints.Int2IntOpenHashMap;
import com.viaversion.viaversion.libs.fastutil.ints.IntArrayList;
import com.viaversion.viaversion.libs.fastutil.ints.Int2IntMap;
import com.viaversion.viaversion.libs.fastutil.ints.IntList;

public final class DataPaletteImpl implements DataPalette
{
    private static final int DEFAULT_INITIAL_SIZE = 16;
    private final IntList palette;
    private final Int2IntMap inversePalette;
    private final int sizeBits;
    private ChunkData values;
    
    public DataPaletteImpl(final int valuesLength) {
        this(valuesLength, 16);
    }
    
    public DataPaletteImpl(final int valuesLength, final int initialSize) {
        this.values = new EmptyChunkData(valuesLength);
        this.sizeBits = Integer.numberOfTrailingZeros(valuesLength) / 3;
        this.palette = new IntArrayList(initialSize);
        (this.inversePalette = new Int2IntOpenHashMap((int)(initialSize * 0.75f))).defaultReturnValue(-1);
    }
    
    @Override
    public int index(final int x, final int y, final int z) {
        return (y << this.sizeBits | z) << this.sizeBits | x;
    }
    
    @Override
    public int idAt(final int sectionCoordinate) {
        final int index = this.values.get(sectionCoordinate);
        return this.palette.getInt(index);
    }
    
    @Override
    public void setIdAt(final int sectionCoordinate, final int id) {
        int index = this.inversePalette.get(id);
        if (index == -1) {
            index = this.palette.size();
            this.palette.add(id);
            this.inversePalette.put(id, index);
        }
        this.values.set(sectionCoordinate, index);
    }
    
    @Override
    public int paletteIndexAt(final int packedCoordinate) {
        return this.values.get(packedCoordinate);
    }
    
    @Override
    public void setPaletteIndexAt(final int sectionCoordinate, final int index) {
        this.values.set(sectionCoordinate, index);
    }
    
    @Override
    public int size() {
        return this.palette.size();
    }
    
    @Override
    public int idByIndex(final int index) {
        return this.palette.getInt(index);
    }
    
    @Override
    public void setIdByIndex(final int index, final int id) {
        final int oldId = this.palette.set(index, id);
        if (oldId == id) {
            return;
        }
        this.inversePalette.put(id, index);
        if (this.inversePalette.get(oldId) == index) {
            this.inversePalette.remove(oldId);
            for (int i = 0; i < this.palette.size(); ++i) {
                if (this.palette.getInt(i) == oldId) {
                    this.inversePalette.put(oldId, i);
                    break;
                }
            }
        }
    }
    
    @Override
    public void replaceId(final int oldId, final int newId) {
        final int index = this.inversePalette.remove(oldId);
        if (index == -1) {
            return;
        }
        this.inversePalette.put(newId, index);
        for (int i = 0; i < this.palette.size(); ++i) {
            if (this.palette.getInt(i) == oldId) {
                this.palette.set(i, newId);
            }
        }
    }
    
    @Override
    public void addId(final int id) {
        this.inversePalette.put(id, this.palette.size());
        this.palette.add(id);
    }
    
    @Override
    public void clear() {
        this.palette.clear();
        this.inversePalette.clear();
    }
    
    private class EmptyChunkData implements ChunkData
    {
        private final int size;
        
        public EmptyChunkData(final int size) {
            this.size = size;
        }
        
        @Override
        public int get(final int idx) {
            return 0;
        }
        
        @Override
        public void set(final int idx, final int val) {
            if (val != 0) {
                (DataPaletteImpl.this.values = new ByteChunkData(this.size)).set(idx, val);
            }
        }
    }
    
    private class ByteChunkData implements ChunkData
    {
        private final byte[] data;
        
        public ByteChunkData(final int size) {
            this.data = new byte[size];
        }
        
        @Override
        public int get(final int idx) {
            return this.data[idx] & 0xFF;
        }
        
        @Override
        public void set(final int idx, final int val) {
            if (val > 255) {
                (DataPaletteImpl.this.values = new ShortChunkData(this.data)).set(idx, val);
                return;
            }
            this.data[idx] = (byte)val;
        }
    }
    
    private static class ShortChunkData implements ChunkData
    {
        private final short[] data;
        
        public ShortChunkData(final byte[] data) {
            this.data = new short[data.length];
            for (int i = 0; i < data.length; ++i) {
                this.data[i] = (short)(data[i] & 0xFF);
            }
        }
        
        @Override
        public int get(final int idx) {
            return this.data[idx];
        }
        
        @Override
        public void set(final int idx, final int val) {
            this.data[idx] = (short)val;
        }
    }
    
    interface ChunkData
    {
        int get(final int p0);
        
        void set(final int p0, final int p1);
    }
}
