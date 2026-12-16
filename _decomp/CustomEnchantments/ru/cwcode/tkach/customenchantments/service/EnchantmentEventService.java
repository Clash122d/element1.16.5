// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.service;

import ru.cwcode.tkach.customenchantments.data.LeveledEnchantment;
import java.util.Iterator;
import org.bukkit.Material;
import org.bukkit.plugin.Plugin;
import ru.cwcode.tkach.customenchantments.enchantments.handlers.EventHandler;
import ru.cwcode.tkach.customenchantments.enchantments.CustomEnchantment;
import org.bukkit.inventory.EntityEquipment;
import org.bukkit.entity.Entity;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import com.projectkorra.projectkorra.event.PlayerCooldownChangeEvent;
import java.util.Collection;
import java.util.ArrayList;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;
import com.destroystokyo.paper.event.player.PlayerPickupExperienceEvent;
import org.bukkit.entity.Player;
import org.bukkit.entity.EnderPearl;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import java.util.Arrays;
import java.util.Objects;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import ru.cwcode.cwutils.cache.Cache;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.block.BlockDropItemEvent;
import org.bukkit.event.player.PlayerMoveEvent;
import org.bukkit.event.block.BlockBreakEvent;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheLoader;
import java.util.concurrent.TimeUnit;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.CacheBuilder;
import java.util.HashMap;
import java.util.logging.Logger;
import org.bukkit.plugin.java.JavaPlugin;
import ru.elementcraft.commons.__libraries__.com.google.common.cache.LoadingCache;
import ru.cwcode.tkach.customenchantments.ItemExtractor;
import org.bukkit.event.Event;
import java.util.Map;
import ru.cwcode.tkach.minedi.annotation.Service;

@Service
public class EnchantmentEventService
{
    private final Map<Class<? extends Event>, ItemExtractor<?>> itemExtractors;
    LoadingCache<EventWithClass, ItemExtractor.Result> itemsExtractorCache;
    private CustomEnchantmentService customEnchantmentService;
    private JavaPlugin plugin;
    private Logger log;
    
