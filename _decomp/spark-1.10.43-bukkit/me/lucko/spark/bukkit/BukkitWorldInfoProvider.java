// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.spark.bukkit;

import org.bukkit.entity.Entity;
import me.lucko.spark.common.platform.world.CountMap;
import org.bukkit.entity.EntityType;
import me.lucko.spark.common.platform.world.AbstractChunkInfo;
import java.util.List;
import java.util.ArrayList;
import org.bukkit.block.BlockState;
import org.bukkit.Chunk;
import java.util.Iterator;
import org.bukkit.World;
import org.bukkit.Server;
import me.lucko.spark.common.platform.world.WorldInfoProvider;

public class BukkitWorldInfoProvider implements WorldInfoProvider
{
    private static final boolean SUPPORTS_PAPER_COUNT_METHODS;
    private final Server server;
    
    public BukkitWorldInfoProvider(final Server server) {
        this.server = server;
    }
    
    @Override
    public CountsResult pollCounts() {
        final int players = this.server.getOnlinePlayers().size();
        int entities = 0;
        int tileEntities = 0;
        int chunks = 0;
        for (final World world : this.server.getWorlds()) {
            if (BukkitWorldInfoProvider.SUPPORTS_PAPER_COUNT_METHODS) {
                entities += world.getEntityCount();
                tileEntities += world.getTileEntityCount();
                chunks += world.getChunkCount();
            }
            else {
                entities += world.getEntities().size();
                final Chunk[] chunksArray = world.getLoadedChunks();
                int nullChunks = 0;
                for (final Chunk chunk : chunksArray) {
                    if (chunk == null) {
                        ++nullChunks;
                    }
                    else {
                        final BlockState[] tileEntitiesArray = chunk.getTileEntities();
                        tileEntities += ((tileEntitiesArray != null) ? tileEntitiesArray.length : 0);
                    }
                }
                chunks += chunksArray.length - nullChunks;
            }
        }
        return new CountsResult(players, entities, tileEntities, chunks);
    }
    
    @Override
    public ChunksResult<BukkitChunkInfo> pollChunks() {
        final ChunksResult<BukkitChunkInfo> data = new ChunksResult<BukkitChunkInfo>();
        for (final World world : this.server.getWorlds()) {
            final Chunk[] chunks = world.getLoadedChunks();
            final List<BukkitChunkInfo> list = new ArrayList<BukkitChunkInfo>(chunks.length);
            for (final Chunk chunk : chunks) {
                if (chunk != null) {
                    list.add(new BukkitChunkInfo(chunk));
                }
            }
            data.put(world.getName(), list);
        }
        return data;
    }
    
    static {
        boolean supportsPaperCountMethods = false;
        try {
            World.class.getMethod("getEntityCount", (Class<?>[])new Class[0]);
            World.class.getMethod("getTileEntityCount", (Class<?>[])new Class[0]);
            World.class.getMethod("getChunkCount", (Class<?>[])new Class[0]);
            supportsPaperCountMethods = true;
        }
        catch (final Exception ex) {}
        SUPPORTS_PAPER_COUNT_METHODS = supportsPaperCountMethods;
    }
    
    static final class BukkitChunkInfo extends AbstractChunkInfo<EntityType>
    {
        private final CountMap<EntityType> entityCounts;
        
        BukkitChunkInfo(final Chunk chunk) {
            super(chunk.getX(), chunk.getZ());
            this.entityCounts = new CountMap.EnumKeyed<EntityType>(EntityType.class);
            for (final Entity entity : chunk.getEntities()) {
                if (entity != null) {
                    this.entityCounts.increment(entity.getType());
                }
            }
        }
        
        @Override
        public CountMap<EntityType> getEntityCounts() {
            return this.entityCounts;
        }
        
        @Override
        public String entityTypeName(final EntityType type) {
            return type.getName();
        }
    }
}
