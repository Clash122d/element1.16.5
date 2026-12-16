// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_16_R3;

import org.bukkit.inventory.InventoryView;
import net.minecraft.server.v1_16_R3.ICrafting;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.api.logging.LogOutput;
import com.janboerman.invsee.spigot.api.logging.LogOptions;
import com.janboerman.invsee.spigot.api.target.Target;
import net.minecraft.server.v1_16_R3.PlayerInventory;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import java.util.List;
import net.minecraft.server.v1_16_R3.InventoryClickType;
import net.minecraft.server.v1_16_R3.Slot;
import net.minecraft.server.v1_16_R3.ItemStack;
import com.janboerman.invsee.spigot.api.template.Mirror;
import net.minecraft.server.v1_16_R3.Containers;
import com.janboerman.invsee.spigot.api.logging.DifferenceTracker;
import com.janboerman.invsee.spigot.api.template.EnderChestSlot;
import com.janboerman.invsee.spigot.api.CreationOptions;
import net.minecraft.server.v1_16_R3.IInventory;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.minecraft.server.v1_16_R3.Container;

class EnderNmsContainer extends Container
{
    final EntityHuman player;
    final EnderNmsInventory top;
    final IInventory bottom;
    final String title;
    final CreationOptions<EnderChestSlot> creationOptions;
    private final int topRows;
    private EnderBukkitInventoryView bukkitView;
    final DifferenceTracker tracker;
    
    private static Containers determineContainerType(final EnderNmsInventory inv) {
        switch (inv.getSize()) {
            case 9: {
                return Containers.GENERIC_9X1;
            }
            case 18: {
                return Containers.GENERIC_9X2;
            }
            case 27: {
                return Containers.GENERIC_9X3;
            }
            case 36: {
                return Containers.GENERIC_9X4;
            }
            case 45: {
                return Containers.GENERIC_9X5;
            }
            case 54: {
                return Containers.GENERIC_9X6;
            }
            default: {
                return Containers.GENERIC_9X3;
            }
        }
    }
    
    private static Slot makeSlot(final Mirror<EnderChestSlot> mirror, final EnderNmsInventory top, final int positionIndex, final int magicX, final int magicY, final ItemStack inaccessiblePlaceholder) {
        final EnderChestSlot place = mirror.getSlot(positionIndex);
        if (place == null) {
            return new InaccessiblePlaceholderSlot(inaccessiblePlaceholder, (IInventory)top, positionIndex, magicX, magicY);
        }
        final int referringTo = place.ordinal();
        return new Slot((IInventory)top, referringTo, magicX, magicY);
    }
    
    public ItemStack a(final int i, final int j, final InventoryClickType inventoryclicktype, final EntityHuman entityhuman) {
        List<org.bukkit.inventory.ItemStack> contentsBefore = null;
        if (this.tracker != null) {
            contentsBefore = this.top.getContents().stream().map((Function<? super Object, ?>)CraftItemStack::asBukkitCopy).collect((Collector<? super Object, ?, List<org.bukkit.inventory.ItemStack>>)Collectors.toList());
        }
        final ItemStack result = super.a(i, j, inventoryclicktype, entityhuman);
        if (this.tracker != null) {
            final List<org.bukkit.inventory.ItemStack> contentsAfter = this.top.getContents().stream().map((Function<? super Object, ?>)CraftItemStack::asBukkitCopy).collect((Collector<? super Object, ?, List<org.bukkit.inventory.ItemStack>>)Collectors.toList());
            this.tracker.onClick(contentsBefore, contentsAfter);
        }
        return result;
    }
    
    public void b(final EntityHuman entityhuman) {
        super.b(entityhuman);
        if (this.tracker != null && Objects.equals(entityhuman, this.player)) {
            this.tracker.onClose();
        }
    }
    
