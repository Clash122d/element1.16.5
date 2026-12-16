// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import org.bukkit.NamespacedKey;
import java.util.LinkedHashMap;
import java.util.Map;
import ia.m.kz;
import org.bukkit.block.Biome;
import ia.m.bJ;
import ia.m.rJ;
import ia.m.mW;
import org.bukkit.SoundCategory;
import org.bukkit.Sound;
import org.bukkit.entity.Player;
import ia.m.fk;
import org.bukkit.block.data.BlockData;
import ia.m.rm;
import ia.m.eT;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.jetbrains.annotations.Nullable;
import ia.m.eZ;
import java.util.Iterator;
import java.util.Collection;
import ia.m.fy;
import java.util.ArrayList;
import java.util.List;
import ia.m.eJ;
import org.bukkit.block.Block;
import org.bukkit.block.BlockFace;
import java.util.HashMap;
import org.bukkit.Material;
import ia.m.di;
import org.bukkit.Location;
import ia.m.eL;
import org.bukkit.inventory.ItemStack;
import ia.m.G;

public class ItemsAdder
{
    @Deprecated
    public static boolean areItemsLoaded() {
        return G.k() != null && G.k().ak;
    }
    
    @Deprecated
    public static boolean isCustomItem(final ItemStack itemStack) {
        return eL.isCustomItem(itemStack);
    }
    
    @Deprecated
    public static boolean isCustomItem(final String s) {
        return G.k().o(s);
    }
    
    @Deprecated
    public static ItemStack getCustomItem(final String s) {
        return G.k().z(s);
    }
    
    @Deprecated
    public static void placeCustomBlock(final Location location, final ItemStack itemStack) {
        G.k().r(eL.r(itemStack)).x(location);
    }
    
    @Deprecated
    public static void removeCustomBlock(final Location location) {
        final di a = G.k().a(location);
        if (!a.isCustomBlock(location.getBlock())) {
            return;
        }
        a.ae(location.getBlock());
    }
    
    @Deprecated
    public static ItemStack getCustomBlockByFaces(final Material material, final HashMap<BlockFace, Boolean> hashMap) {
        return G.k().a(material, hashMap);
    }
    
    @Deprecated
    public static boolean isCustomBlock(final Block block) {
        return eJ.aA(block) && G.k().b(block).isCustomBlock(block);
    }
    
    @Deprecated
    public static List<ItemStack> getCustomBlockLoot(final Block block, final boolean b) {
        return getCustomBlockLoot(block, new ItemStack(Material.DIAMOND_PICKAXE), b);
    }
    
    @Deprecated
    public static List<ItemStack> getCustomBlockLoot(final Block block) {
        return getCustomBlockLoot(block, new ItemStack(Material.DIAMOND_PICKAXE), true);
    }
    
    @Deprecated
    public static List<ItemStack> getCustomBlockLoot(final Block block, final ItemStack itemStack, final boolean b) {
        final ArrayList list = new ArrayList();
        final di b2 = G.k().b(block);
        if (!b2.isCustomBlock(block)) {
            return list;
        }
        final eJ r = G.k().r(b2.W(block));
        if (r == null) {
            return list;
        }
        if (!r.n(itemStack)) {
            return list;
        }
        final List<fy> e = G.k().aY.e(block, r);
        if (e != null) {
            for (final fy fy : e) {
                if (fy.eW().getNamespacedID().equals(r.getNamespacedID()) && !fy.a(itemStack, block.getType())) {
                    list.addAll(fy.U(itemStack));
                }
            }
        }
        if (b && !r.el()) {
            list.add(r.gD());
        }
        return list;
    }
    
    @Deprecated
    public static void placeCustomCrop(final Location location, final ItemStack itemStack) {
        final String r = eL.r(itemStack);
        G.k().b(location.getBlock()).b(location.getBlock(), r);
        ((eZ)G.k().n(r)).aB(location.getBlock());
    }
    
    @Deprecated
    public static boolean isCustomCrop(final Block block) {
        return eZ.aC(block) && G.k().b(block).Y(block) != null;
    }
    
    @Deprecated
    public static String getCustomSeedNameFromCrop(final Block block) {
        return G.k().b(block).Y(block);
    }
    
    @Deprecated
    @Nullable
    public static ItemStack getCustomBlock(final Block block) {
        if (!eJ.aA(block)) {
            return new ItemStack(block.getType());
        }
        final eJ r = G.k().r(G.k().b(block).W(block));
        if (r == null) {
            return null;
        }
        return r.gD();
    }
    
    @Deprecated
    public static boolean matchCustomItemName(final ItemStack itemStack, final String s) {
        return eL.a(itemStack, getCustomItem(s));
    }
    
    @Deprecated
    public static boolean isFurniture(final Entity entity) {
        if (entity == null) {
            return false;
        }
        if (!(entity instanceof ArmorStand)) {
            return false;
        }
        final ItemStack clone = ((ArmorStand)entity).getHelmet().clone();
        return clone != null && eL.isCustomItem(clone) && G.k().c(clone).uu.aJ("furniture");
    }
    
    @Deprecated
    public static String getCustomItemName(final ItemStack itemStack) {
        return eL.r(itemStack);
    }
    
    @Deprecated
    public static int getCustomItemUsages(final ItemStack itemStack) {
        return eL.x(itemStack);
    }
    
    @Deprecated
    public static ItemStack setCustomItemDurability(final ItemStack itemStack, final int n) {
        if (!eT.I(itemStack)) {
            rm.l(itemStack, n);
            return itemStack;
        }
        eT.e(itemStack, n);
        eT.R(itemStack);
        eT.O(itemStack);
        return itemStack;
    }
    
