// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.player.PlayerItemConsumeEvent;
import org.bukkit.event.block.BlockBreakEvent;
import dev.lone.itemsadder.api.Events.CustomBlockPlaceEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockPlaceEvent;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.hanging.HangingBreakByEntityEvent;
import org.bukkit.event.entity.EntityDamageByEntityEvent;
import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.event.player.PlayerAnimationType;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.block.Block;
import org.bukkit.entity.Entity;
import org.bukkit.block.BlockFace;
import java.util.Iterator;
import org.bukkit.entity.Player;
import org.bukkit.Bukkit;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;

public class L implements U
{
    public static L cd;
    
    public L(final Plugin plugin) {
        sf.a((Listener)this, plugin);
        final Iterator iterator = Bukkit.getOnlinePlayers().iterator();
        while (iterator.hasNext()) {
            M.n((Player)iterator.next());
        }
    }
    
    public static void c(final Plugin plugin) {
        L.cd = new L(plugin);
    }
    
    public BlockFace a(final Player player) {
        final M m = M.m(player);
        if (m != null) {
            return m.co;
        }
        return null;
    }
    
    public boolean a(final Player player, final long n) {
        return System.currentTimeMillis() - n < Math.max(200, rw.po().bO(player) + 200);
    }
    
    public boolean a(final Player player, final long n, final long a) {
        return System.currentTimeMillis() - n < Math.max(a, rw.po().bO(player) + a);
    }
    
    public boolean b(final Player player) {
        return this.c(player) || this.h(player) || this.g(player) || this.j(player);
    }
    
    public boolean c(final Player player) {
        final M m = M.m(player);
        return m != null && this.a(player, m.cg);
    }
    
    public boolean d(final Player player) {
        final M m = M.m(player);
        return m != null && this.a(player, m.ch);
    }
    
    public boolean b(final Player player, final long n) {
        final M m = M.m(player);
        return m != null && this.a(player, m.ch, n);
    }
    
    public boolean e(final Player player) {
        final M m = M.m(player);
        return m != null && this.a(player, m.ci);
    }
    
    public boolean f(final Player player) {
        final M m = M.m(player);
        return m != null && this.a(player, m.cf);
    }
    
    public boolean a(final Player player, final Entity obj) {
        final M m = M.m(player);
        return m != null && this.a(player, m.cf) && m.N() != null && m.N().equals(obj);
    }
    
    public boolean b(final Player player, final Entity entity) {
        final M m = M.m(player);
        return m != null && this.a(player, m.cf) && !entity.equals(m.N());
    }
    
    public boolean g(final Player player) {
        final M m = M.m(player);
        return m != null && this.a(player, m.cl);
    }
    
    public boolean h(final Player player) {
        final M m = M.m(player);
        return m != null && this.a(player, m.cj);
    }
    
    public boolean i(final Player player) {
        final M m = M.m(player);
        return m != null && this.a(player, m.ck);
    }
    
    public boolean j(final Player player) {
        final M m = M.m(player);
        return m != null && this.a(player, m.cm);
    }
    
    public boolean k(final Player player) {
        final M m = M.m(player);
        return m != null && this.a(player, m.cn);
    }
    
    public Block l(final Player player) {
        final M m = M.m(player);
        if (m != null) {
            return m.cp;
        }
        return null;
    }
    
    @EventHandler
    void a(final PlayerJoinEvent playerJoinEvent) {
        M.n(playerJoinEvent.getPlayer());
    }
    
    @EventHandler
    void a(final PlayerQuitEvent playerQuitEvent) {
        M.o(playerQuitEvent.getPlayer());
    }
    
    @EventHandler
    void a(final PlayerInteractEvent playerInteractEvent) {
        final M m = M.m(playerInteractEvent.getPlayer());
        if (m == null) {
            return;
        }
        m.co = playerInteractEvent.getBlockFace();
        m.cp = playerInteractEvent.getClickedBlock();
        if (playerInteractEvent.getAction() == Action.RIGHT_CLICK_AIR || playerInteractEvent.getAction() == Action.RIGHT_CLICK_BLOCK) {
            m.cg = System.currentTimeMillis();
        }
        else if (playerInteractEvent.getAction() == Action.LEFT_CLICK_AIR || playerInteractEvent.getAction() == Action.LEFT_CLICK_BLOCK) {
            m.ch = System.currentTimeMillis();
        }
    }
    
    @EventHandler
    void a(final PlayerAnimationEvent playerAnimationEvent) {
        if (playerAnimationEvent.getAnimationType() != PlayerAnimationType.ARM_SWING) {
            return;
        }
        final M m = M.m(playerAnimationEvent.getPlayer());
        if (m == null) {
            return;
        }
        m.ci = System.currentTimeMillis();
    }
    
    @EventHandler
    void a(final PlayerInteractAtEntityEvent playerInteractAtEntityEvent) {
        final M m = M.m(playerInteractAtEntityEvent.getPlayer());
        if (m == null) {
            return;
        }
        m.cg = System.currentTimeMillis();
    }
    
    @EventHandler
    void a(final EntityDamageByEntityEvent entityDamageByEntityEvent) {
        if (entityDamageByEntityEvent.getDamager() instanceof Player) {
            final M m = M.m((Player)entityDamageByEntityEvent.getDamager());
            if (m == null) {
                return;
            }
            m.cf = System.currentTimeMillis();
            m.a(entityDamageByEntityEvent.getEntity());
        }
    }
    
    @EventHandler
    void a(final HangingBreakByEntityEvent hangingBreakByEntityEvent) {
        if (hangingBreakByEntityEvent.getRemover() instanceof Player) {
            final M m = M.m((Player)hangingBreakByEntityEvent.getRemover());
            if (m == null) {
                return;
            }
            m.cf = System.currentTimeMillis();
            m.a((Entity)hangingBreakByEntityEvent.getEntity());
        }
    }
    
    @EventHandler
    void a(final PlayerDropItemEvent playerDropItemEvent) {
        final M m = M.m(playerDropItemEvent.getPlayer());
        if (m == null) {
            return;
        }
        m.cl = System.currentTimeMillis();
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void a(final BlockPlaceEvent blockPlaceEvent) {
        if (sf.j(blockPlaceEvent)) {
            return;
        }
        final M m = M.m(blockPlaceEvent.getPlayer());
        if (m == null) {
            return;
        }
        m.cj = System.currentTimeMillis();
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void a(final CustomBlockPlaceEvent customBlockPlaceEvent) {
        final M m = M.m(customBlockPlaceEvent.getPlayer());
        if (m == null) {
            return;
        }
        m.cj = System.currentTimeMillis();
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void a(final BlockBreakEvent blockBreakEvent) {
        final M m = M.m(blockBreakEvent.getPlayer());
        if (m == null) {
            return;
        }
        m.ck = System.currentTimeMillis();
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void a(final cu cu) {
        final M m = M.m(cu.getPlayer());
        if (m == null) {
            return;
        }
        m.ck = System.currentTimeMillis();
    }
    
    @EventHandler
    void a(final PlayerItemConsumeEvent playerItemConsumeEvent) {
        final M m = M.m(playerItemConsumeEvent.getPlayer());
        if (m == null) {
            return;
        }
        m.cm = System.currentTimeMillis();
    }
    
    @EventHandler
    void b(final InventoryClickEvent inventoryClickEvent) {
        if (!(inventoryClickEvent.getWhoClicked() instanceof Player)) {
            return;
        }
        final M m = M.m((Player)inventoryClickEvent.getWhoClicked());
        if (m == null) {
            return;
        }
        m.cn = System.currentTimeMillis();
    }
}
