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
import net.minecraft.server.v1_16_R3.Containers;
import java.util.Objects;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.craftbukkit.v1_16_R3.inventory.CraftItemStack;
import java.util.List;
import net.minecraft.server.v1_16_R3.InventoryClickType;
import net.minecraft.server.v1_16_R3.IInventory;
import net.minecraft.server.v1_16_R3.Slot;
import net.minecraft.server.v1_16_R3.ItemStack;
import com.janboerman.invsee.spigot.api.template.Mirror;
import com.janboerman.invsee.spigot.api.logging.DifferenceTracker;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.api.CreationOptions;
import net.minecraft.server.v1_16_R3.PlayerInventory;
import net.minecraft.server.v1_16_R3.EntityHuman;
import net.minecraft.server.v1_16_R3.Container;

class MainNmsContainer extends Container
{
    final EntityHuman player;
    final MainNmsInventory top;
    final PlayerInventory bottom;
    final String title;
    final CreationOptions<PlayerInventorySlot> creationOptions;
    private final boolean spectatingOwnInventory;
    private MainBukkitInventoryView bukkitView;
    final DifferenceTracker tracker;
    
    private static Slot makeSlot(final Mirror<PlayerInventorySlot> mirror, final boolean spectatingOwnInventory, final MainNmsInventory top, final int positionIndex, final int magicX, final int magicY, final ItemStack inaccessiblePlaceholder) {
        final PlayerInventorySlot place = mirror.getSlot(positionIndex);
        if (place == null) {
            return new InaccessiblePlaceholderSlot(inaccessiblePlaceholder, (IInventory)top, positionIndex, magicX, magicY);
        }
        if (place.isContainer()) {
            final int referringTo = place.ordinal() - PlayerInventorySlot.CONTAINER_00.ordinal();
            return new Slot((IInventory)top, referringTo, magicX, magicY);
        }
        if (place == PlayerInventorySlot.ARMOUR_BOOTS) {
            final int referringTo = 36;
            return new BootsSlot(top, 36, magicX, magicY);
        }
        if (place == PlayerInventorySlot.ARMOUR_LEGGINGS) {
            final int referringTo = 37;
            return new LeggingsSlot(top, 37, magicX, magicY);
        }
        if (place == PlayerInventorySlot.ARMOUR_CHESTPLATE) {
            final int referringTo = 38;
            return new ChestplateSlot(top, 38, magicX, magicY);
        }
        if (place == PlayerInventorySlot.ARMOUR_HELMET) {
            final int referringTo = 39;
            return new HelmetSlot(top, 39, magicX, magicY);
        }
        if (place.isPersonal()) {
            final int referringTo = place.ordinal() - PlayerInventorySlot.PERSONAL_00.ordinal() + 45;
            return new PersonalSlot(top, referringTo, magicX, magicY);
        }
        if (place.isOffHand()) {
            final int referringTo = 40;
            return new OffhandSlot(top, 40, magicX, magicY);
        }
        if (place.isCursor() && !spectatingOwnInventory) {
            final int referringTo = 41;
            return new CursorSlot((IInventory)top, 41, magicX, magicY);
        }
        return new InaccessiblePlaceholderSlot(inaccessiblePlaceholder, (IInventory)top, positionIndex, magicX, magicY);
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
    
    MainNmsContainer(final int containerId, final MainNmsInventory nmsInventory, final PlayerInventory playerInventory, final EntityHuman player, final CreationOptions<PlayerInventorySlot> creationOptions) {
        super(Containers.GENERIC_9X6, containerId);
        this.top = nmsInventory;
        this.bottom = playerInventory;
        this.player = player;
        this.spectatingOwnInventory = player.getUniqueID().equals(nmsInventory.spectatedPlayerUuid);
        this.creationOptions = creationOptions;
        this.title = creationOptions.getTitle().titleFor(Target.byGameProfile(nmsInventory.spectatedPlayerUuid, nmsInventory.spectatedPlayerName));
        final Mirror<PlayerInventorySlot> mirror = creationOptions.getMirror();
        final LogOptions logOptions = creationOptions.getLogOptions();
        final Plugin plugin = creationOptions.getPlugin();
        if (!LogOptions.isEmpty(logOptions)) {
            (this.tracker = new DifferenceTracker(LogOutput.make(plugin, player.getUniqueID(), player.getName(), Target.byGameProfile(nmsInventory.spectatedPlayerUuid, nmsInventory.spectatedPlayerName), logOptions), logOptions.getGranularity())).onOpen();
        }
        else {
            this.tracker = null;
        }
        for (int yPos = 0; yPos < 6; ++yPos) {
            for (int xPos = 0; xPos < 9; ++xPos) {
                final int index = xPos + yPos * 9;
                final int magicX = 8 + xPos * 18;
                final int magicY = 18 + yPos * 18;
                super.a(makeSlot(mirror, this.spectatingOwnInventory, this.top, index, magicX, magicY, CraftItemStack.asNMSCopy(creationOptions.getPlaceholderPalette().inaccessible())));
            }
        }
        final int magicAddY = 36;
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
    
    public MainBukkitInventoryView getBukkitView() {
        if (this.bukkitView == null) {
            this.bukkitView = new MainBukkitInventoryView(this);
        }
        return this.bukkitView;
    }
    
    public boolean canUse(final EntityHuman entityHuman) {
        return true;
    }
    
    public ItemStack shiftClick(final EntityHuman entityhuman, final int rawIndex) {
        if (this.spectatingOwnInventory) {
            return InvseeImpl.EMPTY_STACK;
        }
        final List<Slot> slots = super.slots;
        ItemStack itemstack = InvseeImpl.EMPTY_STACK;
        final Slot slot = slots.get(rawIndex);
        final int topRows = 6;
        if (slot != null && slot.hasItem()) {
            final ItemStack clickedSlotItem = slot.getItem();
            itemstack = clickedSlotItem.cloneItemStack();
            if (rawIndex < 54) {
                if (!this.doShiftClickTransfer(clickedSlotItem, 54, slots.size(), true)) {
                    return InvseeImpl.EMPTY_STACK;
                }
            }
            else if (!this.doShiftClickTransfer(clickedSlotItem, 0, 54, false)) {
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
        return (Containers<?>)Containers.GENERIC_9X6;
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
