// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.perworldinventory;

import java.util.Iterator;
import org.bukkit.block.BlockState;
import org.bukkit.entity.Entity;
import org.bukkit.Location;
import java.util.ListIterator;
import java.util.ArrayList;
import java.util.Objects;
import java.util.Arrays;
import org.bukkit.Material;
import java.util.HashMap;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.bukkit.entity.HumanEntity;
import java.util.List;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.Inventory;

public class FakeInventory implements Inventory
{
    protected final InventoryType type;
    protected final ItemStack[] items;
    protected final InventoryHolder holder;
    private int maxStack;
    private List<HumanEntity> viewers;
    
    public FakeInventory(final InventoryType type, final ItemStack[] items, final InventoryHolder holder) {
        this.maxStack = 64;
        this.type = type;
        this.items = items;
        this.holder = holder;
    }
    
    public int getSize() {
        return this.items.length;
    }
    
    public int getMaxStackSize() {
        return this.maxStack;
    }
    
    public void setMaxStackSize(final int i) {
        this.maxStack = i;
    }
    
    @Nullable
    public ItemStack getItem(final int i) {
        return this.items[i];
    }
    
    public void setItem(final int i, @Nullable final ItemStack itemStack) {
        this.items[i] = itemStack;
    }
    
    @NotNull
    public HashMap<Integer, ItemStack> addItem(@NotNull final ItemStack... itemStacks) throws IllegalArgumentException {
        final HashMap<Integer, ItemStack> result = new HashMap<Integer, ItemStack>();
        for (int i = 0; i < itemStacks.length; ++i) {
            ItemStack toAdd = itemStacks[i];
            if (toAdd != null && !toAdd.getType().isAir()) {
                for (int j = 0; j < this.getStorageContents().length; ++j) {
                    final ItemStack inSlot = this.items[j];
                    if (inSlot == null) {
                        this.getStorageContents()[j] = toAdd.clone();
                        toAdd = null;
                        break;
                    }
                    if (inSlot.isSimilar(toAdd)) {
                        final int transferAmount = Math.min(inSlot.getMaxStackSize() - inSlot.getAmount(), toAdd.getAmount());
                        toAdd.setAmount(toAdd.getAmount() - transferAmount);
                        inSlot.setAmount(inSlot.getAmount() + transferAmount);
                        if (toAdd.getAmount() <= 0) {
                            toAdd = null;
                            break;
                        }
                    }
                }
                if (toAdd != null) {
                    result.put(i, toAdd);
                }
            }
        }
        return result;
    }
    
    @NotNull
    public HashMap<Integer, ItemStack> removeItem(@NotNull final ItemStack... itemStacks) throws IllegalArgumentException {
        final HashMap<Integer, ItemStack> result = new HashMap<Integer, ItemStack>();
        for (int i = 0; i < itemStacks.length; ++i) {
            ItemStack toRemove = itemStacks[i];
            if (toRemove != null && !toRemove.getType().isAir()) {
                for (int j = 0; j < this.getStorageContents().length; ++j) {
                    final ItemStack inSlot = this.getStorageContents()[j];
                    if (inSlot != null && inSlot.isSimilar(toRemove)) {
                        final int transferAmount = Math.min(inSlot.getAmount(), toRemove.getAmount());
                        toRemove.setAmount(toRemove.getAmount() - transferAmount);
                        inSlot.setAmount(inSlot.getAmount() - transferAmount);
                        if (inSlot.getAmount() <= 0) {
                            this.getStorageContents()[j] = null;
                        }
                        if (toRemove.getAmount() <= 0) {
                            toRemove = null;
                            break;
                        }
                    }
                }
                if (toRemove != null) {
                    result.put(i, toRemove);
                }
            }
        }
        return result;
    }
    
    @NotNull
    public ItemStack[] getContents() {
        return this.items;
    }
    
    public void setContents(@NotNull final ItemStack[] itemStacks) throws IllegalArgumentException {
        System.arraycopy(itemStacks, 0, this.items, 0, this.items.length);
    }
    
    @NotNull
    public ItemStack[] getStorageContents() {
        return this.items;
    }
    
    public void setStorageContents(@NotNull final ItemStack[] itemStacks) throws IllegalArgumentException {
        System.arraycopy(itemStacks, 0, this.items, 0, this.items.length);
    }
    
    public boolean contains(@NotNull final Material material) throws IllegalArgumentException {
        return Arrays.stream(this.getStorageContents()).anyMatch(i -> material == i.getType());
    }
    
    public boolean contains(@Nullable final ItemStack itemStack) {
        return Arrays.stream(this.getStorageContents()).anyMatch(i -> Objects.equals(i, itemStack));
    }
    
    public boolean contains(@NotNull final Material material, final int i) throws IllegalArgumentException {
        if (i < 1) {
            return true;
        }
        int sum = 0;
        for (final ItemStack stack : this.getStorageContents()) {
            if (stack != null && stack.getType() == material) {
                sum += stack.getAmount();
                if (sum >= i) {
                    return true;
                }
            }
        }
        return false;
    }
    
    public boolean contains(@Nullable final ItemStack itemStack, final int i) {
        if (i < 1 || itemStack == null) {
            return true;
        }
        int sum = 0;
        for (final ItemStack stack : this.getStorageContents()) {
            if (stack != null && stack.isSimilar(itemStack)) {
                sum += stack.getAmount();
            }
        }
        return sum == i;
    }
    
