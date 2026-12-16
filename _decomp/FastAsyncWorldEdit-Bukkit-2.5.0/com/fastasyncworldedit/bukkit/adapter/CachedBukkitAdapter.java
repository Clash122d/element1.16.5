// 
// Decompiled by Procyon v0.6.0
// 

package com.fastasyncworldedit.bukkit.adapter;

import com.sk89q.worldedit.registry.state.Property;
import java.util.List;
import com.google.common.base.Preconditions;
import com.sk89q.worldedit.world.block.BlockState;
import org.bukkit.block.data.BlockData;
import com.sk89q.worldedit.world.block.BlockTypesCache;
import com.sk89q.worldedit.world.block.BlockType;
import com.sk89q.worldedit.world.item.ItemType;
import org.bukkit.NamespacedKey;
import com.sk89q.worldedit.world.item.ItemTypes;
import com.sk89q.worldedit.world.block.BlockTypes;
import org.bukkit.Material;

public abstract class CachedBukkitAdapter implements IBukkitAdapter
{
    private int[] itemTypes;
    private int[] blockTypes;
    
    private boolean init() {
        if (this.itemTypes == null) {
            final Material[] materials = Material.values();
            this.itemTypes = new int[materials.length];
            this.blockTypes = new int[materials.length];
            for (int i = 0; i < materials.length; ++i) {
                final Material material = materials[i];
                if (!material.isLegacy()) {
                    final NamespacedKey key = material.getKey();
                    final String id = key.getNamespace() + ":" + key.getKey();
                    if (material.isBlock()) {
                        this.blockTypes[i] = BlockTypes.get(id).getInternalId();
                    }
                    if (material.isItem()) {
                        this.itemTypes[i] = ItemTypes.get(id).getInternalId();
                    }
                }
            }
            return true;
        }
        return false;
    }
    
    @Override
    public ItemType asItemType(final Material material) {
        try {
            return ItemTypes.get(this.itemTypes[material.ordinal()]);
        }
        catch (final NullPointerException e) {
            if (this.init()) {
                return this.asItemType(material);
            }
            return ItemTypes.get(this.itemTypes[material.ordinal()]);
        }
    }
    
    @Override
    public BlockType asBlockType(final Material material) {
        try {
            return BlockTypesCache.values[this.blockTypes[material.ordinal()]];
        }
        catch (final NullPointerException e) {
            if (this.init()) {
                return this.asBlockType(material);
            }
            throw e;
        }
    }
    
    @Override
    public BlockState adapt(final BlockData blockData) {
        try {
            Preconditions.checkNotNull((Object)blockData);
            final Material material = blockData.getMaterial();
            final BlockType type = BlockTypes.getFromStateId(this.blockTypes[material.ordinal()]);
            final List<? extends Property> propList = type.getProperties();
            if (propList.size() == 0) {
                return type.getDefaultState();
            }
            final String properties = blockData.getAsString();
            return BlockState.get(type, properties, type.getDefaultState());
        }
        catch (final NullPointerException e) {
            if (this.init()) {
                return this.adapt(blockData);
            }
            throw e;
        }
    }
    
    protected abstract char[] getIbdToStateOrdinal();
    
    protected abstract int[] getOrdinalToIbdID();
}
