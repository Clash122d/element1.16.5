// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.service;

import java.util.function.Supplier;
import org.bukkit.inventory.ItemFlag;
import org.bukkit.persistence.PersistentDataContainer;
import net.kyori.adventure.text.format.TextColor;
import net.kyori.adventure.text.format.NamedTextColor;
import net.kyori.adventure.text.format.TextDecoration;
import java.util.Collection;
import net.kyori.adventure.text.Component;
import java.util.ArrayList;
import ru.cwcode.tkach.customenchantments.enchantments.ActionEnchantmentBook;
import org.bukkit.Material;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import org.bukkit.inventory.meta.EnchantmentStorageMeta;
import org.bukkit.enchantments.Enchantment;
import java.util.Map;
import org.jetbrains.annotations.NotNull;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.persistence.PersistentDataType;
import ru.cwcode.tkach.customenchantments.Tags;
import ru.cwcode.tkach.customenchantments.data.LeveledEnchantment;
import java.util.Optional;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.customenchantments.enchantments.CustomEnchantment;
import ru.cwcode.tkach.customenchantments.registry.CustomEnchantmentRegistry;
import java.util.HashMap;
import ru.elementcraft.commons.__libraries__.com.jeff_media.morepersistentdatatypes.datatypes.collections.MapDataType;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class CustomEnchantmentService
{
    static final MapDataType<HashMap<String, Integer>, String, Integer> enchantmentsDataType;
    static final MapDataType<HashMap<String, Integer>, String, Integer> enchantmentLoreDataType;
    private CustomEnchantmentRegistry customEnchantmentRegistry;
    
    public CustomEnchantment getEnchantment(final String name) {
        return this.customEnchantmentRegistry.getEnchantment(name);
    }
    
    @NotNull
    public Optional<LeveledEnchantment> getCustomEnchantment(final ItemStack item, final String key) {
        if (item == null) {
            return Optional.empty();
        }
        final ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return Optional.empty();
        }
        final HashMap<String, Integer> enchantments = (HashMap<String, Integer>)meta.getPersistentDataContainer().get(Tags.ENCHANTMENTS_KEY, (PersistentDataType)CustomEnchantmentService.enchantmentsDataType);
        if (enchantments == null || enchantments.isEmpty()) {
            return Optional.empty();
        }
        final Integer level = enchantments.get(key);
        if (level == null) {
            return Optional.empty();
        }
        return Optional.of(new LeveledEnchantment(this.getEnchantment(key), level));
    }
    
    public Map<Enchantment, Integer> getEnchantments(final ItemStack item) {
        final Map<Enchantment, Integer> enchantments = new HashMap<Enchantment, Integer>(item.getEnchantments());
        final ItemMeta itemMeta = item.getItemMeta();
        if (itemMeta instanceof final EnchantmentStorageMeta meta) {
            enchantments.putAll(meta.getStoredEnchants());
        }
        enchantments.putAll(this.getCustomEnchantments(item).stream().collect(Collectors.toMap((Function<? super Object, ? extends Enchantment>)LeveledEnchantment::enchantment, (Function<? super Object, ? extends Integer>)LeveledEnchantment::level)));
        return enchantments;
    }
    
    public boolean addEnchantment(final ItemStack itemStack, final Enchantment enchantment, final int level) {
        if (enchantment == null) {
            return false;
        }
        if (level == 0) {
            return false;
        }
        if (enchantment instanceof final CustomEnchantment customEnchantment) {
            this.addCustomEnchantment(itemStack, new LeveledEnchantment(customEnchantment, level), false);
        }
        else {
            final ItemMeta itemMeta = itemStack.getItemMeta();
            if (itemMeta instanceof final EnchantmentStorageMeta meta) {
                final boolean alreadyPresent = meta.getStoredEnchantLevel(enchantment) > 0;
                final boolean conflict = meta.getStoredEnchants().keySet().stream().anyMatch(x -> x.conflictsWith(enchantment));
                if (!alreadyPresent && conflict) {
                    return false;
                }
                final int existLevel = meta.getStoredEnchantLevel(enchantment);
                meta.addStoredEnchant(enchantment, Math.max(existLevel, level), true);
                itemStack.setItemMeta((ItemMeta)meta);
            }
            else {
                final boolean alreadyPresent = itemStack.getEnchantmentLevel(enchantment) > 0;
                final boolean conflict = itemStack.getEnchantments().keySet().stream().anyMatch(x -> x.conflictsWith(enchantment));
                if (!alreadyPresent && conflict) {
                    return false;
                }
                final int existLevel = itemStack.getEnchantmentLevel(enchantment);
                itemStack.addUnsafeEnchantment(enchantment, Math.max(existLevel, level));
                itemStack.editMeta((Consumer)this::fixGlowing);
            }
        }
        return true;
    }
    
    @NotNull
    public List<LeveledEnchantment> getCustomEnchantments(final ItemStack item) {
        if (item == null) {
            return List.of();
        }
        final ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return List.of();
        }
        final HashMap<String, Integer> enchantments = (HashMap<String, Integer>)meta.getPersistentDataContainer().get(Tags.ENCHANTMENTS_KEY, (PersistentDataType)CustomEnchantmentService.enchantmentsDataType);
        if (enchantments == null || enchantments.isEmpty()) {
            return List.of();
        }
        return enchantments.entrySet().stream().map((Function<? super Object, ? extends LeveledEnchantment>)this::fromMapEntry).filter(x -> x.enchantment() != null).toList();
    }
    
    public void addCustomEnchantment(final ItemStack item, final LeveledEnchantment enchantment, final boolean force) {
        if (item == null) {
            return;
        }
        if (item.getType() != Material.ENCHANTED_BOOK) {
            final CustomEnchantment enchantment2 = enchantment.enchantment();
            if (enchantment2 instanceof final ActionEnchantmentBook aeb) {
                if (aeb.canApply(item, enchantment.level())) {
                    aeb.onApply(item, enchantment.level());
                }
                return;
            }
        }
        if (!enchantment.enchantment().canEnchantItem(item) && item.getType() != Material.ENCHANTED_BOOK && !force) {
            return;
        }
        final ItemMeta meta = item.getItemMeta();
        if (meta == null) {
            return;
        }
        final String enchantmentName = enchantment.enchantment().getName();
        List<Component> lore = item.lore();
        lore = ((lore != null) ? new ArrayList<Component>(lore) : new ArrayList<Component>());
        final PersistentDataContainer container = meta.getPersistentDataContainer();
        HashMap<String, Integer> enchantments = (HashMap<String, Integer>)container.get(Tags.ENCHANTMENTS_KEY, (PersistentDataType)CustomEnchantmentService.enchantmentsDataType);
        HashMap<String, Integer> loreIndexes = (HashMap<String, Integer>)container.get(Tags.ENCHANTMENTS_LORE_KEY, (PersistentDataType)CustomEnchantmentService.enchantmentLoreDataType);
        if (enchantments == null) {
            enchantments = new HashMap<String, Integer>();
        }
        if (loreIndexes == null) {
            loreIndexes = new HashMap<String, Integer>();
        }
        final Component loreEntry = enchantment.enchantment().displayName(enchantment.level()).decoration(TextDecoration.ITALIC, false).color((TextColor)NamedTextColor.GRAY);
        final Integer previousLevel = enchantments.put(enchantmentName, enchantment.level());
        if (previousLevel != null) {
            final int previousIndex = loreIndexes.get(enchantmentName);
            if (enchantment.level() <= 0) {
                lore.remove(previousIndex);
                loreIndexes.remove(enchantmentName);
                loreIndexes.replaceAll((name, index) -> (index > previousIndex) ? (index - 1) : index);
                enchantments.remove(enchantmentName);
                if (container.has(enchantment.enchantment().getKey(), PersistentDataType.INTEGER)) {
                    container.remove(enchantment.enchantment().getKey());
                }
            }
            else {
                lore.set(previousIndex, loreEntry);
            }
        }
        else if (enchantment.level() > 0) {
            lore.add(0, loreEntry);
            loreIndexes.replaceAll((name, index) -> index + 1);
            loreIndexes.put(enchantmentName, 0);
        }
        if (enchantment.level() > 0) {
            container.set(enchantment.enchantment().getKey(), PersistentDataType.INTEGER, (Object)enchantment.level());
            this.fixGlowing(meta);
        }
        if (loreIndexes.isEmpty() && container.has(Tags.ENCHANTMENTS_LORE_KEY, (PersistentDataType)CustomEnchantmentService.enchantmentLoreDataType)) {
            container.remove(Tags.ENCHANTMENTS_LORE_KEY);
        }
        else {
            container.set(Tags.ENCHANTMENTS_LORE_KEY, (PersistentDataType)CustomEnchantmentService.enchantmentLoreDataType, (Object)loreIndexes);
        }
        if (enchantments.isEmpty() && container.has(Tags.ENCHANTMENTS_KEY, (PersistentDataType)CustomEnchantmentService.enchantmentsDataType)) {
            container.remove(Tags.ENCHANTMENTS_KEY);
        }
        else {
            container.set(Tags.ENCHANTMENTS_KEY, (PersistentDataType)CustomEnchantmentService.enchantmentsDataType, (Object)enchantments);
        }
        item.setItemMeta(meta);
        item.lore((List)lore);
    }
    
    public void fixGlowing(final ItemMeta meta) {
        final Map<Enchantment, Integer> enchants = new HashMap<Enchantment, Integer>(meta.getEnchants());
        if (enchants.isEmpty()) {
            meta.addEnchant(Enchantment.IMPALING, 0, true);
            meta.addItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        }
        else if (enchants.size() != 1 && enchants.getOrDefault(Enchantment.IMPALING, -1) == 0) {
            meta.removeEnchant(Enchantment.IMPALING);
            meta.removeItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        }
    }
    
    protected LeveledEnchantment fromMapEntry(final Map.Entry<String, Integer> entry) {
        return new LeveledEnchantment(this.getEnchantment(entry.getKey()), entry.getValue());
    }
    
    private void removeGlowing(final ItemMeta meta) {
        final Map<Enchantment, Integer> enchants = meta.getEnchants();
        if (enchants.size() == 1 && enchants.get(Enchantment.IMPALING) == 0) {
            meta.removeEnchant(Enchantment.IMPALING);
            meta.removeItemFlags(new ItemFlag[] { ItemFlag.HIDE_ENCHANTS });
        }
    }
    
    static {
        enchantmentsDataType = new MapDataType((Supplier)HashMap::new, PersistentDataType.STRING, PersistentDataType.INTEGER);
        enchantmentLoreDataType = new MapDataType((Supplier)HashMap::new, PersistentDataType.STRING, PersistentDataType.INTEGER);
    }
}
