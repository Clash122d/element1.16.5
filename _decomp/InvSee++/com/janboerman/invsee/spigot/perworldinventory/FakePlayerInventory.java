// 
// Decompiled by Procyon v0.6.0
// 

package com.janboerman.invsee.spigot.perworldinventory;

import org.bukkit.entity.Entity;
import java.util.Spliterators;
import java.util.Spliterator;
import java.util.function.Consumer;
import org.bukkit.inventory.EquipmentSlot;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.NotNull;
import java.util.Arrays;
import org.bukkit.inventory.InventoryHolder;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.inventory.PlayerInventory;

public class FakePlayerInventory extends FakeInventory implements PlayerInventory, EntityEquipment
{
    private float itemInHandDropChance;
    private float itemInMainHandDropChance;
    private float itemInOffHandDropChance;
    private float helmetDropChance;
    private float chestPlateDropChance;
    private float leggingsDropChance;
    private float bootsDropChance;
    private int mainHandIndex;
    
    public FakePlayerInventory(final ItemStack[] items, final HumanEntity player) {
        super(InventoryType.PLAYER, items, (InventoryHolder)player);
        final float itemInHandDropChance = 1.0f;
        this.itemInOffHandDropChance = itemInHandDropChance;
        this.itemInMainHandDropChance = itemInHandDropChance;
        this.itemInHandDropChance = itemInHandDropChance;
        final float n = 1.0f;
        this.bootsDropChance = n;
        this.leggingsDropChance = n;
        this.chestPlateDropChance = n;
        this.helmetDropChance = n;
        assert items.length == 41 : "player inventory items length must equal 41!";
    }
    
    @Override
    public ItemStack[] getStorageContents() {
        return Arrays.copyOf(this.items, 36);
    }
    
    @Override
    public void setStorageContents(final ItemStack[] itemStacks) {
        System.arraycopy(itemStacks, 0, this.items, 0, 36);
    }
    
    @NotNull
    public ItemStack getItemInMainHand() {
        return this.items[this.mainHandIndex];
    }
    
    public void setItemInMainHand(@Nullable final ItemStack itemStack) {
        this.items[this.mainHandIndex] = itemStack;
    }
    
    public void setItemInMainHand(@Nullable final ItemStack itemStack, final boolean silent) {
        this.setItemInMainHand(itemStack);
    }
    
    @NotNull
    public ItemStack[] getArmorContents() {
        return Arrays.copyOfRange(this.items, 36, 40);
    }
    
    @NotNull
    public ItemStack[] getExtraContents() {
        return Arrays.copyOfRange(this.items, 40, 41);
    }
    
    public void setExtraContents(@Nullable final ItemStack[] itemStacks) {
        System.arraycopy(itemStacks, 0, this.items, 40, 1);
    }
    
    @NotNull
    public ItemStack getItemInOffHand() {
        return this.items[40];
    }
    
    public void setItemInOffHand(@Nullable final ItemStack itemStack) {
        this.items[40] = itemStack;
    }
    
    public void setItemInOffHand(@Nullable final ItemStack itemStack, final boolean silent) {
        this.setItemInOffHand(itemStack);
    }
    
    @Nullable
    public ItemStack getHelmet() {
        return this.items[39];
    }
    
    public void setHelmet(@Nullable final ItemStack itemStack) {
        this.items[39] = itemStack;
    }
    
    public void setHelmet(@Nullable final ItemStack itemStack, final boolean silent) {
        this.setHelmet(itemStack);
    }
    
    @Nullable
    public ItemStack getChestplate() {
        return this.items[38];
    }
    
    public void setChestplate(@Nullable final ItemStack itemStack) {
        this.items[38] = itemStack;
    }
    
    public void setChestplate(@Nullable final ItemStack itemStack, final boolean silent) {
        this.setChestplate(itemStack);
    }
    
    @Nullable
    public ItemStack getLeggings() {
        return this.items[37];
    }
    
    public void setLeggings(@Nullable final ItemStack itemStack) {
        this.items[37] = itemStack;
    }
    
    public void setLeggings(@Nullable final ItemStack itemStack, final boolean silent) {
        this.setLeggings(itemStack);
    }
    
    @Nullable
    public ItemStack getBoots() {
        return this.items[36];
    }
    
