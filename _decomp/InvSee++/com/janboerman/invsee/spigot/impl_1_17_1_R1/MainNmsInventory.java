// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_17_1_R1;

import com.janboerman.invsee.spigot.api.SpectatorInventory;
import org.bukkit.craftbukkit.v1_17_R1.entity.CraftHumanEntity;
import java.util.Iterator;
import com.janboerman.invsee.utils.ConcatList;
import com.janboerman.invsee.utils.SingletonList;
import org.bukkit.craftbukkit.v1_17_R1.util.CraftChatMessage;
import com.janboerman.invsee.spigot.api.target.Target;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.world.inventory.Container;
import net.minecraft.world.entity.player.PlayerInventory;
import java.util.ArrayList;
import com.janboerman.invsee.spigot.api.CreationOptions;
import net.minecraft.world.entity.player.EntityHuman;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.entity.HumanEntity;
import java.util.List;
import com.janboerman.invsee.utils.Ref;
import net.minecraft.world.item.ItemStack;
import net.minecraft.core.NonNullList;
import java.util.UUID;
import net.minecraft.world.ITileInventory;
import net.minecraft.world.IInventory;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.internal.inventory.AbstractNmsInventory;

class MainNmsInventory extends AbstractNmsInventory<PlayerInventorySlot, MainBukkitInventory, MainNmsInventory> implements IInventory, ITileInventory
{
    protected final UUID targetPlayerUuid;
    protected final String targetPlayerName;
    protected NonNullList<ItemStack> storageContents;
    protected NonNullList<ItemStack> armourContents;
    protected NonNullList<ItemStack> offHand;
    protected Ref<ItemStack> onCursor;
    protected List<ItemStack> craftingContents;
    protected List<ItemStack> personalContents;
    private int maxStack;
    private final List<HumanEntity> transaction;
    protected InventoryHolder owner;
    
    MainNmsInventory(final EntityHuman target, final CreationOptions<PlayerInventorySlot> creationOptions) {
        super(target.getUniqueID(), target.getName(), creationOptions);
        this.maxStack = 64;
        this.transaction = new ArrayList<HumanEntity>();
        this.targetPlayerUuid = target.getUniqueID();
        this.targetPlayerName = target.getName();
        final PlayerInventory inv = target.getInventory();
        this.storageContents = (NonNullList<ItemStack>)inv.h;
        this.armourContents = (NonNullList<ItemStack>)inv.i;
        this.offHand = (NonNullList<ItemStack>)inv.j;
        this.onCursor = new Ref<ItemStack>() {
            @Override
            public void set(final ItemStack item) {
                target.bV.setCarried(item);
            }
            
            @Override
            public ItemStack get() {
                return target.bV.getCarried();
            }
        };
        final List contents = target.bU.q().getContents();
        this.craftingContents = contents;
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
        this.craftingContents = from.craftingContents;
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
        final int offHandSize = this.offHand.size();
        if (storageSize + armourSize <= slot && slot < storageSize + armourSize + offHandSize) {
            final int idx3 = slot - storageSize - armourSize;
            return Ref.ofList(idx3, (List<ItemStack>)this.offHand);
        }
        if (storageSize + armourSize + offHandSize == slot) {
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
    
    public void clear() {
        this.storageContents.clear();
        this.armourContents.clear();
        this.offHand.clear();
        this.onCursor.set(ItemStack.b);
        this.personalContents.clear();
        if (this.craftingContents != this.personalContents) {
            this.craftingContents.clear();
        }
    }
    
    public Container createMenu(final int containerId, final PlayerInventory playerInventory, final EntityHuman viewer) {
        return new MainNmsContainer(containerId, this, playerInventory, viewer, (CreationOptions<PlayerInventorySlot>)this.creationOptions);
    }
    
    public IChatBaseComponent getScoreboardDisplayName() {
        return CraftChatMessage.fromStringOrNull(this.creationOptions.getTitle().titleFor(Target.byGameProfile(this.targetPlayerUuid, this.targetPlayerName)));
    }
    
    public int getSize() {
        return 54;
    }
    
    public List<ItemStack> getContents() {
        final List<ItemStack> paddingOne = (List<ItemStack>)NonNullList.a(45 - this.storageContents.size() - this.armourContents.size() - this.offHand.size() - 1, (Object)ItemStack.b);
        final List<ItemStack> paddingTwo = (List<ItemStack>)NonNullList.a(9 - this.personalContents.size(), (Object)ItemStack.b);
        return new ConcatList<ItemStack>((List<ItemStack>)this.storageContents, new ConcatList<ItemStack>((List<ItemStack>)this.armourContents, new ConcatList<ItemStack>((List<ItemStack>)this.offHand, new ConcatList<ItemStack>(new SingletonList<ItemStack>(this.onCursor), new ConcatList<ItemStack>(paddingOne, new ConcatList<ItemStack>(this.personalContents, paddingTwo))))));
    }
    
    public ItemStack getItem(final int slot) {
        final Ref<ItemStack> ref = this.decideWhichItem(slot);
        if (ref == null) {
            return ItemStack.b;
        }
        return ref.get();
    }
    
    public boolean isEmpty() {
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
    
    public void onClose(final CraftHumanEntity bukkitPlayer) {
        this.transaction.remove(bukkitPlayer);
    }
    
    public void onOpen(final CraftHumanEntity bukkitPlayer) {
        this.transaction.add((HumanEntity)bukkitPlayer);
    }
    
    public ItemStack splitStack(final int slot, final int amount) {
        final Ref<ItemStack> ref = this.decideWhichItem(slot);
        if (ref == null) {
            return ItemStack.b;
        }
        final ItemStack stack = ref.get();
        if (!stack.isEmpty() && amount > 0) {
            final ItemStack oldStackCopy = ref.get().cloneAndSubtract(amount);
            if (!oldStackCopy.isEmpty()) {
                this.update();
            }
            return oldStackCopy;
        }
        return ItemStack.b;
    }
    
    public ItemStack splitWithoutUpdate(final int slot) {
        final Ref<ItemStack> ref = this.decideWhichItem(slot);
        if (ref == null) {
            return ItemStack.b;
        }
        final ItemStack stack = ref.get();
        if (stack.isEmpty()) {
            return ItemStack.b;
        }
        ref.set(ItemStack.b);
        return stack;
    }
    
    public void update() {
    }
    
    public void setItem(final int slot, final ItemStack stack) {
        final Ref<ItemStack> ref = this.decideWhichItem(slot);
        if (ref == null) {
            return;
        }
        ref.set(stack);
        if (!stack.isEmpty() && stack.getCount() > this.getMaxStackSize()) {
            stack.setCount(this.getMaxStackSize());
        }
        this.update();
    }
    
    public boolean a(final EntityHuman arg0) {
        return true;
    }
}
