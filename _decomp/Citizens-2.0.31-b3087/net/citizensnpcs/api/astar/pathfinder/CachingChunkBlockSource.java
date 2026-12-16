// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.api.astar.pathfinder;

import org.bukkit.Material;
import net.citizensnpcs.api.util.SpigotUtil;
import net.citizensnpcs.api.util.BoundingBox;
import com.google.common.collect.Maps;
import org.bukkit.Location;
import org.bukkit.World;
import java.util.Map;

public abstract class CachingChunkBlockSource<T> extends BlockSource
{
    private final Map<ChunkCoord, ChunkCache> chunkCache;
    private final Object[][] chunks;
    private final int chunkX;
    private final int chunkZ;
    protected final World world;
    private static boolean SUPPORT_BOUNDING_BOX;
    
    protected CachingChunkBlockSource(final Location location, final float radius) {
        this(location.getWorld(), location.getBlockX(), location.getBlockZ(), radius);
    }
    
    protected CachingChunkBlockSource(final World world, final int x, final int z, final float radius) {
        this(world, (int)(x - radius), (int)(z - radius), (int)(x + radius), (int)(z + radius));
    }
    
    protected CachingChunkBlockSource(final World world, final int minX, final int minZ, final int maxX, final int maxZ) {
        this.chunkCache = Maps.newHashMap();
        this.world = world;
        this.chunkX = minX >> 4;
        this.chunkZ = minZ >> 4;
        final int maxChunkX = maxX >> 4;
        final int maxChunkZ = maxZ >> 4;
        this.chunks = new Object[maxChunkX - this.chunkX + 1][maxChunkZ - this.chunkZ + 1];
        for (int x = this.chunkX; x < maxChunkX; ++x) {
            for (int z = this.chunkZ; z < maxChunkZ; ++z) {
                this.chunks[x - this.chunkX][z - this.chunkZ] = this.getChunkObject(x, z);
            }
        }
    }
    
    protected abstract T getChunkObject(final int p0, final int p1);
    
    @Override
    public BoundingBox getCollisionBox(final int x, final int y, final int z) {
        if (!SpigotUtil.checkYSafe(y, this.world)) {
            return BoundingBox.EMPTY;
        }
        final T chunk = this.getSpecific(x, z);
        if (chunk != null) {
            return this.getCollisionBox(chunk, x & 0xF, y, z & 0xF);
        }
        if (!CachingChunkBlockSource.SUPPORT_BOUNDING_BOX) {
            return null;
        }
        try {
            return BoundingBox.convert(this.world.getBlockAt(x, y, z).getBoundingBox());
        }
        catch (final NoSuchMethodError e) {
            CachingChunkBlockSource.SUPPORT_BOUNDING_BOX = false;
            return null;
        }
    }
    
    protected abstract BoundingBox getCollisionBox(final T p0, final int p1, final int p2, final int p3);
    
    protected abstract int getLightLevel(final T p0, final int p1, final int p2, final int p3);
    
    @Override
    public Material getMaterialAt(final int x, final int y, final int z) {
        if (!SpigotUtil.checkYSafe(y, this.world)) {
            return Material.AIR;
        }
        final T chunk = this.getSpecific(x, z);
        if (chunk != null) {
            return this.getType(chunk, x & 0xF, y, z & 0xF);
        }
        return this.world.getBlockAt(x, y, z).getType();
    }
    
    private T getSpecific(final int x, final int z) {
        final int xx = (x >> 4) - this.chunkX;
        final int zz = (z >> 4) - this.chunkZ;
        if (xx >= 0 && xx < this.chunks.length) {
            final Object[] inner = this.chunks[xx];
            if (zz >= 0 && zz < inner.length) {
                return (T)inner[zz];
            }
        }
        final ChunkCoord key = new ChunkCoord(x >> 4, z >> 4);
        ChunkCache prev = this.chunkCache.get(key);
        if (prev == null) {
            this.chunkCache.put(key, prev = new ChunkCache());
        }
        else {
            if (prev.obj != null) {
                return prev.obj;
            }
            if (++prev.hitCount >= 2) {
                return prev.obj = this.getChunkObject(x >> 4, z >> 4);
            }
        }
        return null;
    }
    
    protected abstract Material getType(final T p0, final int p1, final int p2, final int p3);
    
    @Override
    public World getWorld() {
        return this.world;
    }
    
    static {
        CachingChunkBlockSource.SUPPORT_BOUNDING_BOX = true;
    }
    
    private class ChunkCache
    {
        int hitCount;
        T obj;
    }
    
    private static class ChunkCoord
    {
        int x;
        int z;
        
        public ChunkCoord(final int xx, final int zz) {
            this.x = xx;
            this.z = zz;
        }
        
        @Override
        public boolean equals(final Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null) {
                return false;
            }
            final ChunkCoord other = (ChunkCoord)obj;
            return this.x == other.x && this.z == other.z;
        }
        
        @Override
        public int hashCode() {
            final int result = 31 * this.x;
            return 31 * result + this.z;
        }
    }
}
