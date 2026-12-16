// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.glowstone;

import com.janboerman.invsee.spigot.api.placeholder.PlaceholderPalette;
import com.janboerman.invsee.spigot.api.template.Mirror;
import org.bukkit.inventory.Inventory;
import net.glowstone.entity.GlowPlayer;
import net.glowstone.inventory.GlowMerchantInventory;
import net.glowstone.inventory.GlowEnchantingInventory;
import net.glowstone.inventory.GlowAnvilInventory;
import com.janboerman.invsee.spigot.api.placeholder.PlaceholderGroup;
import org.bukkit.inventory.InventoryView;
import java.util.Iterator;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.inventory.ItemStack;
import java.util.Collections;
import com.janboerman.invsee.utils.ConcatList;
import net.glowstone.inventory.GlowCraftingInventory;
import net.glowstone.inventory.GlowPlayerInventory;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import org.bukkit.inventory.EquipmentSlot;
import com.janboerman.invsee.utils.Compat;
import com.janboerman.invsee.utils.UUIDHelper;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.entity.HumanEntity;
import com.janboerman.invsee.spigot.api.target.Target;
import org.bukkit.event.inventory.InventoryType;
import net.glowstone.entity.GlowHumanEntity;
import net.glowstone.inventory.GlowInventorySlot;
import java.util.List;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.api.CreationOptions;
import java.util.UUID;
import com.janboerman.invsee.spigot.internal.inventory.Personal;
import com.janboerman.invsee.spigot.internal.inventory.ShallowCopy;
import com.janboerman.invsee.spigot.api.MainSpectatorInventory;
import net.glowstone.inventory.GlowInventory;

class MainInventory extends GlowInventory implements MainSpectatorInventory, ShallowCopy<MainInventory>, Personal
{
    final UUID targetPlayerUuid;
    final String targetPlayerName;
    final CreationOptions<PlayerInventorySlot> creationOptions;
    final List<GlowInventorySlot> containerSlots;
    final List<GlowInventorySlot> armourSlots;
    final GlowInventorySlot offhandSlot;
    final GlowInventorySlot cursorSlot;
    final List<GlowInventorySlot> craftingSlots;
    List<GlowInventorySlot> personalSlots;
    
