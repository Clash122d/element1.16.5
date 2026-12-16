// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.cwutils.items;

import java.util.Set;
import java.util.stream.Collector;
import java.util.stream.Collectors;
import java.util.function.Function;
import java.util.Collection;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.NamespacedKey;
import org.bukkit.inventory.meta.SkullMeta;
import com.destroystokyo.paper.profile.PlayerProfile;
import org.bukkit.inventory.meta.PotionMeta;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import org.bukkit.enchantments.Enchantment;
import org.bukkit.attribute.AttributeModifier;
import java.util.UUID;
import org.bukkit.attribute.Attribute;
import org.bukkit.inventory.ItemFlag;
import java.util.Arrays;
import java.util.List;
import net.kyori.adventure.text.format.TextDecoration;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.ItemStack;

public class ItemBuilder
{
    protected ItemStack item;
    protected ItemMeta meta;
    
    public ItemBuilder(final Material material) {
        this.item = new ItemStack(material);
        this.meta = this.item.getItemMeta();
    }
    
    public ItemBuilder(final ItemStack item) {
        this.item = item;
        if (item != null) {
            this.meta = item.getItemMeta();
        }
    }
    
    public static ItemBuilder of(final Material material) {
        return new ItemBuilder(material);
    }
    
    public static ItemBuilder of(final ItemStack item) {
        return new ItemBuilder(item);
    }
    
    public ItemBuilder amount(final int amount) {
        this.item.setAmount(amount);
        return this;
    }
    
    public Component name() {
        if (!this.hasName()) {
            return Component.translatable(this.item.getType().getTranslationKey()).decoration(TextDecoration.ITALIC, TextDecoration.State.FALSE);
        }
        return this.meta.displayName();
    }
    
    public boolean hasName() {
        return this.meta != null && this.meta.hasDisplayName();
    }
    
    public ItemBuilder name(final Component name) {
        this.meta.displayName(name.decoration(TextDecoration.ITALIC, false));
        return this;
    }
    
    public List<Component> description() {
        return (this.meta.lore() == null) ? List.of() : this.meta.lore();
    }
    
    public boolean hasDescription() {
        return this.meta.lore() != null;
    }
    
    public ItemBuilder description(final Component... description) {
        return this.description(Arrays.asList(description));
    }
    
    public ItemBuilder description(final List<Component> description) {
        this.meta.lore((List)description.stream().map(x -> x.decoration(TextDecoration.ITALIC, false)).toList());
        return this;
    }
    
    public ItemBuilder model(final int customModelData) {
        this.meta.setCustomModelData(Integer.valueOf(customModelData));
        return this;
    }
    
    public ItemBuilder unbreakable() {
        return this.unbreakable(true);
    }
    
    public ItemBuilder unbreakable(final boolean value) {
        this.meta.setUnbreakable(value);
        return this;
    }
    
    public ItemBuilder flags(final ItemFlag... flags) {
        this.meta.addItemFlags(flags);
        return this;
    }
    
    public ItemBuilder damage(final double damage) {
        return this.setAttribute(Attribute.GENERIC_ATTACK_DAMAGE, damage);
    }
    
    public ItemBuilder setAttribute(final Attribute attribute, final double value) {
        this.meta.removeAttributeModifier(attribute);
        this.meta.addAttributeModifier(attribute, new AttributeModifier(UUID.randomUUID(), attribute.name(), value - 1.0, AttributeModifier.Operation.ADD_NUMBER, this.item.getType().getEquipmentSlot()));
        return this;
    }
    
    public ItemBuilder health(final double health) {
        return this.setAttribute(Attribute.GENERIC_MAX_HEALTH, health);
    }
    
    public ItemBuilder knockbackResistance(final double knockback) {
        return this.setAttribute(Attribute.GENERIC_KNOCKBACK_RESISTANCE, knockback);
    }
    
    public ItemBuilder moveSpeed(final double speed) {
        return this.setAttribute(Attribute.GENERIC_MOVEMENT_SPEED, speed);
    }
    
    public ItemBuilder attackSpeed(final double speed) {
        return this.setAttribute(Attribute.GENERIC_ATTACK_SPEED, speed);
    }
    
    public ItemBuilder attackKnockback(final double knockback) {
        return this.setAttribute(Attribute.GENERIC_ATTACK_SPEED, knockback);
    }
    
    public ItemBuilder multiplyAttribute(final Attribute attribute, final double value) {
        this.meta.addAttributeModifier(attribute, new AttributeModifier(UUID.randomUUID(), attribute.name(), value, AttributeModifier.Operation.MULTIPLY_SCALAR_1, this.item.getType().getEquipmentSlot()));
        return this;
    }
    
    public ItemBuilder enchantment(final Enchantment enchantment, final int level) {
        this.meta.addEnchant(enchantment, level, true);
        return this;
    }
    
    public ItemBuilder customEffect(final PotionEffectType effect, final int duration, final int level) {
        return this.customEffect(new PotionEffect(effect, duration, level));
    }
    
    public ItemBuilder customEffect(final PotionEffect effect) {
        if (this.isPotionMeta()) {
            ((PotionMeta)this.meta).addCustomEffect(effect, true);
        }
        return this;
    }
    
    public boolean isPotionMeta() {
        return this.meta instanceof PotionMeta;
    }
    
    public ItemBuilder playerProfile(final PlayerProfile profile) {
        if (this.isSkullMeta()) {
            ((SkullMeta)this.meta).setPlayerProfile(profile);
        }
        return this;
    }
    
    public boolean isSkullMeta() {
        return this.meta instanceof SkullMeta;
    }
    
    public ItemBuilder customModelData(final int data) {
        return this.model(data);
    }
    
    public ItemBuilder tag(final NamespacedKey key, final String value) {
        this.meta.getPersistentDataContainer().set(key, PersistentDataType.STRING, (Object)value);
        return this;
    }
    
    public ItemBuilder tag(final NamespacedKey key, final int value) {
        this.meta.getPersistentDataContainer().set(key, PersistentDataType.INTEGER, (Object)value);
        return this;
    }
    
    public ItemBuilder tag(final NamespacedKey key, final double value) {
        this.meta.getPersistentDataContainer().set(key, PersistentDataType.DOUBLE, (Object)value);
        return this;
    }
    
    public ItemBuilder tag(final NamespacedKey key, final long value) {
        this.meta.getPersistentDataContainer().set(key, PersistentDataType.LONG, (Object)value);
        return this;
    }
    
    public ItemBuilder type(final Material material) {
        this.item.setType(material);
        return this;
    }
    
    public ItemBuilder setCanPlace(final Collection<Material> blocks) {
        this.meta.setPlaceableKeys((Collection)blocks.stream().map((Function<? super Material, ?>)Material::getKey).collect((Collector<? super Object, ?, Set<? super Object>>)Collectors.toSet()));
        return this;
    }
    
    public ItemStack build() {
        return this.generateItem();
    }
    
    protected ItemStack generateItem() {
        this.item.setItemMeta(this.meta);
        return this.item;
    }
}
