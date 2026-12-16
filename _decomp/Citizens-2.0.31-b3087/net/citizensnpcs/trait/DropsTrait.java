// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.trait;

import org.bukkit.Material;
import org.bukkit.event.inventory.InventoryClickEvent;
import net.citizensnpcs.api.gui.InventoryMenuSlot;
import net.citizensnpcs.api.gui.CitizensInventoryClickEvent;
import java.util.function.Consumer;
import net.citizensnpcs.api.gui.PercentageSlotHandler;
import org.bukkit.inventory.ItemStack;
import net.citizensnpcs.api.gui.MenuContext;
import com.google.common.collect.Maps;
import org.bukkit.inventory.Inventory;
import java.util.Map;
import org.bukkit.event.inventory.InventoryType;
import net.citizensnpcs.api.gui.Menu;
import org.bukkit.event.EventHandler;
import java.util.Iterator;
import java.util.Random;
import net.citizensnpcs.util.Util;
import net.citizensnpcs.api.event.NPCDeathEvent;
import org.bukkit.entity.HumanEntity;
import net.citizensnpcs.api.gui.InventoryMenuPage;
import net.citizensnpcs.api.gui.InventoryMenu;
import org.bukkit.entity.Player;
import com.google.common.collect.Lists;
import net.citizensnpcs.api.persistence.Persist;
import java.util.List;
import net.citizensnpcs.api.trait.TraitName;
import net.citizensnpcs.api.trait.Trait;

@TraitName("dropstrait")
public class DropsTrait extends Trait
{
    @Persist(reify = true)
    private List<ItemDrop> drops;
    
    public DropsTrait() {
        super("dropstrait");
        this.drops = Lists.newArrayList();
    }
    
    public void displayEditor(final Player sender) {
        InventoryMenu.createSelfRegistered(new DropsGUI(this)).present((HumanEntity)sender);
    }
    
    @EventHandler
    public void onNPCDeath(final NPCDeathEvent event) {
        if (!event.getNPC().equals(this.npc)) {
            return;
        }
        final Random random = Util.getFastRandom();
        for (final ItemDrop drop : this.drops) {
            if (random.nextDouble() < drop.chance) {
                event.getDrops().add(drop.drop.clone());
            }
        }
    }
    
    @Menu(title = "Add items for drops", type = InventoryType.CHEST, dimensions = { 5, 9 })
    public static class DropsGUI extends InventoryMenuPage
    {
        private final Map<Integer, Double> chances;
        private Inventory inventory;
        private DropsTrait trait;
        
        private DropsGUI() {
            this.chances = Maps.newHashMap();
            throw new UnsupportedOperationException();
        }
        
        public DropsGUI(final DropsTrait trait) {
            this.chances = Maps.newHashMap();
            this.trait = trait;
        }
        
        @Override
        public void initialise(final MenuContext ctx) {
            this.inventory = ctx.getInventory();
            int k = 0;
            for (int i = 1; i < 5; i += 2) {
                for (int j = 0; j < 9; ++j) {
                    final int islot = (i - 1) * 9 + j;
                    int chance = 100;
                    if (k < this.trait.drops.size()) {
                        final ItemDrop drop = this.trait.drops.get(k++);
                        chance = (int)Math.floor(drop.chance * 100.0);
                        this.chances.put(islot, drop.chance);
                        ctx.getInventory().setItem(islot, drop.drop.clone());
                    }
                    final InventoryMenuSlot slot = ctx.getSlot(i * 9 + j);
                    slot.setItemStack(new ItemStack(Util.getFallbackMaterial("BARRIER", "FIRE")), "Drop chance <e>" + chance + "%");
                    slot.setClickHandler(new PercentageSlotHandler(pct -> {
                        if (this.chances.containsKey(islot)) {
                            this.chances.put(islot, pct / 100.0);
                        }
                        return "Drop chance <e>" + pct + "%";
                    }, chance));
                }
            }
        }
        
        @Override
        public void onClick(final InventoryMenuSlot slot, final InventoryClickEvent event) {
            if (slot.getCurrentItem() != null && slot.getCurrentItem().getType().name().equals("BARRIER")) {
                return;
            }
            event.setCancelled(false);
            if (event.getAction().name().contains("PICKUP")) {
                this.chances.remove(event.getSlot());
            }
            else if (event.getAction().name().contains("PLACE")) {
                this.chances.putIfAbsent(event.getSlot(), 1.0);
            }
        }
        
        @Override
        public void onClose(final HumanEntity player) {
            final List<ItemDrop> drops = Lists.newArrayList();
            for (int i = 0; i < 5; i += 2) {
                for (int j = 0; j < 9; ++j) {
                    final int slot = i * 9 + j;
                    final ItemStack stack = this.inventory.getItem(slot);
                    if (stack != null) {
                        if (stack.getType() != Material.AIR) {
                            drops.add(new ItemDrop(stack.clone(), this.chances.getOrDefault(slot, 1.0)));
                        }
                    }
                }
            }
            this.trait.drops = drops;
        }
    }
    
    private static class ItemDrop
    {
        @Persist
        double chance;
        @Persist
        ItemStack drop;
        
        public ItemDrop() {
        }
        
        public ItemDrop(final ItemStack drop, final double chance) {
            this.drop = drop;
            this.chance = chance;
        }
    }
}