    EnderNmsContainer(final int containerId, final EnderNmsInventory nmsInventory, final PlayerInventory playerInventory, final EntityHuman player, final CreationOptions<EnderChestSlot> creationOptions) {
        super(determineContainerType(nmsInventory), containerId);
        this.topRows = nmsInventory.getSize() / 9;
        this.player = player;
        this.top = nmsInventory;
        this.bottom = (IInventory)playerInventory;
        this.creationOptions = creationOptions;
        this.title = creationOptions.getTitle().titleFor(Target.byGameProfile(nmsInventory.spectatedPlayerUuid, nmsInventory.spectatedPlayerName));
        final Mirror<EnderChestSlot> mirror = creationOptions.getMirror();
        final LogOptions logOptions = creationOptions.getLogOptions();
        final Plugin plugin = creationOptions.getPlugin();
        if (!LogOptions.isEmpty(logOptions)) {
            (this.tracker = new DifferenceTracker(LogOutput.make(plugin, player.getUniqueID(), player.getName(), Target.byGameProfile(nmsInventory.spectatedPlayerUuid, nmsInventory.spectatedPlayerName), logOptions), logOptions.getGranularity())).onOpen();
        }
        else {
            this.tracker = null;
        }
        for (int yPos = 0; yPos < this.topRows; ++yPos) {
            for (int xPos = 0; xPos < 9; ++xPos) {
                final int index = xPos + yPos * 9;
                final int magicX = 8 + xPos * 18;
                final int magicY = 18 + yPos * 18;
                super.a(makeSlot(mirror, this.top, index, magicX, magicY, CraftItemStack.asNMSCopy(creationOptions.getPlaceholderPalette().inaccessible())));
            }
        }
        final int magicAddY = (this.topRows - 4) * 18;
        for (int yPos2 = 1; yPos2 < 4; ++yPos2) {
            for (int xPos2 = 0; xPos2 < 9; ++xPos2) {
                final int index2 = xPos2 + yPos2 * 9;
                final int magicX2 = 8 + xPos2 * 18;
                final int magicY2 = 103 + yPos2 * 18 + magicAddY;
                super.a(new Slot((IInventory)playerInventory, index2, magicX2, magicY2));
            }
        }
        for (int xPos = 0; xPos < 9; ++xPos) {
            final int index = xPos;
            final int magicX = 8 + xPos * 18;
            final int magicY = 161 + magicAddY;
            super.a(new Slot((IInventory)playerInventory, index, magicX, magicY));
        }
    }
    
    public EnderBukkitInventoryView getBukkitView() {
        if (this.bukkitView == null) {
            this.bukkitView = new EnderBukkitInventoryView(this);
        }
        return this.bukkitView;
    }
    
    public boolean canUse(final EntityHuman entityHuman) {
        return true;
    }
    
    public ItemStack shiftClick(final EntityHuman entityhuman, final int rawIndex) {
        final List<Slot> slots = super.slots;
        ItemStack itemstack = InvseeImpl.EMPTY_STACK;
        final Slot slot = slots.get(rawIndex);
        if (slot != null && slot.hasItem()) {
            final ItemStack clickedSlotItem = slot.getItem();
            itemstack = clickedSlotItem.cloneItemStack();
            if (rawIndex < this.topRows * 9) {
                if (!this.doShiftClickTransfer(clickedSlotItem, this.topRows * 9, slots.size(), true)) {
                    return InvseeImpl.EMPTY_STACK;
                }
            }
            else if (!this.doShiftClickTransfer(clickedSlotItem, 0, this.topRows * 9, false)) {
                return InvseeImpl.EMPTY_STACK;
            }
            if (clickedSlotItem.isEmpty()) {
                slot.set(InvseeImpl.EMPTY_STACK);
            }
            else {
                slot.d();
            }
        }
        return itemstack;
    }
    
    private boolean doShiftClickTransfer(final ItemStack clickedSlotItem, final int targetMinIndex, final int targetMaxIndex, final boolean topClicked) {
        return super.a(clickedSlotItem, targetMinIndex, targetMaxIndex, topClicked);
    }
    
    public Containers<?> getType() {
        return (Containers<?>)super.getType();
    }
    
    public Slot getSlot(final int rawIndex) {
        return super.getSlot(rawIndex);
    }
    
    public void addSlotListener(final ICrafting icrafting) {
        super.addSlotListener(icrafting);
    }
    
    public boolean func_75145_c(final EntityHuman playerEntity) {
        return this.canUse(playerEntity);
    }
    
    public ItemStack func_184996_a(final int a, final int b, final InventoryClickType clickType, final EntityHuman playerEntity) {
        return this.a(a, b, clickType, playerEntity);
    }
    
    public void func_75134_a(final EntityHuman playerEntity) {
        this.b(playerEntity);
    }
    
    public ItemStack func_82846_b(final EntityHuman playerEntity, final int rawIndex) {
        return this.shiftClick(playerEntity, rawIndex);
    }
}
