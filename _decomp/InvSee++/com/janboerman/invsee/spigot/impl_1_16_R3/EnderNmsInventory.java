// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_16_R3;

import com.mojang.datafixers.types.Type;
import java.util.function.Supplier;
import com.mojang.datafixers.types.constant.EmptyPart;
import java.util.Set;
import net.minecraft.server.v1_16_R3.Container;
import net.minecraft.server.v1_16_R3.PlayerInventory;
import net.minecraft.server.v1_16_R3.ChatMessage;
import org.bukkit.craftbukkit.v1_16_R3.util.CraftChatMessage;
import com.janboerman.invsee.spigot.api.target.Target;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftHumanEntity;
import net.minecraft.server.v1_16_R3.EntityHuman;
import org.bukkit.entity.Player;
import net.minecraft.server.v1_16_R3.ContainerUtil;
import java.util.Iterator;
import com.janboerman.invsee.utils.UUIDHelper;
import java.util.ArrayList;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.entity.HumanEntity;
import java.util.List;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.api.CreationOptions;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.NonNullList;
import java.util.UUID;
import net.minecraft.server.v1_16_R3.TileEntityTypes;
import com.janboerman.invsee.spigot.internal.inventory.ShallowCopy;
import net.minecraft.server.v1_16_R3.TileEntityContainer;

class EnderNmsInventory extends TileEntityContainer implements ShallowCopy<EnderNmsInventory>
{
    private static final TileEntityTypes TileEntityTypeFakeEnderChest;
    protected final UUID spectatedPlayerUuid;
    protected final String spectatedPlayerName;
    protected NonNullList<ItemStack> storageContents;
    private EnderBukkitInventory bukkit;
    protected CreationOptions<EnderChestSlot> creationOptions;
    private int maxStack;
    private final List<HumanEntity> transaction;
    protected InventoryHolder owner;
    
    private EnderNmsInventory() {
        super(EnderNmsInventory.TileEntityTypeFakeEnderChest);
        this.maxStack = 64;
        this.transaction = new ArrayList<HumanEntity>();
        this.spectatedPlayerUuid = null;
        this.spectatedPlayerName = null;
        this.storageContents = null;
    }
    
    EnderNmsInventory(final UUID spectatedPlayerUuid, final String spectatedPlayerName, final NonNullList<ItemStack> storageContents, final CreationOptions<EnderChestSlot> creationOptions) {
        super(EnderNmsInventory.TileEntityTypeFakeEnderChest);
        this.maxStack = 64;
        this.transaction = new ArrayList<HumanEntity>();
        this.spectatedPlayerUuid = UUIDHelper.copy(spectatedPlayerUuid);
        this.spectatedPlayerName = spectatedPlayerName;
        this.storageContents = storageContents;
        this.creationOptions = creationOptions;
    }
    
    public EnderBukkitInventory bukkit() {
        return (this.bukkit == null) ? (this.bukkit = new EnderBukkitInventory(this)) : this.bukkit;
    }
    
    public int defaultMaxStack() {
        return 64;
    }
    
    public void shallowCopyFrom(final EnderNmsInventory from) {
        this.storageContents = from.storageContents;
        this.update();
    }
    
    public int getSize() {
        return this.storageContents.size();
    }
    
    public boolean isEmpty() {
        for (final ItemStack stack : this.storageContents) {
            if (!stack.isEmpty()) {
                return false;
            }
        }
        return true;
    }
    
    public ItemStack getItem(final int slot) {
        if (slot < 0 || slot >= this.getSize()) {
            return InvseeImpl.EMPTY_STACK;
        }
        return (ItemStack)this.storageContents.get(slot);
    }
    
    public ItemStack splitStack(final int slot, final int subtractAmount) {
        if (slot < 0 || slot >= this.getSize()) {
            return InvseeImpl.EMPTY_STACK;
        }
        final ItemStack stack = ContainerUtil.a((List)this.storageContents, slot, subtractAmount);
        if (!stack.isEmpty()) {
            this.update();
        }
        return stack;
    }
    
    public ItemStack splitWithoutUpdate(final int slot) {
        if (slot < 0 || slot >= this.getSize()) {
            return InvseeImpl.EMPTY_STACK;
        }
        final ItemStack stack = (ItemStack)this.storageContents.get(slot);
        if (stack.isEmpty()) {
            return InvseeImpl.EMPTY_STACK;
        }
        this.storageContents.set(slot, (Object)InvseeImpl.EMPTY_STACK);
        return stack;
    }
    
    public void setItem(final int slot, final ItemStack itemStack) {
        if (slot < 0 || slot >= this.getSize()) {
            return;
        }
        this.storageContents.set(slot, (Object)itemStack);
        if (!itemStack.isEmpty() && itemStack.getCount() > this.getMaxStackSize()) {
            itemStack.setCount(this.getMaxStackSize());
        }
        this.update();
    }
    
    public int getMaxStackSize() {
        return this.maxStack;
    }
    
    public void update() {
        for (final HumanEntity viewer : this.getViewers()) {
            if (viewer instanceof Player) {
                ((Player)viewer).updateInventory();
            }
        }
    }
    
    public boolean a(final EntityHuman entityHuman) {
        return true;
    }
    
    public List<ItemStack> getContents() {
        return (List<ItemStack>)this.storageContents;
    }
    
    public void onOpen(final CraftHumanEntity who) {
        this.transaction.add((HumanEntity)who);
    }
    
    public void onClose(final CraftHumanEntity who) {
        this.transaction.remove(who);
    }
    
    public List<HumanEntity> getViewers() {
        return this.transaction;
    }
    
    public InventoryHolder getOwner() {
        return this.owner;
    }
    
    public void setMaxStackSize(final int maxStack) {
        this.maxStack = maxStack;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public void clear() {
        this.storageContents.clear();
    }
    
    public IChatBaseComponent getScoreboardDisplayName() {
        return CraftChatMessage.fromStringOrNull(this.creationOptions.getTitle().titleFor(Target.byGameProfile(this.spectatedPlayerUuid, this.spectatedPlayerName)));
    }
    
    protected IChatBaseComponent getContainerName() {
        return (IChatBaseComponent)new ChatMessage("minecraft:generic_9x" + this.storageContents.size() / 9);
    }
    
    protected Container createContainer(final int containerId, final PlayerInventory playerInventory) {
        return new EnderNmsContainer(containerId, this, playerInventory, playerInventory.player, this.creationOptions);
    }
    
    public boolean e(final EntityHuman entityhuman) {
        return true;
    }
    
    public boolean func_191420_l() {
        return this.isEmpty();
    }
    
    public ItemStack func_70301_a(final int idx) {
        return this.getItem(idx);
    }
    
    public int func_70302_i_() {
        return this.getSize();
    }
    
    public ItemStack func_70298_a(final int slot, final int subtractAmount) {
        return this.splitStack(slot, subtractAmount);
    }
    
    public ItemStack func_70304_b(final int slot) {
        return this.splitWithoutUpdate(slot);
    }
    
    public void func_70299_a(final int slot, final ItemStack itemStack) {
        this.setItem(slot, itemStack);
    }
    
    public int func_70297_j_() {
        return this.getMaxStackSize();
    }
    
    public void func_70296_d() {
        this.update();
    }
    
    public boolean func_70300_a(final EntityHuman playerEntity) {
        return this.a(playerEntity);
    }
    
    static {
        TileEntityTypeFakeEnderChest = new TileEntityTypes((Supplier)EnderNmsInventory::new, (Set)Set.of(), (Type)new EmptyPart());
    }
}
