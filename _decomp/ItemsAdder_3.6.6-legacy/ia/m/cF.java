// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.entity.Hanging;
import org.bukkit.event.hanging.HangingBreakByEntityEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.entity.EntityType;
import dev.lone.itemsadder.api.CustomFurniture;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.GameMode;
import org.bukkit.event.player.PlayerAnimationType;
import org.bukkit.event.player.PlayerAnimationEvent;
import org.bukkit.event.world.ChunkLoadEvent;
import java.util.Iterator;
import java.util.List;
import org.bukkit.Location;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.BlockFace;
import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import org.bukkit.event.Event;
import dev.lone.itemsadder.api.Events.FurnitureBreakEvent;
import org.bukkit.entity.HumanEntity;
import dev.lone.itemsadder.a;
import dev.lone.itemsadder.Core.OtherPlugins.ProtectionPlugins.ProtectionPlugins;
import org.bukkit.entity.ItemFrame;
import org.bukkit.entity.ArmorStand;
import org.bukkit.entity.Entity;
import org.bukkit.event.Listener;
import dev.lone.itemsadder.Main;
import org.bukkit.plugin.Plugin;
import java.util.HashMap;
import org.bukkit.entity.Player;
import java.util.WeakHashMap;

public class cf implements U
{
    public WeakHashMap<Player, Long> on;
    private final WeakHashMap<Player, Long> oo;
    private final WeakHashMap<Player, Long> op;
    private final WeakHashMap<Player, cs> oq;
    public HashMap<Integer, Player> or;
    ce os;
    cg ot;
    
    public cf(final Plugin plugin) {
        this.on = new WeakHashMap<Player, Long>();
        this.oo = new WeakHashMap<Player, Long>();
        this.op = new WeakHashMap<Player, Long>();
        this.oq = new WeakHashMap<Player, cs>();
        this.or = new HashMap<Integer, Player>();
        if (Main.Aw.a("entities.allow-removing-old-furnitures_2_3_11", false)) {
            (this.ot = new cg(this)).register(plugin);
        }
        sf.a((Listener)this, plugin);
        if (ce.om) {
            (this.os = new ce()).a(plugin, this);
        }
    }
    
    @Override
    public void unregister() {
        super.unregister();
        this.T();
        if (this.ot != null) {
            this.ot.unregister();
            this.ot.T();
        }
    }
    
    public void d(final Player key, final Entity entity) {
        this.op.put(key, System.currentTimeMillis());
    }
    
    public boolean h(final Player player) {
        return this.op.containsKey(player) && System.currentTimeMillis() - this.op.get(player) < Math.max(200, rw.po().bO(player) + 200);
    }
    
    public void a(final Entity entity, final boolean b) {
        this.a(entity, null, b);
    }
    
    public void a(final Entity entity, final Player player, final boolean b) {
        this.a(entity, player, b, true);
    }
    
    public void a(final Entity entity, final Player player, final boolean b, final boolean b2) {
        this.b(entity, player, b, b2);
        this.or.remove(entity.getEntityId());
    }
    
    private void b(final Entity entity, final Player player, boolean b, final boolean b2) {
        if (entity == null || !entity.isValid()) {
            return;
        }
        if (b2) {
            if (this.e(entity, player)) {
                return;
            }
            this.d(entity, player);
        }
        ItemStack itemStack;
        if (entity instanceof ArmorStand) {
            itemStack = ((ArmorStand)entity).getHelmet().clone();
        }
        else {
            if (!(entity instanceof ItemFrame)) {
                throw new RuntimeException("Unknown furniture entity type " + entity.getClass());
            }
            itemStack = ((ItemFrame)entity).getItem().clone();
        }
        if (!eL.isCustomItem(itemStack)) {
            return;
        }
        final eL c = G.k().c(itemStack);
        if (c == null) {
            entity.remove();
            return;
        }
        if (!c.uu.aJ("vehicle") && !c.uu.aJ("furniture")) {
            return;
        }
        if ((c.uu.aJ("vehicle") && (player == null || ProtectionPlugins.canRemoveVehicle(player, entity, itemStack))) || (c.uu.aJ("furniture") && (player == null || rs.b((Entity)player, entity)))) {
            final bA ba = (bA)c.uu.aK("furniture");
            if (ba != null && player != null) {
                if (!a.d((HumanEntity)player, ba.en())) {
                    return;
                }
                if (!sf.a((Event)new FurnitureBreakEvent(player, entity, ba))) {
                    return;
                }
            }
            final eB eb = new eB(player, entity);
            if (entity instanceof ArmorStand) {
                c.a((Entity)player, bw.PLACED_ARMORSTAND_BREAK, ei2 -> ei2.b(eb2, el, itemStack2));
            }
            else if (entity instanceof ItemFrame) {
                c.a((Entity)player, bw.PLACED_ITEMFRAME_BREAK, ei3 -> ei3.b(eb3, el2, itemStack3));
            }
            c.a((Entity)player, bw.PLACED_FURNITURE_BREAK, ei4 -> ei4.b(eb4, el3, itemStack4));
            if (eb.isCancelled()) {
                return;
            }
            int ei = 0;
            if (ba != null) {
                ei = ba.ei();
                if (ba.ej()) {
                    ba.n(entity);
                }
                if (b && ba.el()) {
                    b = false;
                }
            }
            if (ei > 0) {
                ra.br(entity.getLocation().getBlock());
            }
            itemStack.setAmount(1);
            if (b) {
                final NItem nItem = new NItem(itemStack);
                if (nItem.hasKey("IAOrigName")) {
                    nItem.getOrAddCompound("display").setString("Name", nItem.getString("IAOrigName"));
                    nItem.remove("IAOrigName");
                    nItem.save();
                }
                if (kL.d(entity.getType())) {
                    final Location clone = entity.getLocation().clone();
                    if (rs.c(clone.getDirection()) == BlockFace.DOWN) {
                        clone.add(0.0, -1.0, 0.0);
                    }
                    rR.a(clone, itemStack);
                }
                else {
                    rR.a(entity.getLocation(), itemStack);
                }
            }
            entity.remove();
            if (player != null) {
                ms.e(player, entity.getEntityId());
                V.U().r(player);
                V.U().b(entity);
                final bx gi = c.uu.gi();
                if (gi != null) {
                    gi.mt.vO.c(player, entity.getLocation());
                }
            }
        }
    }
    
