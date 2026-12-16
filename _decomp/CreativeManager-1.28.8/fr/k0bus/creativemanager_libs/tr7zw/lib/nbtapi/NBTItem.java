// 
// Decompiled by Procyon v0.6.0
// 

package fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi;

import java.util.Iterator;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.iface.ReadWriteNBT;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.iface.ReadableNBT;
import java.util.function.BiConsumer;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Map;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.utils.nmsmappings.ReflectionMethod;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import fr.k0bus.creativemanager_libs.tr7zw.lib.nbtapi.iface.ReadWriteItemNBT;

public class NBTItem extends NBTCompound implements ReadWriteItemNBT
{
    private ItemStack bukkitItem;
    private boolean directApply;
    private ItemStack originalSrcStack;
    
    public NBTItem(final ItemStack item) {
        this(item, false);
    }
    
    public NBTItem(final ItemStack item, final boolean directApply) {
        super(null, null);
        this.originalSrcStack = null;
        if (item == null || item.getType() == Material.AIR || item.getAmount() <= 0) {
            throw new NullPointerException("ItemStack can't be null/air/amount of 0! This is not a NBTAPI bug!");
        }
        this.directApply = directApply;
        this.bukkitItem = item.clone();
        if (directApply) {
            this.originalSrcStack = item;
        }
    }
    
    @Override
    public Object getCompound() {
        return NBTReflectionUtil.getItemRootNBTTagCompound(ReflectionMethod.ITEMSTACK_NMSCOPY.run(null, this.bukkitItem));
    }
    
    @Override
    protected void setCompound(final Object compound) {
        final Object stack = ReflectionMethod.ITEMSTACK_NMSCOPY.run(null, this.bukkitItem);
        ReflectionMethod.ITEMSTACK_SET_TAG.run(stack, compound);
        this.bukkitItem = (ItemStack)ReflectionMethod.ITEMSTACK_BUKKITMIRROR.run(null, stack);
    }
    
    public void applyNBT(final ItemStack item) {
        if (item == null || item.getType() == Material.AIR) {
            throw new NullPointerException("ItemStack can't be null/Air! This is not a NBTAPI bug!");
        }
        final NBTItem nbti = new NBTItem(new ItemStack(item.getType()));
        nbti.mergeCompound(this);
        item.setItemMeta(nbti.getItem().getItemMeta());
    }
    
    public void mergeNBT(final ItemStack item) {
        final NBTItem nbti = new NBTItem(item);
        nbti.mergeCompound(this);
        item.setItemMeta(nbti.getItem().getItemMeta());
    }
    
    public void mergeCustomNBT(final ItemStack item) {
        if (item == null || item.getType() == Material.AIR) {
            throw new NullPointerException("ItemStack can't be null/Air!");
        }
        final ItemMeta meta = item.getItemMeta();
        NBTReflectionUtil.getUnhandledNBTTags(meta).putAll(NBTReflectionUtil.getUnhandledNBTTags(this.bukkitItem.getItemMeta()));
        item.setItemMeta(meta);
    }
    
    @Override
    public boolean hasCustomNbtData() {
        final ItemMeta meta = this.bukkitItem.getItemMeta();
        return !NBTReflectionUtil.getUnhandledNBTTags(meta).isEmpty();
    }
    
    @Override
    public void clearCustomNBT() {
        final ItemMeta meta = this.bukkitItem.getItemMeta();
        NBTReflectionUtil.getUnhandledNBTTags(meta).clear();
        this.bukkitItem.setItemMeta(meta);
    }
    
    public ItemStack getItem() {
        return this.bukkitItem;
    }
    
    protected void setItem(final ItemStack item) {
        this.bukkitItem = item;
    }
    
    public boolean hasNBTData() {
        return this.getCompound() != null;
    }
    
    @Override
    public void modifyMeta(final BiConsumer<ReadableNBT, ItemMeta> handler) {
        final ItemMeta meta = this.bukkitItem.getItemMeta();
        handler.accept(this, meta);
        this.bukkitItem.setItemMeta(meta);
        if (this.directApply) {
            this.applyNBT(this.originalSrcStack);
        }
    }
    
    @Override
    public <T extends ItemMeta> void modifyMeta(final Class<T> type, final BiConsumer<ReadableNBT, T> handler) {
        final T meta = (T)this.bukkitItem.getItemMeta();
        handler.accept(this, meta);
        this.bukkitItem.setItemMeta((ItemMeta)meta);
        if (this.directApply) {
            this.applyNBT(this.originalSrcStack);
        }
    }
    
    public static NBTContainer convertItemtoNBT(final ItemStack item) {
        return NBTReflectionUtil.convertNMSItemtoNBTCompound(ReflectionMethod.ITEMSTACK_NMSCOPY.run(null, item));
    }
    
    public static ItemStack convertNBTtoItem(final NBTCompound comp) {
        return (ItemStack)ReflectionMethod.ITEMSTACK_BUKKITMIRROR.run(null, NBTReflectionUtil.convertNBTCompoundtoNMSItem(comp));
    }
    
    public static NBTContainer convertItemArraytoNBT(final ItemStack[] items) {
        final NBTContainer container = new NBTContainer();
        container.setInteger("size", items.length);
        final NBTCompoundList list = container.getCompoundList("items");
        for (int i = 0; i < items.length; ++i) {
            final ItemStack item = items[i];
            if (item != null) {
                if (item.getType() != Material.AIR) {
                    final NBTListCompound entry = list.addCompound();
                    entry.setInteger("Slot", i);
                    entry.mergeCompound(convertItemtoNBT(item));
                }
            }
        }
        return container;
    }
    
    public static ItemStack[] convertNBTtoItemArray(final NBTCompound comp) {
        if (!comp.hasTag("size")) {
            return null;
        }
        final ItemStack[] rebuild = new ItemStack[(int)comp.getInteger("size")];
        for (int i = 0; i < rebuild.length; ++i) {
            rebuild[i] = new ItemStack(Material.AIR);
        }
        if (!comp.hasTag("items")) {
            return rebuild;
        }
        final NBTCompoundList list = comp.getCompoundList("items");
        for (final ReadWriteNBT lcomp : list) {
            if (lcomp instanceof NBTCompound) {
                final int slot = lcomp.getInteger("Slot");
                rebuild[slot] = convertNBTtoItem((NBTCompound)lcomp);
            }
        }
        return rebuild;
    }
    
    @Override
    protected void saveCompound() {
        if (this.directApply) {
            this.applyNBT(this.originalSrcStack);
        }
    }
}
