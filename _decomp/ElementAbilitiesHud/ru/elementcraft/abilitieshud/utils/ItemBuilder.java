// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.abilitieshud.utils;

import org.bukkit.potion.PotionEffect;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.Color;
import org.bukkit.material.Colorable;
import org.bukkit.DyeColor;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.Collection;
import java.util.stream.Stream;
import java.util.function.Function;
import java.util.List;
import net.kyori.adventure.text.Component;
import org.bukkit.material.MaterialData;
import org.bukkit.enchantments.Enchantment;
import java.util.Set;
import java.util.function.Consumer;
import java.util.Objects;
import java.util.Arrays;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.inventory.meta.SpawnEggMeta;
import org.bukkit.entity.EntityType;
import org.bukkit.potion.PotionType;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionData;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;

public class ItemBuilder
{
    private final ItemStack itemStack;
    
    private ItemBuilder(final String input) {
        final String[] args = input.split(":");
        if (args.length < 1 || args.length > 2) {
            throw new IllegalArgumentException("\u041d\u0435\u0432\u0435\u0440\u043d\u044b\u0439 \u0444\u043e\u0440\u043c\u0430\u0442 \u043c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u0430: " + input);
        }
        String name = args[0];
        final String meta = (args.length > 1) ? args[1] : null;
        name = name.toUpperCase().replace(" ", "_");
        if (name.equals("HEAD")) {
            if (meta == null) {
                throw new IllegalArgumentException("\u041d\u0435 \u0443\u043a\u0430\u0437\u0430\u043d \u0432\u043b\u0430\u0434\u0435\u043b\u0435\u0446 \u0433\u043e\u043b\u043e\u0432\u044b \u043c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u0430: " + input);
            }
            if (meta.length() <= 16) {
                this.itemStack = HeadUtil.getHeadByName(meta);
            }
            else {
                this.itemStack = HeadUtil.getHeadByValue(meta);
            }
        }
        else {
            final Material material = Material.getMaterial(name);
            if (material == null) {
                throw new IllegalArgumentException("\u041d\u0438\u0437\u0432\u0435\u0441\u0442\u043d\u043e\u0435 \u043d\u0430\u0437\u0432\u0430\u043d\u0438\u0435 \u043c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u0430: " + input);
            }
            if (material != Material.AIR) {
                short damage;
                if (meta == null) {
                    damage = 0;
                }
                else {
                    try {
                        damage = Short.parseShort(meta);
                    }
                    catch (final NumberFormatException ex) {
                        throw new IllegalArgumentException("\u041c\u0435\u0442\u0430 \u043c\u0430\u0442\u0435\u0440\u0438\u0430\u043b\u0430 \u043d\u0435 \u044f\u0432\u044f\u043b\u0435\u0442\u0441\u044f \u0446\u0435\u043b\u044b\u043c \u0447\u0438\u0441\u043b\u043e\u043c: " + input);
                    }
                }
                this.itemStack = new ItemStack(material, 1, damage);
                return;
            }
            if (meta != null) {
                throw new IllegalArgumentException("\u041c\u0430\u0442\u0435\u0440\u0438\u0430\u043b \u0432\u043e\u0437\u0434\u0443\u0445\u0430 \u043d\u0435 \u043c\u043e\u0436\u0435\u0442 \u0441\u043e\u0434\u0435\u0440\u0436\u0430\u0442\u044c \u043c\u0435\u0442\u0443: " + input);
            }
            this.itemStack = new ItemStack(Material.AIR);
        }
    }
    
    private ItemBuilder(final ItemStack is) {
        this.itemStack = is;
    }
    
    private ItemBuilder(final Material material) {
        this.itemStack = new ItemStack(material, 1);
    }
    
    private ItemBuilder(final Material material, final ItemMeta im) {
        (this.itemStack = new ItemStack(material, 1)).setItemMeta(im);
    }
    
    public static ItemBuilder newBuilder(final String id) {
        return new ItemBuilder(id);
    }
    
    public static ItemBuilder newBuilder(final Material material) {
        return new ItemBuilder(material);
    }
    
    public static ItemBuilder newBuilder(final ItemStack item) {
        return new ItemBuilder(item);
    }
    
