// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_12_R1;

import com.janboerman.invsee.spigot.api.SpectatorInventory;
import org.bukkit.craftbukkit.v1_12_R1.util.CraftChatMessage;
import net.minecraft.server.v1_12_R1.IChatBaseComponent;
import com.janboerman.invsee.spigot.api.target.Target;
import net.minecraft.server.v1_12_R1.EntityPlayer;
import net.minecraft.server.v1_12_R1.Container;
import org.bukkit.entity.HumanEntity;
import org.bukkit.craftbukkit.v1_12_R1.entity.CraftHumanEntity;
import com.janboerman.invsee.utils.ConcatList;
import com.janboerman.invsee.utils.SingletonList;
import java.util.Iterator;
import org.bukkit.craftbukkit.v1_12_R1.inventory.CraftInventory;
import net.minecraft.server.v1_12_R1.PlayerInventory;
import com.janboerman.invsee.spigot.api.CreationOptions;
import net.minecraft.server.v1_12_R1.EntityHuman;
import java.util.List;
import com.janboerman.invsee.utils.Ref;
import net.minecraft.server.v1_12_R1.ItemStack;
import net.minecraft.server.v1_12_R1.NonNullList;
import net.minecraft.server.v1_12_R1.ITileEntityContainer;
import net.minecraft.server.v1_12_R1.IInventory;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.internal.inventory.AbstractNmsInventory;

class MainNmsInventory extends AbstractNmsInventory<PlayerInventorySlot, MainBukkitInventory, MainNmsInventory> implements IInventory, ITileEntityContainer
{
    protected NonNullList<ItemStack> storageContents;
    protected NonNullList<ItemStack> armourContents;
    protected NonNullList<ItemStack> offHand;
    protected Ref<ItemStack> onCursor;
    protected List<ItemStack> playerCraftingContents;
    protected List<ItemStack> personalContents;
    
    MainNmsInventory(final EntityHuman target, final CreationOptions<PlayerInventorySlot> creationOptions) {
        super(target.getUniqueID(), target.getName(), creationOptions);
        final PlayerInventory inv = target.inventory;
        this.storageContents = (NonNullList<ItemStack>)inv.items;
        this.armourContents = (NonNullList<ItemStack>)inv.armor;
        this.offHand = (NonNullList<ItemStack>)inv.extraSlots;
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
        final List contents = playerCrafting.getContents();
        this.playerCraftingContents = contents;
        this.personalContents = contents;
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
        this.offHand = from.offHand;
        this.onCursor = from.onCursor;
        this.playerCraftingContents = from.playerCraftingContents;
        this.personalContents = from.personalContents;
        this.update();
    }
    
    private Ref<ItemStack> decideWhichItem(final int slot) {
        final int storageSize = this.storageContents.size();
        if (0 <= slot && slot < storageSize) {
            final int idx = slot;
            return Ref.ofList(idx, (List<ItemStack>)this.storageContents);
        }
        final int armourSize = this.armourContents.size();
        if (storageSize <= slot && slot < storageSize + armourSize) {
            final int idx2 = slot - storageSize;
            return Ref.ofList(idx2, (List<ItemStack>)this.armourContents);
        }
        final int offhandSize = this.offHand.size();
        if (storageSize + armourSize <= slot && slot < storageSize + armourSize + offhandSize) {
            final int idx3 = slot - storageSize - armourSize;
            return Ref.ofList(idx3, (List<ItemStack>)this.offHand);
        }
        if (storageSize + armourSize + offhandSize == slot) {
            return this.onCursor;
        }
        if (45 <= slot && slot < 54) {
            final int idx3 = slot - 45;
            if (idx3 < this.personalContents.size()) {
                return Ref.ofList(idx3, this.personalContents);
            }
        }
        return null;
    }
    
    public int getSize() {
        return 54;
    }
    
    public boolean x_() {
        for (final ItemStack stack : this.armourContents) {
            if (!stack.isEmpty()) {
                return false;
            }
        }
        for (final ItemStack stack : this.storageContents) {
            if (!stack.isEmpty()) {
                return false;
            }
        }
        for (final ItemStack stack : this.offHand) {
            if (!stack.isEmpty()) {
                return false;
            }
        }
        for (final ItemStack stack : this.personalContents) {
            if (!stack.isEmpty()) {
                return false;
            }
        }
        return this.onCursor.get().isEmpty();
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
        if (!stack.isEmpty() && subtractAmount > 0) {
            final ItemStack oldStackCopy = ref.get().cloneAndSubtract(subtractAmount);
            if (!oldStackCopy.isEmpty()) {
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
        if (stack.isEmpty()) {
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
        if (!itemStack.isEmpty() && itemStack.getCount() > this.getMaxStackSize()) {
            itemStack.setCount(this.getMaxStackSize());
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
    
    public void setProperty(final int idx, final int value) {
    }
    
    public int h() {
        return 0;
    }
    
    public List<ItemStack> getContents() {
        final List<ItemStack> paddingOne = (List<ItemStack>)NonNullList.a(45 - this.storageContents.size() - this.armourContents.size() - this.offHand.size() - 1, (Object)InvseeImpl.EMPTY_STACK);
        final List<ItemStack> paddingTwo = (List<ItemStack>)NonNullList.a(9 - this.personalContents.size(), (Object)InvseeImpl.EMPTY_STACK);
        return new ConcatList<ItemStack>((List<ItemStack>)this.storageContents, new ConcatList<ItemStack>((List<ItemStack>)this.armourContents, new ConcatList<ItemStack>((List<ItemStack>)this.offHand, new ConcatList<ItemStack>(new SingletonList<ItemStack>(this.onCursor), new ConcatList<ItemStack>(paddingOne, new ConcatList<ItemStack>(this.personalContents, paddingTwo))))));
    }
    
    public void onOpen(final CraftHumanEntity who) {
        super.onOpen((HumanEntity)who);
    }
    
    public void onClose(final CraftHumanEntity who) {
        super.onClose((HumanEntity)who);
    }
    
    public void clear() {
        this.storageContents.clear();
        this.armourContents.clear();
        this.offHand.clear();
        this.onCursor.set(InvseeImpl.EMPTY_STACK);
        this.personalContents.clear();
        if (this.personalContents != this.playerCraftingContents) {
            this.playerCraftingContents.clear();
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
