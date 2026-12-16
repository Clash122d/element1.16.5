// 
// Decompiled by Procyon v0.6.0
// 

package xyz.jpenilla.announcerplus.lib.xyz.jpenilla.pluginbase.legacy;

import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.ComponentSerializer;
import java.util.Set;
import java.util.function.Consumer;
import java.util.Objects;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import java.util.Collection;
import java.util.Arrays;
import java.util.List;
import net.md_5.bungee.api.chat.BaseComponent;
import java.util.ArrayList;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.format.TextDecoration;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;
import xyz.jpenilla.announcerplus.lib.net.kyori.adventure.text.serializer.bungeecord.BungeeComponentSerializer;

@Deprecated
public class ItemBuilder
{
    private static final BungeeComponentSerializer serializer;
    private final boolean hasComponentApi;
    private final ItemStack itemStack;
    private ItemMeta meta;
    
    public ItemBuilder(final Material material) {
        this(new ItemStack(material));
    }
    
    public ItemBuilder(final ItemStack itemStack) {
        this.hasComponentApi = (Environment.paper() && Environment.majorMinecraftVersion() >= 16);
        this.itemStack = itemStack;
        this.meta = itemStack.getItemMeta();
    }
    
    public ItemBuilder setAmount(final int amount) {
        this.itemStack.setAmount(amount);
        return this;
    }
    
    static Component removeItalics(final Component component) {
        if (component.decoration(TextDecoration.ITALIC) == TextDecoration.State.NOT_SET) {
            return component.decoration(TextDecoration.ITALIC, false);
        }
        return component;
    }
    
    public ItemBuilder setName(final String displayName) {
        if (this.hasComponentApi) {
            this.meta.setDisplayNameComponent(ItemBuilder.serializer.serialize(removeItalics(((ComponentSerializer<I, Component, String>)PluginBase.instance().miniMessage()).deserialize(displayName))));
        }
        else {
            this.meta.setDisplayName(MiniMessageUtil.miniMessageToLegacy(displayName));
        }
        return this;
    }
    
    public ItemBuilder setLore(final String... lore) {
        if (this.hasComponentApi) {
            final List<BaseComponent[]> newLore = new ArrayList<BaseComponent[]>();
            for (final String line : lore) {
                newLore.add(ItemBuilder.serializer.serialize(removeItalics(((ComponentSerializer<I, Component, String>)PluginBase.instance().miniMessage()).deserialize(line))));
            }
            this.meta.setLoreComponents((List)newLore);
        }
        else {
            this.meta.setLore((List)MiniMessageUtil.miniMessageToLegacy(Arrays.asList(lore), true));
        }
        return this;
    }
    
    public ItemBuilder addLore(final String... lore) {
        if (this.hasComponentApi) {
            final List<BaseComponent[]> newLore = this.meta.getLoreComponents();
            final List<BaseComponent[]> newLines = new ArrayList<BaseComponent[]>();
            for (final String line : lore) {
                newLines.add(ItemBuilder.serializer.serialize(removeItalics(((ComponentSerializer<I, Component, String>)PluginBase.instance().miniMessage()).deserialize(line))));
            }
            if (newLore != null) {
                newLore.addAll(newLines);
                this.meta.setLoreComponents((List)newLore);
            }
            else {
                this.meta.setLoreComponents((List)newLines);
            }
            return this;
        }
        final List<String> newLore2 = this.meta.getLore();
        final List<String> newLines2 = MiniMessageUtil.miniMessageToLegacy(Arrays.asList(lore), true);
        if (newLore2 != null) {
            newLore2.addAll(newLines2);
            return this.setLore(newLore2);
        }
        return this.setLore(newLines2);
    }
    
    public ItemBuilder addLore(final List<String> lore) {
        return this.addLore((String[])lore.toArray(new String[0]));
    }
    
    public ItemBuilder setLore(final List<String> lore) {
        return this.setLore((String[])lore.toArray(new String[0]));
    }
    
    public ItemBuilder clearLore() {
        this.meta.setLore((List)new ArrayList());
        return this;
    }
    
    public Map<Enchantment, Integer> getEnchants() {
        return this.meta.getEnchants();
    }
    
    public ItemBuilder setEnchants(final Map<Enchantment, Integer> enchants) {
        this.clearEnchants();
        return this.addEnchants(enchants);
    }
    
    public ItemBuilder addEnchant(final Enchantment enchantment, final int level) {
        this.meta.addEnchant(enchantment, level, true);
        return this;
    }
    
    public ItemBuilder addEnchants(final Map<Enchantment, Integer> enchants) {
        enchants.keySet().forEach(e -> this.addEnchant(e, enchants.get(e)));
        return this;
    }
    
    public ItemBuilder clearEnchants() {
        final Set keySet = this.meta.getEnchants().keySet();
        final ItemMeta meta = this.meta;
        Objects.requireNonNull(meta);
        keySet.forEach(meta::removeEnchant);
        return this;
    }
    
    public ItemStack build() {
        this.itemStack.setItemMeta(this.meta);
        return this.itemStack;
    }
    
    public ItemMeta getMeta() {
        return this.meta;
    }
    
    public void setMeta(final ItemMeta meta) {
        this.meta = meta;
    }
    
    public ItemMeta meta() {
        return this.meta;
    }
    
    public void meta(final ItemMeta meta) {
        this.meta = meta;
    }
    
    public <I extends ItemMeta> ItemBuilder editMeta(final Consumer<I> consumer) {
        final I meta = (I)this.meta();
        consumer.accept(meta);
        this.meta(meta);
        return this;
    }
    
    public static <I extends ItemMeta> ItemStack editMeta(final ItemStack stack, final Consumer<I> consumer) {
        final I meta = (I)stack.getItemMeta();
        consumer.accept(meta);
        stack.setItemMeta((ItemMeta)meta);
        return stack;
    }
    
    static {
        serializer = BungeeComponentSerializer.get();
    }
}
