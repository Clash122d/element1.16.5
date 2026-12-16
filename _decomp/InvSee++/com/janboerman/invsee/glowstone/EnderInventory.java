// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import net.glowstone.inventory.GlowInventorySlot;
import java.util.function.Consumer;
import org.bukkit.inventory.ItemStack;
import com.janboerman.invsee.spigot.api.template.Mirror;
import com.janboerman.invsee.utils.UUIDHelper;
import org.bukkit.inventory.InventoryHolder;
import com.janboerman.invsee.spigot.api.target.Target;
import org.bukkit.event.inventory.InventoryType;
import net.glowstone.entity.GlowHumanEntity;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.api.CreationOptions;
import java.util.UUID;
import com.janboerman.invsee.spigot.internal.inventory.ShallowCopy;
import com.janboerman.invsee.spigot.api.EnderSpectatorInventory;
import net.glowstone.inventory.GlowInventory;

class EnderInventory extends GlowInventory implements EnderSpectatorInventory, ShallowCopy<EnderInventory>
{
    final UUID targetPlayerUuid;
    final String targetPlayerName;
    final CreationOptions<EnderChestSlot> creationOptions;
    
    public EnderInventory(final GlowHumanEntity target, final CreationOptions<EnderChestSlot> creationOptions) {
        super((InventoryHolder)null, InventoryType.CHEST, target.getEnderChest().getSize(), creationOptions.getTitle().titleFor(Target.byGameProfile(target.getUniqueId(), target.getName())));
        this.targetPlayerUuid = UUIDHelper.copy(target.getUniqueId());
        this.targetPlayerName = target.getName();
        this.creationOptions = creationOptions;
        this.setMaxStackSize(this.defaultMaxStack());
        GlowstoneHacks.setSlots(this, GlowstoneHacks.getSlots(target.getEnderChest()));
    }
    
    public String getSpectatedPlayerName() {
        return this.targetPlayerName;
    }
    
    public UUID getSpectatedPlayerId() {
        return this.targetPlayerUuid;
    }
    
    public Mirror<EnderChestSlot> getMirror() {
        return this.creationOptions.getMirror();
    }
    
    public CreationOptions<EnderChestSlot> getCreationOptions() {
        return this.creationOptions.clone();
    }
    
    public int defaultMaxStack() {
        return 64;
    }
    
    public void shallowCopyFrom(final EnderInventory from) {
        GlowstoneHacks.setSlots(this, GlowstoneHacks.getSlots(from));
    }
    
    public void setContents(final EnderSpectatorInventory newContents) {
        super.setContents(newContents.getContents());
    }
    
    public ItemStack[] getStorageContents() {
        return super.getContents();
    }
    
    public void setStorageContents(final ItemStack[] contents) {
        super.setContents(contents);
    }
    
    public void forEach(final Consumer<? super ItemStack> action) {
        this.getSlots().forEach(slot -> action.accept(slot.getItem()));
    }
    
    public boolean containsAtLeast(final ItemStack stack, final int amount) {
        if (amount <= 0) {
            return true;
        }
        if (stack == null) {
            return false;
        }
        int encountered = 0;
        for (int slot = 0; slot < this.getSize(); ++slot) {
            final ItemStack item = this.getItem(slot);
            if (item != null && item.isSimilar(stack)) {
                encountered += item.getAmount();
                if (encountered >= amount) {
                    return true;
                }
            }
        }
        return false;
    }
}
