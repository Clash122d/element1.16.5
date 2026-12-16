// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.enchantments;

import lombok.Generated;
import org.bukkit.inventory.EquipmentSlot;
import java.util.Set;
import io.papermc.paper.enchantments.EnchantmentRarity;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.tkach.customenchantments.Utils;
import net.kyori.adventure.text.Component;
import java.util.function.Function;
import org.bukkit.inventory.ItemStack;
import org.jetbrains.annotations.NotNull;
import org.bukkit.entity.EntityCategory;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.ArrayListMultimap;
import org.bukkit.plugin.Plugin;
import org.bukkit.NamespacedKey;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import org.bukkit.event.Event;
import ru.elementcraft.commons.__libraries__.com.google.common.collect.Multimap;
import ru.cwcode.tkach.customenchantments.config.Properties;
import ru.cwcode.tkach.customenchantments.config.EnchantmentDataRepository;
import org.bukkit.plugin.java.JavaPlugin;
import org.bukkit.enchantments.Enchantment;

public abstract class CustomEnchantment extends Enchantment
{
    private static JavaPlugin plugin;
    private static EnchantmentDataRepository dataRepository;
    private static Properties properties;
    private final Multimap<Class<? extends Event>, EventHandler<? extends Event>> eventHandlers;
    
    public CustomEnchantment(final String name) {
        super(new NamespacedKey((Plugin)CustomEnchantment.plugin, name));
        this.eventHandlers = (Multimap<Class<? extends Event>, EventHandler<? extends Event>>)ArrayListMultimap.create();
    }
    
    public float getDamageIncrease(final int level, @NotNull final EntityCategory entityCategory) {
        return 0.0f;
    }
    
    public boolean isDiscoverable() {
        return this.getConfigurableData().isDiscoverable();
    }
    
    public boolean isTradeable() {
        return this.getConfigurableData().isTradeable();
    }
    
    public boolean conflictsWith(@NotNull final Enchantment other) {
        return false;
    }
    
    public boolean isCursed() {
        return this.getConfigurableData().isCursed();
    }
    
    public boolean isTreasure() {
        return this.getConfigurableData().isTreasure();
    }
    
    public boolean canEnchantItem(@NotNull final ItemStack item) {
        return this.getItemTarget().includes(item);
    }
    
    public int getMergeCost(final int resultLevel) {
        return CustomEnchantment.properties.getMergeEnchantLevel();
    }
    
    public void registerEventHandler(final EventHandler<?> handler) {
        this.eventHandlers.put((Object)handler.getEventClass(), (Object)handler);
    }
    
    @NotNull
    public String getName() {
        return this.getKey().value();
    }
    
    public int getMaxLevel() {
        return this.getConfigurableData().getMaxLevel();
    }
    
    @NotNull
    public EnchantmentData getConfigurableData() {
        return (EnchantmentData)CustomEnchantment.dataRepository.computeIfAbsent((Object)this.getName(), (Function)EnchantmentData::new);
    }
    
    public int getStartLevel() {
        return this.getConfigurableData().getStartingLevel();
    }
    
    @NotNull
    public Component displayName(final int level) {
        return this.getConfigurableData().getDisplayName().get(Placeholder.add("level", Utils.integerToRoman5(level)));
    }
    
    @NotNull
    public EnchantmentRarity getRarity() {
        return this.getConfigurableData().getRarity();
    }
    
    @NotNull
    public Set<EquipmentSlot> getActiveSlots() {
        return this.getConfigurableData().getActiveSlots();
    }
    
    @Generated
    public Multimap<Class<? extends Event>, EventHandler<? extends Event>> getEventHandlers() {
        return this.eventHandlers;
    }
}
