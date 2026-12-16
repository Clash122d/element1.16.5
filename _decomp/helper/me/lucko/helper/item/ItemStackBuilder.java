// 
// Decompiled by Procyon v0.6.0
// 

package me.lucko.helper.item;

import java.util.Set;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.Map;
import org.bukkit.event.inventory.ClickType;
import javax.annotation.Nullable;
import me.lucko.helper.menu.Item;
import org.bukkit.inventory.meta.LeatherArmorMeta;
import org.bukkit.Color;
import org.bukkit.enchantments.Enchantment;
import java.util.Iterator;
import java.util.List;
import me.lucko.helper.text.Text;
import java.util.ArrayList;
import org.bukkit.ChatColor;
import org.bukkit.inventory.meta.ItemMeta;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.ItemFlag;
import me.lucko.helper.utils.annotation.NonnullByDefault;

@NonnullByDefault
public final class ItemStackBuilder
{
    private static final ItemFlag[] ALL_FLAGS;
    private final ItemStack itemStack;
    
    public static ItemStackBuilder of(final Material material) {
        return new ItemStackBuilder(new ItemStack(material)).hideAttributes();
    }
    
    public static ItemStackBuilder of(final ItemStack itemStack) {
        return new ItemStackBuilder(itemStack).hideAttributes();
    }
    
    public static ItemStackBuilder of(final ConfigurationSection config) {
        return ItemStackReader.DEFAULT.read(config);
    }
    
    private ItemStackBuilder(final ItemStack itemStack) {
        this.itemStack = Objects.requireNonNull(itemStack, "itemStack");
    }
    
    public ItemStackBuilder transform(final Consumer<ItemStack> is) {
        is.accept(this.itemStack);
        return this;
    }
    
    public ItemStackBuilder transformMeta(final Consumer<ItemMeta> meta) {
        final ItemMeta m = this.itemStack.getItemMeta();
        if (m != null) {
            meta.accept(m);
            this.itemStack.setItemMeta(m);
        }
        return this;
    }
    
