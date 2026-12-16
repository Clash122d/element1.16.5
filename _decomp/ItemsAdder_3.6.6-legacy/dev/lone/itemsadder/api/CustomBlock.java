// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import java.util.Iterator;
import java.util.Collection;
import ia.m.fy;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.block.data.BlockData;
import ia.m.di;
import ia.m.ra;
import org.bukkit.Material;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;
import ia.m.G;
import java.util.Set;
import ia.m.eL;
import org.bukkit.block.Block;
import ia.m.eJ;

public class CustomBlock extends CustomStack
{
    private final eJ internalBlock;
    private Block bukkitBlock;
    
    CustomBlock(final eJ internalBlock, final Block bukkitBlock) {
        super(internalBlock);
        this.internalBlock = internalBlock;
        this.bukkitBlock = bukkitBlock;
    }
    
    CustomBlock(final eJ internalBlock) {
        super(internalBlock);
        this.internalBlock = internalBlock;
    }
    
    public static Set<String> getNamespacedIdsInRegistry() {
        return G.k().aG.keySet();
    }
    
    public static boolean isInRegistry(final String key) {
        return G.k().aG.containsKey(key);
    }
    
    @Nullable
    private static CustomBlock getOriginal(final String s) {
        if (!G.k().o(s)) {
            return null;
        }
        return new CustomBlock(G.k().r(s));
    }
    
    @Nullable
    public static CustomBlock getInstance(final String s) {
        final CustomBlock original = getOriginal(s);
        if (original != null) {
            original.itemStack = original.internalItem.gD();
        }
        return original;
    }
    
    @Nullable
    public static CustomBlock byItemStack(final ItemStack itemStack) {
        final eJ e = G.k().e(itemStack);
        if (e == null) {
            return null;
        }
        return new CustomBlock(e);
    }
    
    @Nullable
    public static CustomBlock place(final String s, final Location location) {
        final eJ r = G.k().r(s);
        if (r == null) {
            return null;
        }
        r.x(location);
        return new CustomBlock(r, location.getBlock());
    }
    
    @Nullable
    public static CustomBlock byAlreadyPlaced(final Block block) {
        if (!eJ.aA(block)) {
            return null;
        }
        final eJ r = G.k().r(G.k().b(block).W(block));
        if (r == null) {
            return null;
        }
        return new CustomBlock(r, block);
    }
    
    public static boolean remove(final Location location) {
        location.getBlock().setType(Material.AIR, false);
        final di a = G.k().a(location);
        if (!a.isCustomBlock(location.getBlock())) {
            return false;
        }
        a.ae(location.getBlock());
        ra.br(location.getBlock());
        return true;
    }
    
    @Deprecated
    @Nullable
    public BlockData generateBlockData() {
        return this.internalBlock.uc.hB();
    }
    
    @Nullable
    public BlockData getBaseBlockData() {
        return this.internalBlock.uc.hB();
    }
    
    @Nullable
    public static BlockData getBaseBlockData(final String s) {
        final eJ r = G.k().r(s);
        if (r == null) {
            return null;
        }
        if (r.uc != null) {
            return r.uc.hB();
        }
        return null;
    }
    
    @Nullable
    public Block getBlock() {
        return this.bukkitBlock;
    }
    
    public boolean isPlaced() {
        return this.bukkitBlock != null;
    }
    
    public CustomBlock place(final Location location) {
        this.bukkitBlock = location.getBlock();
        this.internalBlock.x(location);
        return this;
    }
    
    public boolean remove() {
        if (remove(this.bukkitBlock.getLocation())) {
            this.bukkitBlock = null;
            return true;
        }
        return false;
    }
    
    public boolean playBreakEffect() {
        return playBreakEffect(this.bukkitBlock, this.internalBlock);
    }
    
    public static boolean playBreakEffect(final Block block) {
        return playBreakEffect(block, getInternalBlock(block));
    }
    
    private static boolean playBreakEffect(final Block block, final eJ ej) {
        if (ej != null && ej.uc != null) {
            ej.uc.z(block.getLocation());
            ej.mt.vO.A(block.getLocation());
            return true;
        }
        return false;
    }
    
    public boolean playBreakSound() {
        return playBreakSound(this.bukkitBlock, this.internalBlock);
    }
    
    public static boolean playBreakSound(final Block block) {
        return playBreakSound(block, getInternalBlock(block));
    }
    
    private static boolean playBreakSound(final Block block, final eJ ej) {
        if (ej != null && ej.uc != null) {
            ej.mt.vO.A(block.getLocation());
            return true;
        }
        return false;
    }
    
    public boolean playBreakParticles() {
        return playBreakParticles(this.bukkitBlock, this.internalBlock);
    }
    
    public static boolean playBreakParticles(final Block block) {
        return playBreakParticles(block, getInternalBlock(block));
    }
    
    private static boolean playBreakParticles(final Block block, final eJ ej) {
        if (ej != null && ej.uc != null) {
            ej.uc.z(block.getLocation());
            return true;
        }
        return false;
    }
    
    public boolean playPlaceSound() {
        return playPlaceSound(this.bukkitBlock, this.internalBlock);
    }
    
    public static boolean playPlaceSound(final Block block) {
        return playPlaceSound(block, getInternalBlock(block));
    }
    
    private static boolean playPlaceSound(final Block block, final eJ ej) {
        if (ej != null && ej.uc != null) {
            ej.mt.vP.A(block.getLocation());
            return true;
        }
        return false;
    }
    
    public List<ItemStack> getLoot(final boolean b) {
        return this.getLoot(null, b);
    }
    
    public List<ItemStack> getLoot() {
        return this.getLoot(null, true);
    }
    
    public List<ItemStack> getLoot(@Nullable final ItemStack itemStack, final boolean b) {
        return getLoot(this.bukkitBlock, this.internalBlock, itemStack, b);
    }
    
    public static List<ItemStack> getLoot(final Block block, @Nullable final ItemStack itemStack, final boolean b) {
        final ArrayList list = new ArrayList();
        final di b2 = G.k().b(block);
        if (!b2.isCustomBlock(block)) {
            return list;
        }
        return getLoot(block, G.k().r(b2.W(block)), itemStack, b);
    }
    
    static List<ItemStack> getLoot(final Block block, final eJ ej, @Nullable final ItemStack itemStack, final boolean b) {
        final ArrayList list = new ArrayList();
        if (!ej.n(itemStack)) {
            return list;
        }
        final List<fy> e = G.k().aY.e(block, ej);
        if (e != null) {
            for (final fy fy : e) {
                if (fy.eW().getNamespacedID().equals(ej.getNamespacedID()) && (itemStack == null || !fy.a(itemStack, block.getType()))) {
                    list.addAll(fy.U(itemStack));
                }
            }
        }
        if (b && !ej.el()) {
            list.add(ej.gD());
        }
        return list;
    }
    
    public int getOriginalLightLevel() {
        return this.internalBlock.ei();
    }
    
    public void setCurrentLightLevel(final int n) {
        ra.d(this.bukkitBlock, n);
    }
    
    @Nullable
    private static eJ getInternalBlock(final Block block) {
        final di b = G.k().b(block);
        if (!b.isCustomBlock(block)) {
            return null;
        }
        return G.k().r(b.W(block));
    }
}
