// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_16_R3;

import com.mojang.datafixers.types.Type;
import java.util.function.Supplier;
import com.mojang.datafixers.types.constant.EmptyPart;
import java.util.Set;
import net.minecraft.server.v1_16_R3.Container;
import net.minecraft.server.v1_16_R3.ChatMessage;
import org.bukkit.craftbukkit.v1_16_R3.util.CraftChatMessage;
import com.janboerman.invsee.spigot.api.target.Target;
import net.minecraft.server.v1_16_R3.IChatBaseComponent;
import org.bukkit.Location;
import org.bukkit.craftbukkit.v1_16_R3.entity.CraftHumanEntity;
import com.janboerman.invsee.utils.ConcatList;
import com.janboerman.invsee.utils.SingletonList;
import org.bukkit.entity.Player;
import java.util.Iterator;
import net.minecraft.server.v1_16_R3.PlayerInventory;
import com.janboerman.invsee.utils.UUIDHelper;
import net.minecraft.server.v1_16_R3.EntityHuman;
import java.util.ArrayList;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.entity.HumanEntity;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.api.CreationOptions;
import java.util.List;
import com.janboerman.invsee.utils.Ref;
import net.minecraft.server.v1_16_R3.ItemStack;
import net.minecraft.server.v1_16_R3.NonNullList;
import java.util.UUID;
import net.minecraft.server.v1_16_R3.TileEntityTypes;
import com.janboerman.invsee.spigot.internal.inventory.ShallowCopy;
import net.minecraft.server.v1_16_R3.TileEntityContainer;

public class MainNmsInventory extends TileEntityContainer implements ShallowCopy<MainNmsInventory>
{
    private static final TileEntityTypes TileEntityTypeFakePlayerInventory;
    protected final UUID spectatedPlayerUuid;
    protected final String spectatedPlayerName;
    protected NonNullList<ItemStack> storageContents;
    protected NonNullList<ItemStack> armourContents;
    protected NonNullList<ItemStack> offHand;
    protected Ref<ItemStack> onCursor;
    protected List<ItemStack> playerCraftingContents;
    protected List<ItemStack> personalContents;
    private MainBukkitInventory bukkit;
    protected CreationOptions<PlayerInventorySlot> creationOptions;
    private int maxStack;
    private final List<HumanEntity> transaction;
    protected InventoryHolder owner;
    
    private MainNmsInventory() {
        super(MainNmsInventory.TileEntityTypeFakePlayerInventory);
        this.maxStack = 64;
        this.transaction = new ArrayList<HumanEntity>();
        this.spectatedPlayerUuid = null;
        this.spectatedPlayerName = null;
    }
    
    protected MainNmsInventory(final EntityHuman target, final CreationOptions<PlayerInventorySlot> creationOptions) {
        super(MainNmsInventory.TileEntityTypeFakePlayerInventory);
        this.maxStack = 64;
        this.transaction = new ArrayList<HumanEntity>();
        this.spectatedPlayerUuid = UUIDHelper.copy(target.getUniqueID());
        this.spectatedPlayerName = target.getName();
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
        final List contents = target.defaultContainer.j().getContents();
        this.playerCraftingContents = contents;
        this.personalContents = contents;
        this.creationOptions = creationOptions;
    }
    
    public MainBukkitInventory bukkit() {
        return (this.bukkit == null) ? (this.bukkit = new MainBukkitInventory(this)) : this.bukkit;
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
    
    public int getMaxStackSize() {
        return this.maxStack;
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
    
    public List<ItemStack> getContents() {
        final List<ItemStack> paddingOne = (List<ItemStack>)NonNullList.a(45 - this.storageContents.size() - this.armourContents.size() - this.offHand.size() - 1, (Object)InvseeImpl.EMPTY_STACK);
        final List<ItemStack> paddingTwo = (List<ItemStack>)NonNullList.a(9 - this.personalContents.size(), (Object)InvseeImpl.EMPTY_STACK);
        return new ConcatList<ItemStack>((List<ItemStack>)this.storageContents, new ConcatList<ItemStack>((List<ItemStack>)this.armourContents, new ConcatList<ItemStack>((List<ItemStack>)this.offHand, new ConcatList<ItemStack>(new SingletonList<ItemStack>(this.onCursor), new ConcatList<ItemStack>(paddingOne, new ConcatList<ItemStack>(this.personalContents, paddingTwo))))));
    }
    
    public void onOpen(final CraftHumanEntity who) {
        this.transaction.add((HumanEntity)who);
    }
    
    public void onClose(final CraftHumanEntity who) {
        this.transaction.remove(who);
    }
    
    public List<HumanEntity> getViewers() {
        return this.transaction;
    }
    
    public InventoryHolder getOwner() {
        return this.owner;
    }
    
    public void setMaxStackSize(final int maxStack) {
        this.maxStack = maxStack;
    }
    
    public Location getLocation() {
        return null;
    }
    
    public void clear() {
        this.storageContents.clear();
        this.armourContents.clear();
        this.offHand.clear();
        this.onCursor.set(InvseeImpl.EMPTY_STACK);
        this.playerCraftingContents.clear();
    }
    
    public IChatBaseComponent getScoreboardDisplayName() {
        return CraftChatMessage.fromStringOrNull(this.creationOptions.getTitle().titleFor(Target.byGameProfile(this.spectatedPlayerUuid, this.spectatedPlayerName)));
    }
    
    protected IChatBaseComponent getContainerName() {
        return (IChatBaseComponent)new ChatMessage("minecraft:generic_9x6");
    }
    
    protected Container createContainer(final int containerId, final PlayerInventory playerInventory) {
        return new MainNmsContainer(containerId, this, playerInventory, playerInventory.player, this.creationOptions);
    }
    
    public boolean e(final EntityHuman entityhuman) {
        return true;
    }
    
    public boolean func_191420_l() {
        return this.isEmpty();
    }
    
    public ItemStack func_70301_a(final int idx) {
        return this.getItem(idx);
    }
    
    public int func_70302_i_() {
        return this.getSize();
    }
    
    public ItemStack func_70298_a(final int slot, final int subtractAmount) {
        return this.splitStack(slot, subtractAmount);
    }
    
    public ItemStack func_70304_b(final int slot) {
        return this.splitWithoutUpdate(slot);
    }
    
    public void func_70299_a(final int slot, final ItemStack itemStack) {
        this.setItem(slot, itemStack);
    }
    
    public int func_70297_j_() {
        return this.getMaxStackSize();
    }
    
    public void func_70296_d() {
        this.update();
    }
    
    public boolean func_70300_a(final EntityHuman playerEntity) {
        return this.a(playerEntity);
    }
    
    static {
        TileEntityTypeFakePlayerInventory = new TileEntityTypes((Supplier)MainNmsInventory::new, (Set)Set.of(), (Type)new EmptyPart());
    }
}