    MainInventory(final GlowHumanEntity targetPlayer, final CreationOptions<PlayerInventorySlot> creationOptions) {
        super((InventoryHolder)null, InventoryType.CHEST, 54, creationOptions.getTitle().titleFor(Target.byPlayer((HumanEntity)targetPlayer)));
        this.targetPlayerUuid = UUIDHelper.copy(targetPlayer.getUniqueId());
        this.targetPlayerName = targetPlayer.getName();
        this.creationOptions = creationOptions;
        this.setMaxStackSize(this.defaultMaxStack());
        final GlowPlayerInventory targetInventory = targetPlayer.getInventory();
        final List<GlowInventorySlot> targetSlots = GlowstoneHacks.getSlots((GlowInventory)targetInventory);
        this.containerSlots = targetSlots.subList(0, 36);
        this.armourSlots = Compat.listOf(new BootsSlot(targetSlots.get(36)), new LeggingsSlot(targetSlots.get(37)), new ChestplateSlot(targetSlots.get(38)), new HelmetSlot(targetSlots.get(40)));
        GlowInventorySlot offHand;
        try {
            EquipmentSlot.valueOf("OFF_HAND");
            offHand = new OffhandSlot(targetSlots.get(40));
        }
        catch (final IllegalArgumentException e) {
            offHand = InaccessibleSlot.INSTANCE;
        }
        this.offhandSlot = offHand;
        this.cursorSlot = new CursorSlot(targetPlayer);
        final GlowCraftingInventory craftingInventory = targetInventory.getCraftingInventory();
        final List<? super Object> list = GlowstoneHacks.getSlots((GlowInventory)craftingInventory).subList(1, craftingInventory.getSize()).stream().map((Function<? super Object, ?>)PersonalSlot::new).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList());
        this.craftingSlots = (List<GlowInventorySlot>)list;
        this.personalSlots = (List<GlowInventorySlot>)list;
        this.updateContents();
    }
    
    void updateContents() {
        List<GlowInventorySlot> list = new ConcatList<GlowInventorySlot>(this.containerSlots, this.armourSlots);
        list = new ConcatList<GlowInventorySlot>(list, Collections.singletonList(this.offhandSlot));
        list = new ConcatList<GlowInventorySlot>(list, Collections.singletonList(this.cursorSlot));
        list = new ConcatList<GlowInventorySlot>(list, Collections.nCopies(3, InaccessibleSlot.INSTANCE));
        list = new ConcatList<GlowInventorySlot>(list, this.personalSlots);
        if (this.personalSlots.size() < 9) {
            list = new ConcatList<GlowInventorySlot>(list, Collections.nCopies(9 - this.personalSlots.size(), InaccessibleSlot.INSTANCE));
        }
        GlowstoneHacks.setSlots(this, list);
    }
    
    public ItemStack[] getStorageContents() {
        return this.containerSlots.stream().map((Function<? super Object, ?>)GlowInventorySlot::getItem).toArray(ItemStack[]::new);
    }
    
    public void setStorageContents(final ItemStack[] storageContents) {
        Objects.requireNonNull(storageContents, "storageContents cannot be null");
        final int storageContentsSize = this.containerSlots.size();
        if (storageContentsSize != storageContents.length) {
            throw new IllegalArgumentException("storage contents must be of length " + storageContentsSize);
        }
        for (int i = 0; i < storageContentsSize; ++i) {
            this.containerSlots.get(i).setItem(storageContents[i]);
        }
        this.updateContents();
    }
    
    public ItemStack[] getArmourContents() {
        return this.armourSlots.stream().map((Function<? super Object, ?>)GlowInventorySlot::getItem).toArray(ItemStack[]::new);
    }
    
    public void setArmourContents(final ItemStack[] armourContents) {
        Objects.requireNonNull(armourContents, "armourContents cannot be null");
        final int armourContentsSize = this.armourSlots.size();
        if (armourContents.length != armourContentsSize) {
            throw new IllegalArgumentException("armour contents must be of length " + armourContentsSize);
        }
        for (int i = 0; i < armourContentsSize; ++i) {
            this.armourSlots.get(i).setItem(armourContents[i]);
        }
        this.updateContents();
    }
    
    public ItemStack[] getOffHandContents() {
        if (this.offhandSlot == InaccessibleSlot.INSTANCE) {
            return new ItemStack[0];
        }
        return new ItemStack[] { this.offhandSlot.getItem() };
    }
    
    public void setOffHandContents(final ItemStack[] offHand) {
        if (offHand == null || offHand.length == 0) {
            return;
        }
        this.offhandSlot.setItem(offHand[0]);
        this.updateContents();
    }
    
    public void setCursorContents(final ItemStack cursor) {
        this.cursorSlot.setItem(cursor);
        this.updateContents();
    }
    
    public ItemStack getCursorContents() {
        return this.cursorSlot.getItem();
    }
    
    public void setPersonalContents(final ItemStack[] craftingContents) {
        Objects.requireNonNull(craftingContents, "craftingContents cannot be null");
        if (craftingContents.length != this.personalSlots.size()) {
            throw new IllegalArgumentException("craftingContents must have size " + this.personalSlots.size());
        }
        for (int i = 0; i < craftingContents.length; ++i) {
            this.personalSlots.get(i).setItem(craftingContents[i]);
        }
        this.updateContents();
    }
    
    public ItemStack[] getPersonalContents() {
        return this.personalSlots.stream().map((Function<? super Object, ?>)GlowInventorySlot::getItem).toArray(ItemStack[]::new);
    }
    
    public int getPersonalContentsSize() {
        return this.personalSlots.size();
    }
    
    public ItemStack[] getContents() {
        final ItemStack[] result = new ItemStack[this.getSize()];
        System.arraycopy(this.getStorageContents(), 0, result, 0, 36);
        System.arraycopy(this.getArmourContents(), 0, result, 36, 4);
        result[40] = this.offhandSlot.getItem();
        result[41] = this.cursorSlot.getItem();
        for (int i = 42; i < 45; ++i) {
            result[i] = InvseeImpl.EMPTY_STACK;
        }
        System.arraycopy(this.getPersonalContents(), 0, result, 45, this.getPersonalContentsSize());
        for (int i = 53; i >= 45 + this.getPersonalContentsSize(); --i) {
            result[i] = InvseeImpl.EMPTY_STACK;
        }
        return result;
    }
    
    public void setContents(final ItemStack[] items) {
        for (int i = 0; i < 36; ++i) {
            this.containerSlots.get(i).setItem(items[i]);
        }
        for (int i = 0; i < 4; ++i) {
            this.armourSlots.get(i).setItem(items[36 + i]);
        }
        this.offhandSlot.setItem(items[40]);
        this.cursorSlot.setItem(items[41]);
        for (int i = 0; i < 9; ++i) {
            this.personalSlots.get(i).setItem(items[46]);
        }
        this.updateContents();
    }
    
    public void clear() {
        this.containerSlots.forEach(slot -> slot.setItem(InvseeImpl.EMPTY_STACK));
        this.armourSlots.forEach(slot -> slot.setItem(InvseeImpl.EMPTY_STACK));
        this.offhandSlot.setItem(InvseeImpl.EMPTY_STACK);
        this.cursorSlot.setItem(InvseeImpl.EMPTY_STACK);
        this.craftingSlots.forEach(slot -> slot.setItem(InvseeImpl.EMPTY_STACK));
        this.personalSlots.forEach(slot -> slot.setItem(InvseeImpl.EMPTY_STACK));
    }
    
    public String getSpectatedPlayerName() {
        return this.targetPlayerName;
    }
    
    public UUID getSpectatedPlayerId() {
        return this.targetPlayerUuid;
    }
    
    public CreationOptions<PlayerInventorySlot> getCreationOptions() {
        return this.creationOptions.clone();
    }
    
    public int defaultMaxStack() {
        return 64;
    }
    
    public void shallowCopyFrom(final MainInventory from) {
        GlowstoneHacks.setSlots(this, GlowstoneHacks.getSlots(from));
    }
    
    public void forEach(final Consumer<? super ItemStack> action) {
        for (final GlowInventorySlot slot : this.getSlots()) {
            action.accept(slot.getItem());
        }
    }
    
    public void watch(final InventoryView targetPlayerView) {
        PlaceholderGroup placeholderGroup = null;
        final Inventory top = targetPlayerView.getTopInventory();
        if (top instanceof GlowCraftingInventory) {
            final List<GlowInventorySlot> craftingInventorySlots = GlowstoneHacks.getSlots((GlowInventory)top);
            this.personalSlots = craftingInventorySlots.subList(1, craftingInventorySlots.size()).stream().map((Function<? super Object, ?>)PersonalSlot::new).collect((Collector<? super Object, ?, List<GlowInventorySlot>>)Collectors.toList());
            placeholderGroup = PlaceholderGroup.CRAFTING;
        }
        else if (top instanceof GlowAnvilInventory) {
            final List<GlowInventorySlot> anvilInventorySlots = GlowstoneHacks.getSlots((GlowInventory)top);
            this.personalSlots = anvilInventorySlots.subList(0, anvilInventorySlots.size() - 1).stream().map((Function<? super Object, ?>)PersonalSlot::new).collect((Collector<? super Object, ?, List<GlowInventorySlot>>)Collectors.toList());
            placeholderGroup = PlaceholderGroup.ANVIL;
        }
        else if (top instanceof GlowEnchantingInventory) {
            final List<GlowInventorySlot> enchantingInventorySlots = GlowstoneHacks.getSlots((GlowInventory)top);
            this.personalSlots = enchantingInventorySlots.stream().map((Function<? super Object, ?>)PersonalSlot::new).collect((Collector<? super Object, ?, List<GlowInventorySlot>>)Collectors.toList());
            placeholderGroup = PlaceholderGroup.ENCHANTING;
        }
        else if (top instanceof GlowMerchantInventory) {
            final List<GlowInventorySlot> merchantInventorySlots = GlowstoneHacks.getSlots((GlowInventory)top);
            this.personalSlots = merchantInventorySlots.subList(0, merchantInventorySlots.size() - 1).stream().map((Function<? super Object, ?>)PersonalSlot::new).collect((Collector<? super Object, ?, List<GlowInventorySlot>>)Collectors.toList());
            placeholderGroup = PlaceholderGroup.MERCHANT;
        }
        this.updateContents();
        for (final HumanEntity viewer : this.getViewers()) {
            final GlowPlayer spectator;
            if (viewer instanceof GlowPlayer && (spectator = (GlowPlayer)viewer).getOpenInventory() instanceof MainInventoryView) {
                final MainInventoryView view = (MainInventoryView)spectator.getOpenInventory();
                final CreationOptions<PlayerInventorySlot> creationOptions = view.getCreationOptions();
                final Mirror<PlayerInventorySlot> mirror = creationOptions.getMirror();
                final PlaceholderPalette palette = creationOptions.getPlaceholderPalette();
                for (int i = PlayerInventorySlot.PERSONAL_00.defaultIndex(); i <= PlayerInventorySlot.PERSONAL_08.defaultIndex(); ++i) {
                    final Integer rawIndex = mirror.getIndex(PlayerInventorySlot.byDefaultIndex(i));
                    if (rawIndex != null) {
                        final ItemStack stack = InvseeImpl.getItemOrPlaceholder(palette, view, rawIndex, placeholderGroup);
                        InvseeImpl.sendItemChange(spectator, rawIndex, stack);
                    }
                    else {
                        InvseeImpl.sendItemChange(spectator, i, palette.inaccessible());
                    }
                }
            }
        }
    }
    
    public void unwatch() {
        this.personalSlots = this.craftingSlots;
        this.updateContents();
        for (final HumanEntity viewer : this.getViewers()) {
            final GlowPlayer spectator;
            if (viewer instanceof GlowPlayer && (spectator = (GlowPlayer)viewer).getOpenInventory() instanceof MainInventoryView) {
                final MainInventoryView view = (MainInventoryView)spectator.getOpenInventory();
                final CreationOptions<PlayerInventorySlot> creationOptions = view.getCreationOptions();
                final Mirror<PlayerInventorySlot> mirror = creationOptions.getMirror();
                final PlaceholderPalette palette = creationOptions.getPlaceholderPalette();
                for (int i = PlayerInventorySlot.PERSONAL_00.defaultIndex(); i <= PlayerInventorySlot.PERSONAL_08.defaultIndex(); ++i) {
                    final Integer rawIndex = mirror.getIndex(PlayerInventorySlot.byDefaultIndex(i));
                    if (rawIndex != null) {
                        final ItemStack stack = InvseeImpl.getItemOrPlaceholder(palette, view, rawIndex, PlaceholderGroup.CRAFTING);
                        InvseeImpl.sendItemChange(spectator, rawIndex, stack);
                    }
                    else {
                        InvseeImpl.sendItemChange(spectator, i, palette.inaccessible());
                    }
                }
            }
        }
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
