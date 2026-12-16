// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_8_R3;

import com.janboerman.invsee.spigot.api.SpectatorInventory;
import org.bukkit.craftbukkit.v1_8_R3.util.CraftChatMessage;
import net.minecraft.server.v1_8_R3.IChatBaseComponent;
import com.janboerman.invsee.spigot.api.target.Target;
import net.minecraft.server.v1_8_R3.EntityPlayer;
import net.minecraft.server.v1_8_R3.Container;
import org.bukkit.craftbukkit.v1_8_R3.entity.CraftHumanEntity;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.entity.HumanEntity;
import org.bukkit.craftbukkit.v1_8_R3.inventory.CraftInventory;
import net.minecraft.server.v1_8_R3.PlayerInventory;
import com.janboerman.invsee.spigot.api.CreationOptions;
import net.minecraft.server.v1_8_R3.EntityHuman;
import com.janboerman.invsee.utils.Ref;
import net.minecraft.server.v1_8_R3.ItemStack;
import net.minecraft.server.v1_8_R3.ITileEntityContainer;
import net.minecraft.server.v1_8_R3.IInventory;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.internal.inventory.AbstractNmsInventory;

class MainNmsInventory extends AbstractNmsInventory<PlayerInventorySlot, MainBukkitInventory, MainNmsInventory> implements IInventory, ITileEntityContainer
{
    protected ItemStack[] storageContents;
    protected ItemStack[] armourContents;
    protected Ref<ItemStack> onCursor;
    protected ItemStack[] playerCraftingContents;
    private ItemStack[] personalContents;
    private int personalContentsSize;
    
    MainNmsInventory(final EntityHuman target, final CreationOptions<PlayerInventorySlot> creationOptions) {
        super(target.getUniqueID(), target.getName(), creationOptions);
        final PlayerInventory inv = target.inventory;
        this.storageContents = inv.items;
        this.armourContents = inv.armor;
        this.onCursor = new Ref<ItemStack>() {
            @Override
            public void set(final ItemStack item) {
                inv.setCarried(item);
            }
            
            @Override
            public ItemStack get() {
                return inv.getCarried();
            }
        };
        final IInventory playerCrafting = ((CraftInventory)target.defaultContainer.getBukkitView().getTopInventory()).getInventory();
        final ItemStack[] contents = playerCrafting.getContents();
        this.playerCraftingContents = contents;
        this.personalContents = contents;
    }
    
    void setPersonalContents(final ItemStack[] personalContents, final int size) {
        this.personalContents = personalContents;
        this.personalContentsSize = size;
    }
    
    void setPersonalContents(final ItemStack[] personalContents) {
        this.setPersonalContents(personalContents, personalContents.length);
    }
    
    ItemStack[] getPersonalContents() {
        return this.personalContents;
    }
    
    int getPersonalContentsSize() {
        return this.personalContentsSize;
    }
    