    public EnchantmentEventService() {
        this.itemExtractors = new HashMap<Class<? extends Event>, ItemExtractor<?>>();
        this.itemsExtractorCache = (LoadingCache<EventWithClass, ItemExtractor.Result>)CacheBuilder.newBuilder().expireAfterAccess(1L, TimeUnit.SECONDS).build(CacheLoader.from(event -> {
            final ItemExtractor itemExtractor = this.itemExtractors.get(event.clazz);
            if (itemExtractor == null) {
                return null;
            }
            return itemExtractor.extract(event.event);
        }));
        this.registerItemExtractor(BlockBreakEvent.class, event -> new ItemExtractor.Result(Map.of("block_break_event_main_item", ItemExtractor.Result.wrap(() -> listOf(event.getPlayer().getInventory().getItemInMainHand())))));
        this.registerItemExtractor(PlayerMoveEvent.class, event -> new ItemExtractor.Result(Map.of("player_move_event_boots", ItemExtractor.Result.wrap(() -> listOf(event.getPlayer().getInventory().getBoots())))));
        this.registerItemExtractor(BlockDropItemEvent.class, event -> new ItemExtractor.Result(Map.of("block_drop_item_event_main_item", ItemExtractor.Result.wrap(() -> listOf(event.getPlayer().getInventory().getItemInMainHand())))));
        this.registerItemExtractor(PlayerInteractEvent.class, x -> new ItemExtractor.Result(Map.of("player_interact_event_interacted_with", ItemExtractor.Result.wrap(() -> listOf(x.getItem())))));
        this.registerItemExtractor(EntityDeathEvent.class, event -> {
            final Player killer = event.getEntity().getKiller();
            if (killer == null) {
                return null;
            }
            else {
                return new ItemExtractor.Result(Map.of("entity_death_event_killer_main_item", ItemExtractor.Result.wrap(() -> listOf(killer.getInventory().getItemInMainHand()))));
            }
        });
        this.registerItemExtractor(PlayerDeathEvent.class, event -> {
            final HashMap<String, Cache<List<ItemStack>>> hashMap;
            final HashMap<String, Cache<List<ItemStack>>> scopes = hashMap = new HashMap<String, Cache<List<ItemStack>>>();
            Objects.requireNonNull(event);
            final Object o;
            hashMap.put((String)o, ItemExtractor.Result.wrap(event::getDrops));
            scopes.put("player_death_event_armor", ItemExtractor.Result.wrap(() -> Arrays.asList(event.getEntity().getEquipment().getArmorContents())));
            final Player killer2 = event.getEntity().getKiller();
            if (killer2 != null) {
                scopes.put("player_death_event_killer_inventory", ItemExtractor.Result.wrap(() -> Arrays.asList(killer.getInventory().getContents())));
            }
            return new ItemExtractor.Result(scopes);
        });
        this.registerItemExtractor(ProjectileLaunchEvent.class, event -> {
            final Projectile projectile = event.getEntity();
            if (!(projectile instanceof EnderPearl)) {
                return null;
            }
            else {
                final ProjectileSource patt5341$temp = projectile.getShooter();
                if (patt5341$temp instanceof final Player shooter) {
                    return new ItemExtractor.Result(Map.of("projectile_launch_event_shooter_inventory", ItemExtractor.Result.wrap(() -> Arrays.asList(shooter.getInventory().getContents()))));
                }
                else {
                    return null;
                }
            }
        });
        this.registerItemExtractor(PlayerPickupExperienceEvent.class, event -> new ItemExtractor.Result(Map.of("player_pickup_experience_event_main_hand", ItemExtractor.Result.wrap(() -> listOf(event.getPlayer().getInventory().getItemInMainHand())))));
        this.registerItemExtractor(AbilityDamageEntityEvent.class, event -> {
            final Player player = event.getAbility().getPlayer();
            return new ItemExtractor.Result(Map.of("ability_damage_entity_event_caster_armor", ItemExtractor.Result.wrap(() -> Arrays.asList(player.getEquipment().getArmorContents())), "ability_damage_entity_event_caster_inventory", ItemExtractor.Result.wrap(() -> {
                final ArrayList inventory = new ArrayList<ItemStack>(Arrays.asList(player.getInventory().getContents()));
                inventory.removeAll(Arrays.asList(player.getEquipment().getArmorContents()));
                return inventory;
            })));
        });
        this.registerItemExtractor(PlayerCooldownChangeEvent.class, event -> {
            final Player player2 = event.getPlayer();
            return new ItemExtractor.Result(Map.of("player_cooldown_change_event_armor", ItemExtractor.Result.wrap(() -> Arrays.asList(player.getEquipment().getArmorContents())), "player_cooldown_change_event_caster_inventory", ItemExtractor.Result.wrap(() -> {
                final ArrayList inventory2 = new ArrayList<ItemStack>(Arrays.asList(player.getInventory().getContents()));
                inventory2.removeAll(Arrays.asList(player.getEquipment().getArmorContents()));
                return inventory2;
            })));
        });
        this.registerItemExtractor(EntityDamageByEntityEvent.class, event -> {
            final HashMap<String, Cache<List<ItemStack>>> items = new HashMap<String, Cache<List<ItemStack>>>(3, 0.1f);
            final Entity patt7679$temp = event.getDamager();
            EntityEquipment eq = null;
            if (patt7679$temp instanceof final Player playerDamager) {
                items.put("entity_damage_by_entity_event_damager_main_hand", ItemExtractor.Result.wrap(() -> listOf(playerDamager.getInventory().getItemInMainHand())));
                items.put("entity_damage_by_entity_event_damager_inventory", ItemExtractor.Result.wrap(() -> {
                    final ItemStack main = playerDamager.getInventory().getItemInMainHand();
                    final List<ItemStack> contentItems = new ArrayList<ItemStack>();
                    playerDamager.getInventory().getContents();
                    final ItemStack[] array;
                    int i = 0;
                    for (int length = array.length; i < length; ++i) {
                        final ItemStack item = array[i];
                        if (item != null && item != main) {
                            contentItems.add(item);
                        }
                    }
                    return contentItems;
                }));
            }
            else {
                final Entity patt8484$temp = event.getDamager();
                if (patt8484$temp instanceof final LivingEntity le) {
                    eq = le.getEquipment();
                    if (eq != null) {
                        items.put("entity_damage_by_entity_event_damager_main_hand", ItemExtractor.Result.wrap(() -> listOf(eq.getItemInMainHand())));
                    }
                }
            }
            final Entity patt8853$temp = event.getEntity();
            if (patt8853$temp instanceof final Player playerDamaged) {
                items.put("entity_damage_by_entity_event_damaged_inventory", ItemExtractor.Result.wrap(() -> {
                    final List<ItemStack> contentItems2 = new ArrayList<ItemStack>();
                    playerDamaged.getInventory().getContents();
                    final ItemStack[] array2;
                    int j = 0;
                    for (int length2 = array2.length; j < length2; ++j) {
                        final ItemStack item2 = array2[j];
                        if (item2 != null) {
                            contentItems2.add(item2);
                        }
                    }
                    return contentItems2;
                }));
            }
            else {
                final Entity patt9353$temp = event.getEntity();
                if (patt9353$temp instanceof final LivingEntity le2) {
                    final EntityEquipment eq2 = le2.getEquipment();
                    if (eq2 != null) {
                        items.put("entity_damage_by_entity_event_damaged_equipment", ItemExtractor.Result.wrap(() -> Arrays.asList(eq.getArmorContents())));
                    }
                }
            }
            return new ItemExtractor.Result(items);
        });
    }
    
