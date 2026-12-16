// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.commons.__libraries__.nbtapi;

import java.util.Iterator;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteNBT;
import ru.elementcraft.commons.__libraries__.javax.annotation.Nullable;
import java.util.function.BiConsumer;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableNBT;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.MinecraftVersion;
import java.util.Set;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ReflectionMethod;
import ru.elementcraft.commons.__libraries__.nbtapi.utils.nmsmappings.ClassWrapper;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;

public class NBTItem extends NBTCompound implements ReadWriteItemNBT
{
    private ItemStack bukkitItem;
    private final boolean directApply;
    private final boolean finalizer;
    private ItemStack originalSrcStack;
    private Object cachedCompound;
    private boolean closed;
    
    @Deprecated
    public NBTItem(final ItemStack item) {
        this(item, false);
    }
    
    protected NBTItem(final ItemStack item, final boolean directApply, final boolean readOnly, final boolean finalizer) {
        super(null, null, readOnly);
        this.originalSrcStack = null;
        this.cachedCompound = null;
        this.closed = false;
        if (item == null || item.getType() == Material.AIR || item.getAmount() <= 0) {
            throw new NullPointerException("ItemStack can't be null/air/amount of 0! This is not a NBTAPI bug!");
        }
        this.finalizer = finalizer;
        if (finalizer) {
            this.bukkitItem = item;
            this.originalSrcStack = item;
            this.directApply = false;
        }
        else if (readOnly) {
            this.bukkitItem = item;
            this.directApply = false;
        }
        else {
            this.directApply = directApply;
            this.bukkitItem = item.clone();
            if (directApply) {
                this.originalSrcStack = item;
            }
        }
    }
    
    @Deprecated
    public NBTItem(final ItemStack item, final boolean directApply) {
        super(null, null);
        this.originalSrcStack = null;
        this.cachedCompound = null;
        this.closed = false;
        if (item == null || item.getType() == Material.AIR || item.getAmount() <= 0) {
            throw new NullPointerException("ItemStack can't be null/air/amount of 0! This is not a NBTAPI bug!");
        }
        this.finalizer = false;
        this.directApply = directApply;
        this.bukkitItem = item.clone();
        if (directApply) {
            this.originalSrcStack = item;
        }
    }
    
    @Override
    public Object getCompound() {
        if (this.closed) {
            throw new NbtApiException("Tried using closed NBT data!");
        }
        if (this.isReadOnly() && (this.cachedCompound != null || ClassWrapper.CRAFT_ITEMSTACK.getClazz().isAssignableFrom(this.bukkitItem.getClass()))) {
            if (this.cachedCompound == null) {
                this.cachedCompound = NBTReflectionUtil.getItemRootNBTTagCompound(NBTReflectionUtil.getCraftItemHandle(this.bukkitItem));
            }
            return this.cachedCompound;
        }
        if (this.finalizer) {
            if (this.cachedCompound == null) {
                this.updateCachedCompound();
            }
            return this.cachedCompound;
        }
        return NBTReflectionUtil.getItemRootNBTTagCompound(ReflectionMethod.ITEMSTACK_NMSCOPY.run(null, this.bukkitItem));
    }
    
    private void updateCachedCompound() {
        if (this.finalizer) {
            this.cachedCompound = NBTReflectionUtil.getItemRootNBTTagCompound(ReflectionMethod.ITEMSTACK_NMSCOPY.run(null, this.bukkitItem));
        }
    }
    
    protected void finalizeChanges() {
        if (!this.finalizer || this.cachedCompound == null) {
            return;
        }
        if (NBTReflectionUtil.getKeys(this).isEmpty()) {
            this.cachedCompound = null;
        }
        if (ClassWrapper.CRAFT_ITEMSTACK.getClazz().isAssignableFrom(this.originalSrcStack.getClass())) {
            final Object nmsStack = NBTReflectionUtil.getCraftItemHandle(this.originalSrcStack);
            NBTReflectionUtil.setItemStackCompound(nmsStack, this.cachedCompound);
            this.bukkitItem = this.originalSrcStack;
        }
        else {
            final Object stack = ReflectionMethod.ITEMSTACK_NMSCOPY.run(null, this.bukkitItem);
            NBTReflectionUtil.setItemStackCompound(stack, this.cachedCompound);
            this.bukkitItem = (ItemStack)ReflectionMethod.ITEMSTACK_BUKKITMIRROR.run(null, stack);
            this.originalSrcStack.setItemMeta(this.bukkitItem.getItemMeta());
        }
    }
    
    @Override
    protected void setClosed() {
        this.closed = true;
    }
    
    @Override
    protected boolean isClosed() {
        return this.closed;
    }
    