    public ItemStackBuilder name(final String name) {
        return this.transformMeta(meta -> meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name)));
    }
    
    public ItemStackBuilder type(final Material material) {
        return this.transform(itemStack -> itemStack.setType(material));
    }
    
    public ItemStackBuilder lore(final String line) {
        return this.transformMeta(meta -> {
            List lore2 = null;
            if (meta.getLore() == null) {
                new(java.util.ArrayList.class)();
                new ArrayList();
            }
            else {
                lore2 = meta.getLore();
            }
            final List lore = lore2;
            lore.add(Text.colorize(line));
            meta.setLore(lore);
        });
    }
    
    public ItemStackBuilder lore(final String... lines) {
        return this.transformMeta(meta -> {
            List lore2 = null;
            if (meta.getLore() == null) {
                new(java.util.ArrayList.class)();
                new ArrayList();
            }
            else {
                lore2 = meta.getLore();
            }
            final List lore = lore2;
            int i = 0;
            for (int length = lines.length; i < length; ++i) {
                final String line = lines[i];
                lore.add(Text.colorize(line));
            }
            meta.setLore(lore);
        });
    }
    
    public ItemStackBuilder lore(final Iterable<String> lines) {
        return this.transformMeta(meta -> {
            List<String> lore2 = null;
            if (meta.getLore() == null) {
                new(java.util.ArrayList.class)();
                new ArrayList();
            }
            else {
                lore2 = meta.getLore();
            }
            final List<String> lore = lore2;
            lines.iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                final String line = iterator.next();
                lore.add(Text.colorize(line));
            }
            meta.setLore((List)lore);
        });
    }
    
    public ItemStackBuilder clearLore() {
        return this.transformMeta(meta -> meta.setLore((List)new ArrayList()));
    }
    
    public ItemStackBuilder durability(final int durability) {
        return this.transform(itemStack -> itemStack.setDurability((short)durability));
    }
    
    public ItemStackBuilder data(final int data) {
        return this.durability(data);
    }
    
    public ItemStackBuilder amount(final int amount) {
        return this.transform(itemStack -> itemStack.setAmount(amount));
    }
    
    public ItemStackBuilder enchant(final Enchantment enchantment, final int level) {
        return this.transform(itemStack -> itemStack.addUnsafeEnchantment(enchantment, level));
    }
    
    public ItemStackBuilder enchant(final Enchantment enchantment) {
        return this.transform(itemStack -> itemStack.addUnsafeEnchantment(enchantment, 1));
    }
    
    public ItemStackBuilder clearEnchantments() {
        return this.transform(itemStack -> {
            itemStack.getEnchantments().keySet();
            Objects.requireNonNull(itemStack);
            final Iterable iterable;
            iterable.forEach(itemStack::removeEnchantment);
        });
    }
    
    public ItemStackBuilder flag(final ItemFlag... flags) {
        return this.transformMeta(meta -> meta.addItemFlags(flags));
    }
    
    public ItemStackBuilder unflag(final ItemFlag... flags) {
        return this.transformMeta(meta -> meta.removeItemFlags(flags));
    }
    
    public ItemStackBuilder hideAttributes() {
        return this.flag(ItemStackBuilder.ALL_FLAGS);
    }
    
    public ItemStackBuilder showAttributes() {
        return this.unflag(ItemStackBuilder.ALL_FLAGS);
    }
    
    public ItemStackBuilder color(final Color color) {
        return this.transform(itemStack -> {
            final Material type = itemStack.getType();
            if (type == Material.LEATHER_BOOTS || type == Material.LEATHER_CHESTPLATE || type == Material.LEATHER_HELMET || type == Material.LEATHER_LEGGINGS) {
                final LeatherArmorMeta meta = (LeatherArmorMeta)itemStack.getItemMeta();
                meta.setColor(color);
                itemStack.setItemMeta((ItemMeta)meta);
            }
        });
    }
    
    public ItemStackBuilder breakable(final boolean flag) {
        return this.transformMeta(meta -> meta.setUnbreakable(!flag));
    }
    
    public ItemStackBuilder apply(final Consumer<ItemStackBuilder> consumer) {
        consumer.accept(this);
        return this;
    }
    
    public ItemStack build() {
        return this.itemStack;
    }
    
    public Item.Builder buildItem() {
        return Item.builder(this.build());
    }
    
    public Item build(@Nullable final Runnable handler) {
        return this.buildItem().bind(handler, ClickType.RIGHT, ClickType.LEFT).build();
    }
    
    public Item build(final ClickType type, @Nullable final Runnable handler) {
        return this.buildItem().bind(type, handler).build();
    }
    
    public Item build(@Nullable final Runnable rightClick, @Nullable final Runnable leftClick) {
        return this.buildItem().bind(ClickType.RIGHT, rightClick).bind(ClickType.LEFT, leftClick).build();
    }
    
    public Item buildFromMap(final Map<ClickType, Runnable> handlers) {
        return this.buildItem().bindAllRunnables(handlers.entrySet()).build();
    }
    
    public Item buildConsumer(@Nullable final Consumer<InventoryClickEvent> handler) {
        return this.buildItem().bind(handler, ClickType.RIGHT, ClickType.LEFT).build();
    }
    
    public Item buildConsumer(final ClickType type, @Nullable final Consumer<InventoryClickEvent> handler) {
        return this.buildItem().bind(type, handler).build();
    }
    
    public Item buildConsumer(@Nullable final Consumer<InventoryClickEvent> rightClick, @Nullable final Consumer<InventoryClickEvent> leftClick) {
        return this.buildItem().bind(ClickType.RIGHT, rightClick).bind(ClickType.LEFT, leftClick).build();
    }
    
    public Item buildFromConsumerMap(final Map<ClickType, Consumer<InventoryClickEvent>> handlers) {
        return this.buildItem().bindAllConsumers(handlers.entrySet()).build();
    }
    
    static {
        ALL_FLAGS = new ItemFlag[] { ItemFlag.HIDE_ENCHANTS, ItemFlag.HIDE_ATTRIBUTES, ItemFlag.HIDE_UNBREAKABLE, ItemFlag.HIDE_POTION_EFFECTS, ItemFlag.HIDE_DESTROYS, ItemFlag.HIDE_PLACED_ON };
    }
}
