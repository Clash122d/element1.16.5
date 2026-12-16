// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_19_4_R3;

import com.janboerman.invsee.spigot.api.SpectatorInventory;
import net.minecraft.world.ContainerUtil;
import org.bukkit.entity.HumanEntity;
import org.bukkit.craftbukkit.v1_19_R3.entity.CraftHumanEntity;
import java.util.Iterator;
import java.util.List;
import org.bukkit.craftbukkit.v1_19_R3.util.CraftChatMessage;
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
    
    public int ab_() {
        return this.maxStack;
    }
    
    public int defaultMaxStack() {
        return 64;
    }
    
    public void shallowCopyFrom(final EnderNmsInventory from) {
        this.setMaxStackSize(from.ab_());
        this.storageContents = from.storageContents;
        this.e();
    }
    
    public Container createMenu(final int containerId, final PlayerInventory playerInventory, final EntityHuman player) {
        return new EnderNmsContainer(containerId, this, playerInventory, player, (CreationOptions<EnderChestSlot>)this.creationOptions);
    }
    
    public IChatBaseComponent G_() {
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
            return ItemStack.b;
        }
        return (ItemStack)this.storageContents.get(slot);
    }
    
    public boolean aa_() {
        for (final ItemStack stack : this.storageContents) {
            if (!stack.b()) {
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
            return ItemStack.b;
        }
        final ItemStack stack = ContainerUtil.a((List)this.storageContents, slot, amount);
        if (!stack.b()) {
            this.e();
        }
        return stack;
    }
    
    public ItemStack b(final int slot) {
        if (slot < 0 || slot >= this.b()) {
            return ItemStack.b;
        }
        final ItemStack stack = (ItemStack)this.storageContents.get(slot);
        if (stack.b()) {
            return ItemStack.b;
        }
        this.storageContents.set(slot, (Object)ItemStack.b);
        return stack;
    }
    
    public void e() {
    }
    
    public void a(final int slot, final ItemStack itemStack) {
        if (slot < 0 || slot >= this.b()) {
            return;
        }
        this.storageContents.set(slot, (Object)itemStack);
        if (!itemStack.b() && itemStack.K() > this.ab_()) {
            itemStack.f(this.ab_());
        }
        this.e();
    }
    
    public boolean a(final EntityHuman player) {
        return true;
    }
    
    public int m_6893_() {
        return this.ab_();
    }
    
    public void m_6211_() {
        this.a();
    }
    
    public Container m_7208_(final int containerId, final PlayerInventory playerInventory, final EntityHuman viewer) {
        return this.createMenu(containerId, playerInventory, viewer);
    }
    
    public IChatBaseComponent m_5446_() {
        return this.G_();
    }
    
    public int m_6643_() {
        return this.b();
    }
    
    public ItemStack m_8020_(final int slot) {
        return this.a(slot);
    }
    
    public boolean m_7983_() {
        return this.aa_();
    }
    
    public ItemStack m_7407_(final int slot, final int amount) {
        return this.a(slot, amount);
    }
    
    public ItemStack m_8016_(final int slot) {
        return this.b(slot);
    }
    
    public void m_6596_() {
        this.e();
    }
    
    public void m_6836_(final int slot, final ItemStack itemStack) {
        this.a(slot, itemStack);
    }
    
    public boolean m_6542_(final EntityHuman player) {
        return this.a(player);
    }
}
