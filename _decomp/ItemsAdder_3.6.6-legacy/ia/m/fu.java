// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.EventPriority;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.AnvilInventory;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.inventory.meta.Repairable;
import dev.lone.itemsadder.a;
import org.bukkit.entity.Player;
import dev.lone.itemsadder.Core.OtherPlugins.CustomCrafting.CustomCraftingAPIWrapper;
import org.bukkit.Material;
import org.bukkit.event.inventory.PrepareAnvilEvent;
import org.bukkit.Keyed;
import org.bukkit.inventory.Recipe;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.List;
import org.bukkit.inventory.ItemStack;
import java.util.Iterator;
import dev.lone.itemsadder.Main;
import org.bukkit.event.Listener;
import org.bukkit.plugin.Plugin;
import org.bukkit.entity.HumanEntity;
import java.util.WeakHashMap;
import java.util.ArrayList;

public class fU implements U, fP<fT>
{
    public final ArrayList<fT> yc;
    final WeakHashMap<HumanEntity, Integer> yd;
    
    public fU(final Plugin plugin) {
        this.yc = new ArrayList<fT>();
        this.yd = new WeakHashMap<HumanEntity, Integer>();
        sf.a((Listener)this, plugin);
    }
    
    @Override
    public void unregister() {
        super.unregister();
        this.yc.clear();
        this.yd.clear();
    }
    
    @Override
    public void a(final fT e, final String s, final String s2) {
        this.yc.add(e);
        if (Main.Aw.cP("debug.recipes.log-recipes-loading")) {
            ru.dT("Registered anvil repair recipe for: " + e.ik().getItemMeta().getDisplayName());
        }
    }
    
    public fT u(final eL el) {
        for (final fT ft : this.yc) {
            if (el.g(ft.il())) {
                return ft;
            }
        }
        return null;
    }
    
    public fT X(final ItemStack itemStack) {
        for (final fT ft : this.yc) {
            if (eL.a(ft.ik(), itemStack)) {
                return ft;
            }
        }
        return null;
    }
    
    @Override
    public List<fT> r(final eL el) {
        final ArrayList list = new ArrayList();
        for (final fT ft : this.yc) {
            if (el.g(ft.il())) {
                list.add(ft);
            }
        }
        return list;
    }
    
    @Override
    public List<fT> s(final eL el) {
        final ArrayList list = new ArrayList();
        for (final fT ft : this.yc) {
            if (el.g(ft.il())) {
                list.add(ft);
            }
        }
        return list;
    }
    
    @Override
    public Set<fT> t(final eL el) {
        final LinkedHashSet set = new LinkedHashSet((Collection<? extends E>)this.r(el));
        set.addAll(this.s(el));
        return set;
    }
    
