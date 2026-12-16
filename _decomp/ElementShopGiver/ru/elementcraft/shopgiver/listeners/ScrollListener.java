// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.listeners;

import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.Event;
import ru.elementcraft.shopgiver.ScrollItemType;
import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Preconditions;
import com.projectkorra.projectkorra.event.AbilityDamageEntityEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.entity.HumanEntity;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.InventoryView;
import org.bukkit.event.inventory.InventoryAction;
import ru.elementcraft.shopgiver.AnvilInventoryHolder;
import org.bukkit.event.inventory.InventoryClickEvent;
import ru.elementcraft.shopgiver.DamageModifier;
import org.bukkit.projectiles.ProjectileSource;
import java.time.Duration;
import ru.elementcraft.shopgiver.DamageHandler;
import ru.elementcraft.shopgiver.AttackerModifier;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.Bukkit;
import org.bukkit.event.player.PlayerRespawnEvent;
import java.util.Iterator;
import java.util.Map;
import java.util.ArrayList;
import org.bukkit.event.entity.PlayerDeathEvent;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.event.inventory.FurnaceSmeltEvent;
import org.bukkit.event.inventory.FurnaceBurnEvent;
import org.bukkit.entity.Entity;
import org.bukkit.entity.LivingEntity;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.event.block.Action;
import org.bukkit.Material;
import org.bukkit.event.player.PlayerInteractEvent;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import ru.elementcraft.commons.__libraries__.io.github.blackbaroness.fastutilextender.common.map.FastMap;
import kotlin.jvm.internal.Intrinsics;
import org.bukkit.inventory.ItemStack;
import java.util.List;
import java.util.UUID;
import ru.elementcraft.commons.__libraries__.it.unimi.dsi.fastutil.objects.Object2ObjectMap;
import ru.elementcraft.shopgiver.services.AttackModifierService;
import ru.elementcraft.shopgiver.configuration.Configuration;
import ru.elementcraft.commons.universal.configuration.provider.ConfigurationProvider;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000\u0096\u0001
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0003
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010 
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\b
                                                   \u0000
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0004\b	\u0010
                                                   J\u0010\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0017H\u0007J\u0010\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u0019H\u0007J\u0010\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u001bH\u0007J\u0010\u0010\u001c\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u001dH\u0007J\u0010\u0010\u001e\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u001fH\u0007J\u0010\u0010 \u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020!H\u0007J\u0010\u0010"\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020#H\u0007J\u0010\u0010$\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020%H\u0007J\u0010\u0010&\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020'H\u0007J\u0010\u0010(\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020)H\u0007J\u0010\u0010*\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020+H\u0007J\u001a\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u0013H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002
                                                   \u0000R;\u0010\u000b\u001a/\u0012\f\u0012
                                                    \u000e*\u0004\u0018\u00010\r0\r\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0010 \u000e*
                                                   \u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f0\u000f0\f¢\u0006\u0002\b\u0011X\u0082\u0004¢\u0006\u0002
                                                   \u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082D¢\u0006\u0002
                                                   \u0000¨\u00061""" }, d2 = { "Lru/elementcraft/shopgiver/listeners/ScrollListener;", "Lorg/bukkit/event/Listener;", "plugin", "Lorg/bukkit/plugin/Plugin;", "config", "Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;", "Lru/elementcraft/shopgiver/configuration/Configuration;", "attackModifierService", "Lru/elementcraft/shopgiver/services/AttackModifierService;", "<init>", "(Lorg/bukkit/plugin/Plugin;Lru/elementcraft/commons/universal/configuration/provider/ConfigurationProvider;Lru/elementcraft/shopgiver/services/AttackModifierService;)V", "keepsScrollsOnDeath", "Lru/elementcraft/commons/__libraries__/it/unimi/dsi/fastutil/objects/Object2ObjectMap;", "Ljava/util/UUID;", "kotlin.jvm.PlatformType", "", "Lorg/bukkit/inventory/ItemStack;", "Lorg/jetbrains/annotations/NotNull;", "OUTSIDE", "", "onPlayerInteractEvent", "", "e", "Lorg/bukkit/event/player/PlayerInteractEvent;", "onPlayerInteractAtEntityEvent", "Lorg/bukkit/event/player/PlayerInteractAtEntityEvent;", "onFurnaceBurnEvent", "Lorg/bukkit/event/inventory/FurnaceBurnEvent;", "onFurnaceSmeltEvent", "Lorg/bukkit/event/inventory/FurnaceSmeltEvent;", "onPrepareAnvilEvent", "Lorg/bukkit/event/inventory/PrepareAnvilEvent;", "onPlayerDeathEvent", "Lorg/bukkit/event/entity/PlayerDeathEvent;", "onPlayerRespawnEvent", "Lorg/bukkit/event/player/PlayerRespawnEvent;", "onEntityDamageByEntityEvent", "Lorg/bukkit/event/entity/EntityDamageByEntityEvent;", "onInventoryClickEvent", "Lorg/bukkit/event/inventory/InventoryClickEvent;", "onInventoryDragEvent", "Lorg/bukkit/event/inventory/InventoryDragEvent;", "onAbilityDamageEvent", "Lcom/projectkorra/projectkorra/event/AbilityDamageEntityEvent;", "getInventory", "Lorg/bukkit/inventory/Inventory;", "view", "Lorg/bukkit/inventory/InventoryView;", "rawSlot", "element-shop-giver" })
@SourceDebugExtension({ """
                        SMAP
                        ScrollListener.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 ScrollListener.kt
                        ru/elementcraft/shopgiver/listeners/ScrollListener
                        + 2 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        + 3 _Collections.kt
                        kotlin/collections/CollectionsKt___CollectionsKt
                        *L
                        1#1,447:1
                        13402#2,2:448
                        1863#3,2:450
                        *S KotlinDebug
                        *F
                        + 1 ScrollListener.kt
                        ru/elementcraft/shopgiver/listeners/ScrollListener
                        *L
                        161#1:448,2
                        214#1:450,2
                        *E
                        """ })
public final class ScrollListener implements Listener
{
    @NotNull
    private final Plugin plugin;
    @NotNull
    private final ConfigurationProvider<Configuration> config;
    @NotNull
    private final AttackModifierService attackModifierService;
    @NotNull
    private final Object2ObjectMap<UUID, List<ItemStack>> keepsScrollsOnDeath;
    private final int OUTSIDE;
    
    @Inject
    public ScrollListener(@NotNull final Plugin plugin, @NotNull final ConfigurationProvider<Configuration> config, @NotNull final AttackModifierService attackModifierService) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        Intrinsics.checkNotNullParameter((Object)config, "config");
        Intrinsics.checkNotNullParameter((Object)attackModifierService, "attackModifierService");
        this.plugin = plugin;
        this.config = config;
        this.attackModifierService = attackModifierService;
        final Object2ObjectMap map = FastMap.newMap();
        Intrinsics.checkNotNullExpressionValue((Object)map, "newMap(...)");
        this.keepsScrollsOnDeath = (Object2ObjectMap<UUID, List<ItemStack>>)map;
        this.OUTSIDE = -999;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public final void onPlayerInteractEvent(@NotNull final PlayerInteractEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final Player player2 = e.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        final ItemStack item = e.getItem();
        if (item == null || item.getType() == Material.AIR) {
            return;
        }
        if (e.getAction() != Action.RIGHT_CLICK_AIR && e.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        NBT.get(item, ScrollListener::onPlayerInteractEvent$lambda$0);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    public final void onPlayerInteractAtEntityEvent(@NotNull final PlayerInteractAtEntityEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        if (!(e.getRightClicked() instanceof LivingEntity)) {
            return;
        }
        final Entity rightClicked = e.getRightClicked();
        Intrinsics.checkNotNull((Object)rightClicked, "null cannot be cast to non-null type org.bukkit.entity.LivingEntity");
        final LivingEntity livingEntity = (LivingEntity)rightClicked;
        final Player player2 = e.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player2, "getPlayer(...)");
        final Player player = player2;
        final ItemStack itemInMainHand = player.getInventory().getItemInMainHand();
        Intrinsics.checkNotNullExpressionValue((Object)itemInMainHand, "getItemInMainHand(...)");
        final ItemStack item = itemInMainHand;
        if (item.getType() == Material.AIR) {
            return;
        }
        NBT.get(item, ScrollListener::onPlayerInteractAtEntityEvent$lambda$1);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onFurnaceBurnEvent(@NotNull final FurnaceBurnEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final ItemStack fuel = e.getFuel();
        Intrinsics.checkNotNullExpressionValue((Object)fuel, "getFuel(...)");
        final ItemStack item = fuel;
        if (item.getType() == Material.AIR) {
            return;
        }
        NBT.get(item, ScrollListener::onFurnaceBurnEvent$lambda$2);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onFurnaceSmeltEvent(@NotNull final FurnaceSmeltEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final ItemStack result = e.getResult();
        Intrinsics.checkNotNullExpressionValue((Object)result, "getResult(...)");
        final ItemStack item = result;
        if (item.getType() == Material.AIR) {
            return;
        }
        NBT.get(item, ScrollListener::onFurnaceSmeltEvent$lambda$3);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onPrepareAnvilEvent(@NotNull final PrepareAnvilEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final ItemStack[] storageContents = e.getInventory().getStorageContents();
        Intrinsics.checkNotNullExpressionValue((Object)storageContents, "getStorageContents(...)");
        final Object[] $this$forEach$iv = storageContents;
        final int $i$f$forEach = 0;
        for (int i = 0; i < $this$forEach$iv.length; ++i) {
            final Object element$iv = $this$forEach$iv[i];
            final ItemStack itemStack = (ItemStack)element$iv;
            final int n = 0;
            if (itemStack != null) {
                if (itemStack.getType() != Material.AIR) {
                    NBT.get(itemStack, ScrollListener::onPrepareAnvilEvent$lambda$5$lambda$4);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public final void onPlayerDeathEvent(@NotNull final PlayerDeathEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        if (!((Configuration)this.config.get()).getScrolls().getSaveOnDeath()) {
            return;
        }
        final Iterator iterator = e.getDrops().iterator();
        final ArrayList keepItems = new ArrayList();
        while (iterator.hasNext()) {
            final ItemStack item = iterator.next();
            if (item != null) {
                if (item.getType() == Material.AIR) {
                    continue;
                }
                NBT.get(item, ScrollListener::onPlayerDeathEvent$lambda$6);
            }
        }
        if (keepItems.isEmpty()) {
            return;
        }
        final Map map = (Map)this.keepsScrollsOnDeath;
        final Player player = e.getEntity().getPlayer();
        map.put((player != null) ? player.getUniqueId() : null, keepItems);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    public final void onPlayerRespawnEvent(@NotNull final PlayerRespawnEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final Player player = e.getPlayer();
        Intrinsics.checkNotNullExpressionValue((Object)player, "getPlayer(...)");
        final Player pl = player;
        final List list = (List)this.keepsScrollsOnDeath.get((Object)pl.getUniqueId());
        if (list == null) {
            return;
        }
        final List data = list;
        this.keepsScrollsOnDeath.remove((Object)pl.getUniqueId());
        Bukkit.getScheduler().runTask(this.plugin, ScrollListener::onPlayerRespawnEvent$lambda$8);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public final void onEntityDamageByEntityEvent(@NotNull final EntityDamageByEntityEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        Player player = null;
        if (e.getEntity() instanceof Player) {
            final Entity entity = e.getEntity();
            Intrinsics.checkNotNull((Object)entity, "null cannot be cast to non-null type org.bukkit.entity.Player");
            player = (Player)entity;
        }
        if (player == null) {
            return;
        }
        if (!player.isOnline()) {
            return;
        }
        if (player.isDead()) {
            return;
        }
        if (player.hasMetadata("NPC")) {
            return;
        }
        Player damager = null;
        if (e.getDamager() instanceof Player) {
            final Entity damager2 = e.getDamager();
            Intrinsics.checkNotNull((Object)damager2, "null cannot be cast to non-null type org.bukkit.entity.Player");
            damager = (Player)damager2;
        }
        else if (e.getDamager() instanceof AreaEffectCloud) {
            final Entity damager3 = e.getDamager();
            Intrinsics.checkNotNull((Object)damager3, "null cannot be cast to non-null type org.bukkit.entity.AreaEffectCloud");
            final AreaEffectCloud afc = (AreaEffectCloud)damager3;
            if (afc.getSource() instanceof Player) {
                final ProjectileSource source = afc.getSource();
                Intrinsics.checkNotNull((Object)source, "null cannot be cast to non-null type org.bukkit.entity.Player");
                damager = (Player)source;
            }
        }
        else if (e.getDamager() instanceof Projectile) {
            final Entity damager4 = e.getDamager();
            Intrinsics.checkNotNull((Object)damager4, "null cannot be cast to non-null type org.bukkit.entity.Projectile");
            final Projectile proj = (Projectile)damager4;
            if (proj.getShooter() instanceof Player) {
                final ProjectileSource shooter = proj.getShooter();
                Intrinsics.checkNotNull((Object)shooter, "null cannot be cast to non-null type org.bukkit.entity.Player");
                damager = (Player)shooter;
            }
        }
        if (damager == null) {
            return;
        }
        if (!damager.isOnline()) {
            return;
        }
        if (damager.hasMetadata("NPC")) {
            return;
        }
        if (damager.isDead()) {
            return;
        }
        if (player == damager) {
            return;
        }
        final AttackerModifier attackerModifierDamager = (AttackerModifier)this.attackModifierService.getModifiers().get((Object)damager.getUniqueId());
        if (attackerModifierDamager != null) {
            final DamageHandler suyuki = attackerModifierDamager.getSuyuki();
            if (suyuki != null) {
                suyuki.onDamage(player, damager);
                attackerModifierDamager.setSuyuki(null);
            }
            final DamageHandler spiritSovoliki = attackerModifierDamager.getSpiritSovoliki();
            if (spiritSovoliki != null) {
                spiritSovoliki.onDamage(player, damager);
                attackerModifierDamager.setSpiritSovoliki(null);
            }
        }
        final AttackerModifier attackerModifierVictim = (AttackerModifier)this.attackModifierService.getModifiers().get((Object)player.getUniqueId());
        if (attackerModifierVictim != null) {
            final DamageModifier benEnchantDamageModifier = attackerModifierVictim.getBendEnchantDamageModifier();
            if (benEnchantDamageModifier != null && (benEnchantDamageModifier.getUntil() - System.currentTimeMillis()) / 1000 > 0L && System.currentTimeMillis() - attackerModifierVictim.getLightningCooldown() > Duration.ofSeconds(20L).toMillis()) {
                attackerModifierVictim.setLightningCooldown(System.currentTimeMillis());
                damager.getWorld().strikeLightning(damager.getLocation());
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onInventoryClickEvent(@NotNull final InventoryClickEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final InventoryView view2 = e.getView();
        if (view2 == null) {
            return;
        }
        final InventoryView view = view2;
        final Inventory topInventory2 = view.getTopInventory();
        if (topInventory2 == null) {
            return;
        }
        final Inventory topInventory = topInventory2;
        final Inventory clickedInventory2 = e.getClickedInventory();
        if (clickedInventory2 == null) {
            return;
        }
        final Inventory clickedInventory = clickedInventory2;
        if (!(topInventory.getHolder() instanceof AnvilInventoryHolder)) {
            return;
        }
        if (!(e.getWhoClicked() instanceof Player)) {
            return;
        }
        final HumanEntity whoClicked = e.getWhoClicked();
        Intrinsics.checkNotNull((Object)whoClicked, "null cannot be cast to non-null type org.bukkit.entity.Player");
        final Player player = (Player)whoClicked;
        if (view.getBottomInventory() != clickedInventory) {
            e.setCancelled(true);
            if (view.getTopInventory() == clickedInventory) {
                final ItemStack cursor = e.getCursor();
                if (cursor == null) {
                    return;
                }
                final ItemStack item = cursor;
                if (item.getType().isBlock() || item.getType().isRecord()) {
                    return;
                }
                e.setCursor((ItemStack)null);
                final ItemStack clone2 = item.clone();
                Intrinsics.checkNotNullExpressionValue((Object)clone2, "clone(...)");
                final ItemStack clone = clone2;
                clone.setDurability((short)0);
                player.getInventory().addItem(new ItemStack[] { clone });
                player.closeInventory();
            }
            return;
        }
        final InventoryAction action2 = e.getAction();
        Intrinsics.checkNotNullExpressionValue((Object)action2, "getAction(...)");
        final InventoryAction action = action2;
        if (action == InventoryAction.COLLECT_TO_CURSOR) {
            e.setCancelled(true);
            return;
        }
        if (action != InventoryAction.MOVE_TO_OTHER_INVENTORY) {
            return;
        }
        e.setCancelled(true);
        final ItemStack currentItem = e.getCurrentItem();
        if (currentItem == null) {
            return;
        }
        final ItemStack item2 = currentItem;
        if (item2.getType().isBlock() || item2.getType().isRecord()) {
            return;
        }
        item2.setDurability((short)0);
        Bukkit.getScheduler().runTask(this.plugin, ScrollListener::onInventoryClickEvent$lambda$9);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onInventoryDragEvent(@NotNull final InventoryDragEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final InventoryView view2 = e.getView();
        if (view2 == null) {
            return;
        }
        final InventoryView view = view2;
        final Inventory topInventory2 = view.getTopInventory();
        if (topInventory2 == null) {
            return;
        }
        final Inventory topInventory = topInventory2;
        if (!(topInventory.getHolder() instanceof AnvilInventoryHolder)) {
            return;
        }
        if (!(e.getWhoClicked() instanceof Player)) {
            return;
        }
        for (final Integer slot : e.getRawSlots()) {
            final InventoryView view3 = view;
            final Integer n = slot;
            Intrinsics.checkNotNull((Object)n);
            final Inventory inventory = this.getInventory(view3, n);
            if (inventory == null) {
                continue;
            }
            final Inventory i = inventory;
            if (i == topInventory) {
                e.setCancelled(true);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    public final void onAbilityDamageEvent(@NotNull final AbilityDamageEntityEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final Player damager = e.getSource();
        if (damager != null) {
            final AttackerModifier attackerModifierForDamager = (AttackerModifier)this.attackModifierService.getModifiers().get((Object)damager.getUniqueId());
            if (attackerModifierForDamager != null) {
                final Integer instantDamage = attackerModifierForDamager.getInstantDamage();
                if (instantDamage != null) {
                    e.setDamage(e.getDamage() + instantDamage);
                    e.setIgnoreArmorPercent(1.0);
                    attackerModifierForDamager.setInstantDamage(null);
                }
                final DamageModifier azula = attackerModifierForDamager.getAzula();
                if (azula != null && (azula.getUntil() - System.currentTimeMillis()) / 1000 > 0L) {
                    e.setDamage(e.getDamage() * azula.getValue());
                }
            }
        }
        if (!(e.getEntity() instanceof Player)) {
            return;
        }
        final Entity entity = e.getEntity();
        Intrinsics.checkNotNull((Object)entity, "null cannot be cast to non-null type org.bukkit.entity.Player");
        final Player victim = (Player)entity;
        final AttackerModifier attackerModifierForVictim = (AttackerModifier)this.attackModifierService.getModifiers().get((Object)victim.getUniqueId());
        if (attackerModifierForVictim != null) {
            final DamageModifier roku = attackerModifierForVictim.getRoku();
            if (roku != null && (roku.getUntil() - System.currentTimeMillis()) / 1000 > 0L) {
                e.setDamage(e.getDamage() / roku.getValue());
            }
            final DamageModifier benEnchantDamageModifier = attackerModifierForVictim.getBendEnchantDamageModifier();
            if (benEnchantDamageModifier != null && (benEnchantDamageModifier.getUntil() - System.currentTimeMillis()) / 1000 > 0L) {
                e.setDamage(e.getDamage() * (1 - benEnchantDamageModifier.getValue()));
            }
        }
    }
    
    private final Inventory getInventory(final InventoryView view, final int rawSlot) {
        if (rawSlot == this.OUTSIDE || rawSlot == -1) {
            return null;
        }
        Preconditions.checkArgument(rawSlot >= 0, "Negative, non outside slot %s", rawSlot);
        Preconditions.checkArgument(rawSlot < view.countSlots(), "Slot %s greater than inventory slot count", rawSlot);
        return (rawSlot < view.getTopInventory().getSize()) ? view.getTopInventory() : view.getBottomInventory();
    }
    
    private static final void onPlayerInteractEvent$lambda$0(final PlayerInteractEvent $e, final Player $player, final ScrollListener this$0, final ItemStack $item, final ReadableItemNBT it) {
        final String scroll = it.getString("scroll");
        if (scroll == null || scroll.length() == 0) {
            return;
        }
        ScrollItemType scrollItemType = null;
        try {
            scrollItemType = ScrollItemType.valueOf(scroll);
        }
        catch (final Exception ex) {
            return;
        }
        $e.setCancelled(true);
        $e.setUseItemInHand(Event.Result.DENY);
        $e.setUseInteractedBlock(Event.Result.DENY);
        if ($e.getHand() != EquipmentSlot.HAND) {
            return;
        }
        final boolean canRemove = scrollItemType.onClick($player, this$0.plugin, this$0.attackModifierService, (Configuration)this$0.config.get());
        if (canRemove) {
            $item.setAmount($item.getAmount() - 1);
        }
    }
    
    private static final void onPlayerInteractAtEntityEvent$lambda$1(final PlayerInteractAtEntityEvent $e, final Player $player, final LivingEntity $livingEntity, final ScrollListener this$0, final ItemStack $item, final ReadableItemNBT it) {
        final String scroll = it.getString("scroll");
        if (scroll == null || scroll.length() == 0) {
            return;
        }
        ScrollItemType scrollItemType = null;
        try {
            scrollItemType = ScrollItemType.valueOf(scroll);
        }
        catch (final Exception ex) {
            return;
        }
        $e.setCancelled(true);
        if ($e.getHand() != EquipmentSlot.HAND) {
            return;
        }
        final boolean canRemove = scrollItemType.onEntityClick($player, $livingEntity, this$0.plugin, this$0.attackModifierService, (Configuration)this$0.config.get());
        if (canRemove) {
            $item.setAmount($item.getAmount() - 1);
        }
    }
    
    private static final void onFurnaceBurnEvent$lambda$2(final FurnaceBurnEvent $e, final ReadableItemNBT it) {
        final String scroll = it.getString("scroll");
        if (scroll == null || scroll.length() == 0) {
            return;
        }
        $e.setCancelled(true);
    }
    
    private static final void onFurnaceSmeltEvent$lambda$3(final FurnaceSmeltEvent $e, final ReadableItemNBT it) {
        final String scroll = it.getString("scroll");
        if (scroll == null || scroll.length() == 0) {
            return;
        }
        $e.setCancelled(true);
    }
    
    private static final void onPrepareAnvilEvent$lambda$5$lambda$4(final PrepareAnvilEvent $e, final ReadableItemNBT it) {
        final String scroll = it.getString("scroll");
        if (scroll == null || scroll.length() == 0) {
            return;
        }
        $e.setResult((ItemStack)null);
    }
    
    private static final void onPlayerDeathEvent$lambda$6(final ArrayList $keepItems, final ItemStack $item, final Iterator $iterator, final ReadableItemNBT it) {
        final String scroll = it.getString("scroll");
        if (scroll == null || scroll.length() == 0) {
            return;
        }
        $keepItems.add($item.clone());
        $iterator.remove();
    }
    
    private static final void onPlayerRespawnEvent$lambda$8(final List $data, final Player $pl) {
        final Iterable $this$forEach$iv = $data;
        final int $i$f$forEach = 0;
        for (final Object element$iv : $this$forEach$iv) {
            final ItemStack itemStack = (ItemStack)element$iv;
            final int n = 0;
            $pl.getInventory().addItem(new ItemStack[] { itemStack });
        }
    }
    
    private static final void onInventoryClickEvent$lambda$9(final Player $player) {
        $player.closeInventory();
    }
}
