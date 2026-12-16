// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.editor;

import net.citizensnpcs.api.gui.ClickHandler;
import org.bukkit.inventory.ItemStack;
import org.bukkit.event.Event;
import java.util.function.Function;
import net.citizensnpcs.api.gui.CitizensInventoryClickEvent;
import net.citizensnpcs.api.trait.trait.Equipment;
import net.citizensnpcs.api.gui.MenuContext;
import net.citizensnpcs.api.gui.InjectContext;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.gui.InventoryMenuSlot;
import net.citizensnpcs.api.gui.MenuPattern;
import org.bukkit.Material;
import net.citizensnpcs.api.gui.MenuSlot;
import net.citizensnpcs.api.gui.MenuSlots;
import org.bukkit.event.inventory.InventoryType;
import net.citizensnpcs.api.gui.Menu;
import net.citizensnpcs.api.gui.InventoryMenuPage;

@Menu(title = "NPC Equipment", type = InventoryType.CHEST, dimensions = { 2, 5 })
@MenuSlots({ @MenuSlot(slot = { 0, 1 }, compatMaterial = { "SHIELD", "BARRIER", "FIRE" }, lore = "Place offhand item below", amount = 1), @MenuSlot(slot = { 0, 0 }, material = Material.DIAMOND_SWORD, lore = "Place in hand item below", amount = 1), @MenuSlot(slot = { 0, 2 }, material = Material.DIAMOND_HELMET, lore = "Place helmet below", amount = 1), @MenuSlot(slot = { 0, 3 }, material = Material.DIAMOND_CHESTPLATE, lore = "Place chestplate below", amount = 1), @MenuSlot(slot = { 0, 4 }, material = Material.DIAMOND_LEGGINGS, lore = "Place leggings below", amount = 1), @MenuSlot(slot = { 0, 5 }, material = Material.DIAMOND_BOOTS, lore = "Place boots below", amount = 1) })
@MenuPattern(offset = { 0, 6 }, slots = { @MenuSlot(pat = 'x', compatMaterial = { "BARRIER", "FIRE" }, title = "<4>Unused") }, value = "xxx\nxxx")
public class GenericEquipperGUI extends InventoryMenuPage
{
    @MenuSlot(slot = { 1, 5 })
    private InventoryMenuSlot boots;
    @MenuSlot(slot = { 1, 3 })
    private InventoryMenuSlot chest;
    @MenuSlot(slot = { 1, 0 })
    private InventoryMenuSlot hand;
    @MenuSlot(slot = { 1, 2 })
    private InventoryMenuSlot helmet;
    @MenuSlot(slot = { 1, 4 })
    private InventoryMenuSlot leggings;
    @InjectContext
    private NPC npc;
    @MenuSlot(slot = { 1, 1 })
    private InventoryMenuSlot offhand;
    
    @Override
    public void initialise(final MenuContext ctx) {
        final Equipment trait = this.npc.getOrAddTrait(Equipment.class);
        this.hand.setItemStack(trait.get(Equipment.EquipmentSlot.HAND));
        this.helmet.setItemStack(trait.get(Equipment.EquipmentSlot.HELMET));
        this.chest.setItemStack(trait.get(Equipment.EquipmentSlot.CHESTPLATE));
        this.leggings.setItemStack(trait.get(Equipment.EquipmentSlot.LEGGINGS));
        this.boots.setItemStack(trait.get(Equipment.EquipmentSlot.BOOTS));
        this.offhand.setItemStack(trait.get(Equipment.EquipmentSlot.OFF_HAND));
    }
    
    private void set(final Equipment.EquipmentSlot slot, final CitizensInventoryClickEvent event, final Function<Material, Boolean> filter) {
        final ItemStack result = event.getResultItemNonNull();
        if (event.isCancelled() || !filter.apply(result.getType())) {
            event.setResult(Event.Result.DENY);
            return;
        }
        this.npc.getOrAddTrait(Equipment.class).set(slot, result);
    }
    
    @ClickHandler(slot = { 1, 5 })
    public void setBoots(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
        this.set(Equipment.EquipmentSlot.BOOTS, event, type -> type == Material.AIR || type.name().endsWith("BOOTS"));
    }
    
    @ClickHandler(slot = { 1, 3 })
    public void setChest(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
        this.set(Equipment.EquipmentSlot.CHESTPLATE, event, type -> type == Material.AIR || type.name().endsWith("CHESTPLATE") || type.name().equals("ELYTRA"));
    }
    
    @ClickHandler(slot = { 1, 0 })
    public void setHand(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
        this.set(Equipment.EquipmentSlot.HAND, event, type -> true);
    }
    
    @ClickHandler(slot = { 1, 2 })
    public void setHelmet(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
        this.set(Equipment.EquipmentSlot.HELMET, event, type -> true);
    }
    
    @ClickHandler(slot = { 1, 4 })
    public void setLeggings(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
        this.set(Equipment.EquipmentSlot.LEGGINGS, event, type -> type == Material.AIR || type.name().endsWith("LEGGINGS"));
    }
    
    @ClickHandler(slot = { 1, 1 })
    public void setOffhand(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
        this.set(Equipment.EquipmentSlot.OFF_HAND, event, type -> true);
    }
}
