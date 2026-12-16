// 
// Decompiled by Procyon v0.6.0
// 

package com.sk89q.worldedit.bukkit;

import com.sk89q.worldedit.world.registry.ItemCategoryRegistry;
import com.sk89q.worldedit.world.registry.BlockCategoryRegistry;
import com.sk89q.worldedit.world.registry.ItemRegistry;
import com.sk89q.worldedit.world.registry.BiomeRegistry;
import com.sk89q.worldedit.world.registry.BlockRegistry;
import com.sk89q.worldedit.world.registry.BundledRegistries;

class BukkitRegistries extends BundledRegistries
{
    private static final BukkitRegistries INSTANCE;
    private final BlockRegistry blockRegistry;
    private final BiomeRegistry biomeRegistry;
    private final ItemRegistry itemRegistry;
    private final BlockCategoryRegistry blockCategoryRegistry;
    private final ItemCategoryRegistry itemCategoryRegistry;
    
    BukkitRegistries() {
        this.blockRegistry = new BukkitBlockRegistry();
        this.biomeRegistry = new BukkitBiomeRegistry();
        this.itemRegistry = new BukkitItemRegistry();
        this.blockCategoryRegistry = new BukkitBlockCategoryRegistry();
        this.itemCategoryRegistry = new BukkitItemCategoryRegistry();
    }
    
    @Override
    public BlockRegistry getBlockRegistry() {
        return this.blockRegistry;
    }
    
    @Override
    public BiomeRegistry getBiomeRegistry() {
        return this.biomeRegistry;
    }
    
    @Override
    public ItemRegistry getItemRegistry() {
        return this.itemRegistry;
    }
    
    @Override
    public BlockCategoryRegistry getBlockCategoryRegistry() {
        return this.blockCategoryRegistry;
    }
    
    @Override
    public ItemCategoryRegistry getItemCategoryRegistry() {
        return this.itemCategoryRegistry;
    }
    
    public static BukkitRegistries getInstance() {
        return BukkitRegistries.INSTANCE;
    }
    
    static {
        INSTANCE = new BukkitRegistries();
    }
}
