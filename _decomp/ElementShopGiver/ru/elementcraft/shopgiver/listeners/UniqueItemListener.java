// 
// Decompiled by Procyon v0.6.0
// 

package ru.elementcraft.shopgiver.listeners;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadableItemNBT;
import org.bukkit.attribute.AttributeInstance;
import java.util.Iterator;
import org.bukkit.Sound;
import org.bukkit.Particle;
import org.bukkit.attribute.Attribute;
import kotlin.jvm.internal.ArrayIteratorKt;
import org.bukkit.event.entity.EntityDamageEvent;
import com.sk89q.worldguard.protection.regions.RegionQuery;
import com.sk89q.worldguard.protection.flags.StateFlag;
import com.sk89q.worldedit.bukkit.BukkitAdapter;
import com.sk89q.worldguard.WorldGuard;
import com.sk89q.worldguard.bukkit.WorldGuardPlugin;
import org.bukkit.Location;
import org.bukkit.inventory.PlayerInventory;
import org.bukkit.projectiles.ProjectileSource;
import org.bukkit.entity.Entity;
import org.bukkit.potion.PotionEffect;
import org.bukkit.potion.PotionEffectType;
import com.projectkorra.projectkorra.BendingPlayer;
import net.minelink.ctplus.CombatTagPlus;
import java.util.function.Function;
import ru.elementcraft.shopgiver.UniqueItemType;
import org.bukkit.entity.Arrow;
import org.bukkit.entity.Projectile;
import org.bukkit.entity.AreaEffectCloud;
import org.bukkit.entity.Player;
import kotlin.jvm.internal.Ref;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import ru.elementcraft.commons.__libraries__.com.google.inject.Inject;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.bukkit.plugin.Plugin;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.Metadata;
import org.bukkit.event.Listener;

@Metadata(mv = { 2, 1, 0 }, k = 1, xi = 48, d1 = { """
                                                   \u0000H
                                                   \u0002\u0018\u0002
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0002\b\u0005
                                                   \u0002\u0010\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0018\u0002
                                                   \u0000
                                                   \u0002\u0010\u000b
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
                                                   \u0000\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\b\u001a\u00020	2\u0006\u0010
                                                   \u001a\u00020\u000bH\u0007J\u0010\u0010\f\u001a\u00020	2\u0006\u0010
                                                   \u001a\u00020\rH\u0007J\u0018\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0002J\u0010\u0010\u0014\u001a\u00020	2\u0006\u0010
                                                   \u001a\u00020\u0015H\u0007J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b
                                                   \u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u001a""" }, d2 = { "Lru/elementcraft/shopgiver/listeners/UniqueItemListener;", "Lorg/bukkit/event/Listener;", "plugin", "Lorg/bukkit/plugin/Plugin;", "<init>", "(Lorg/bukkit/plugin/Plugin;)V", "getPlugin", "()Lorg/bukkit/plugin/Plugin;", "onPrepareAnvilEvent", "", "e", "Lorg/bukkit/event/inventory/PrepareAnvilEvent;", "onEntityDamageByEntityEvent", "Lorg/bukkit/event/entity/EntityDamageByEntityEvent;", "canBuild", "", "player", "Lorg/bukkit/entity/Player;", "location", "Lorg/bukkit/Location;", "onEntityDamageEvent", "Lorg/bukkit/event/entity/EntityDamageEvent;", "findItemInHand", "Lorg/bukkit/inventory/ItemStack;", "inventory", "Lorg/bukkit/inventory/PlayerInventory;", "element-shop-giver" })
@SourceDebugExtension({ """
                        SMAP
                        UniqueItemListener.kt
                        Kotlin
                        *S Kotlin
                        *F
                        + 1 UniqueItemListener.kt
                        ru/elementcraft/shopgiver/listeners/UniqueItemListener
                        + 2 _Arrays.kt
                        kotlin/collections/ArraysKt___ArraysKt
                        *L
                        1#1,273:1
                        13402#2,2:274
                        *S KotlinDebug
                        *F
                        + 1 UniqueItemListener.kt
                        ru/elementcraft/shopgiver/listeners/UniqueItemListener
                        *L
                        39#1:274,2
                        *E
                        """ })
public final class UniqueItemListener implements Listener
{
    @NotNull
    private final Plugin plugin;
    
    @Inject
    public UniqueItemListener(@NotNull final Plugin plugin) {
        Intrinsics.checkNotNullParameter((Object)plugin, "plugin");
        this.plugin = plugin;
    }
    
