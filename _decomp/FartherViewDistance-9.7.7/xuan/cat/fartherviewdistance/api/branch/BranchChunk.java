// 
// Decompiled by Procyon v0.6.0
// 

package xuan.cat.fartherviewdistance.api.branch;

import org.bukkit.block.Biome;
import org.bukkit.Material;
import org.bukkit.util.Vector;
import java.util.Map;
import org.bukkit.block.data.BlockData;
import org.bukkit.World;
import org.bukkit.Chunk;
import java.util.List;

public interface BranchChunk
{
    BranchNBT toNBT(final BranchChunkLight p0, final List<Runnable> p1);
    
    Chunk getChunk();
    
    World getWorld();
    
    boolean equalsBlockData(final int p0, final int p1, final int p2, final BlockData p3);
    
    BlockData getBlockData(final int p0, final int p1, final int p2);
    
    void setBlockData(final int p0, final int p1, final int p2, final BlockData p3);
    
    Map<Vector, BlockData> getBlockDataMap();
    
    Material getMaterial(final int p0, final int p1, final int p2);
    
    void setMaterial(final int p0, final int p1, final int p2, final Material p3);
    
    int getX();
    
    int getZ();
    
    Status getStatus();
    
    void replaceAllMaterial(final BlockData[] p0, final BlockData p1);
    
    @Deprecated
    Biome getBiome(final int p0, final int p1);
    
    Biome getBiome(final int p0, final int p1, final int p2);
    
    @Deprecated
    void setBiome(final int p0, final int p1, final Biome p2);
    
    void setBiome(final int p0, final int p1, final int p2, final Biome p3);
    
    boolean hasFluid(final int p0, final int p1, final int p2);
    
    boolean isAir(final int p0, final int p1, final int p2);
    
    int getHighestY(final int p0, final int p1);
    
    public enum Status
    {
        EMPTY(0), 
        STRUCTURE_STARTS(1), 
        STRUCTURE_REFERENCES(2), 
        BIOMES(3), 
        NOISE(4), 
        SURFACE(5), 
        CARVERS(6), 
        LIQUID_CARVERS(7), 
        FEATURES(8), 
        LIGHT(9), 
        SPAWN(10), 
        HEIGHTMAPS(11), 
        FULL(12);
        
        private final int sequence;
        
        private Status(final int sequence) {
            this.sequence = sequence;
        }
        
        public boolean isAbove(final Status status) {
            return this.sequence >= status.sequence;
        }
        
        public boolean isUnder(final Status status) {
            return this.sequence <= status.sequence;
        }
    }
}
