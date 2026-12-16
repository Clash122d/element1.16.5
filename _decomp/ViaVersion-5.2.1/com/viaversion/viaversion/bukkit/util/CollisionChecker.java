// 
// Decompiled by Procyon v0.6.0
// 

package com.viaversion.viaversion.bukkit.util;

import java.util.AbstractList;
import java.util.logging.Level;
import com.viaversion.viaversion.api.Via;
import org.bukkit.entity.Entity;
import org.bukkit.block.Block;
import java.util.List;
import java.lang.reflect.Method;

public class CollisionChecker
{
    private static final CollisionChecker INSTANCE;
    private final Method GET_ENTITY_HANDLE;
    private final Method GET_ENTITY_BB;
    private final Method GET_BLOCK_BY_ID;
    private final Method GET_WORLD_HANDLE;
    private final Method GET_BLOCK_TYPE;
    private final Method GET_COLLISIONS;
    private final Method SET_POSITION;
    private final Object BLOCK_POSITION;
    
    private CollisionChecker() throws ReflectiveOperationException {
        final Class<?> blockPosition = NMSUtil.nms("BlockPosition");
        final Class<?> mutableBlockPosition = NMSUtil.nms("BlockPosition$MutableBlockPosition");
        final Class<?> world = NMSUtil.nms("World");
        this.GET_ENTITY_HANDLE = NMSUtil.obc("entity.CraftEntity").getDeclaredMethod("getHandle", (Class<?>[])new Class[0]);
        this.GET_ENTITY_BB = this.GET_ENTITY_HANDLE.getReturnType().getDeclaredMethod("getBoundingBox", (Class<?>[])new Class[0]);
        this.GET_WORLD_HANDLE = NMSUtil.obc("CraftWorld").getDeclaredMethod("getHandle", (Class<?>[])new Class[0]);
        this.GET_BLOCK_TYPE = world.getDeclaredMethod("getType", blockPosition);
        this.GET_BLOCK_BY_ID = NMSUtil.nms("Block").getDeclaredMethod("getById", Integer.TYPE);
        this.GET_COLLISIONS = this.GET_BLOCK_BY_ID.getReturnType().getDeclaredMethod("a", world, blockPosition, this.GET_BLOCK_TYPE.getReturnType(), this.GET_ENTITY_BB.getReturnType(), List.class, this.GET_ENTITY_HANDLE.getReturnType());
        this.SET_POSITION = mutableBlockPosition.getDeclaredMethod("c", Integer.TYPE, Integer.TYPE, Integer.TYPE);
        this.BLOCK_POSITION = mutableBlockPosition.getConstructor((Class<?>[])new Class[0]).newInstance(new Object[0]);
    }
    
    public static CollisionChecker getInstance() {
        return CollisionChecker.INSTANCE;
    }
    
    public Boolean intersects(final Block block, final Entity entity) {
        try {
            final Object nmsPlayer = this.GET_ENTITY_HANDLE.invoke(entity, new Object[0]);
            final Object nmsBlock = this.GET_BLOCK_BY_ID.invoke(null, block.getType().getId());
            final Object nmsWorld = this.GET_WORLD_HANDLE.invoke(block.getWorld(), new Object[0]);
            this.SET_POSITION.invoke(this.BLOCK_POSITION, block.getX(), block.getY(), block.getZ());
            final List<?> collisions = new DummyList<Object>();
            this.GET_COLLISIONS.invoke(nmsBlock, nmsWorld, this.BLOCK_POSITION, this.GET_BLOCK_TYPE.invoke(nmsWorld, this.BLOCK_POSITION), this.GET_ENTITY_BB.invoke(nmsPlayer, new Object[0]), collisions, nmsPlayer);
            return !collisions.isEmpty();
        }
        catch (final ReflectiveOperationException ex) {
            return null;
        }
    }
    
    static {
        CollisionChecker instance = null;
        try {
            instance = new CollisionChecker();
        }
        catch (final ReflectiveOperationException ex) {
            Via.getPlatform().getLogger().log(Level.WARNING, "Couldn't find reflection methods/fields to calculate bounding boxes.\nPlacing non-full blocks where the player stands may fail.", ex);
        }
        INSTANCE = instance;
    }
    
    private static class DummyList<T> extends AbstractList<T>
    {
        private boolean any;
        
        @Override
        public T get(final int index) {
            throw new UnsupportedOperationException();
        }
        
        @Override
        public void add(final int idx, final T el) {
            this.any = true;
        }
        
        @Override
        public int size() {
            return this.any ? 1 : 0;
        }
    }
}
