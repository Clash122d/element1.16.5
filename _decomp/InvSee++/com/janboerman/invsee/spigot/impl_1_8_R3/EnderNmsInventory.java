// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_8_R3;

import com.janboerman.invsee.spigot.api.SpectatorInventory;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.Container;
import net.minecraft.server.v1_8_R3.PlayerInventory;
import org.bukkit.craftbukkit.v1_8_R3.util.CraftChatMessage;
import net.minecraft.server.v1_8_R3.IChatBaseComponent;
import com.janboerman.invsee.spigot.api.target.Target;
import org.bukkit.entity.HumanEntity;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftHumanEntity;
import net.minecraft.server.v1_8_R3.EntityHuman;
import com.janboerman.invsee.spigot.api.CreationOptions;
import java.util.UUID;
import net.minecraft.server.v1_8_R3.ItemStack;
import net.minecraft.server.v1_8_R3.ITileEntityContainer;
import net.minecraft.server.v1_8_R3.IInventory;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.internal.inventory.AbstractNmsInventory;

class EnderNmsInventory extends AbstractNmsInventory<EnderChestSlot, EnderBukkitInventory, EnderNmsInventory> implements IInventory, ITileEntityContainer
{
    protected ItemStack[] storageContents;
    
    EnderNmsInventory(final UUID spectatedPlayerUuid, final String spectatedPlayerName, final ItemStack[] storageContents, final CreationOptions<EnderChestSlot> creationOptions) {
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
        return this.storageContents.length;
    }
    
    public ItemStack getItem(final int slot) {
        if (slot < 0 || slot >= this.getSize()) {
            return InvseeImpl.EMPTY_STACK;
        }
        return this.storageContents[slot];
    }
    
    public ItemStack splitStack(final int slot, final int subtractAmount) {
        ItemStack stack;
        if (slot < 0 || slot >= this.getSize() || (stack = this.storageContents[slot]) == null) {
            return InvseeImpl.EMPTY_STACK;
        }
        if (stack.count <= subtractAmount) {
            this.storageContents[slot] = InvseeImpl.EMPTY_STACK;
        }
        else {
            stack = stack.cloneAndSubtract(subtractAmount);
            if (this.storageContents[slot].count == 0) {
                this.storageContents[slot] = InvseeImpl.EMPTY_STACK;
            }
        }
        this.update();
        return stack;
    }
    
    public ItemStack splitWithoutUpdate(final int slot) {
        if (slot < 0 || slot >= this.getSize()) {
            return InvseeImpl.EMPTY_STACK;
        }
        final ItemStack stack = this.storageContents[slot];
        if (stack.count == 0) {
            return InvseeImpl.EMPTY_STACK;
        }
        this.storageContents[slot] = InvseeImpl.EMPTY_STACK;
        return stack;
    }
    
    public void setItem(final int slot, final ItemStack itemStack) {
        if (slot < 0 || slot >= this.getSize()) {
            return;
        }
        this.storageContents[slot] = itemStack;
        if (!InvseeImpl.isEmptyStack(itemStack) && itemStack.count > this.getMaxStackSize()) {
            itemStack.count = this.getMaxStackSize();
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
    
    public void b(final int idx, final int prop) {
    }
    
    public int g() {
        return 0;
    }
    
    public ItemStack[] getContents() {
        return this.storageContents;
    }
    
    public void onOpen(final CraftHumanEntity who) {
        super.onOpen((HumanEntity)who);
    }
    
    public void onClose(final CraftHumanEntity who) {
        super.onClose((HumanEntity)who);
    }
    
    public void l() {
        for (int i = 0; i < this.storageContents.length; ++i) {
            this.storageContents[i] = InvseeImpl.EMPTY_STACK;
        }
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