    public ItemBuilder setPotionData(final PotionData data) {
        final ItemMeta meta = this.itemStack.getItemMeta();
        if (meta instanceof final PotionMeta potionMeta) {
            potionMeta.setBasePotionData(data);
            this.itemStack.setItemMeta(meta);
        }
        return this;
    }
    
    public ItemBuilder setPotionData(final PotionType type) {
        return this.setPotionData(type, false, false);
    }
    
    public ItemBuilder setEggType(final EntityType entityType) {
        final ItemMeta meta = this.itemStack.getItemMeta();
        if (meta instanceof final SpawnEggMeta spawnEggMeta) {
            spawnEggMeta.setSpawnedType(entityType);
            this.itemStack.setItemMeta(meta);
        }
        return this;
    }
    
    public ItemBuilder setPotionData(final PotionType type, final boolean extended, final boolean upgraded) {
        return this.setPotionData(new PotionData(type, extended, upgraded));
    }
    
    public ItemBuilder setAmount(final int amount) {
        this.itemStack.setAmount(Math.min(amount, 64));
        return this;
    }
    
    public ItemBuilder removeFlags() {
        final ItemMeta itemMeta = this.itemStack.getItemMeta();
        Arrays.stream(ItemFlag.values()).forEach(xva$0 -> itemMeta.addItemFlags(new ItemFlag[] { xva$0 }));
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }
    
    public ItemBuilder removeEnchantment() {
        final ItemMeta itemMeta = this.itemStack.getItemMeta();
        final Set keySet = itemMeta.getEnchants().keySet();
        final ItemMeta obj = itemMeta;
        Objects.requireNonNull(obj);
        keySet.forEach(obj::removeEnchant);
        this.itemStack.setItemMeta(itemMeta);
        return this;
    }
    
    public ItemBuilder setUnbreakable() {
        return this.setUnbreakable(true);
    }
    
    public ItemBuilder setUnbreakable(final boolean unbreakable) {
        final ItemMeta itemMeta = this.itemStack.getItemMeta();
        itemMeta.setUnbreakable(unbreakable);
        this.itemStack.setItemMeta(itemMeta);
        this.addFlag(ItemFlag.HIDE_UNBREAKABLE);
        return this;
    }
    
    public ItemBuilder glowing() {
        this.addFlag(ItemFlag.HIDE_ENCHANTS);
        this.itemStack.addUnsafeEnchantment(Enchantment.DIG_SPEED, 1);
        return this;
    }
    
    public ItemBuilder glowing(final boolean glow) {
        if (!glow) {
            this.itemStack.getEnchantments().forEach((enchant, level) -> this.itemStack.removeEnchantment(enchant));
            return this;
        }
        this.addFlag(ItemFlag.HIDE_ENCHANTS);
        this.itemStack.addUnsafeEnchantment(Enchantment.DIG_SPEED, 1);
        return this;
    }
    
    public ItemBuilder addEnchantment(final Enchantment type, final int level) {
        this.itemStack.addUnsafeEnchantment(type, level);
        return this;
    }
    
    public ItemBuilder setDurability(final short durability) {
        this.itemStack.setDurability(durability);
        return this;
    }
    
    public ItemBuilder setData(final MaterialData materialData) {
        this.itemStack.setData(materialData);
        return this;
    }
    
    public ItemBuilder setName(final String name) {
        this.itemStack.editMeta(meta -> meta.setDisplayName((name == null) ? null : StringUtil.colorize(name)));
        return this;
    }
    
    public ItemBuilder setName(final Component component) {
        this.itemStack.editMeta(meta -> meta.displayName(component));
        return this;
    }
    
    public ItemBuilder setLore(final String... lore) {
        if (lore == null) {
            return this.setLore((List<String>)null);
        }
        return this.setLore(Arrays.asList(lore));
    }
    
    public ItemBuilder setLore(final List<String> lore) {
        this.itemStack.editMeta(meta -> meta.setLore((List)((lore == null) ? null : lore.stream().map(StringUtil::colorize).flatMap(str -> Stream.of(str.split("\n"))).toList())));
        return this;
    }
    
