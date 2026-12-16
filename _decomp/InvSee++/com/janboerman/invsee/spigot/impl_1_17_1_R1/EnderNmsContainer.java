// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_17_1_R1;

import org.bukkit.inventory.InventoryView;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.api.logging.LogOutput;
import com.janboerman.invsee.spigot.api.logging.LogOptions;
import com.janboerman.invsee.spigot.api.target.Target;
import java.util.Objects;
import java.util.List;
import java.util.function.Function;
import org.bukkit.craftbukkit.v1_17_R1.inventory.CraftItemStack;
import net.minecraft.world.inventory.InventoryClickType;
import net.minecraft.world.IInventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import com.janboerman.invsee.spigot.api.template.Mirror;
import net.minecraft.world.inventory.Containers;
import com.janboerman.invsee.spigot.api.logging.DifferenceTracker;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.api.CreationOptions;
import net.minecraft.world.entity.player.PlayerInventory;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.inventory.Container;

class EnderNmsContainer extends Container
{
    final EntityHuman player;
    final EnderNmsInventory top;
    final PlayerInventory bottom;
    final String title;
    final CreationOptions<EnderChestSlot> creationOptions;
    private final int topRows;
    private EnderBukkitInventoryView bukkitView;
    final DifferenceTracker tracker;
    
    private static Containers<?> determineMenuType(final EnderNmsInventory inv) {
        return switch (inv.getSize()) {
            case 9 -> Containers.a;
            case 18 -> Containers.b;
            case 27 -> Containers.c;
            case 36 -> Containers.d;
            case 45 -> Containers.e;
            case 54 -> Containers.f;
            default -> Containers.c;
        };
    }
    
    private static Slot makeSlot(final Mirror<EnderChestSlot> mirror, final EnderNmsInventory top, final int positionIndex, final int magicX, final int magicY, final ItemStack inaccessiblePlaceholder) {
        final EnderChestSlot place = mirror.getSlot(positionIndex);
        if (place == null) {
            return new InaccessiblePlaceholderSlot(inaccessiblePlaceholder, (IInventory)top, positionIndex, magicX, magicY);
        }
        final int referringTo = place.ordinal();
        return new Slot((IInventory)top, referringTo, magicX, magicY);
    }
    
    public void a(final int i, final int j, final InventoryClickType inventoryclicktype, final EntityHuman entityhuman) {
        List<org.bukkit.inventory.ItemStack> contentsBefore = null;
        if (this.tracker != null) {
            contentsBefore = this.top.getContents().stream().map((Function<? super Object, ? extends org.bukkit.inventory.ItemStack>)CraftItemStack::asBukkitCopy).toList();
        }
        super.a(i, j, inventoryclicktype, entityhuman);
        if (this.tracker != null) {
            final List<org.bukkit.inventory.ItemStack> contentsAfter = this.top.getContents().stream().map((Function<? super Object, ? extends org.bukkit.inventory.ItemStack>)CraftItemStack::asBukkitCopy).toList();
            this.tracker.onClick(contentsBefore, contentsAfter);
        }
    }
    
    public void b(final EntityHuman entityhuman) {
        super.b(entityhuman);
        if (this.tracker != null && Objects.equals(entityhuman, this.player)) {
            this.tracker.onClose();
        }
    }
    
    EnderNmsContainer(final int containerId, final EnderNmsInventory nmsInventory, final PlayerInventory playerInventory, final EntityHuman player, final CreationOptions<EnderChestSlot> creationOptions) {
        super((Containers)determineMenuType(nmsInventory), containerId);
        this.topRows = nmsInventory.getSize() / 9;
        this.player = player;
        this.top = nmsInventory;
        this.bottom = playerInventory;
        this.creationOptions = creationOptions;
        this.title = creationOptions.getTitle().titleFor(Target.byGameProfile(nmsInventory.targetPlayerUuid, nmsInventory.targetPlayerName));
        final Mirror<EnderChestSlot> mirror = creationOptions.getMirror();
        final LogOptions logOptions = creationOptions.getLogOptions();
        final Plugin plugin = creationOptions.getPlugin();
        if (!LogOptions.isEmpty(logOptions)) {
            (this.tracker = new DifferenceTracker(LogOutput.make(plugin, player.getUniqueID(), player.getName(), Target.byGameProfile(nmsInventory.targetPlayerUuid, nmsInventory.targetPlayerName), logOptions), logOptions.getGranularity())).onOpen();
        }
        else {
            this.tracker = null;
        }
        for (int yPos = 0; yPos < this.topRows; ++yPos) {
            for (int xPos = 0; xPos < 9; ++xPos) {
                final int index = xPos + yPos * 9;
                final int magicX = 8 + xPos * 18;
                final int magicY = 18 + yPos * 18;
                this.a(makeSlot(mirror, this.top, index, magicX, magicY, CraftItemStack.asNMSCopy(creationOptions.getPlaceholderPalette().inaccessible())));
            }
        }
        final int magicAddY = (this.topRows - 4) * 18;
        for (int yPos2 = 1; yPos2 < 4; ++yPos2) {
            for (int xPos2 = 0; xPos2 < 9; ++xPos2) {
                final int index2 = xPos2 + yPos2 * 9;
                final int magicX2 = 8 + xPos2 * 18;
                final int magicY2 = 103 + yPos2 * 18 + magicAddY;
                this.a(new Slot((IInventory)this.bottom, index2, magicX2, magicY2));
            }
        }
        for (int xPos = 0; xPos < 9; ++xPos) {
            final int index = xPos;
            final int magicX = 8 + xPos * 18;
            final int magicY = 161 + magicAddY;
            this.a(new Slot((IInventory)this.bottom, index, magicX, magicY));
        }
    }
    
    public EnderBukkitInventoryView getBukkitView() {
        if (this.bukkitView == null) {
            this.bukkitView = new EnderBukkitInventoryView(this);
        }
        return this.bukkitView;
    }
    
    public boolean canUse(final EntityHuman player) {
        return true;
    }
    
    public ItemStack shiftClick(final EntityHuman player, final int rawIndex) {
        ItemStack itemStack = InvseeImpl.EMPTY_STACK;
        final Slot slot = this.getSlot(rawIndex);
        if (slot != null && slot.hasItem()) {
            final ItemStack clickedSlotItem = slot.getItem();
            itemStack = clickedSlotItem.cloneItemStack();
            if (rawIndex < this.topRows * 9) {
                if (!this.a(clickedSlotItem, this.topRows * 9, this.i.size(), true)) {
                    return InvseeImpl.EMPTY_STACK;
                }
            }
            else if (!this.a(clickedSlotItem, 0, this.topRows * 9, false)) {
                return InvseeImpl.EMPTY_STACK;
            }
            if (clickedSlotItem.isEmpty()) {
                slot.set(InvseeImpl.EMPTY_STACK);
            }
            else {
                slot.d();
            }
        }
        return itemStack;
    }
}
