// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.scheduler.BukkitRunnable;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.entity.EntityDamageEvent$DamageCause;
import org.bukkit.event.entity.EntityDeathEvent;
import org.bukkit.event.player.PlayerItemBreakEvent;
import org.bukkit.event.player.PlayerBucketFillEvent;
import org.bukkit.event.player.PlayerBucketEmptyEvent;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.block.BlockMultiPlaceEvent;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerPickupItemEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.GameMode;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.entity.FoodLevelChangeEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.Material;
import org.bukkit.event.player.PlayerFishEvent;
import org.bukkit.event.entity.ProjectileLaunchEvent;
import org.bukkit.entity.EntityType;
import org.bukkit.event.entity.EntityShootBowEvent;
import org.bukkit.event.player.PlayerEditBookEvent;
import org.bukkit.block.Block;
import org.bukkit.event.player.PlayerAnimationType;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.event.block.Action;
import org.bukkit.event.Event$Result;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.boss.BarFlag;
import org.bukkit.boss.BossBar;
import dev.lone.itemsadder.Main;
import dev.lone.LoneLibs.S;
import java.util.concurrent.atomic.AtomicBoolean;
import org.bukkit.inventory.ItemStack;
import java.util.ArrayList;
import org.bukkit.entity.LivingEntity;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import java.util.UUID;
import java.util.Iterator;
import java.util.Map;
import org.bukkit.event.Listener;
import javax.annotation.Nullable;
import java.util.List;
import org.bukkit.event.Event;
import java.util.HashMap;
import org.bukkit.plugin.Plugin;

public class dt implements U
{
    private static dt rM;
    final Plugin rN;
    final G rO;
    public final HashMap<Class<? extends Event>, List<dr>> rP;
    public final dq rQ;
    
    @Nullable
    public static dt gk() {
        return dt.rM;
    }
    
    public dt(final Plugin rn, final G ro) {
        this.rP = new HashMap<Class<? extends Event>, List<dr>>();
        this.rQ = new dq();
        if (dt.rM != null) {
            dt.rM.rQ.gj();
            dt.rM.unregister();
        }
        dt.rM = this;
        this.rN = rn;
        this.rO = ro;
        sf.a((Listener)this, rn);
        rA.b(p0 -> {
            this.rQ.rI.entrySet().iterator();
            final Iterator iterator;
            while (iterator.hasNext()) {
                iterator.next().getValue().entrySet().iterator();
                final Iterator iterator2;
                while (iterator2.hasNext()) {
                    final ff ff = iterator2.next().getValue();
                    final eL wa = ff.wa;
                    final long vz = ff.vZ;
                    if (wa != null) {
                        wa.ut.rF.entrySet().iterator();
                        final Iterator iterator3;
                        while (iterator3.hasNext()) {
                            if (System.currentTimeMillis() - vz > iterator3.next().getValue()) {
                                iterator2.remove();
                            }
                        }
                    }
                }
            }
        }, 12000L, 24000L);
    }
    
    public void gl() {
        if (R.ek && G.k().y()) {
            rA.b(p0 -> {
                if (!this.rQ.rI.isEmpty()) {
                    this.rQ.rI.entrySet().iterator();
                    final Iterator iterator;
                    while (iterator.hasNext()) {
                        final Map.Entry<K, HashMap> entry = iterator.next();
                        final HashMap hashMap = entry.getValue();
                        if (hashMap.isEmpty()) {
                            continue;
                        }
                        else {
                            Bukkit.getPlayer((UUID)entry.getKey());
                            final LivingEntity livingEntity;
                            if (livingEntity != null) {
                                if (!((Player)livingEntity).isOnline()) {
                                    continue;
                                }
                                else {
                                    hashMap.entrySet().iterator();
                                    final Iterator iterator2;
                                    while (iterator2.hasNext()) {
                                        final ff ff = iterator2.next().getValue();
                                        if (!ff.hw()) {
                                            continue;
                                        }
                                        else {
                                            final eL wa = ff.wa;
                                            if (wa != null && wa.gJ()) {
                                                ff.a(!this.b(livingEntity, wa), (Player)livingEntity);
                                            }
                                            else {
                                                continue;
                                            }
                                        }
                                    }
                                }
                            }
                            else {
                                continue;
                            }
                        }
                    }
                }
            }, 1L, R.el);
        }
    }
    
