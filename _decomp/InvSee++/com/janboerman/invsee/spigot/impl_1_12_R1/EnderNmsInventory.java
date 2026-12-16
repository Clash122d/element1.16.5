// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_12_R1;

import com.janboerman.invsee.spigot.api.SpectatorInventory;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import net.minecraft.server.v1_12_R1.Container;
import net.minecraft.server.v1_12_R1.PlayerInventory;
import org.bukkit.craftbukkit.v1_12_R1.util.CraftChatMessage;
import net.minecraft.server.v1_12_R1.IChatBaseComponent;
import com.janboerman.invsee.spigot.api.target.Target;
import org.bukkit.entity.HumanEntity;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftHumanEntity;
import net.minecraft.server.v1_12_R1.EntityHuman;
import java.util.List;
import net.minecraft.server.v1_12_R1.ContainerUtil;
import java.util.Iterator;
import com.janboerman.invsee.spigot.api.CreationOptions;
import java.util.UUID;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.NonNullList;
import net.minecraft.server.v1_12_R1.ITileEntityContainer;
import net.minecraft.server.v1_12_R1.IInventory;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.internal.inventory.AbstractNmsInventory;

class EnderNmsInventory extends AbstractNmsInventory<EnderChestSlot, EnderBukkitInventory, EnderNmsInventory> implements IInventory, ITileEntityContainer
{
    protected NonNullList<ItemStack> storageContents;
    
    EnderNmsInventory(final UUID spectatedPlayerUuid, final String spectatedPlayerName, final NonNullList<ItemStack> storageContents, final CreationOptions<EnderChestSlot> creationOptions) {
        super(spectatedPlayerUuid, spectatedPlayerName, creationOptions);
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
    
    public int getSize() {
        return this.storageContents.size();
    }
    
    public boolean x_() {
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
    
    public void update() {
    }
    
    public boolean a(final EntityHuman entityHuman) {
        return true;
    }
    
    public void startOpen(final EntityHuman entityHuman) {
        this.onOpen(entityHuman.getBukkitEntity());
    }
    
    public void closeContainer(final EntityHuman entityHuman) {
        this.onClose(entityHuman.getBukkitEntity());
    }
    
    public boolean b(final int slot, final ItemStack itemStack) {
        return true;
    }
    
    public int getProperty(final int idx) {
        return 0;
    }
    
    public void setProperty(final int idx, final int prop) {
    }
    
    public int h() {
        return 0;
    }
    
    public List<ItemStack> getContents() {
        return (List<ItemStack>)this.storageContents;
    }
    
    public void onOpen(final CraftHumanEntity who) {
        super.onOpen((HumanEntity)who);
    }
    
    public void onClose(final CraftHumanEntity who) {
        super.onClose((HumanEntity)who);
    }
    
    public void clear() {
        this.storageContents.clear();
    }
    
    public String getName() {
        return this.creationOptions.getTitle().titleFor(Target.byGameProfile(this.targetPlayerUuid, this.targetPlayerName));
    }
    
    public boolean hasCustomName() {
        return this.creationOptions.getTitle() != null;
    }
    
    public IChatBaseComponent getScoreboardDisplayName() {
        return CraftChatMessage.fromString(this.creationOptions.getTitle().titleFor(Target.byGameProfile(this.targetPlayerUuid, this.targetPlayerName)))[0];
    }
    
    public Container createContainer(final PlayerInventory playerInventory, final EntityHuman entityHuman) {
        final EntityPlayer entityPlayer = (EntityPlayer)entityHuman;
        return new EnderNmsContainer(entityPlayer.nextContainerCounter(), this, playerInventory, playerInventory.player, (CreationOptions<EnderChestSlot>)this.creationOptions);
    }
    
    public String getContainerName() {
        return "minecraft:container";
    }
}
