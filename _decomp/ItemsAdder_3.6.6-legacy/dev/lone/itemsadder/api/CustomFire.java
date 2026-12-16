// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import org.jetbrains.annotations.NotNull;
import ia.m.ra;
import org.bukkit.Material;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;
import ia.m.G;
import ia.m.eL;
import org.bukkit.block.Block;
import ia.m.eU;

public class CustomFire extends CustomStack
{
    private final eU internalFire;
    private Block bukkitBlock;
    
    CustomFire(final eU internalFire, final Block bukkitBlock) {
        super(internalFire);
        this.internalFire = internalFire;
        this.bukkitBlock = bukkitBlock;
    }
    
    CustomFire(final eU internalFire) {
        super(internalFire);
        this.internalFire = internalFire;
    }
    
    @Nullable
    private static CustomFire getOriginal(final String s) {
        if (!G.k().o(s)) {
            return null;
        }
        return new CustomFire((eU)G.k().n(s));
    }
    
    @Nullable
    public static CustomFire getInstance(final String s) {
        final CustomFire original = getOriginal(s);
        if (original != null) {
            original.itemStack = original.internalItem.gD();
        }
        return original;
    }
    
    @Nullable
    public static CustomFire byItemStack(final ItemStack itemStack) {
        return (CustomFire)CustomStack.byItemStack(itemStack);
    }
    
    @Nullable
    public static CustomFire place(final String s, final Location location) {
        final eU eu = (eU)G.k().n(s);
        if (eu == null) {
            return null;
        }
        eu.x(location);
        return new CustomFire(eu, location.getBlock());
    }
    
    @Nullable
    public static CustomFire byAlreadyPlaced(final Block block) {
        if (block.getType() != Material.FIRE) {
            return null;
        }
        final eU eu = (eU)G.k().n(G.k().b(block).W(block));
        if (eu == null) {
            return null;
        }
        return new CustomFire(eu, block);
    }
    
    public static boolean remove(final Location location) {
        location.getBlock().setType(Material.AIR, false);
        G.k().a(location).ae(location.getBlock());
        ra.br(location.getBlock());
        return true;
    }
    
    public static int getAge(@NotNull final Block block) {
        if (block.getType() != Material.FIRE) {
            throw new ClassCastException("This block is not a fire block: " + block.getLocation());
        }
        return eU.getAge(block);
    }
    
    public static void setAge(@NotNull final Block block, final int n) {
        if (block.getType() != Material.FIRE) {
            throw new ClassCastException("This block is not a fire block: " + block.getLocation());
        }
        eU.setAge(block, n);
    }
    
    @Nullable
    public Location getLocation() {
        if (this.bukkitBlock == null) {
            return null;
        }
        return this.bukkitBlock.getLocation();
    }
    
    public boolean isPlaced() {
        return this.bukkitBlock != null;
    }
    
    public CustomFire place(final Location location) {
        this.bukkitBlock = location.getBlock();
        this.internalFire.x(location);
        return this;
    }
    
    public boolean remove() {
        if (remove(this.bukkitBlock.getLocation())) {
            this.bukkitBlock = null;
            return true;
        }
        return false;
    }
    
    public int getAge() {
        return eU.getAge(this.bukkitBlock);
    }
    
    public void setAge(final int n) {
        eU.setAge(this.bukkitBlock, n);
    }
}