    public boolean containsAtLeast(@Nullable final ItemStack itemStack, final int i) {
        if (i < 1 || itemStack == null) {
            return true;
        }
        int sum = 0;
        for (final ItemStack stack : this.getStorageContents()) {
            if (stack != null && stack.isSimilar(itemStack)) {
                sum += stack.getAmount();
                if (sum >= i) {
                    return true;
                }
            }
        }
        return false;
    }
    
    @NotNull
    public HashMap<Integer, ? extends ItemStack> all(@NotNull final Material material) throws IllegalArgumentException {
        final HashMap<Integer, ItemStack> result = new HashMap<Integer, ItemStack>();
        for (int i = 0; i < this.getStorageContents().length; ++i) {
            final ItemStack stack = this.getStorageContents()[i];
            if (stack != null && stack.getType() == material) {
                result.put(i, stack);
            }
        }
        return result;
    }
    
    @NotNull
    public HashMap<Integer, ? extends ItemStack> all(@Nullable final ItemStack itemStack) {
        final HashMap<Integer, ItemStack> result = new HashMap<Integer, ItemStack>();
        for (int i = 0; i < this.getStorageContents().length; ++i) {
            final ItemStack stack = this.getStorageContents()[i];
            if (Objects.equals(stack, itemStack)) {
                result.put(i, stack);
            }
        }
        return result;
    }
    
    public int first(@NotNull final Material material) throws IllegalArgumentException {
        for (int i = 0; i < this.getStorageContents().length; ++i) {
            final ItemStack stack = this.getStorageContents()[i];
            if (stack != null && stack.getType() == material) {
                return i;
            }
        }
        return -1;
    }
    
    public int first(@NotNull final ItemStack itemStack) {
        for (int i = 0; i < this.getStorageContents().length; ++i) {
            final ItemStack stack = this.getStorageContents()[i];
            if (Objects.equals(stack, itemStack)) {
                return i;
            }
        }
        return -1;
    }
    
    public int firstEmpty() {
        for (int i = 0; i < this.getStorageContents().length; ++i) {
            final ItemStack stack = this.getStorageContents()[i];
            if (stack == null) {
                return i;
            }
        }
        return -1;
    }
    
    public boolean isEmpty() {
        return this.firstEmpty() == -1;
    }
    
    public void remove(@NotNull final Material material) throws IllegalArgumentException {
        for (int i = 0; i < this.getStorageContents().length; ++i) {
            final ItemStack stack = this.getStorageContents()[i];
            if (stack.getType() == material) {
                this.items[i] = null;
            }
        }
    }
    
    public void remove(@NotNull final ItemStack itemStack) {
        for (int i = 0; i < this.getStorageContents().length; ++i) {
            final ItemStack stack = this.getStorageContents()[i];
            if (Objects.equals(itemStack, stack)) {
                this.items[i] = null;
            }
        }
    }
    
    public void clear(final int i) {
        this.getStorageContents()[i] = null;
    }
    
    public void clear() {
        Arrays.fill(this.getStorageContents(), null);
    }
    
    @NotNull
    public List<HumanEntity> getViewers() {
        if (this.viewers == null) {
            this.viewers = new ArrayList<HumanEntity>(1);
        }
        return this.viewers;
    }
    
    @NotNull
    public InventoryType getType() {
        return this.type;
    }
    
    @Nullable
    public InventoryHolder getHolder() {
        return this.holder;
    }
    
    @NotNull
    public ListIterator<ItemStack> iterator() {
        return this.iterator(0);
    }
    
    @NotNull
    public ListIterator<ItemStack> iterator(final int i) {
        return new ListIterator<ItemStack>() {
            int cursor = i;
            
            @Override
            public boolean hasNext() {
                return this.cursor < FakeInventory.this.items.length;
            }
            
            @Override
            public ItemStack next() {
                return FakeInventory.this.items[this.cursor++];
            }
            
            @Override
            public boolean hasPrevious() {
                return this.cursor > 0;
            }
            
            @Override
            public ItemStack previous() {
                final ItemStack[] items = FakeInventory.this.items;
                final int cursor = this.cursor - 1;
                this.cursor = cursor;
                return items[cursor];
            }
            
            @Override
            public int nextIndex() {
                return this.cursor;
            }
            
            @Override
            public int previousIndex() {
                return this.cursor - 1;
            }
            
            @Override
            public void remove() {
                FakeInventory.this.items[this.cursor] = null;
            }
            
            @Override
            public void set(final ItemStack itemStack) {
                FakeInventory.this.items[this.cursor] = itemStack;
            }
            
            @Override
            public void add(final ItemStack itemStack) {
                throw new UnsupportedOperationException("cannot add items to an inventory iterator");
            }
        };
    }
    
    @Nullable
    public Location getLocation() {
        final InventoryHolder inventoryHolder = this.getHolder();
        if (inventoryHolder instanceof Entity) {
            return ((Entity)inventoryHolder).getLocation();
        }
        if (inventoryHolder instanceof BlockState) {
            return ((BlockState)inventoryHolder).getLocation();
        }
        return null;
    }
}