    @Override
    protected MainBukkitInventory createBukkit() {
        return new MainBukkitInventory(this);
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
    
    public void shallowCopyFrom(final MainNmsInventory from) {
        this.setMaxStackSize(from.getMaxStackSize());
        this.storageContents = from.storageContents;
        this.armourContents = from.armourContents;
        this.onCursor = from.onCursor;
        this.playerCraftingContents = from.playerCraftingContents;
        this.personalContents = from.personalContents;
        this.personalContentsSize = from.personalContentsSize;
        this.update();
    }
    
    private Ref<ItemStack> decideWhichItem(final int slot) {
        final int storageSize = this.storageContents.length;
        if (0 <= slot && slot < storageSize) {
            final int idx = slot;
            return Ref.ofArray(idx, this.storageContents);
        }
        final int armourSize = this.armourContents.length;
        if (storageSize <= slot && slot < storageSize + armourSize) {
            final int idx2 = slot - storageSize;
            return Ref.ofArray(idx2, this.armourContents);
        }
        final int offhandSize = 1;
        if (storageSize + armourSize + offhandSize == slot) {
            return this.onCursor;
        }
        if (45 <= slot && slot < 54) {
            final int idx3 = slot - 45;
            if (idx3 < this.personalContentsSize) {
                return Ref.ofArray(idx3, this.personalContents);
            }
        }
        return null;
    }
    
    public int getSize() {
        return 54;
    }
    
    public ItemStack getItem(final int slot) {
        final Ref<ItemStack> ref = this.decideWhichItem(slot);
        if (ref == null) {
            return InvseeImpl.EMPTY_STACK;
        }
        return ref.get();
    }
    
    public ItemStack splitStack(final int slot, final int subtractAmount) {
        final Ref<ItemStack> ref = this.decideWhichItem(slot);
        if (ref == null) {
            return InvseeImpl.EMPTY_STACK;
        }
        final ItemStack stack = ref.get();
        if (!InvseeImpl.isEmptyStack(stack) && subtractAmount > 0) {
            final ItemStack oldStackCopy = ref.get().cloneAndSubtract(subtractAmount);
            if (InvseeImpl.isEmptyStack(oldStackCopy)) {
                this.update();
            }
            return oldStackCopy;
        }
        return InvseeImpl.EMPTY_STACK;
    }
    
    public ItemStack splitWithoutUpdate(final int slot) {
        final Ref<ItemStack> ref = this.decideWhichItem(slot);
        if (ref == null) {
            return InvseeImpl.EMPTY_STACK;
        }
        final ItemStack stack = ref.get();
        if (InvseeImpl.isEmptyStack(stack)) {
            return InvseeImpl.EMPTY_STACK;
        }
        ref.set(InvseeImpl.EMPTY_STACK);
        return stack;
    }
    
    public void setItem(final int slot, final ItemStack itemStack) {
        final Ref<ItemStack> ref = this.decideWhichItem(slot);
        if (ref == null) {
            return;
        }
        ref.set(itemStack);
        if (!InvseeImpl.isEmptyStack(itemStack) && itemStack.count > this.getMaxStackSize()) {
            itemStack.count = this.getMaxStackSize();
        }
        this.update();
    }
    
    public void update() {
        for (final HumanEntity viewer : this.getViewers()) {
            if (viewer instanceof Player) {
                ((Player)viewer).updateInventory();
            }
        }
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
    
    public void b(final int idx, final int value) {
    }
    
    public int g() {
        return 0;
    }
    
    public ItemStack[] getContents() {
        final ItemStack[] result = new ItemStack[this.getSize()];
        System.arraycopy(this.storageContents, 0, result, PlayerInventorySlot.CONTAINER_00.defaultIndex(), this.storageContents.length);
        System.arraycopy(this.armourContents, 0, result, PlayerInventorySlot.ARMOUR_BOOTS.defaultIndex(), this.armourContents.length);
        result[PlayerInventorySlot.CURSOR.defaultIndex()] = this.onCursor.get();
        System.arraycopy(this.personalContents, 0, result, PlayerInventorySlot.PERSONAL_00.defaultIndex(), this.personalContentsSize);
        return result;
    }
    
    public void onOpen(final CraftHumanEntity who) {
        super.onOpen((HumanEntity)who);
    }
    
    public void onClose(final CraftHumanEntity who) {
        super.onClose((HumanEntity)who);
    }
    
    public void l() {
        InvseeImpl.clear(this.storageContents);
        InvseeImpl.clear(this.armourContents);
        this.onCursor.set(InvseeImpl.EMPTY_STACK);
        InvseeImpl.clear(this.personalContents);
        if (this.personalContents != this.playerCraftingContents) {
            InvseeImpl.clear(this.playerCraftingContents);
        }
    }
    
    public Container createContainer(final PlayerInventory playerInventory, final EntityHuman entityHuman) {
        final EntityPlayer entityPlayer = (EntityPlayer)entityHuman;
        return new MainNmsContainer(entityPlayer.nextContainerCounter(), this, playerInventory, entityHuman, (CreationOptions<PlayerInventorySlot>)this.creationOptions);
    }
    
    public String getContainerName() {
        return "minecraft:container";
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
}