    public <T extends Event> void a(final dr<T> dr) {
        final List value = this.rP.getOrDefault(dr.rK, new ArrayList<dr>());
        value.add(dr);
        this.rP.put(dr.rK, value);
    }
    
    void a(final Event event, final eL el, final ItemStack itemStack) {
        if (el == null) {
            return;
        }
        final List list = this.rP.get(event.getClass());
        if (list == null) {
            return;
        }
        final Iterator iterator = list.iterator();
        while (iterator.hasNext()) {
            ((dr)iterator.next()).rL.execute((T)event, el, itemStack);
        }
    }
    
    public boolean a(final LivingEntity livingEntity, final eL el) {
        if (!el.gJ()) {
            return true;
        }
        final Player player = (Player)livingEntity;
        if (el.gX() == null) {
            return false;
        }
        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        final ff ff = (ff)S.mapData((HashMap)this.rQ.rI, (Object)livingEntity.getUniqueId(), (Object)el.uA, p4 -> {
            atomicBoolean2.set((boolean)(1 != 0));
            return new ff(el2, G.k().aW.g(player2, fe.vU));
        });
        final boolean b = atomicBoolean.get() || ff.fc();
        if (b) {
            ff.hv();
        }
        ff.a(true, player);
        return b;
    }
    
    public boolean b(final LivingEntity livingEntity, final eL el) {
        if (!el.gJ()) {
            return true;
        }
        final Player key = (Player)livingEntity;
        final fe gx = el.gX();
        if (gx == null) {
            return false;
        }
        boolean b = true;
        final ff ff = (ff)S.mapData((HashMap)this.rQ.rI, (Object)livingEntity.getUniqueId(), (Object)el.uA, p3 -> new ff(el2, G.k().aW.g(player, fe.vU)));
        if (!ff.fc()) {
            b = false;
            final long hr = ff.hr();
            switch (du.rR[gx.vT.ordinal()]) {
                case 2: {
                    if (ff.ht()) {
                        key.sendTitle(" ", Main.Ax.dR("please-wait-events-cooldown").replace("{interval}", ff.hs()), ff.hu() ? 15 : 0, 25, 0);
                        break;
                    }
                    break;
                }
                case 3: {
                    ff.b(gx.vV - hr * gx.vV / el.gI(), key);
                    break;
                }
                case 4: {
                    this.rQ.rJ.computeIfAbsent(key, p3 -> {
                        Bukkit.createBossBar(Main.Ax.dR("cooldown-bossbar-title"), fe2.hp(), fe2.hq(), new BarFlag[0]);
                        final BossBar bossBar;
                        bossBar.setProgress((double)n);
                        bossBar.addPlayer(player2);
                        return bossBar;
                    }).setProgress((double)(1.0f - hr / (float)el.gI()));
                    break;
                }
            }
        }
        return b;
    }
    
    private boolean i(final PlayerInteractEvent playerInteractEvent) {
        return playerInteractEvent.useInteractedBlock() == Event$Result.DENY && playerInteractEvent.getAction() != Action.RIGHT_CLICK_AIR && playerInteractEvent.getAction() != Action.LEFT_CLICK_AIR;
    }
    
    private boolean j(final PlayerInteractEvent playerInteractEvent) {
        return this.i(playerInteractEvent) && playerInteractEvent.useItemInHand() == Event$Result.DENY;
    }
    
