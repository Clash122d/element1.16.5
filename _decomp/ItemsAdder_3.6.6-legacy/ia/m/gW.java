// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.event.inventory.PrepareSmithingEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.SoundCategory;
import org.bukkit.Sound;
import org.bukkit.Material;
import dev.lone.itemsadder.a;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.SmithingInventory;
import org.bukkit.inventory.Inventory;
import java.util.Iterator;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.LinkedList;
import dev.lone.itemsadder.Main;
import org.bukkit.NamespacedKey;
import org.bukkit.event.Listener;
import java.util.ArrayList;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.HumanEntity;
import java.util.WeakHashMap;
import java.util.List;

public class gw implements U, fP<gv>
{
    public final List<gv> zh;
    private final G zi;
    private final WeakHashMap<HumanEntity, Long> zj;
    
    public gw(final Plugin plugin, final G zi) {
        this.zh = new ArrayList<gv>();
        this.zj = new WeakHashMap<HumanEntity, Long>();
        this.zi = zi;
        sf.a((Listener)this, plugin);
    }
    
    @Override
    public void unregister() {
        super.unregister();
        this.zh.clear();
    }
    
    @Override
    public void a(final gv gv, final String s, final String s2) {
        gv.a(new NamespacedKey(s, s2.toLowerCase()));
        this.zh.add(gv);
        this.zi.bC.a((fN)gv);
        this.zi.bC.a(gv);
        if (Main.Aw.cP("debug.recipes.log-recipes-loading")) {
            ru.dT("Registered smithing table recipe for: " + gv.ik().getItemMeta().getDisplayName());
        }
    }
    
    public gv x(final eL el) {
        final LinkedList<gv> a = this.zi.bC.a(gv.class, el);
        if (a.size() == 0) {
            return null;
        }
        return a.get(0);
    }
    
    @Override
    public List<gv> r(final eL el) {
        return this.zi.bC.a(gv.class, el);
    }
    
    @Override
    public List<gv> s(final eL el) {
        return this.zi.bC.b(gv.class, el);
    }
    
    @Override
    public Set<gv> t(final eL el) {
        final LinkedHashSet set = new LinkedHashSet((Collection<? extends E>)this.r(el));
        set.addAll(this.s(el));
        return set;
    }
    
    public gv e(final ItemStack itemStack, final ItemStack itemStack2) {
        for (final gv gv : this.zh) {
            if (gv.d(itemStack, itemStack2)) {
                return gv;
            }
        }
        return null;
    }
    
    private static boolean b(final Inventory inventory) {
        return inventory instanceof SmithingInventory && (inventory.getType() == InventoryType.SMITHING || inventory.getType().toString().equals("SMITHING_NEW"));
    }
    
    @EventHandler(priority = EventPriority.MONITOR)
    private void b(final InventoryClickEvent inventoryClickEvent) {
        if (b(inventoryClickEvent.getInventory())) {
            final SmithingInventory smithingInventory = (SmithingInventory)inventoryClickEvent.getInventory();
            final gv e = this.e(a(smithingInventory), b(smithingInventory));
            if (e != null) {
                final Player player = (Player)inventoryClickEvent.getWhoClicked();
                if (!a.a(inventoryClickEvent.getView().getPlayer(), e)) {
                    smithingInventory.setResult(new ItemStack(Material.AIR));
                    rA.b(() -> {
                        if (!rm.aL(a(smithingInventory2))) {
                            nH.a(player2, gv);
                        }
                    }, 5L);
                }
                else if (this.g(inventoryClickEvent)) {
                    smithingInventory.setResult(new ItemStack(Material.AIR));
                    inventoryClickEvent.setCancelled(true);
                    if (player.getItemOnCursor().getType() == Material.AIR) {
                        player.setItemOnCursor(e.ab(a(smithingInventory)));
                        player.playSound(player.getLocation(), Sound.BLOCK_SMITHING_TABLE_USE, SoundCategory.BLOCKS, 1.0f, rL.ql.nextFloat() * 0.1f + 0.9f);
                        a(smithingInventory, rm.i(a(smithingInventory), 1));
                        b(smithingInventory, rm.i(b(smithingInventory), 1));
                    }
                }
            }
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void a(final PrepareSmithingEvent prepareSmithingEvent) {
        final HumanEntity player = prepareSmithingEvent.getView().getPlayer();
        final Long n = this.zj.getOrDefault(player, null);
        if (n != null && System.currentTimeMillis() - n < 50L) {
            return;
        }
        this.zj.put(player, System.currentTimeMillis());
        final SmithingInventory inventory = prepareSmithingEvent.getInventory();
        if (b((Inventory)inventory)) {
            this.a(this.e(a(inventory), b(inventory)), prepareSmithingEvent, inventory);
        }
    }
    
    @EventHandler
    private void a(final PlayerQuitEvent playerQuitEvent) {
        this.zj.remove(playerQuitEvent.getPlayer());
    }
    
    private void a(final gv gv, final PrepareSmithingEvent prepareSmithingEvent, final SmithingInventory smithingInventory) {
        if (gv != null) {
            rA.b(() -> {
                final Object o = prepareSmithingEvent2.getView().getPlayer();
                if (!a.a((HumanEntity)player, gv2)) {
                    smithingInventory2.setResult(new ItemStack(Material.AIR, 1));
                    prepareSmithingEvent3.setResult(new ItemStack(Material.AIR));
                    nH.a(player, gv2);
                }
                else {
                    smithingInventory2.setResult(gv2.ik());
                    prepareSmithingEvent3.setResult(gv2.ik());
                }
            }, 1L);
        }
    }
    
    private static ItemStack a(final SmithingInventory smithingInventory) {
        return smithingInventory.getItem((int)(iY.Gl ? 1 : 0));
    }
    
    private static void a(final SmithingInventory smithingInventory, final ItemStack itemStack) {
        smithingInventory.setItem((int)(iY.Gl ? 1 : 0), itemStack);
    }
    
    private static ItemStack b(final SmithingInventory smithingInventory) {
        return smithingInventory.getItem(iY.Gl ? 2 : 1);
    }
    
    private static void b(final SmithingInventory smithingInventory, final ItemStack itemStack) {
        smithingInventory.setItem(iY.Gl ? 2 : 1, itemStack);
    }
    
    private boolean g(final InventoryClickEvent inventoryClickEvent) {
        return inventoryClickEvent.getRawSlot() == (iY.Gl ? 3 : 2);
    }
}
