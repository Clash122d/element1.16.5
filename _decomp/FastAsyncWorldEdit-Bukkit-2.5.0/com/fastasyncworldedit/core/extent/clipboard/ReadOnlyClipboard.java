// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.core.extent.clipboard;

import javax.annotation.Nullable;
import java.util.UUID;
import com.sk89q.worldedit.entity.BaseEntity;
import com.sk89q.worldedit.util.Location;
import com.sk89q.jnbt.CompoundTag;
import com.sk89q.worldedit.world.block.BlockStateHolder;
import com.sk89q.worldedit.entity.Entity;
import java.util.List;
import com.sk89q.worldedit.math.BlockVector3;
import com.sk89q.worldedit.world.biome.BiomeType;
import com.sk89q.worldedit.world.World;
import java.util.function.Supplier;
import com.fastasyncworldedit.core.Fawe;
import com.sk89q.worldedit.EditSession;
import com.sk89q.worldedit.extent.Extent;
import com.sk89q.worldedit.session.request.Request;
import com.sk89q.worldedit.regions.Region;

public abstract class ReadOnlyClipboard extends SimpleClipboard
{
    public final Region region;
    
    public ReadOnlyClipboard(final Region region) {
        super(region);
        this.region = region.clone();
    }
    
    public static ReadOnlyClipboard of(final Region region) {
        return of(Request.request().getEditSession(), region);
    }
    
    public static ReadOnlyClipboard of(final Region region, final boolean copyEntities, final boolean copyBiomes) {
        final EditSession es = Request.request().getEditSession();
        if (es == null) {
            throw new IllegalArgumentException("Please provide an EditSession");
        }
        return of(es, region, copyEntities, copyBiomes);
    }
    
    public static ReadOnlyClipboard of(final Extent extent, final Region region) {
        Fawe.instance().getQueueHandler().unCache();
        return of(() -> extent, region);
    }
    
    public static ReadOnlyClipboard of(final Extent extent, final Region region, final boolean copyEntities, final boolean copyBiomes) {
        Fawe.instance().getQueueHandler().unCache();
        return of(() -> extent, region, copyEntities, copyBiomes);
    }
    
    public static ReadOnlyClipboard of(final Supplier<Extent> supplier, final Region region) {
        return of(supplier, region, true, false);
    }
    
    public static ReadOnlyClipboard of(final Supplier<Extent> supplier, final Region region, final boolean copyEntities, final boolean copyBiomes) {
        return new WorldCopyClipboard(supplier, region, copyEntities, copyBiomes);
    }
    
    private static Supplier<Extent> supply() {
        final World world = Request.request().getWorld();
        return (Supplier<Extent>)(() -> {
            final EditSession current = Request.request().getEditSession();
            if (current != null) {
                if (current.getWorld().equals(world)) {
                    return current;
                }
                else {
                    throw new UnsupportedOperationException("TODO: Cannot lazy copy across worlds (bug jesse)");
                }
            }
            else {
                throw new IllegalStateException("No world");
            }
        });
    }
    
    @Override
    public Region getRegion() {
        return this.region;
    }
    
    @Override
    public boolean setBiome(final int x, final int y, final int z, final BiomeType biome) {
        throw new UnsupportedOperationException("Clipboard is immutable");
    }
    
    @Override
    public boolean setBiome(final BlockVector3 position, final BiomeType biome) {
        throw new UnsupportedOperationException("Clipboard is immutable");
    }
    
    @Override
    public abstract List<? extends Entity> getEntities();
    
    @Override
    public <B extends BlockStateHolder<B>> boolean setBlock(final int x, final int y, final int z, final B block) {
        throw new UnsupportedOperationException("Clipboard is immutable");
    }
    
    @Override
    public boolean setTile(final int x, final int y, final int z, final CompoundTag tag) {
        throw new UnsupportedOperationException("Clipboard is immutable");
    }
    
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity) {
        throw new UnsupportedOperationException("Clipboard is immutable");
    }
    
    @Nullable
    @Override
    public Entity createEntity(final Location location, final BaseEntity entity, final UUID uuid) {
        throw new UnsupportedOperationException("Clipboard is immutable");
    }
    
    @Override
    public void removeEntity(final Entity entity) {
        throw new UnsupportedOperationException("Clipboard is immutable");
    }
}