    @EventHandler(priority = EventPriority.HIGHEST)
    void k(final PlayerInteractEvent playerInteractEvent) {
        if (this.j(playerInteractEvent)) {
            return;
        }
        final ItemStack item = playerInteractEvent.getItem();
        final eL c = this.rO.c(item);
        if (c == null) {
            return;
        }
        this.a((Event)playerInteractEvent, c, item);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void d(final PlayerAnimationEvent playerAnimationEvent) {
        if (playerAnimationEvent.getAnimationType() == PlayerAnimationType.ARM_SWING) {
            if (L.cd.d(playerAnimationEvent.getPlayer())) {
                return;
            }
            if (L.cd.f(playerAnimationEvent.getPlayer())) {
                return;
            }
            if (L.cd.g(playerAnimationEvent.getPlayer())) {
                return;
            }
            final ItemStack itemInHand = playerAnimationEvent.getPlayer().getItemInHand();
            final eL c = this.rO.c(itemInHand);
            if (c == null) {
                return;
            }
            final sA sa = new sA(playerAnimationEvent.getPlayer(), 6.2);
            if (sa.a(sC.ENTITY) && sa.qf()) {
                if (sa.qe().getLocation().distance(playerAnimationEvent.getPlayer().getLocation()) < 3.3) {
                    return;
                }
                this.a((Event)new PlayerInteractEvent(playerAnimationEvent.getPlayer(), Action.LEFT_CLICK_AIR, playerAnimationEvent.getPlayer().getItemInHand(), (Block)null, playerAnimationEvent.getPlayer().getFacing()), c, itemInHand);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    void a(final PlayerEditBookEvent playerEditBookEvent) {
        final ItemStack item = playerEditBookEvent.getPlayer().getInventory().getItem(playerEditBookEvent.getSlot());
        final eL c = this.rO.c(item);
        if (c == null) {
            return;
        }
        this.a((Event)playerEditBookEvent, c, item);
    }
    
    @EventHandler(ignoreCancelled = true)
    void b(final EntityShootBowEvent entityShootBowEvent) {
        if (entityShootBowEvent.getEntity().getType() != EntityType.PLAYER) {
            return;
        }
        final ItemStack bow = entityShootBowEvent.getBow();
        final eF ef = (eF)this.rO.c(bow);
        if (ef == null) {
            return;
        }
        this.a((Event)entityShootBowEvent, ef, bow);
    }
    
    @EventHandler(ignoreCancelled = true)
    void a(final iF if1) {
        final ItemStack jk = if1.jk();
        final eL c = this.rO.c(jk);
        if (c == null) {
            return;
        }
        this.a((Event)if1, c, jk);
    }
    
    @EventHandler(ignoreCancelled = true)
    void b(final ProjectileLaunchEvent projectileLaunchEvent) {
        if (!(projectileLaunchEvent.getEntity().getShooter() instanceof Player)) {
            return;
        }
        final ItemStack c = rm.c(projectileLaunchEvent.getEntity());
        if (c == null) {
            return;
        }
        this.a((Event)projectileLaunchEvent, this.rO.c(c), c);
    }
    
    @EventHandler(ignoreCancelled = true)
    void a(final PlayerFishEvent playerFishEvent) {
        final ItemStack a = this.rO.a(playerFishEvent.getPlayer(), Material.FISHING_ROD);
        if (a == null) {
            return;
        }
        this.a((Event)playerFishEvent, this.rO.c(a), a);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void b(final PlayerItemConsumeEvent playerItemConsumeEvent) {
        final ItemStack item = playerItemConsumeEvent.getItem();
        final eL c = this.rO.c(item);
        if (c == null) {
            return;
        }
        this.a((Event)playerItemConsumeEvent, c, item);
    }
    
    @EventHandler(ignoreCancelled = true)
    void b(final FoodLevelChangeEvent foodLevelChangeEvent) {
        if (sf.c(foodLevelChangeEvent)) {
            return;
        }
        if (foodLevelChangeEvent.getItem() == null) {
            return;
        }
        final ItemStack item = foodLevelChangeEvent.getItem();
        final eL c = this.rO.c(item);
        if (c == null) {
            return;
        }
        this.a((Event)foodLevelChangeEvent, c, item);
    }
    
    @EventHandler(ignoreCancelled = true)
    void d(final EntityDamageByEntityEvent entityDamageByEntityEvent) {
        if (sf.g(entityDamageByEntityEvent)) {
            return;
        }
        if (entityDamageByEntityEvent.getDamager() instanceof Player) {
            final ItemStack itemInMainHand = ((Player)entityDamageByEntityEvent.getDamager()).getInventory().getItemInMainHand();
            final eL c = this.rO.c(itemInMainHand);
            if (c != null) {
                this.a((Event)entityDamageByEntityEvent, c, itemInMainHand);
            }
        }
        if (entityDamageByEntityEvent.getEntity() instanceof Player) {
            final Player player = (Player)entityDamageByEntityEvent.getEntity();
            for (final EquipmentSlot equipmentSlot : rm.Tp) {
                final ItemStack item = player.getInventory().getItem(equipmentSlot);
                final eL c2 = this.rO.c(item);
                if (c2 != null) {
                    this.a(eE.a(player, entityDamageByEntityEvent.getDamager(), true, equipmentSlot), c2, item);
                }
            }
            final ItemStack itemInMainHand2 = player.getInventory().getItemInMainHand();
            final eL c3 = this.rO.c(itemInMainHand2);
            if (c3 != null) {
                this.a(eE.a(player, entityDamageByEntityEvent.getDamager(), false, EquipmentSlot.HAND), c3, itemInMainHand2);
            }
            final ItemStack itemInOffHand = player.getInventory().getItemInOffHand();
            final eL c4 = this.rO.c(itemInOffHand);
            if (c4 != null) {
                this.a(eE.a(player, entityDamageByEntityEvent.getDamager(), false, EquipmentSlot.OFF_HAND), c4, itemInOffHand);
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    void a(final PlayerInteractEntityEvent playerInteractEntityEvent) {
        final Player player = playerInteractEntityEvent.getPlayer();
        final ItemStack itemStack = (playerInteractEntityEvent.getHand() == EquipmentSlot.HAND) ? player.getInventory().getItemInMainHand() : player.getInventory().getItemInOffHand();
        final eL c = this.rO.c(itemStack);
        if (c == null) {
            return;
        }
        this.a((Event)playerInteractEntityEvent, c, itemStack);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void f(final BlockBreakEvent blockBreakEvent) {
        if (sf.g(blockBreakEvent)) {
            return;
        }
        if (blockBreakEvent.getPlayer().getGameMode() == GameMode.CREATIVE) {
            return;
        }
        final ItemStack itemInMainHand = blockBreakEvent.getPlayer().getInventory().getItemInMainHand();
        final eL c = this.rO.c(itemInMainHand);
        if (c == null) {
            return;
        }
        this.a((Event)blockBreakEvent, c, itemInMainHand);
    }
    
    @EventHandler(ignoreCancelled = true)
    void c(final PlayerDropItemEvent playerDropItemEvent) {
        final ItemStack itemStack = playerDropItemEvent.getItemDrop().getItemStack();
        final eL c = this.rO.c(itemStack);
        if (c == null) {
            return;
        }
        this.a((Event)playerDropItemEvent, c, itemStack);
    }
    
    @EventHandler(ignoreCancelled = true)
    void a(final iG ig) {
        if (this.rO.c(ig.getItemStack()) == null) {
            return;
        }
        rA.d(() -> this.a((Event)ig2, el, itemStack));
    }
    
    @EventHandler(ignoreCancelled = true)
    void a(final PlayerPickupItemEvent playerPickupItemEvent) {
        final ItemStack itemStack = playerPickupItemEvent.getItem().getItemStack();
        final eL c = this.rO.c(itemStack);
        if (c == null) {
            return;
        }
        this.a((Event)playerPickupItemEvent, c, itemStack);
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void h(final BlockPlaceEvent blockPlaceEvent) {
        if (!blockPlaceEvent.canBuild() || sf.j(blockPlaceEvent)) {
            return;
        }
        final ItemStack itemInHand = blockPlaceEvent.getItemInHand();
        final eL c = this.rO.c(itemInHand);
        if (c == null) {
            return;
        }
        this.a((Event)blockPlaceEvent, c, itemInHand);
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void a(final BlockMultiPlaceEvent blockMultiPlaceEvent) {
        if (blockMultiPlaceEvent.isCancelled() || !blockMultiPlaceEvent.canBuild()) {
            return;
        }
        final ItemStack itemInHand = blockMultiPlaceEvent.getItemInHand();
        final eL c = this.rO.c(itemInHand);
        if (c == null) {
            return;
        }
        this.a((Event)blockMultiPlaceEvent, c, itemInHand);
    }
    
    @EventHandler
    void e(final InventoryClickEvent inventoryClickEvent) {
        eL el;
        ItemStack itemStack;
        if (inventoryClickEvent.getCurrentItem() == null || inventoryClickEvent.getCurrentItem().getType() == Material.AIR) {
            el = this.rO.c(inventoryClickEvent.getCursor());
            itemStack = inventoryClickEvent.getCursor();
        }
        else {
            el = this.rO.c(inventoryClickEvent.getCurrentItem());
            itemStack = inventoryClickEvent.getCurrentItem();
        }
        if (el != null) {
            this.a((Event)inventoryClickEvent, el, itemStack);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void c(final PlayerBucketEmptyEvent playerBucketEmptyEvent) {
        ItemStack itemStack = null;
        if (playerBucketEmptyEvent.getPlayer().getInventory().getItemInMainHand().getType() == Material.WATER_BUCKET) {
            itemStack = playerBucketEmptyEvent.getPlayer().getInventory().getItemInMainHand();
        }
        else if (playerBucketEmptyEvent.getPlayer().getInventory().getItemInOffHand().getType() == Material.WATER_BUCKET) {
            itemStack = playerBucketEmptyEvent.getPlayer().getInventory().getItemInOffHand();
        }
        final eL c = this.rO.c(itemStack);
        if (c == null) {
            return;
        }
        this.a((Event)playerBucketEmptyEvent, c, itemStack);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void b(final PlayerBucketFillEvent playerBucketFillEvent) {
        ItemStack itemStack = null;
        if (playerBucketFillEvent.getPlayer().getInventory().getItemInMainHand().getType() == Material.BUCKET) {
            itemStack = playerBucketFillEvent.getPlayer().getInventory().getItemInMainHand();
        }
        else if (playerBucketFillEvent.getPlayer().getInventory().getItemInOffHand().getType() == Material.BUCKET) {
            itemStack = playerBucketFillEvent.getPlayer().getInventory().getItemInOffHand();
        }
        final eL c = this.rO.c(itemStack);
        if (c == null) {
            return;
        }
        this.a((Event)playerBucketFillEvent, c, itemStack);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void a(final PlayerItemBreakEvent playerItemBreakEvent) {
        final ItemStack brokenItem = playerItemBreakEvent.getBrokenItem();
        final eL c = this.rO.c(brokenItem);
        if (c == null) {
            return;
        }
        this.a((Event)playerItemBreakEvent, c, brokenItem);
    }
    
    @EventHandler(priority = EventPriority.HIGHEST, ignoreCancelled = true)
    void c(final EntityDeathEvent entityDeathEvent) {
        if (entityDeathEvent.getEntity().getKiller() != null && entityDeathEvent.getEntity().getLastDamageCause() != null && (entityDeathEvent.getEntity().getLastDamageCause().getCause() == EntityDamageEvent$DamageCause.ENTITY_SWEEP_ATTACK || entityDeathEvent.getEntity().getLastDamageCause().getCause() == EntityDamageEvent$DamageCause.ENTITY_ATTACK)) {
            final Player killer = entityDeathEvent.getEntity().getKiller();
            final ItemStack itemInHand = killer.getItemInHand();
            final eL c = this.rO.c(itemInHand);
            if (c == null) {
                return;
            }
            this.a(new eD(killer, entityDeathEvent.getEntity()), c, itemInHand);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    void d(final PlayerQuitEvent playerQuitEvent) {
        this.rQ.ai(playerQuitEvent.getPlayer());
    }
}
