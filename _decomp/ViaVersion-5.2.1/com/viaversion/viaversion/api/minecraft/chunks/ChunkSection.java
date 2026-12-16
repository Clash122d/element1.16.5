// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.api.minecraft.chunks;

public interface ChunkSection
{
    public static final int SIZE = 4096;
    public static final int BIOME_SIZE = 64;
    
    default int index(final int x, final int y, final int z) {
        return y << 8 | z << 4 | x;
    }
    
    default int xFromIndex(final int idx) {
        return idx & 0xF;
    }
    
    default int yFromIndex(final int idx) {
        return idx >> 8 & 0xF;
    }
    
    default int zFromIndex(final int idx) {
        return idx >> 4 & 0xF;
    }
    
    int getNonAirBlocksCount();
    
    void setNonAirBlocksCount(final int p0);
    
    default boolean hasLight() {
        return this.getLight() != null;
    }
    
    ChunkSectionLight getLight();
    
    void setLight(final ChunkSectionLight p0);
    
    DataPalette palette(final PaletteType p0);
    
    void addPalette(final PaletteType p0, final DataPalette p1);
    
    void removePalette(final PaletteType p0);
}
