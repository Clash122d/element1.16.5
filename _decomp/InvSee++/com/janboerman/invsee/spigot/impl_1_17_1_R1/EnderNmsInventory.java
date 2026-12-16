// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_17_1_R1;

import com.janboerman.invsee.spigot.api.SpectatorInventory;
import net.minecraft.world.ContainerUtil;
import org.bukkit.entity.HumanEntity;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftHumanEntity;
import java.util.Iterator;
import java.util.List;
import org.bukkit.craftbukkit.v1_17_R1.util.CraftChatMessage;
import com.janboerman.invsee.spigot.api.target.Target;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.world.inventory.Container;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.entity.player.PlayerInventory;
import com.janboerman.invsee.spigot.api.CreationOptions;
import java.util.UUID;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.NonNullList;
import net.minecraft.world.ITileInventory;
import net.minecraft.world.IInventory;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.internal.inventory.AbstractNmsInventory;

class EnderNmsInventory extends AbstractNmsInventory<EnderChestSlot, EnderBukkitInventory, EnderNmsInventory> implements IInventory, ITileInventory
{
    protected NonNullList<ItemStack> storageContents;
    
    EnderNmsInventory(final UUID targetPlayerUuid, final String targetPlayerName, final NonNullList<ItemStack> storageContents, final CreationOptions<EnderChestSlot> creationOptions) {
        super(targetPlayerUuid, targetPlayerName, creationOptions);
        this.storageContents = storageContents;
    }
    
    @Override
    protected EnderBukkitInventory createBukkit() {
        return new EnderBukkitInventory(this);
    }
    
    public void setMaxStackSize(final int size) {
        this.maxStack = size;
    }
    
    public int getMaxStackSize() {
        return this.maxStack;
    }
    
    public int defaultMaxStack() {
        return 64;
    }
    
    public void shallowCopyFrom(final EnderNmsInventory from) {
        this.setMaxStackSize(from.getMaxStackSize());
        this.storageContents = from.storageContents;
        this.update();
    }
    
    public Container createMenu(final int containerId, final PlayerInventory playerInventory, final EntityHuman player) {
        return new EnderNmsContainer(containerId, this, playerInventory, player, (CreationOptions<EnderChestSlot>)this.creationOptions);
    }
    
    public IChatBaseComponent getScoreboardDisplayName() {
        return CraftChatMessage.fromStringOrNull(this.creationOptions.getTitle().titleFor(Target.byGameProfile(this.targetPlayerUuid, this.targetPlayerName)));
    }
    
    public void clear() {
        this.storageContents.clear();
    }
    
    public int getSize() {
        return this.storageContents.size();
    }
    
    public List<ItemStack> getContents() {
        return (List<ItemStack>)this.storageContents;
    }
    
    public ItemStack getItem(final int slot) {
        if (slot < 0 || slot >= this.getSize()) {
            return ItemStack.b;
        }
        return (ItemStack)this.storageContents.get(slot);
    }
    
    public boolean isEmpty() {
        for (final ItemStack stack : this.storageContents) {
            if (!stack.isEmpty()) {
                return false;
            }
        }
        return true;
    }
    
    public void onClose(final CraftHumanEntity bukkitPlayer) {
        super.onClose((HumanEntity)bukkitPlayer);
    }
    
    public void onOpen(final CraftHumanEntity bukkitPlayer) {
        super.onOpen((HumanEntity)bukkitPlayer);
    }
    
    public ItemStack splitStack(final int slot, final int amount) {
        if (slot < 0 || slot >= this.getSize()) {
            return ItemStack.b;
        }
        final ItemStack stack = ContainerUtil.a((List)this.storageContents, slot, amount);
        if (!stack.isEmpty()) {
            this.update();
        }
        return stack;
    }
    
    public ItemStack splitWithoutUpdate(final int slot) {
        if (slot < 0 || slot >= this.getSize()) {
            return ItemStack.b;
        }
        final ItemStack stack = (ItemStack)this.storageContents.get(slot);
        if (stack.isEmpty()) {
            return ItemStack.b;
        }
        this.storageContents.set(slot, (Object)ItemStack.b);
        return stack;
    }
    
    public void update() {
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
    
    public boolean a(final EntityHuman player) {
        return true;
    }
}
