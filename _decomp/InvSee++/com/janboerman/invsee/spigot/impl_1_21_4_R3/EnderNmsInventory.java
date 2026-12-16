// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_4_R3;

import com.janboerman.invsee.spigot.api.SpectatorInventory;
import net.minecraft.world.ContainerUtil;
import org.bukkit.entity.HumanEntity;
import org.bukkit.craftbukkit.v1_21_R3.entity.CraftHumanEntity;
import java.util.Iterator;
import java.util.List;
import org.bukkit.craftbukkit.v1_21_R3.util.CraftChatMessage;
import com.janboerman.invsee.spigot.api.target.Target;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.world.inventory.Container;
import net.minecraft.world.entity.player.PlayerInventory;
import net.minecraft.world.inventory.InventoryEnderChest;
import com.janboerman.invsee.spigot.api.CreationOptions;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.NonNullList;
import net.minecraft.world.ITileInventory;
import net.minecraft.world.IInventory;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.internal.inventory.AbstractNmsInventory;

class EnderNmsInventory extends AbstractNmsInventory<EnderChestSlot, EnderBukkitInventory, EnderNmsInventory> implements IInventory, ITileInventory
{
    protected NonNullList<ItemStack> storageContents;
    
    EnderNmsInventory(final EntityHuman target, final CreationOptions<EnderChestSlot> creationOptions) {
        super(target.cG(), target.cI(), creationOptions);
        final InventoryEnderChest inv = target.gw();
        this.storageContents = HybridServerSupport.enderChestItems(inv);
        this.maxStack = inv.an_();
    }
    
    @Override
    protected EnderBukkitInventory createBukkit() {
        return new EnderBukkitInventory(this);
    }
    
    public void setMaxStackSize(final int size) {
        this.maxStack = size;
    }
    
    public int an_() {
        return this.maxStack;
    }
    
    public int defaultMaxStack() {
        return 99;
    }
    
    public void shallowCopyFrom(final EnderNmsInventory from) {
        this.setMaxStackSize(from.an_());
        this.storageContents = from.storageContents;
        this.e();
    }
    
    public Container createMenu(final int containerId, final PlayerInventory playerInventory, final EntityHuman player) {
        return new EnderNmsContainer(containerId, this, playerInventory, player, (CreationOptions<EnderChestSlot>)this.creationOptions);
    }
    
    public IChatBaseComponent p_() {
        return CraftChatMessage.fromStringOrNull(this.creationOptions.getTitle().titleFor(Target.byGameProfile(this.targetPlayerUuid, this.targetPlayerName)));
    }
    
    public void a() {
        this.storageContents.clear();
    }
    
    public int b() {
        return this.storageContents.size();
    }
    
    public List<ItemStack> getContents() {
        return (List<ItemStack>)this.storageContents;
    }
    
    public ItemStack a(final int slot) {
        if (slot < 0 || slot >= this.b()) {
            return ItemStack.j;
        }
        return (ItemStack)this.storageContents.get(slot);
    }
    
    public boolean c() {
        for (final ItemStack stack : this.storageContents) {
            if (!stack.f()) {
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
    
    public ItemStack a(final int slot, final int amount) {
        if (slot < 0 || slot >= this.b()) {
            return ItemStack.j;
        }
        final ItemStack stack = ContainerUtil.a((List)this.storageContents, slot, amount);
        if (!stack.f()) {
            this.e();
        }
        return stack;
    }
    
    public ItemStack b(final int slot) {
        if (slot < 0 || slot >= this.b()) {
            return ItemStack.j;
        }
        final ItemStack stack = (ItemStack)this.storageContents.get(slot);
        if (stack.f()) {
            return ItemStack.j;
        }
        this.storageContents.set(slot, (Object)ItemStack.j);
        return stack;
    }
    
    public void e() {
    }
    
    public void a(final int slot, final ItemStack itemStack) {
        if (slot < 0 || slot >= this.b()) {
            return;
        }
        this.storageContents.set(slot, (Object)itemStack);
        if (!itemStack.f() && itemStack.M() > this.an_()) {
            itemStack.e(this.an_());
        }
        this.e();
    }
    
    public boolean a(final EntityHuman player) {
        return true;
    }
}
