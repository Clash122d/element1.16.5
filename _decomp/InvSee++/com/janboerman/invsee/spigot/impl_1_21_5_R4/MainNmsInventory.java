// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.impl_1_21_5_R4;

import com.janboerman.invsee.spigot.api.SpectatorInventory;
import org.bukkit.entity.HumanEntity;
import org.bukkit.craftbukkit.v1_21_R4.entity.CraftHumanEntity;
import java.util.Iterator;
import com.janboerman.invsee.utils.ConcatList;
import com.janboerman.invsee.utils.SingletonList;
import net.minecraft.core.NonNullList;
import org.bukkit.craftbukkit.v1_21_R4.util.CraftChatMessage;
import com.janboerman.invsee.spigot.api.target.Target;
import net.minecraft.network.chat.IChatBaseComponent;
import net.minecraft.world.inventory.Container;
import com.janboerman.invsee.spigot.api.CreationOptions;
import net.minecraft.world.entity.player.EntityHuman;
import java.util.List;
import net.minecraft.world.item.ItemStack;
import com.janboerman.invsee.utils.Ref;
import net.minecraft.world.entity.player.PlayerInventory;
import net.minecraft.world.ITileInventory;
import net.minecraft.world.IInventory;
import com.janboerman.invsee.spigot.api.template.PlayerInventorySlot;
import com.janboerman.invsee.spigot.internal.inventory.AbstractNmsInventory;

class MainNmsInventory extends AbstractNmsInventory<PlayerInventorySlot, MainBukkitInventory, MainNmsInventory> implements IInventory, ITileInventory
{
    protected PlayerInventory nmsPlayerInventory;
    protected Ref<ItemStack> onCursor;
    protected List<ItemStack> craftingContents;
    protected List<ItemStack> personalContents;
    
    protected MainNmsInventory(final EntityHuman target, final CreationOptions<PlayerInventorySlot> creationOptions) {
        super(target.cG(), target.cI(), creationOptions);
        final PlayerInventory inv = target.gj();
        this.nmsPlayerInventory = inv;
        this.onCursor = new Ref<ItemStack>(this) {
            @Override
            public void set(final ItemStack item) {
                target.bR.a(item);
            }
            
            @Override
            public ItemStack get() {
                return target.bR.g();
            }
        };
        final List contents = target.bQ.r().getContents();
        this.craftingContents = contents;
        this.personalContents = contents;
        this.maxStack = inv.ak_();
    }
    
    @Override
    protected MainBukkitInventory createBukkit() {
        return new MainBukkitInventory(this);
    }
    
    public void setMaxStackSize(final int size) {
        this.maxStack = size;
    }
    
    public int ak_() {
        return this.maxStack;
    }
    
    public int defaultMaxStack() {
        return 99;
    }
    
    public void shallowCopyFrom(final MainNmsInventory from) {
        this.setMaxStackSize(from.ak_());
        this.nmsPlayerInventory = from.nmsPlayerInventory;
        this.onCursor = from.onCursor;
        this.craftingContents = from.craftingContents;
        this.personalContents = from.personalContents;
        this.e();
    }
    
    private Ref<ItemStack> decideWhichItem(final int slot) {
        if (0 <= slot && slot < this.nmsPlayerInventory.b()) {
            return new Ref<ItemStack>() {
                @Override
                public void set(final ItemStack itemStack) {
                    MainNmsInventory.this.nmsPlayerInventory.a(slot, itemStack);
                }
                
                @Override
                public ItemStack get() {
                    return MainNmsInventory.this.nmsPlayerInventory.a(slot);
                }
            };
        }
        if (this.nmsPlayerInventory.b() == slot) {
            return this.onCursor;
        }
        if (45 <= slot && slot < 54) {
            final int idx = slot - 45;
            if (idx < this.personalContents.size()) {
                return Ref.ofList(idx, this.personalContents);
            }
        }
        return null;
    }
    
    public void a() {
        this.nmsPlayerInventory.a();
        this.onCursor.set(ItemStack.l);
        this.personalContents.clear();
        if (this.craftingContents != this.personalContents) {
            this.craftingContents.clear();
        }
    }
    
    public Container createMenu(final int containerId, final PlayerInventory playerInventory, final EntityHuman viewer) {
        return new MainNmsContainer(containerId, this, playerInventory, viewer, (CreationOptions<PlayerInventorySlot>)this.creationOptions);
    }
    
    public IChatBaseComponent P_() {
        return CraftChatMessage.fromStringOrNull(this.creationOptions.getTitle().titleFor(Target.byGameProfile(this.targetPlayerUuid, this.targetPlayerName)));
    }
    
    public int b() {
        return 54;
    }
    
    public List<ItemStack> getContents() {
        final List<ItemStack> paddingOne = (List<ItemStack>)NonNullList.a(45 - this.nmsPlayerInventory.b() - 1, (Object)ItemStack.l);
        final List<ItemStack> paddingTwo = (List<ItemStack>)NonNullList.a(9 - this.personalContents.size(), (Object)ItemStack.l);
        return new ConcatList<ItemStack>(this.nmsPlayerInventory.getContents(), new ConcatList<ItemStack>(new SingletonList<ItemStack>(this.onCursor), new ConcatList<ItemStack>(paddingOne, new ConcatList<ItemStack>(this.personalContents, paddingTwo))));
    }
    
    public ItemStack a(final int slot) {
        final Ref<ItemStack> ref = this.decideWhichItem(slot);
        if (ref == null) {
            return ItemStack.l;
        }
        return ref.get();
    }
    
    public boolean c() {
        if (!this.nmsPlayerInventory.c()) {
            return false;
        }
        for (final ItemStack stack : this.personalContents) {
            if (!stack.f()) {
                return false;
            }
        }
        return this.onCursor.get().f();
    }
    
    public void onClose(final CraftHumanEntity bukkitPlayer) {
        super.onClose((HumanEntity)bukkitPlayer);
    }
    
    public void onOpen(final CraftHumanEntity bukkitPlayer) {
        super.onOpen((HumanEntity)bukkitPlayer);
    }
    
    public ItemStack a(final int slot, final int amount) {
        final Ref<ItemStack> ref = this.decideWhichItem(slot);
        if (ref == null) {
            return ItemStack.l;
        }
        final ItemStack stack = ref.get();
        if (!stack.f() && amount > 0) {
            final ItemStack oldStackCopy = ref.get().a(amount);
            if (!oldStackCopy.f()) {
                this.e();
            }
            return oldStackCopy;
        }
        return ItemStack.l;
    }
    
    public ItemStack b(final int slot) {
        final Ref<ItemStack> ref = this.decideWhichItem(slot);
        if (ref == null) {
            return ItemStack.l;
        }
        final ItemStack stack = ref.get();
        if (stack.f()) {
            return ItemStack.l;
        }
        ref.set(ItemStack.l);
        return stack;
    }
    
    public void e() {
    }
    
    public void a(final int slot, final ItemStack stack) {
        final Ref<ItemStack> ref = this.decideWhichItem(slot);
        if (ref == null) {
            return;
        }
        ref.set(stack);
        if (!stack.f() && stack.M() > this.ak_()) {
            stack.e(this.ak_());
        }
        this.e();
    }
    
    public boolean a(final EntityHuman player) {
        return true;
    }
}
