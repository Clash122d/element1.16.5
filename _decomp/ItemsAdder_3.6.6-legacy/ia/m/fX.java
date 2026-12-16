// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventPriority;
import dev.lone.itemsadder.Core.OtherPlugins.CustomCrafting.CustomCraftingAPIWrapper;
import org.bukkit.event.inventory.FurnaceSmeltEvent;
import org.bukkit.Material;
import org.bukkit.entity.HumanEntity;
import dev.lone.itemsadder.a;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryInteractEvent;
import java.util.Objects;
import org.bukkit.entity.Player;
import lonelibs.dev.lone.fastnbt.nms.nbt.NItem;
import org.bukkit.event.inventory.InventoryAction;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryType;
import org.bukkit.inventory.FurnaceInventory;
import org.bukkit.inventory.Inventory;
import org.bukkit.Keyed;
import org.bukkit.inventory.Recipe;
import java.util.Iterator;
import org.bukkit.inventory.ItemStack;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.LinkedList;
import dev.lone.itemsadder.Main;
import org.bukkit.inventory.CookingRecipe;
import org.bukkit.inventory.SmokingRecipe;
import org.bukkit.inventory.BlastingRecipe;
import org.bukkit.inventory.FurnaceRecipe;
import org.bukkit.NamespacedKey;
import lonelibs.dev.lone.fastnbt.nms.Version;
import org.bukkit.event.Listener;
import java.util.ArrayList;
import org.bukkit.plugin.Plugin;
import java.util.List;

public class fX implements U, fP<fW>
{
    public final List<fW> yk;
    private final G yl;
    fZ ym;
    
    public fX(final Plugin plugin, final G yl) {
        this.yk = new ArrayList<fW>();
        this.yl = yl;
        sf.a((Listener)this, plugin);
        if (Version.isAtLeast(Version.v1_19_R1)) {
            this.ym = new fZ();
        }
    }
    
    @Override
    public void unregister() {
        super.unregister();
        this.yk.clear();
        sf.a((Listener)this.ym);
    }
    
    @Override
    public void a(final fW fw, final String s, final String s2) {
        final NamespacedKey namespacedKey = new NamespacedKey(s, fw.iz().toString().toLowerCase() + "_" + s2.toLowerCase());
        fw.a(namespacedKey);
        Object o = null;
        switch (fY.yn[fw.iz().ordinal()]) {
            case 1: {
                o = new FurnaceRecipe(namespacedKey, fw.ik(), fw.iw().iv(), fw.ix(), fw.iy());
                break;
            }
            case 2: {
                o = new BlastingRecipe(namespacedKey, fw.ik(), fw.iw().iv(), fw.ix(), fw.iy());
                break;
            }
            case 3: {
                o = new SmokingRecipe(namespacedKey, fw.ik(), fw.iw().iv(), fw.ix(), fw.iy());
                break;
            }
        }
        if (o != null) {
            fw.a((CookingRecipe<?>)o);
            fw.a(o);
            this.yk.add(fw);
            this.yl.bC.a((fN)fw);
            this.yl.bC.a(fw);
        }
        if (Main.Aw.cP("debug.recipes.log-recipes-loading")) {
            ru.dT("Registered cooking recipe " + fw.iz() + " for: " + fw.ik().getItemMeta().getDisplayName());
        }
    }
    
    public fW v(final eL el) {
        final LinkedList<fW> a = this.yl.bC.a(fW.class, el);
        if (a.isEmpty()) {
            return null;
        }
        return a.get(0);
    }
    
    @Override
    public List<fW> r(final eL el) {
        return this.yl.bC.a(fW.class, el);
    }
    
    @Override
    public List<fW> s(final eL el) {
        return this.yl.bC.b(fW.class, el);
    }
    
    @Override
    public Set<fW> t(final eL el) {
        final LinkedHashSet set = new LinkedHashSet((Collection<? extends E>)this.r(el));
        set.addAll(this.s(el));
        return set;
    }
    