    @NotNull
    public final Plugin getPlugin() {
        return this.plugin;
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
                    NBT.get(itemStack, UniqueItemListener::onPrepareAnvilEvent$lambda$1$lambda$0);
                }
            }
        }
    }
    
    @EventHandler(priority = EventPriority.LOWEST, ignoreCancelled = true)
    public final void onEntityDamageByEntityEvent(@NotNull final EntityDamageByEntityEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        final Ref.ObjectRef player = new Ref.ObjectRef();
        if (e.getEntity() instanceof Player) {
            final Ref.ObjectRef objectRef = player;
            final Entity entity = e.getEntity();
            Intrinsics.checkNotNull((Object)entity, "null cannot be cast to non-null type org.bukkit.entity.Player");
            objectRef.element = entity;
        }
        if (player.element == null) {
            return;
        }
        if (!((Player)player.element).isOnline()) {
            return;
        }
        if (((Player)player.element).isDead()) {
            return;
        }
        if (((Player)player.element).hasMetadata("NPC")) {
            return;
        }
        Player damager = null;
        Projectile projectile = null;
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
                projectile = proj;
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
        if (player.element == damager) {
            return;
        }
        if (projectile instanceof Arrow) {
            final PlayerInventory inventory2 = damager.getInventory();
            Intrinsics.checkNotNullExpressionValue((Object)inventory2, "getInventory(...)");
            final PlayerInventory inventory = inventory2;
            final ItemStack itemStack = this.findItemInHand(inventory);
            if (itemStack != null) {
                final UniqueItemType uniqueItemType = (UniqueItemType)NBT.get(itemStack, (Function)UniqueItemListener::onEntityDamageByEntityEvent$lambda$2);
                if (uniqueItemType == UniqueItemType.BLIND_JUSTICE) {
                    final Player player2 = damager;
                    final Location location = ((Player)player.element).getLocation();
                    Intrinsics.checkNotNullExpressionValue((Object)location, "getLocation(...)");
                    if (!this.canBuild(player2, location)) {
                        return;
                    }
                    if (CombatTagPlus.getInstance().getTagManager().isTagged(damager.getUniqueId())) {
                        return;
                    }
                    final BendingPlayer bendingPlayer = BendingPlayer.getBendingPlayer(((Player)player.element).getUniqueId());
                    if (bendingPlayer != null && bendingPlayer.isUnderControlImmunity()) {
                        return;
                    }
                    ((Player)player.element).addPotionEffect(new PotionEffect(PotionEffectType.BLINDNESS, 60, 0, false, false));
                    final Location location2 = ((Player)player.element).getLocation();
                    Intrinsics.checkNotNullExpressionValue((Object)location2, "getLocation(...)");
                    final Location currentLocation = location2;
                    final UniqueItemListener$onEntityDamageByEntityEvent$task.UniqueItemListener$onEntityDamageByEntityEvent$task$1 task = new UniqueItemListener$onEntityDamageByEntityEvent$task.UniqueItemListener$onEntityDamageByEntityEvent$task$1(player, currentLocation, bendingPlayer);
                    task.runTaskTimer(this.plugin, 1L, 1L);
                }
            }
        }
    }
    
    private final boolean canBuild(final Player player, final Location location) {
        final WorldGuardPlugin wgPlugin = WorldGuardPlugin.inst();
        final RegionQuery query = WorldGuard.getInstance().getPlatform().getRegionContainer().createQuery();
        return query.testBuild(BukkitAdapter.adapt(location), wgPlugin.wrapPlayer(player), new StateFlag[0]);
    }
    
    @EventHandler(ignoreCancelled = true)
    public final void onEntityDamageEvent(@NotNull final EntityDamageEvent e) {
        Intrinsics.checkNotNullParameter((Object)e, "e");
        if (e.getCause() == EntityDamageEvent.DamageCause.VOID) {
            return;
        }
        final Entity entity = e.getEntity();
        Intrinsics.checkNotNullExpressionValue((Object)entity, "getEntity(...)");
        final Entity victim = entity;
        if (victim instanceof Player) {
            if (e.getFinalDamage() <= 0.0) {
                return;
            }
            if (e.getFinalDamage() < ((Player)victim).getHealth()) {
                return;
            }
            final PlayerInventory inventory2 = ((Player)victim).getInventory();
            Intrinsics.checkNotNullExpressionValue((Object)inventory2, "getInventory(...)");
            final PlayerInventory inventory = inventory2;
            final ItemStack itemStack = this.findItemInHand(inventory);
            if (itemStack != null && itemStack.getType() == Material.TOTEM_OF_UNDYING) {
                return;
            }
            int armorIndex = -1;
            final Iterator iterator = ArrayIteratorKt.iterator((Object[])inventory.getArmorContents());
            while (iterator.hasNext()) {
                final ItemStack armor = (ItemStack)iterator.next();
                ++armorIndex;
                if (armor == null || armor.getType() == Material.AIR) {
                    continue;
                }
                final UniqueItemType uniqueItemType = (UniqueItemType)NBT.get(armor, (Function)UniqueItemListener::onEntityDamageEvent$lambda$3);
                if (uniqueItemType == UniqueItemType.IDEAL_DUELIST) {
                    e.setDamage(0.0);
                    final ItemStack[] newArmorContent = inventory.getArmorContents();
                    newArmorContent[armorIndex] = new ItemStack(Material.AIR);
                    inventory.setArmorContents(newArmorContent);
                    final double n;
                    final double newHealth = n = ((Player)victim).getHealth() + 1;
                    final AttributeInstance attribute = ((Player)victim).getAttribute(Attribute.GENERIC_MAX_HEALTH);
                    final Double n2 = (attribute != null) ? Double.valueOf(attribute.getValue()) : null;
                    Intrinsics.checkNotNull((Object)n2);
                    if (n <= n2) {
                        ((Player)victim).setHealth(newHealth);
                    }
                    for (final PotionEffect effect : ((Player)victim).getActivePotionEffects()) {
                        ((Player)victim).removePotionEffect(effect.getType());
                    }
                    ((Player)victim).addPotionEffect(new PotionEffect(PotionEffectType.REGENERATION, 800, 1, false, false));
                    ((Player)victim).addPotionEffect(new PotionEffect(PotionEffectType.ABSORPTION, 100, 1, false, false));
                    ((Player)victim).addPotionEffect(new PotionEffect(PotionEffectType.FIRE_RESISTANCE, 800, 1, false, false));
                    final BendingPlayer bendingPlayer2;
                    final BendingPlayer bendingPlayer = bendingPlayer2 = BendingPlayer.getBendingPlayer(((Player)victim).getUniqueId());
                    if (bendingPlayer2 != null) {
                        bendingPlayer2.removeAllPossibleControls(7);
                    }
                    ((Player)victim).getWorld().spawnParticle(Particle.TOTEM, ((Player)victim).getLocation(), 20, 1.0, 1.0, 1.0);
                    ((Player)victim).getWorld().playSound(((Player)victim).getLocation(), Sound.ITEM_TOTEM_USE, 1.0f, 1.0f);
                    break;
                }
            }
        }
    }
    
    private final ItemStack findItemInHand(final PlayerInventory inventory) {
        ItemStack itemStack = null;
        if (inventory.getItemInMainHand() != null) {
            itemStack = inventory.getItemInMainHand();
        }
        else if (inventory.getItemInOffHand() != null) {
            itemStack = inventory.getItemInOffHand();
        }
        return itemStack;
    }
    
    private static final void onPrepareAnvilEvent$lambda$1$lambda$0(final PrepareAnvilEvent $e, final ReadableItemNBT it) {
        final String uniqueItem = it.getString("unique_item_type");
        if (uniqueItem == null || uniqueItem.length() == 0) {
            return;
        }
        $e.setResult((ItemStack)null);
    }
    
    private static final UniqueItemType onEntityDamageByEntityEvent$lambda$2(final ReadableItemNBT it) {
        final String uniqueItem = it.getString("unique_item_type");
        if (uniqueItem == null || uniqueItem.length() == 0) {
            return null;
        }
        try {
            return UniqueItemType.valueOf(uniqueItem);
        }
        catch (final Exception ex) {
            return null;
        }
    }
    
    private static final UniqueItemType onEntityDamageEvent$lambda$3(final ReadableItemNBT it) {
        final String uniqueItem = it.getString("unique_item_type");
        if (uniqueItem == null || uniqueItem.length() == 0) {
            return null;
        }
        try {
            return UniqueItemType.valueOf(uniqueItem);
        }
        catch (final Exception ex) {
            return null;
        }
    }
}
