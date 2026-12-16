// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items;

import net.kyori.adventure.text.TranslatableComponent;
import com.saicone.rtag.item.ItemTagStream;
import org.jetbrains.annotations.NotNull;
import net.kyori.adventure.text.Component;
import java.util.List;
import net.kyori.adventure.text.format.TextDecoration;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.function.Consumer;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.Nullable;
import java.util.Iterator;
import org.bukkit.material.MaterialData;
import org.bukkit.Bukkit;
import java.util.EnumSet;
import org.bukkit.Material;

public class ItemStackUtils
{
    @Nullable
    public static Material fromLegacyID(final int ID, final byte Data) {
        for (final Material i : EnumSet.allOf(Material.class)) {
            if (i.getId() == ID) {
                return Bukkit.getUnsafe().fromLegacy(new MaterialData(i, Data));
            }
        }
        return null;
    }
    
    public static ItemStack[] cloneItemStacks(final ItemStack[] itemStacks) {
        final ItemStack[] items = new ItemStack[itemStacks.length];
        for (int index = 0; index < itemStacks.length; ++index) {
            ItemStack item = itemStacks[index];
            if (item != null) {
                item = item.clone();
            }
            items[index] = item;
        }
        return items;
    }
    
    public static void editMeta(final ItemStack itemStack, final Consumer<ItemMeta> editor) {
        if (itemStack == null) {
            return;
        }
        final ItemMeta meta = itemStack.getItemMeta();
        if (meta == null) {
            return;
        }
        itemStack.editMeta((Consumer)editor);
    }
    
    public static ItemStack removeItalicFont(final ItemStack itemStack) {
        if (itemStack == null) {
            return null;
        }
        if (itemStack.lore() == null && !itemStack.getItemMeta().hasDisplayName()) {
            return itemStack;
        }
        if (itemStack.getItemMeta().hasDisplayName()) {
            editMeta(itemStack, meta -> meta.displayName(meta.displayName().decoration(TextDecoration.ITALIC, false)));
        }
        if (itemStack.lore() != null) {
            final List<Component> lore = itemStack.lore().stream().map(x -> x.decoration(TextDecoration.ITALIC, false)).toList();
            itemStack.lore((List)lore);
        }
        return itemStack;
    }
    
    public static boolean isSimilar(@Nullable final ItemStack item1, @Nullable final ItemStack item2, @NotNull final SimilarMode... modes) {
        for (final SimilarMode mode : modes) {
            if (!mode.compare(item1, item2)) {
                return false;
            }
        }
        return true;
    }
    
    @Nullable
    public static String toSNBT(final ItemStack itemStack) {
        if (itemStack == null) {
            return null;
        }
        return ItemTagStream.INSTANCE.toString(itemStack);
    }
    
    @Nullable
    public static ItemStack fromSNBT(final String snbt) {
        if (snbt == null) {
            return null;
        }
        return ItemTagStream.INSTANCE.fromString(snbt);
    }
    
    public static Component getDisplayNameWithoutBrackets(final ItemStack item) {
        if (item == null) {
            return Component.text("null");
        }
        final Component component = item.displayName();
        if (component instanceof final TranslatableComponent tc) {
            if (tc.args().size() == 1) {
                return tc.args().get(0).style(component.style());
            }
        }
        return component;
    }
}