    public void setBoots(@Nullable final ItemStack itemStack) {
        this.items[36] = itemStack;
    }
    
    public void setBoots(@Nullable final ItemStack itemStack, final boolean silent) {
        this.setBoots(itemStack);
    }
    
    public void setItem(@NotNull final EquipmentSlot equipmentSlot, @Nullable final ItemStack itemStack) {
        switch (equipmentSlot) {
            case FEET: {
                this.setBoots(itemStack);
                break;
            }
            case LEGS: {
                this.setLeggings(itemStack);
                break;
            }
            case CHEST: {
                this.setChestplate(itemStack);
                break;
            }
            case HEAD: {
                this.setHelmet(itemStack);
                break;
            }
            case OFF_HAND: {
                this.setItemInOffHand(itemStack);
                break;
            }
            case HAND: {
                this.setItemInMainHand(itemStack);
                break;
            }
        }
    }
    
    public void setItem(@NotNull final EquipmentSlot equipmentSlot, @Nullable final ItemStack itemStack, final boolean silent) {
        this.setItem(equipmentSlot, itemStack);
    }
    
    @NotNull
    public ItemStack getItem(@NotNull final EquipmentSlot equipmentSlot) {
        switch (equipmentSlot) {
            case FEET: {
                return this.getBoots();
            }
            case LEGS: {
                return this.getLeggings();
            }
            case CHEST: {
                return this.getChestplate();
            }
            case HEAD: {
                return this.getHelmet();
            }
            case OFF_HAND: {
                return this.getItemInOffHand();
            }
            case HAND: {
                return this.getItemInMainHand();
            }
            default: {
                return null;
            }
        }
    }
    
    public void setArmorContents(@Nullable final ItemStack[] itemStacks) {
        System.arraycopy(itemStacks, 0, this.items, 36, 4);
    }
    
    @NotNull
    public ItemStack getItemInHand() {
        return this.getItemInMainHand();
    }
    
    public void setItemInHand(@Nullable final ItemStack itemStack) {
        this.setItemInMainHand(itemStack);
    }
    
    public int getHeldItemSlot() {
        return this.mainHandIndex;
    }
    
    public void setHeldItemSlot(final int i) {
        if (i < 0 || i >= 9) {
            throw new IllegalArgumentException("held item slot must be in range of 0-8 (inclusive)");
        }
        this.mainHandIndex = i;
    }
    
    public void forEach(final Consumer<? super ItemStack> action) {
        for (final ItemStack itemStack : this.items) {
            action.accept(itemStack);
        }
    }
    
    public Spliterator<ItemStack> spliterator() {
        return Spliterators.spliterator(this.items, 16);
    }
    
    public HumanEntity getHolder() {
        return (HumanEntity)super.getHolder();
    }
    
    public float getItemInHandDropChance() {
        return this.itemInHandDropChance;
    }
    
    public void setItemInHandDropChance(final float v) {
        this.setItemInMainHandDropChance(this.itemInHandDropChance = v);
        this.setItemInOffHandDropChance(v);
    }
    
    public float getItemInMainHandDropChance() {
        return this.itemInMainHandDropChance;
    }
    
    public void setItemInMainHandDropChance(final float v) {
        this.itemInMainHandDropChance = v;
    }
    
    public float getItemInOffHandDropChance() {
        return this.itemInOffHandDropChance;
    }
    
    public void setItemInOffHandDropChance(final float v) {
        this.itemInOffHandDropChance = v;
    }
    
    public float getHelmetDropChance() {
        return this.helmetDropChance;
    }
    
    public void setHelmetDropChance(final float v) {
        this.helmetDropChance = v;
    }
    
    public float getChestplateDropChance() {
        return this.chestPlateDropChance;
    }
    
    public void setChestplateDropChance(final float v) {
        this.chestPlateDropChance = v;
    }
    
    public float getLeggingsDropChance() {
        return this.leggingsDropChance;
    }
    
    public void setLeggingsDropChance(final float v) {
        this.leggingsDropChance = v;
    }
    
    public float getBootsDropChance() {
        return this.bootsDropChance;
    }
    
    public void setBootsDropChance(final float v) {
        this.bootsDropChance = v;
    }
}
