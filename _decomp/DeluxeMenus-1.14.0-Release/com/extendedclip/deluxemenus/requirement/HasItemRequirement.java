// 
// Decompiled by Procyon v0.6.0
// 

package com.extendedclip.deluxemenus.requirement;

import java.util.stream.Stream;
import java.util.List;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Objects;
import com.extendedclip.deluxemenus.utils.StringUtils;
import com.extendedclip.deluxemenus.utils.VersionHelper;
import org.bukkit.inventory.ItemStack;
import com.extendedclip.deluxemenus.DeluxeMenus;
import org.bukkit.Material;
import com.extendedclip.deluxemenus.menu.MenuHolder;
import com.extendedclip.deluxemenus.requirement.wrappers.ItemWrapper;

public class HasItemRequirement extends Requirement
{
    private final ItemWrapper wrapper;
    private final boolean invert;
    
    public HasItemRequirement(final ItemWrapper wrapper, final boolean invert) {
        this.wrapper = wrapper;
        this.invert = invert;
    }
    
    @Override
    public boolean evaluate(final MenuHolder holder) {
        final String materialName = holder.setPlaceholders(this.wrapper.getMaterial()).toUpperCase();
        final Material material = DeluxeMenus.MATERIALS.get(materialName);
        if (material == null) {
            return this.invert;
        }
        if (material == Material.AIR) {
            return this.invert == (holder.getViewer().getInventory().firstEmpty() == -1);
        }
        final ItemStack[] armor = (ItemStack[])(this.wrapper.checkArmor() ? holder.getViewer().getInventory().getArmorContents() : null);
        final ItemStack[] offHand = (ItemStack[])(this.wrapper.checkOffhand() ? holder.getViewer().getInventory().getExtraContents() : null);
        final ItemStack[] inventory = holder.getViewer().getInventory().getStorageContents();
        int total = 0;
        for (final ItemStack itemToCheck : inventory) {
            if (this.isRequiredItem(itemToCheck, holder, material)) {
                total += itemToCheck.getAmount();
            }
        }
        if (offHand != null) {
            for (final ItemStack itemToCheck : offHand) {
                if (this.isRequiredItem(itemToCheck, holder, material)) {
                    total += itemToCheck.getAmount();
                }
            }
        }
        if (armor != null) {
            for (final ItemStack itemToCheck : armor) {
                if (this.isRequiredItem(itemToCheck, holder, material)) {
                    total += itemToCheck.getAmount();
                }
            }
        }
        return this.invert == total < this.wrapper.getAmount();
    }
    
    private boolean isRequiredItem(final ItemStack itemToCheck, final MenuHolder holder, final Material material) {
        if (itemToCheck == null || itemToCheck.getType() == Material.AIR) {
            return false;
        }
        if (this.wrapper.getMaterial() != null && itemToCheck.getType() != material) {
            return false;
        }
        if (this.wrapper.hasData() && itemToCheck.getDurability() != this.wrapper.getData()) {
            return false;
        }
        final ItemMeta metaToCheck = itemToCheck.getItemMeta();
        if (this.wrapper.isStrict()) {
            if (metaToCheck != null) {
                return (!VersionHelper.IS_CUSTOM_MODEL_DATA || !metaToCheck.hasCustomModelData()) && !metaToCheck.hasLore() && !metaToCheck.hasDisplayName();
            }
        }
        else {
            if ((this.wrapper.getCustomData() != 0 || this.wrapper.getName() != null || this.wrapper.getLore() != null) && metaToCheck == null) {
                return false;
            }
            if (this.wrapper.getCustomData() != 0 && VersionHelper.IS_CUSTOM_MODEL_DATA) {
                if (!metaToCheck.hasCustomModelData()) {
                    return false;
                }
                if (metaToCheck.getCustomModelData() != this.wrapper.getCustomData()) {
                    return false;
                }
            }
            if (this.wrapper.getName() != null) {
                if (!metaToCheck.hasDisplayName()) {
                    return false;
                }
                final String name = StringUtils.color(holder.setPlaceholders(this.wrapper.getName()));
                final String nameToCheck = StringUtils.color(holder.setPlaceholders(metaToCheck.getDisplayName()));
                if (this.wrapper.checkNameContains() && this.wrapper.checkNameIgnoreCase()) {
                    if (!org.apache.commons.lang3.StringUtils.containsIgnoreCase((CharSequence)nameToCheck, (CharSequence)name)) {
                        return false;
                    }
                }
                else if (this.wrapper.checkNameContains()) {
                    if (!nameToCheck.contains(name)) {
                        return false;
                    }
                }
                else if (this.wrapper.checkNameIgnoreCase()) {
                    if (!nameToCheck.equalsIgnoreCase(name)) {
                        return false;
                    }
                }
                else if (!nameToCheck.equals(name)) {
                    return false;
                }
            }
            if (this.wrapper.getLoreList() != null) {
                final List<String> loreX = metaToCheck.getLore();
                if (loreX == null) {
                    return false;
                }
                final Stream<Object> stream = this.wrapper.getLoreList().stream();
                Objects.requireNonNull(holder);
                final String lore = stream.map((Function<? super Object, ?>)holder::setPlaceholders).map((Function<? super Object, ?>)StringUtils::color).collect((Collector<? super Object, ?, String>)Collectors.joining("&&"));
                final Stream<Object> stream2 = loreX.stream();
                Objects.requireNonNull(holder);
                final String loreToCheck = stream2.map((Function<? super Object, ?>)holder::setPlaceholders).map((Function<? super Object, ?>)StringUtils::color).collect((Collector<? super Object, ?, String>)Collectors.joining("&&"));
                if (this.wrapper.checkLoreContains() && this.wrapper.checkLoreIgnoreCase()) {
                    if (!org.apache.commons.lang3.StringUtils.containsIgnoreCase((CharSequence)loreToCheck, (CharSequence)lore)) {
                        return false;
                    }
                }
                else if (this.wrapper.checkLoreContains()) {
                    if (!loreToCheck.contains(lore)) {
                        return false;
                    }
                }
                else if (this.wrapper.checkLoreIgnoreCase()) {
                    if (!loreToCheck.equalsIgnoreCase(lore)) {
                        return false;
                    }
                }
                else if (!loreToCheck.equals(lore)) {
                    return false;
                }
            }
            if (this.wrapper.getLore() != null) {
                final List<String> loreX = metaToCheck.getLore();
                if (loreX == null) {
                    return false;
                }
                final String lore = StringUtils.color(holder.setPlaceholders(this.wrapper.getLore()));
                final Stream<Object> stream3 = loreX.stream();
                Objects.requireNonNull(holder);
                final String loreToCheck = stream3.map((Function<? super Object, ?>)holder::setPlaceholders).map((Function<? super Object, ?>)StringUtils::color).collect((Collector<? super Object, ?, String>)Collectors.joining("&&"));
                if (this.wrapper.checkLoreContains() && this.wrapper.checkLoreIgnoreCase()) {
                    return org.apache.commons.lang3.StringUtils.containsIgnoreCase((CharSequence)loreToCheck, (CharSequence)lore);
                }
                if (this.wrapper.checkLoreContains()) {
                    return loreToCheck.contains(lore);
                }
                if (this.wrapper.checkLoreIgnoreCase()) {
                    return loreToCheck.equalsIgnoreCase(lore);
                }
                return loreToCheck.equals(lore);
            }
        }
        return true;
    }
}