    @Override
    protected void setCompound(Object compound) {
        if (this.isReadOnly()) {
            throw new NbtApiException("Tried setting data in read only mode!");
        }
        if (this.closed) {
            throw new NbtApiException("Tried using closed NBT data!");
        }
        if (this.finalizer) {
            this.cachedCompound = compound;
            return;
        }
        if (compound != null && ((Set)ReflectionMethod.COMPOUND_GET_KEYS.run(compound, new Object[0])).isEmpty()) {
            compound = null;
        }
        if (ClassWrapper.CRAFT_ITEMSTACK.getClazz().isAssignableFrom(this.bukkitItem.getClass())) {
            final Object nmsStack = NBTReflectionUtil.getCraftItemHandle(this.bukkitItem);
            NBTReflectionUtil.setItemStackCompound(nmsStack, compound);
        }
        else {
            final Object stack = ReflectionMethod.ITEMSTACK_NMSCOPY.run(null, this.bukkitItem);
            NBTReflectionUtil.setItemStackCompound(stack, compound);
            this.bukkitItem = (ItemStack)ReflectionMethod.ITEMSTACK_BUKKITMIRROR.run(null, stack);
        }
    }
    
    @Deprecated
    public void applyNBT(final ItemStack item) {
        if (item == null || item.getType() == Material.AIR) {
            throw new NullPointerException("ItemStack can't be null/Air! This is not a NBTAPI bug!");
        }
        final NBTItem nbti = new NBTItem(new ItemStack(item.getType()));
        nbti.mergeCompound(this);
        item.setItemMeta(nbti.getItem().getItemMeta());
    }
    
    @Deprecated
    public void mergeNBT(final ItemStack item) {
        final NBTItem nbti = new NBTItem(item);
        nbti.mergeCompound(this);
        item.setItemMeta(nbti.getItem().getItemMeta());
    }
    
    @Deprecated
    public void mergeCustomNBT(final ItemStack item) {
        if (item == null || item.getType() == Material.AIR) {
            throw new NullPointerException("ItemStack can't be null/Air!");
        }
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R4)) {
            NBT.modify(item, nbt -> nbt.mergeCompound(this));
            return;
        }
        final ItemMeta meta = item.getItemMeta();
        NBTReflectionUtil.getUnhandledNBTTags(meta).putAll(NBTReflectionUtil.getUnhandledNBTTags(this.bukkitItem.getItemMeta()));
        item.setItemMeta(meta);
    }
    
    @Deprecated
    @Override
    public boolean hasCustomNbtData() {
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R4)) {
            return this.hasNBTData();
        }
        this.finalizeChanges();
        final ItemMeta meta = this.bukkitItem.getItemMeta();
        return !NBTReflectionUtil.getUnhandledNBTTags(meta).isEmpty();
    }
    
    @Deprecated
    @Override
    public void clearCustomNBT() {
        this.finalizeChanges();
        if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R4)) {
            this.setCompound(null);
            return;
        }
        final ItemMeta meta = this.bukkitItem.getItemMeta();
        NBTReflectionUtil.getUnhandledNBTTags(meta).clear();
        this.bukkitItem.setItemMeta(meta);
        this.updateCachedCompound();
    }
    
    public ItemStack getItem() {
        return this.bukkitItem;
    }
    
    protected void setItem(final ItemStack item) {
        this.bukkitItem = item;
    }
    
    @Override
    public boolean hasNBTData() {
        return this.getCompound() != null;
    }
    
    @Override
    public void modifyMeta(final BiConsumer<ReadableNBT, ItemMeta> handler) {
        this.finalizeChanges();
        final ItemMeta meta = this.bukkitItem.getItemMeta();
        handler.accept(new NBTContainer(this.getResolvedObject()).setReadOnly(true), meta);
        this.bukkitItem.setItemMeta(meta);
        this.updateCachedCompound();
        if (this.directApply) {
            if (MinecraftVersion.isAtLeastVersion(MinecraftVersion.MC1_20_R4)) {
                throw new NbtApiException("Direct apply mode meta changes don't work anymore in 1.20.5+. Please switch to the modern NBT.modify sytnax!");
            }
            this.applyNBT(this.originalSrcStack);
        }
    }
    
    @Override
    public <T extends ItemMeta> void modifyMeta(final Class<T> type, final BiConsumer<ReadableNBT, T> handler) {
        this.finalizeChanges();
        final T meta = (T)this.bukkitItem.getItemMeta();
        handler.accept(new NBTContainer(this.getResolvedObject()).setReadOnly(true), meta);
        this.bukkitItem.setItemMeta((ItemMeta)meta);
        this.updateCachedCompound();
        if (this.directApply) {
            this.applyNBT(this.originalSrcStack);
        }
    }
    
    @Deprecated
    public static NBTContainer convertItemtoNBT(final ItemStack item) {
        return NBTReflectionUtil.convertNMSItemtoNBTCompound(ReflectionMethod.ITEMSTACK_NMSCOPY.run(null, item));
    }
    
    @Nullable
    @Deprecated
    public static ItemStack convertNBTtoItem(final NBTCompound comp) {
        return (ItemStack)ReflectionMethod.ITEMSTACK_BUKKITMIRROR.run(null, NBTReflectionUtil.convertNBTCompoundtoNMSItem(comp));
    }
    
    @Deprecated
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
    
    @Nullable
    @Deprecated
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
