// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import ia.m.ra;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;
import ia.m.eL;
import ia.m.G;
import ia.m.eZ;
import org.bukkit.Location;
import org.bukkit.block.Block;

public class CustomCrop
{
    private Block block;
    private CustomStack seed_customStack;
    
    private CustomCrop(final Block block, final CustomStack seed_customStack) {
        this.block = block;
        this.seed_customStack = seed_customStack;
    }
    
    @Nullable
    public static CustomCrop place(final String s, final Location location) {
        final eZ ez = (eZ)G.k().n(s);
        if (ez == null) {
            return null;
        }
        final CustomCrop customCrop = new CustomCrop(location.getBlock(), new CustomStack(ez));
        G.k().b(customCrop.block).b(customCrop.block, s);
        ez.aB(location.getBlock());
        return customCrop;
    }
    
    @Nullable
    public static CustomCrop byAlreadyPlaced(final Block block) {
        if (!eZ.aC(block)) {
            return null;
        }
        final eZ value = get(block);
        if (value == null) {
            return null;
        }
        return new CustomCrop(block, new CustomStack(value));
    }
    
    public static boolean isSeed(final ItemStack itemStack) {
        return G.k().f(itemStack);
    }
    
    @Nullable
    public static List<ItemStack> getLoot(final Block block, @Nullable final ItemStack itemStack) {
        final eZ value = get(block);
        if (value == null) {
            return null;
        }
        return value.S(itemStack);
    }
    
    @Nullable
    public static List<ItemStack> getLoot(final Block block) {
        return getLoot(block, null);
    }
    
    public CustomStack getSeed() {
        return this.seed_customStack;
    }
    
    @Nullable
    public List<ItemStack> getLoot(@Nullable final ItemStack itemStack) {
        if (this.block == null) {
            return null;
        }
        return getLoot(this.block, itemStack);
    }
    
    @Nullable
    public List<ItemStack> getLoot() {
        return getLoot(this.block, null);
    }
    
    public int getAge() {
        return ra.getAge(this.block);
    }
    
    public void setAge(final int n) {
        ra.setAge(this.block, n);
    }
    
    public boolean isFullyGrown() {
        return ra.bv(this.block);
    }
    
    public int getMaxAge() {
        return ra.bw(this.block);
    }
    
    public void setFullyGrown() {
        this.setAge(this.getMaxAge());
    }
    
    public void incrementAge() {
        this.setAge(this.getAge() + 1);
    }
    
    @Nullable
    private static eZ get(final Block block) {
        final String y = G.k().b(block).Y(block);
        if (y == null) {
            return null;
        }
        return (eZ)G.k().n(y);
    }
}