    public <T extends Event> void registerItemExtractor(final Class<T> clazz, final ItemExtractor<T> itemExtractor) {
        this.itemExtractors.put(clazz, itemExtractor);
    }
    
    public void registerEvents(final CustomEnchantment customEnchantment) {
        customEnchantment.getEventHandlers().forEach((eventClass, eventHandler) -> this.registerEventHandler(customEnchantment, eventClass, eventHandler));
    }
    
    private void registerEventHandler(final CustomEnchantment customEnchantment, final Class<? extends Event> clazz, final EventHandler<Event> eventHandler) {
        if (!this.itemExtractors.containsKey(clazz)) {
            this.log.warning("Cannot register event handler for %s since to no item extractor ".formatted(clazz.getSimpleName()));
            return;
        }
        new ru.cwcode.cwutils.event.EventHandler((Class)clazz, eventHandler.getPriority(), (Plugin)this.plugin, event -> {
            final ItemExtractor.Result items = (ItemExtractor.Result)this.itemsExtractorCache.getUnchecked((Object)new EventWithClass(clazz, event));
            if (items == null) {
                return;
            }
            this.handleEvent(items, customEnchantment, eventHandler, event);
        });
    }
    
    private void handleEvent(final ItemExtractor.Result items, final CustomEnchantment customEnchantment, final EventHandler<Event> eventHandler, final Event event) {
        for (final String handledScope : eventHandler.getHandledScopes()) {
            final List<ItemStack> itemStacks = (List<ItemStack>)items.items().get(handledScope).get();
            for (final ItemStack scopedItem : itemStacks) {
                if (scopedItem != null) {
                    if (scopedItem.getType() == Material.ENCHANTED_BOOK) {
                        continue;
                    }
                    try {
                        this.customEnchantmentService.getCustomEnchantment(scopedItem, customEnchantment.getName()).ifPresent(leveledEnchantment -> eventHandler.handleEvent(event, leveledEnchantment.level(), scopedItem, handledScope, items));
                    }
                    catch (final Exception e) {
                        this.log.warning("Exception during handling custom enchantment event: %s, %s".formatted(event.getEventName(), eventHandler.getClass()));
                    }
                }
            }
        }
    }
    
    private static List<ItemStack> listOf(final ItemStack itemStack) {
        return (itemStack == null) ? List.of() : List.of(itemStack);
    }
    
    record EventWithClass(Class<? extends Event> clazz, Event event) {}
}