    public ItemBuilder setLoreComponents(final Component... lore) {
        if (lore == null) {
            return this.setLoreComponents((List<Component>)null);
        }
        return this.setLoreComponents(Arrays.asList(lore));
    }
    
    public ItemBuilder setLoreComponents(final List<Component> lore) {
        this.itemStack.editMeta(meta -> meta.lore(lore));
        return this;
    }
    
    public ItemBuilder addLore(final String... lore) {
        if (lore == null) {
            return this.addLore((List<String>)null);
        }
        return this.addLore(Arrays.asList(lore));
    }
    
    public ItemBuilder addLore(final List<String> lore) {
        final ItemMeta im = this.itemStack.getItemMeta();
        List<String> oldLore = im.getLore();
        if (oldLore != null) {
            oldLore.addAll((Collection<? extends String>)lore.stream().map((Function<? super Object, ?>)StringUtil::colorize).flatMap(str -> Stream.of(str.split("\n"))).toList());
        }
        else {
            oldLore = ((lore == null) ? null : lore.stream().map((Function<? super Object, ?>)StringUtil::colorize).flatMap(str -> Stream.of(str.split("\n"))).toList());
        }
        im.setLore((List)oldLore);
        this.itemStack.setItemMeta(im);
        return this;
    }
    
    public ItemBuilder addLoreComponents(final Component... lore) {
        if (lore == null) {
            return this.addLoreComponents((List<Component>)null);
        }
        return this.addLoreComponents(Arrays.asList(lore));
    }
    
    public ItemBuilder addLoreComponents(final List<Component> lore) {
        this.itemStack.editMeta(meta -> {
            List<Component> oldLore = meta.lore();
            if (oldLore != null) {
                oldLore.addAll(lore);
            }
            else {
                oldLore = lore;
            }
            meta.lore((List)oldLore);
            return;
        });
        return this;
    }
    
    public ItemBuilder replaceName(final String in, final String out) {
        if (this.itemStack.hasDisplayName()) {
            this.itemStack.editMeta(meta -> meta.setDisplayName(meta.getDisplayName().replace(in, out)));
        }
        return this;
    }
    
    public ItemBuilder replaceLore(final String in, final String out) {
        final ItemMeta im = this.itemStack.getItemMeta();
        final List<String> lore = im.getLore();
        if (lore != null) {
            im.setLore((List)lore.stream().map(line -> line.replace(in, out)).collect((Collector<? super Object, ?, List<? super Object>>)Collectors.toList()));
            this.itemStack.setItemMeta(im);
        }
        return this;
    }
    
    public ItemBuilder addFlag(final ItemFlag... flag) {
        final ItemMeta im = this.itemStack.getItemMeta();
        im.addItemFlags(flag);
        this.itemStack.setItemMeta(im);
        return this;
    }
    
    public ItemBuilder addFlag(final ItemFlag flag) {
        return this.addFlag(new ItemFlag[] { flag });
    }
    
    public ItemBuilder setColor(final DyeColor color) {
        final ItemMeta itemMeta = this.itemStack.getItemMeta();
        if (itemMeta instanceof final Colorable colorable) {
            colorable.setColor(color);
            this.itemStack.setItemMeta(itemMeta);
        }
        return this;
    }
    
    public ItemBuilder setColor(final Color color) {
        final ItemMeta itemMeta = this.itemStack.getItemMeta();
        if (itemMeta instanceof final LeatherArmorMeta leatherArmorMeta) {
            leatherArmorMeta.setColor(color);
            this.itemStack.setItemMeta(itemMeta);
        }
        else if (itemMeta instanceof final PotionMeta potionMeta) {
            potionMeta.setColor(color);
            this.itemStack.setItemMeta(itemMeta);
        }
        return this;
    }
    
    public ItemBuilder addCustomEffect(final PotionEffect effect, final boolean overwrite) {
        final ItemMeta itemMeta = this.itemStack.getItemMeta();
        if (itemMeta instanceof final PotionMeta potionMeta) {
            potionMeta.addCustomEffect(effect, overwrite);
            this.itemStack.setItemMeta(itemMeta);
        }
        return this;
    }
    
    public ItemStack create() {
        return this.itemStack;
    }
}