    public void d(final Entity entity, final Player value) {
        this.or.put(entity.getEntityId(), value);
    }
    
    public boolean e(final Entity entity, final Player player) {
        return this.or.containsKey(entity.getEntityId()) && this.or.get(entity.getEntityId()) != player;
    }
    
    protected void f(final List<Entity> list) {
        final Iterator<Entity> iterator = list.iterator();
        while (iterator.hasNext()) {
            this.x(iterator.next());
        }
    }
    
    void a(final ChunkLoadEvent chunkLoadEvent, final boolean b) {
        if (b && !rs.v(chunkLoadEvent.getChunk())) {
            return;
        }
        final Entity[] entities = chunkLoadEvent.getChunk().getEntities();
        for (int length = entities.length, i = 0; i < length; ++i) {
            this.x(entities[i]);
        }
    }
    
    void x(final Entity entity) {
        if (!(entity instanceof ArmorStand) && !(entity instanceof ItemFrame)) {
            return;
        }
        if (!entity.isCustomNameVisible() && entity.getCustomName() != null) {
            if (bA.p(entity)) {
                bA.q(entity);
                kL.d(entity, false);
            }
            else if (bR.w(entity)) {
                bR.v(entity);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void c(final PlayerAnimationEvent playerAnimationEvent) {
        if (playerAnimationEvent.getAnimationType() != PlayerAnimationType.ARM_SWING) {
            return;
        }
        final Player player = playerAnimationEvent.getPlayer();
        if (player.getGameMode() == GameMode.SPECTATOR) {
            return;
        }
        final int max = Math.max(200, rw.po().bO(player) + 200);
        if (this.oo.containsKey(player) && System.currentTimeMillis() - this.oo.get(player) < max) {
            return;
        }
        if (this.on.containsKey(player) && System.currentTimeMillis() - this.on.get(player) < max) {
            return;
        }
        if (this.op.containsKey(player) && System.currentTimeMillis() - this.op.get(player) < max) {
            return;
        }
        if (L.cd.g(player)) {
            return;
        }
        if (player.getOpenInventory().getType() != InventoryType.CRAFTING && player.getOpenInventory().getType() != InventoryType.CREATIVE) {
            return;
        }
        if (L.cd.c(player)) {
            return;
        }
        final Entity o = bx.O(player);
        if (o != null) {
            if (L.cd.b(playerAnimationEvent.getPlayer(), o)) {
                return;
            }
            this.oo.put(player, System.currentTimeMillis());
            if (this.e(o, player)) {
                return;
            }
            if (player.getGameMode() == GameMode.ADVENTURE && CustomFurniture.byAlreadySpawned(o) != null) {
                return;
            }
            this.d(o, player);
            rA.b(() -> {
                if (!L.cd.k(key)) {
                    boolean y = false;
                    if (entity.getType() == EntityType.ARMOR_STAND) {
                        kL.ks().U(entity);
                        y = this.oq.computeIfAbsent(key, p1 -> new cs(entity2)).y(entity);
                    }
                    if (y) {
                        this.a(entity, playerAnimationEvent2.getPlayer(), key.getGameMode() != GameMode.CREATIVE || bR.w(entity), false);
                    }
                }
            }, 2L);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    void b(final HangingBreakByEntityEvent hangingBreakByEntityEvent) {
        if (hangingBreakByEntityEvent.getRemover() instanceof Player) {
            if (((Player)hangingBreakByEntityEvent.getRemover()).getGameMode() != GameMode.CREATIVE) {
                return;
            }
            final Hanging entity = hangingBreakByEntityEvent.getEntity();
            if (!kL.d(((Entity)entity).getType())) {
                return;
            }
            this.a((Entity)entity, (Player)hangingBreakByEntityEvent.getRemover(), false);
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    private void b(final ChunkLoadEvent chunkLoadEvent) {
        if (chunkLoadEvent.isNewChunk()) {
            return;
        }
        if (!ce.om) {
            if (iY.Gb) {
                rA.b(() -> this.a(chunkLoadEvent2, true), 100L);
            }
            else {
                this.a(chunkLoadEvent, false);
            }
        }
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    private void b(final BlockBreakEvent blockBreakEvent) {
        if (sf.g(blockBreakEvent)) {
            return;
        }
        final Player player = blockBreakEvent.getPlayer();
        if (player.getGameMode() != GameMode.CREATIVE) {
            return;
        }
        if (bx.O(player) == null) {
            this.on.put(blockBreakEvent.getPlayer(), System.currentTimeMillis());
            return;
        }
        blockBreakEvent.setCancelled(true);
    }
}
