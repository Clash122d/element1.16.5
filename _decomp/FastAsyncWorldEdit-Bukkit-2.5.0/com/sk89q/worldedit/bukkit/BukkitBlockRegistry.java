// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import java.util.List;
import org.bukkit.block.data.BlockData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.OptionalInt;
import com.sk89q.worldedit.registry.state.Property;
import java.util.Map;
import com.sk89q.worldedit.world.block.BlockState;
import javax.annotation.Nullable;
import com.sk89q.worldedit.bukkit.adapter.BukkitImplAdapter;
import org.bukkit.Material;
import com.sk89q.worldedit.world.registry.PassthroughBlockMaterial;
import com.sk89q.worldedit.world.registry.BlockMaterial;
import com.sk89q.worldedit.util.formatting.text.Component;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.registry.BundledBlockRegistry;

public class BukkitBlockRegistry extends BundledBlockRegistry
{
    private BukkitBlockMaterial[] materialMap;
    
    @Override
    public Component getRichName(final BlockType blockType) {
        if (WorldEditPlugin.getInstance().getBukkitImplAdapter() != null) {
            return WorldEditPlugin.getInstance().getBukkitImplAdapter().getRichBlockName(blockType);
        }
        return super.getRichName(blockType);
    }
    
    @Nullable
    @Override
    public BlockMaterial getMaterial(final BlockType blockType) {
        final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        if (adapter != null) {
            final BlockMaterial result = adapter.getMaterial(blockType);
            if (result != null) {
                return result;
            }
        }
        final Material mat = BukkitAdapter.adapt(blockType);
        if (mat == null) {
            return new PassthroughBlockMaterial(null);
        }
        if (this.materialMap == null) {
            this.materialMap = new BukkitBlockMaterial[Material.values().length];
        }
        BukkitBlockMaterial result2 = this.materialMap[mat.ordinal()];
        if (result2 == null) {
            result2 = new BukkitBlockMaterial(BundledBlockRegistry.this.getMaterial(blockType), mat);
            this.materialMap[mat.ordinal()] = result2;
        }
        return result2;
    }
    
    @Nullable
    @Override
    public BlockMaterial getMaterial(final BlockState state) {
        final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        if (adapter != null) {
            final BlockMaterial result = adapter.getMaterial(state);
            if (result != null) {
                return result;
            }
        }
        return super.getMaterial(state);
    }
    
    @Nullable
    @Override
    public Map<String, ? extends Property<?>> getProperties(final BlockType blockType) {
        final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        if (adapter != null) {
            return adapter.getProperties(blockType);
        }
        return super.getProperties(blockType);
    }
    
    @Override
    public OptionalInt getInternalBlockStateId(final BlockState state) {
        if (WorldEditPlugin.getInstance().getBukkitImplAdapter() != null) {
            return WorldEditPlugin.getInstance().getBukkitImplAdapter().getInternalBlockStateId(state);
        }
        return OptionalInt.empty();
    }
    
    @Override
    public Collection<String> values() {
        final ArrayList<String> blocks = new ArrayList<String>();
        for (final Material m : Material.values()) {
            if (!m.isLegacy() && m.isBlock()) {
                final BlockData blockData = m.createBlockData();
                blocks.add(blockData.getAsString());
            }
        }
        return blocks;
    }
    
    @Override
    public Map<String, ? extends List<Property<?>>> getAllProperties() {
        final BukkitImplAdapter adapter = WorldEditPlugin.getInstance().getBukkitImplAdapter();
        if (adapter != null) {
            return adapter.getAllProperties();
        }
        return super.getAllProperties();
    }
    
    public static class BukkitBlockMaterial extends PassthroughBlockMaterial
    {
        private final Material material;
        
        public BukkitBlockMaterial(@Nullable final BlockMaterial material, final Material bukkitMaterial) {
            super(material);
            this.material = bukkitMaterial;
        }
        
        @Override
        public boolean isAir() {
            switch (this.material) {
                case AIR:
                case CAVE_AIR:
                case VOID_AIR: {
                    return true;
                }
                default: {
                    return false;
                }
            }
        }
        
        @Override
        public boolean isSolid() {
            return this.material.isSolid();
        }
        
        @Override
        public boolean isBurnable() {
            return this.material.isBurnable();
        }
        
        @Override
        public boolean isTranslucent() {
            return this.material.isTransparent();
        }
    }
}
