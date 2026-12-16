// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_17_1_R1;

import org.bukkit.inventory.InventoryView;
import org.bukkit.plugin.Plugin;
import com.janboerman.invsee.spigot.api.logging.LogOutput;
import com.janboerman.invsee.spigot.api.logging.LogOptions;
import com.janboerman.invsee.spigot.api.target.Target;
import net.minecraft.world.inventory.Containers;
import java.util.Objects;
import java.util.List;
import java.util.function.Function;
import org.bukkit.craftbukkit.v1_17_R1.inventory.CraftItemStack;
import net.minecraft.world.inventory.InventoryClickType;
import net.minecraft.world.IInventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import com.janboerman.invsee.spigot.api.template.Mirror;
import com.janboerman.invsee.spigot.api.logging.DifferenceTracker;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.api.CreationOptions;
import net.minecraft.world.entity.player.PlayerInventory;
import net.minecraft.world.entity.player.EntityHuman;
import net.minecraft.world.inventory.Container;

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
    
    MainNmsContainer(final int id, final MainNmsInventory nmsInventory, final PlayerInventory bottomInventory, final EntityHuman spectator, final CreationOptions<PlayerInventorySlot> creationOptions) {
        super(Containers.f, id);
        this.top = nmsInventory;
        this.bottom = bottomInventory;
        this.player = spectator;
        this.spectatingOwnInventory = spectator.getUniqueID().equals(nmsInventory.targetPlayerUuid);
        this.creationOptions = creationOptions;
        this.title = creationOptions.getTitle().titleFor(Target.byGameProfile(nmsInventory.targetPlayerUuid, nmsInventory.targetPlayerName));
        final Mirror<PlayerInventorySlot> mirror = creationOptions.getMirror();
        final LogOptions logOptions = creationOptions.getLogOptions();
        final Plugin plugin = creationOptions.getPlugin();
        if (!LogOptions.isEmpty(logOptions)) {
            (this.tracker = new DifferenceTracker(LogOutput.make(plugin, this.player.getUniqueID(), this.player.getName(), Target.byGameProfile(nmsInventory.targetPlayerUuid, nmsInventory.targetPlayerName), logOptions), logOptions.getGranularity())).onOpen();
        }
        else {
            this.tracker = null;
        }
        for (int yPos = 0; yPos < 6; ++yPos) {
            for (int xPos = 0; xPos < 9; ++xPos) {
                final int index = xPos + yPos * 9;
                final int magicX = 8 + xPos * 18;
                final int magicY = 18 + yPos * 18;
                this.a(makeSlot(mirror, this.spectatingOwnInventory, this.top, index, magicX, magicY, CraftItemStack.asNMSCopy(creationOptions.getPlaceholderPalette().inaccessible())));
            }
        }
        final int magicAddY = 36;
        for (int yPos2 = 1; yPos2 < 4; ++yPos2) {
            for (int xPos2 = 0; xPos2 < 9; ++xPos2) {
                final int index2 = xPos2 + yPos2 * 9;
                final int magicX2 = 8 + xPos2 * 18;
                final int magicY2 = 103 + yPos2 * 18 + magicAddY;
                this.a(new Slot((IInventory)bottomInventory, index2, magicX2, magicY2));
            }
        }
        for (int xPos = 0; xPos < 9; ++xPos) {
            final int index = xPos;
            final int magicX = 8 + xPos * 18;
            final int magicY = 161 + magicAddY;
            this.a(new Slot((IInventory)bottomInventory, index, magicX, magicY));
        }
    }
    
    public MainBukkitInventoryView getBukkitView() {
        if (this.bukkitView == null) {
            this.bukkitView = new MainBukkitInventoryView(this);
        }
        return this.bukkitView;
    }
    
    public boolean canUse(final EntityHuman player) {
        return true;
    }
    
    public ItemStack shiftClick(final EntityHuman entityHuman, final int rawIndex) {
        if (this.spectatingOwnInventory) {
            return InvseeImpl.EMPTY_STACK;
        }
        ItemStack itemStack = InvseeImpl.EMPTY_STACK;
        final Slot slot = this.getSlot(rawIndex);
        final int topRows = 6;
        if (slot != null && slot.hasItem()) {
            final ItemStack clickedSlotItem = slot.getItem();
            itemStack = clickedSlotItem.cloneItemStack();
            if (rawIndex < 54) {
                if (!this.a(clickedSlotItem, 54, this.i.size(), true)) {
                    return InvseeImpl.EMPTY_STACK;
                }
            }
            else if (!this.a(clickedSlotItem, 0, 54, false)) {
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