    public fW Z(final ItemStack itemStack) {
        for (final fW fw : this.yk) {
            if (fw.Y(itemStack)) {
                return fw;
            }
        }
        return null;
    }
    
    @Deprecated
    public fW d(final Recipe recipe) {
        if (!(recipe instanceof Keyed)) {
            return null;
        }
        return (fW)this.yl.bC.bq(((Keyed)recipe).getKey().toString());
    }
    
    private static boolean a(final Inventory inventory) {
        return inventory instanceof FurnaceInventory && (inventory.getType() == InventoryType.BLAST_FURNACE || inventory.getType() == InventoryType.FURNACE || inventory.getType() == InventoryType.SMOKER);
    }
    
    @EventHandler(ignoreCancelled = true)
    private void b(final InventoryClickEvent inventoryClickEvent) {
        if (inventoryClickEvent.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY && inventoryClickEvent.getCurrentItem() != null && NItem.hasNBT(inventoryClickEvent.getCurrentItem()) && (inventoryClickEvent.getInventory().getType() == InventoryType.BLAST_FURNACE || inventoryClickEvent.getInventory().getType() == InventoryType.FURNACE || inventoryClickEvent.getInventory().getType() == InventoryType.SMOKER)) {
            final Player obj = (Player)inventoryClickEvent.getWhoClicked();
            Objects.requireNonNull(obj);
            rA.b(obj::updateInventory, 1L);
        }
        if (a(inventoryClickEvent.getInventory())) {
            final FurnaceInventory furnaceInventory = (FurnaceInventory)inventoryClickEvent.getInventory();
            fW fw = null;
            if (inventoryClickEvent.getAction().toString().contains("PLACE") && inventoryClickEvent.getRawSlot() == 0) {
                fw = this.Z(inventoryClickEvent.getCursor());
            }
            else if (inventoryClickEvent.getAction() == InventoryAction.MOVE_TO_OTHER_INVENTORY) {
                fw = this.Z(inventoryClickEvent.getCurrentItem());
            }
            this.a(fw, (InventoryInteractEvent)inventoryClickEvent, furnaceInventory);
        }
    }
    
    @EventHandler(ignoreCancelled = true)
    private void a(final InventoryDragEvent inventoryDragEvent) {
        if (!a(inventoryDragEvent.getInventory())) {
            return;
        }
        if (inventoryDragEvent.getRawSlots().contains(0)) {
            this.a(this.Z(inventoryDragEvent.getOldCursor()), (InventoryInteractEvent)inventoryDragEvent, (FurnaceInventory)inventoryDragEvent.getInventory());
        }
    }
    
    private void a(final fW fw, final InventoryInteractEvent inventoryInteractEvent, final FurnaceInventory furnaceInventory) {
        if (fw != null) {
            if (!fw.aL(L.cd.l((Player)inventoryInteractEvent.getWhoClicked()))) {
                return;
            }
            final Player player = (Player)inventoryInteractEvent.getView().getPlayer();
            if (!a.a((HumanEntity)player, fw)) {
                furnaceInventory.setResult(new ItemStack(Material.AIR, 1));
                inventoryInteractEvent.setCancelled(true);
                nH.a(player, fw);
            }
            nK.ll().a(furnaceInventory.getHolder());
        }
    }
    
    @EventHandler(ignoreCancelled = true, priority = EventPriority.MONITOR)
    void a(final FurnaceSmeltEvent furnaceSmeltEvent) {
        if (!eL.isCustomItem(furnaceSmeltEvent.getSource())) {
            return;
        }
        if (this.Z(furnaceSmeltEvent.getSource()) != null) {
            return;
        }
        if (Main.Ak && CustomCraftingAPIWrapper.inst().isCustomCraftingRecipe(furnaceSmeltEvent)) {
            return;
        }
        final ItemStack clone = furnaceSmeltEvent.getSource().clone();
        clone.setAmount(1);
        furnaceSmeltEvent.setResult(clone);
    }
}
