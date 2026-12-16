// 
// Decompiled by Procyon v0.6.0
// 

package me.realized.duels.util.inventory;

import me.realized.duels.util.EnumUtil;
import org.bukkit.attribute.Attribute;
import org.bukkit.potion.PotionData;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionType;
import org.bukkit.DyeColor;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.inventory.meta.SkullMeta;
import org.bukkit.enchantments.Enchantment;
import java.util.Arrays;
import java.util.List;
import me.realized.duels.util.StringUtil;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.function.Consumer;
import me.realized.duels.util.compat.Items;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public final class ItemBuilder
{
    private final ItemStack result;
    
    private ItemBuilder(final Material type, final int amount, final short durability) {
        Items.setDurability(this.result = new ItemStack(type, amount), durability);
    }
    
    private ItemBuilder(final String type, final int amount, final short durability) {
        this(Material.matchMaterial(type), amount, durability);
    }
    
    private ItemBuilder(final ItemStack item) {
        this.result = item;
    }
    
    public static ItemBuilder of(final Material type) {
        return of(type, 1);
    }
    
    public static ItemBuilder of(final Material type, final int amount) {
        return of(type, amount, (short)0);
    }
    
    public static ItemBuilder of(final Material type, final int amount, final short durability) {
        return new ItemBuilder(type, amount, durability);
    }
    
    public static ItemBuilder of(final String type, final int amount, final short durability) {
        return new ItemBuilder(type, amount, durability);
    }
    
    public static ItemBuilder of(final ItemStack item) {
        return new ItemBuilder(item);
    }
    
    public ItemBuilder editMeta(final Consumer<ItemMeta> consumer) {
        final ItemMeta meta = this.result.getItemMeta();
        consumer.accept(meta);
        this.result.setItemMeta(meta);
        return this;
    }
    
    public ItemBuilder name(final String name) {
        return this.editMeta(meta -> meta.setDisplayName(StringUtil.color(name)));
    }
    
    public ItemBuilder lore(final List<String> lore) {
        return this.editMeta(meta -> meta.setLore((List)StringUtil.color(lore)));
    }
    
    public ItemBuilder lore(final String... lore) {
        return this.lore(Arrays.asList(lore));
    }
    
    public ItemBuilder enchant(final Enchantment enchantment, final int level) {
        this.result.addUnsafeEnchantment(enchantment, level);
        return this;
    }
    
    public ItemBuilder unbreakable() {
        return this.editMeta(meta -> meta.setUnbreakable(true));
    }
    
    public ItemBuilder head(final String owner) {
        return this.editMeta(meta -> {
            if (owner != null && Items.equals(Items.HEAD, this.result)) {
                final SkullMeta skullMeta = (SkullMeta)meta;
                skullMeta.setOwner(owner);
            }
        });
    }
    
    public ItemBuilder leatherArmorColor(final String color) {
        return this.editMeta(meta -> {
            final LeatherArmorMeta leatherArmorMeta = (LeatherArmorMeta)meta;
            if (color != null) {
                leatherArmorMeta.setColor(DyeColor.valueOf(color).getColor());
            }
        });
    }
    
    public ItemBuilder potion(final PotionType type, final boolean extended, final boolean upgraded) {
        final PotionMeta meta = (PotionMeta)this.result.getItemMeta();
        meta.setBasePotionData(new PotionData(type, extended, upgraded));
        this.result.setItemMeta((ItemMeta)meta);
        return this;
    }
    
    public ItemBuilder attribute(final String name, final int operation, final double amount, final String slotName) {
        return this.editMeta(meta -> {
            final Attribute attribute = EnumUtil.getByName(this.attributeNameToEnum(name), Attribute.class);
            if (attribute == null) {
                return;
            }
        });
    }
    
    private String attributeNameToEnum(String name) {
        final int len = name.length();
        int capitalLetterIndex = -1;
        for (int i = 0; i < len; ++i) {
            if (Character.isUpperCase(name.charAt(i))) {
                capitalLetterIndex = i;
                break;
            }
        }
        if (capitalLetterIndex != -1) {
            name = name.substring(0, capitalLetterIndex) + "_" + name.substring(capitalLetterIndex);
        }
        return name.replace(".", "_").toUpperCase();
    }
    
    public ItemStack build() {
        return this.result;
    }
}