    @Deprecated
    public static ItemStack setCustomItemMaxDurability(final ItemStack itemStack, final int n) {
        if (!eT.I(itemStack)) {
            rm.l(itemStack, n);
            return itemStack;
        }
        eT.d(itemStack, n);
        eT.R(itemStack);
        eT.O(itemStack);
        return itemStack;
    }
    
    @Deprecated
    public static int getCustomItemDurability(final ItemStack itemStack) {
        if (eT.I(itemStack)) {
            return eT.G(itemStack);
        }
        return rm.ax(itemStack);
    }
    
    @Deprecated
    public static int getCustomItemMaxDurability(final ItemStack itemStack) {
        return eT.F(itemStack);
    }
    
    @Deprecated
    public static List<String> getNamespacedBlocksNamesInConfig(final String s) {
        final ArrayList list = new ArrayList();
        for (final eJ ej : G.k().aF) {
            if (s == null || s.isEmpty() || s.equals("itemsadder") || "itemsadder".contains(s) || ej.getNamespacedID().contains(s)) {
                list.add(ej.getNamespacedID());
            }
        }
        return list;
    }
    
    @Deprecated
    public static List<String> getNamespacedBlocksNamesInConfig() {
        return getNamespacedBlocksNamesInConfig(null);
    }
    
    @Deprecated
    public static BlockData getCustomBlockBlockData(final ItemStack itemStack, final boolean b) {
        final eJ e = G.k().e(itemStack);
        if (e.vw != fk.TILE) {
            return e.uc.hB();
        }
        return null;
    }
    
    public static boolean playTotemAnimation(final Player player, final String s) {
        final ItemStack clone = player.getInventory().getItemInOffHand().clone();
        final eL n = G.k().n(s);
        if (n == null) {
            return false;
        }
        player.getInventory().setItemInOffHand((ItemStack)n);
        rJ.b(Sound.ITEM_TOTEM_USE, player, SoundCategory.PLAYERS, 20L, () -> mW.bj(player2));
        player.getInventory().setItemInOffHand(clone);
        return true;
    }
    
    @Deprecated
    public static void setLiquid(final String key, final Location location) {
        final eL n = G.k().n(G.k().bO.get(key));
        if (n == null) {
            throw new RuntimeException("Unknown liquid bucket: " + key);
        }
        final bJ bj = (bJ)n.uu.aK("liquid_bucket");
        if (bj == null) {
            throw new RuntimeException("Custom item has lo 'liquid_bucket' behaviour: " + key);
        }
        final Block block = location.getBlock();
        final di a = G.k().a(block.getChunk());
        a.c(block, key);
        a.d(block, kz.a(block, Biome.PLAINS).getKey().toString());
        kz.kp().d(block, bj.er().getNamespace(), bj.er().getId());
        block.setType(Material.WATER);
    }
    
    @Deprecated
    @Nullable
    public static String getLiquidName(final Location location) {
        final Block block = location.getBlock();
        final di a = G.k().a(block.getChunk());
        if (a.isCustomBlock(block)) {
            return a.Z(block);
        }
        return null;
    }
    
    public static boolean hasKeepOnDeath(final ItemStack itemStack) {
        final eL c = G.k().c(itemStack);
        return c != null && c.uu.aJ("keep_on_death");
    }
    
    public static boolean hasKeepOnDeath(final String key) {
        final eL n = G.k().n(G.k().bO.get(key));
        return n != null && n.uu.aJ("keep_on_death");
    }
    
    public static void applyResourcepack(final Player player) {
        G.k().ba.QO.bA(player);
    }
    
    public static List<CustomStack> getAllItems() {
        if (!areItemsLoaded()) {
            return null;
        }
        final ArrayList list = new ArrayList();
        final LinkedHashMap<String, eL> aq = G.k().aq;
        if (aq == null) {
            return new ArrayList<CustomStack>();
        }
        final Iterator<Map.Entry<String, eL>> iterator = aq.entrySet().iterator();
        while (iterator.hasNext()) {
            list.add(CustomStack.getInstance(((Map.Entry<K, eL>)iterator.next()).getValue().getNamespacedID()));
        }
        return list;
    }
    
    public static List<CustomStack> getAllItems(final String key) {
        if (!areItemsLoaded()) {
            return null;
        }
        final ArrayList list = new ArrayList();
        final HashMap hashMap = G.k().az.get(key);
        if (hashMap == null) {
            return new ArrayList<CustomStack>();
        }
        final Iterator iterator = hashMap.entrySet().iterator();
        while (iterator.hasNext()) {
            list.add(CustomStack.getInstance(((Map.Entry<K, eL>)iterator.next()).getValue().getNamespacedID()));
        }
        return list;
    }
    
    public static List<CustomStack> getAllItems(final Material key) {
        if (!areItemsLoaded()) {
            return null;
        }
        final ArrayList list = new ArrayList();
        final List list2 = G.k().aA.get(key);
        if (list2 == null) {
            return new ArrayList<CustomStack>();
        }
        final Iterator iterator = list2.iterator();
        while (iterator.hasNext()) {
            list.add(CustomStack.getInstance(((eL)iterator.next()).getNamespacedID()));
        }
        return list;
    }
    
    public static boolean isCustomRecipe(final NamespacedKey namespacedKey) {
        return G.k().bC.bp(namespacedKey.toString());
    }
    
    public static boolean isCustomRecipe(final String s) {
        return G.k().bC.bp(s);
    }
    
    @Nullable
    public static String getPackUrl(final boolean b) {
        try {
            return G.k().ba.QO.af(b);
        }
        catch (final Throwable t) {
            return null;
        }
    }
}