    @Deprecated
    public fT c(final Recipe recipe) {
        if (!(recipe instanceof Keyed)) {
            return null;
        }
        for (final fT ft : this.yc) {
            if (ft.im().equals((Object)((Keyed)recipe).getKey())) {
                return ft;
            }
        }
        return null;
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    private void a(final PrepareAnvilEvent prepareAnvilEvent) {
        final AnvilInventory inventory = prepareAnvilEvent.getInventory();
        final ItemStack item = inventory.getItem(0);
        final ItemStack item2 = inventory.getItem(1);
        if (item2 == null || item2.getType() == Material.AIR) {
            return;
        }
        if (item2.getType() == Material.ENCHANTED_BOOK) {
            return;
        }
        if (Main.Ak && CustomCraftingAPIWrapper.inst().isCustomCraftingRecipe(prepareAnvilEvent)) {
            return;
        }
        if (!eL.isCustomItem(item)) {
            if (item != null && eL.isCustomItem(item2)) {
                this.c(prepareAnvilEvent);
            }
            return;
        }
        final boolean a = eL.a(item, item2);
        final Player key = (Player)prepareAnvilEvent.getView().getPlayer();
        if (!a && item.getType() == item2.getType()) {
            this.c(prepareAnvilEvent);
            return;
        }
        if (a) {
            rA.b(() -> {
                anvilInventory.getResult();
                final ItemStack result;
                if (eL.a(anvilInventory.getItem(0), result)) {
                    eT.c(result, true);
                    anvilInventory.setItem(2, result);
                    prepareAnvilEvent2.setResult(result);
                }
                else {
                    prepareAnvilEvent2.setResult((ItemStack)null);
                }
            }, 1L);
            return;
        }
        final fT x = this.X(inventory.getItem(0));
        if (x == null) {
            this.c(prepareAnvilEvent);
            return;
        }
        if (!x.W(item2)) {
            if (eL.a(item, prepareAnvilEvent.getResult())) {
                this.c(prepareAnvilEvent);
            }
            return;
        }
        if (!dev.lone.itemsadder.a.a(prepareAnvilEvent.getView().getPlayer(), x)) {
            this.c(prepareAnvilEvent);
            nH.a(key, x);
            return;
        }
        final ItemStack clone = item.clone();
        if (!eT.K(clone)) {
            this.c(prepareAnvilEvent);
            return;
        }
        int amount = 0;
        if (eT.I(clone)) {
            final int f = eT.F(clone);
            final double n = f / 4.0;
            final int n2 = f - eT.G(clone);
            int n3 = (int)(n2 / n);
            if (n3 == 0) {
                n3 = (int)Math.ceil(n2 / n);
            }
            double n4;
            if (item2.getAmount() > 4) {
                n4 = n2;
                amount = n3;
            }
            else {
                n4 = n * item2.getAmount();
                amount = item2.getAmount();
            }
            if (n4 > n * 2.0 && eT.G(clone) + n4 > f) {
                n4 = n2;
                amount = n3;
            }
            if (eT.G(clone) + n4 > f) {
                n4 = n * 1.0;
                amount = 1;
            }
            if (n4 > n * 3.0) {
                amount = 4;
            }
            this.yd.put((HumanEntity)key, amount);
            if (eT.h(clone, (int)n4 + 1) == null) {
                eT.h(clone, f - eT.G(clone));
                rm.az(clone);
            }
        }
        else {
            rm.d(clone, rm.ax(clone) + rm.ay(clone) / 4.0 * item2.getAmount());
        }
        rA.b(() -> {
            if (eL.a(anvilInventory2.getItem(0), result2)) {
                final Repairable itemMeta = (Repairable)result2.getItemMeta();
                anvilInventory2.setRepairCost(itemMeta.getRepairCost() + n5);
                itemMeta.setRepairCost(itemMeta.getRepairCost() * 2 + 1);
                result2.setItemMeta((ItemMeta)itemMeta);
                anvilInventory2.setItem(2, result2);
                prepareAnvilEvent3.setResult(result2);
            }
            else {
                prepareAnvilEvent3.setResult((ItemStack)null);
            }
        }, 1L);
    }
    
    @EventHandler(priority = EventPriority.MONITOR, ignoreCancelled = true)
    public void f(final InventoryClickEvent inventoryClickEvent) {
        if (inventoryClickEvent.getInventory().getType() != InventoryType.ANVIL) {
            return;
        }
        if (inventoryClickEvent.getRawSlot() != 2) {
            return;
        }
        if (inventoryClickEvent.getInventory() instanceof AnvilInventory) {
            final AnvilInventory anvilInventory = (AnvilInventory)inventoryClickEvent.getInventory();
            this.a(inventoryClickEvent, anvilInventory);
            this.b(inventoryClickEvent, anvilInventory);
        }
    }
    
    private void a(final InventoryClickEvent inventoryClickEvent, final AnvilInventory anvilInventory) {
        final ItemStack item = anvilInventory.getItem(0);
        final ItemStack item2 = anvilInventory.getItem(1);
        final ItemStack item3 = anvilInventory.getItem(2);
        if (item3 == null || item3.getType() == Material.AIR) {
            return;
        }
        if (item2 == null || item2.getType() == Material.ENCHANTED_BOOK) {
            return;
        }
        if (!rm.i(inventoryClickEvent)) {
            return;
        }
        final Integer n = this.yd.get(inventoryClickEvent.getWhoClicked());
        this.yd.remove(inventoryClickEvent.getWhoClicked());
        if (n == null) {
            return;
        }
        if (!eL.isCustomItem(item)) {
            return;
        }
        final ItemStack clone = item2.clone();
        clone.setAmount(clone.getAmount() - n);
        rA.b(() -> {
            anvilInventory2.getItem(2);
            final ItemStack itemStack2;
            if ((itemStack2 == null || itemStack2.getType() == Material.AIR) && anvilInventory2.getLocation() != null) {
                anvilInventory2.getLocation().getBlock().getType();
                final Material material;
                if (material == Material.ANVIL || material == Material.CHIPPED_ANVIL || material == Material.DAMAGED_ANVIL) {
                    anvilInventory2.setItem(1, itemStack);
                }
                else {
                    rR.a(anvilInventory2.getLocation(), itemStack);
                }
            }
        }, 2L);
    }
    
    void b(final InventoryClickEvent inventoryClickEvent, final AnvilInventory anvilInventory) {
        final ItemStack item = anvilInventory.getItem(0);
        final ItemStack cursor = inventoryClickEvent.getCursor();
        if (item == null) {
            return;
        }
        if (cursor == null || cursor.getType() == Material.AIR) {
            return;
        }
        if (cursor.getType() == Material.ENCHANTED_BOOK) {
            return;
        }
        if (!rm.i(inventoryClickEvent)) {
            return;
        }
        if (item.getType() == cursor.getType() && !eL.a(item, cursor)) {
            inventoryClickEvent.setCancelled(true);
            rA.b(() -> {
                anvilInventory2.setItem(2, (ItemStack)null);
                ((Player)inventoryClickEvent2.getWhoClicked()).updateInventory();
            }, 0L);
        }
    }
    
    void c(final PrepareAnvilEvent prepareAnvilEvent) {
        if (Main.Aj) {
            final ItemStack item = prepareAnvilEvent.getInventory().getItem(1);
            if (item != null && item.getType() != Material.AIR && item.hasItemMeta() && new NItem(item).hasKey("isHyperStone")) {
                return;
            }
        }
        final Player player = (Player)prepareAnvilEvent.getView().getPlayer();
        prepareAnvilEvent.setResult((ItemStack)null);
        prepareAnvilEvent.getInventory().setItem(2, new ItemStack(Material.AIR));
        prepareAnvilEvent.setResult(new ItemStack(Material.AIR));
        rA.b(() -> {
            prepareAnvilEvent2.setResult((ItemStack)null);
            prepareAnvilEvent2.getInventory().setItem(2, new ItemStack(Material.AIR));
            prepareAnvilEvent2.setResult(new ItemStack(Material.AIR));
            player2.updateInventory();
        }, 1L);
    }
}
