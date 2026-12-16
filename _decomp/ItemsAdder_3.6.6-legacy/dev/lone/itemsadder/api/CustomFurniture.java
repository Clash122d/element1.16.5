// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import java.util.HashSet;
import ia.m.ra;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.PotionMeta;
import java.util.NoSuchElementException;
import org.bukkit.Color;
import org.bukkit.Location;
import java.util.Optional;
import org.bukkit.block.Block;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.ArmorStand;
import org.bukkit.inventory.ItemStack;
import ia.m.eL;
import ia.m.G;
import ia.m.bA;
import org.bukkit.entity.Entity;
import java.util.Set;

public class CustomFurniture extends CustomStack
{
    private static final Set<String> EMPTY_SET;
    Entity entity;
    private bA behaviour;
    
    public static Set<String> getNamespacedIdsInRegistry() {
        final Set<String> m = G.k().m("furniture");
        if (m == null) {
            return CustomFurniture.EMPTY_SET;
        }
        return m;
    }
    
    CustomFurniture(final eL el, final Entity entity) {
        super(el);
        this.initItemStack(this.entity = entity);
    }
    
    CustomFurniture(final eL el, final ItemStack itemStack, final Entity entity, final bA behaviour) {
        super(el, itemStack);
        this.entity = entity;
        this.behaviour = behaviour;
        this.initItemStack(entity);
    }
    
    private void initItemStack(final Entity entity) {
        ItemStack itemStack;
        if (entity instanceof ArmorStand) {
            itemStack = ((ArmorStand)entity).getHelmet();
        }
        else {
            if (!(entity instanceof ItemFrame)) {
                throw new RuntimeException("This furniture entity somehow is not an armorstand or itemframe.");
            }
            itemStack = ((ItemFrame)entity).getItem();
        }
        this.itemStack = itemStack;
    }
    
    @Nullable
    public static CustomFurniture byAlreadySpawned(final Entity entity) {
        ItemStack itemStack = null;
        if (entity instanceof ArmorStand) {
            itemStack = ((ArmorStand)entity).getHelmet();
        }
        else if (entity instanceof ItemFrame) {
            itemStack = ((ItemFrame)entity).getItem().clone();
        }
        if (!eL.isCustomItem(itemStack)) {
            return null;
        }
        final eL c = G.k().c(itemStack);
        if (c == null) {
            return null;
        }
        if (c.uu.aK("furniture") == null) {
            return null;
        }
        return new CustomFurniture(c, entity);
    }
    
    @Nullable
    public static CustomFurniture byAlreadySpawned(final Block block) {
        final Optional first = block.getLocation().getWorld().getNearbyEntities(block.getLocation(), 0.1, 0.1, 0.1).stream().findFirst();
        if (first.isPresent()) {
            return byAlreadySpawned((Entity)first.get());
        }
        return null;
    }
    
    @Nullable
    public static CustomFurniture spawnPreciseNonSolid(final String s, final Location location) {
        final eL n = G.k().n(s);
        if (n == null) {
            return null;
        }
        if (!n.uu.aJ("furniture")) {
            return null;
        }
        final ItemStack gd = n.gD();
        final bA ba = (bA)n.uu.aK("furniture");
        return new CustomFurniture(n, gd, ba.a(gd, location), ba);
    }
    
    @Nullable
    public static CustomFurniture spawn(final String s, final Block block) {
        final eL n = G.k().n(s);
        if (n == null) {
            return null;
        }
        if (!n.uu.aJ("furniture")) {
            return null;
        }
        final ItemStack gd = n.gD();
        final bA ba = (bA)n.uu.aK("furniture");
        return new CustomFurniture(n, gd, ba.a(gd, block), ba);
    }
    
    public void remove(final boolean b) {
        if (this.entity != null) {
            remove(this.entity, b);
        }
    }
    
    public static void remove(final Entity entity, final boolean b) {
        G.k().bi.a(entity, b);
    }
    
    public void teleport(final Entity entity) {
        this.teleport(entity.getLocation());
    }
    
    public void teleport(final Location location) {
        if (this.entity != null) {
            if (this.behaviour.ej()) {
                this.behaviour.n(this.entity);
            }
            this.entity.teleport(location);
        }
    }
    
    public void replaceFurniture(final String s) {
        this.replaceFurniture(s, null);
    }
    
    public void replaceFurniture(final String s, final Color color) {
        final eL n = G.k().n(s);
        if (n == null) {
            throw new NoSuchElementException("No custom item with that namespacedId: " + s);
        }
        if (!n.uu.aJ("furniture")) {
            throw new NoSuchElementException("Custom item has no furniture behaviour with that namespacedId: " + s);
        }
        if (bA.a(n, this.internalItem, this.entity)) {
            this.replace(this.itemStack, n);
            this.itemStack = n.gD();
            this.itemStack = bA.g(this.itemStack);
            if (color != null) {
                this.setColor(color);
            }
            else if (this.entity instanceof ArmorStand) {
                ((ArmorStand)this.entity).setHelmet(this.itemStack);
            }
            else if (this.entity instanceof ItemFrame) {
                ((ItemFrame)this.entity).setItem(this.itemStack, false);
            }
        }
    }
    
    public void setColor(final Color color) {
        final ItemMeta itemMeta = this.itemStack.getItemMeta();
        if (itemMeta instanceof PotionMeta) {
            ((PotionMeta)itemMeta).setColor(color);
            this.itemStack.setItemMeta(itemMeta);
        }
        else if (itemMeta instanceof LeatherArmorMeta) {
            ((LeatherArmorMeta)itemMeta).setColor(color);
            this.itemStack.setItemMeta(itemMeta);
        }
        if (this.entity instanceof ArmorStand) {
            ((ArmorStand)this.entity).setHelmet(this.itemStack);
        }
        else if (this.entity instanceof ItemFrame) {
            ((ItemFrame)this.entity).setItem(this.itemStack, false);
        }
    }
    
    public int getOriginalLightLevel() {
        return this.behaviour.ei();
    }
    
    public void setCurrentLightLevel(final int n) {
        ra.br(this.entity.getLocation().getBlock());
        ra.d(this.entity.getLocation().getBlock(), n);
    }
    
    @Deprecated
    @Nullable
    public Entity getArmorstand() {
        return this.entity;
    }
    
    @Nullable
    public Entity getEntity() {
        return this.entity;
    }
    
    static {
        EMPTY_SET = new HashSet<String>();
    }
}
