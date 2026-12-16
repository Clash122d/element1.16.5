// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.editor;

import net.citizensnpcs.api.gui.ClickHandler;
import org.bukkit.event.Event;
import org.bukkit.event.inventory.InventoryAction;
import net.citizensnpcs.api.gui.CitizensInventoryClickEvent;
import org.bukkit.inventory.ItemStack;
import net.citizensnpcs.api.gui.MenuContext;
import org.bukkit.material.MaterialData;
import org.bukkit.block.data.BlockData;
import org.bukkit.entity.Enderman;
import net.citizensnpcs.api.util.SpigotUtil;
import net.citizensnpcs.api.gui.InjectContext;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.gui.InventoryMenuSlot;
import net.citizensnpcs.api.gui.MenuPattern;
import org.bukkit.Material;
import net.citizensnpcs.api.gui.MenuSlot;
import org.bukkit.event.inventory.InventoryType;
import net.citizensnpcs.api.gui.Menu;
import net.citizensnpcs.api.gui.InventoryMenuPage;

@Menu(title = "NPC Equipment", type = InventoryType.HOPPER, dimensions = { 0, 5 })
@MenuSlot(slot = { 0, 0 }, material = Material.ENDER_PEARL, amount = 1, lore = "Place a block to hold here ->")
@MenuPattern(offset = { 0, 2 }, slots = { @MenuSlot(pat = 'x', compatMaterial = { "BARRIER", "FIRE" }, title = "<4>Unused") }, value = "xxx")
public class EndermanEquipperGUI extends InventoryMenuPage
{
    @MenuSlot(slot = { 0, 1 })
    private InventoryMenuSlot hand;
    @InjectContext
    private NPC npc;
    
    private Material getCarriedMaterial() {
        if (SpigotUtil.isUsing1_13API()) {
            final BlockData carried = ((Enderman)this.npc.getEntity()).getCarriedBlock();
            return (carried == null) ? null : carried.getMaterial();
        }
        final MaterialData carried2 = ((Enderman)this.npc.getEntity()).getCarriedMaterial();
        return (carried2 == null) ? null : carried2.getItemType();
    }
    
    @Override
    public void initialise(final MenuContext ctx) {
        final Material mat = this.getCarriedMaterial();
        if (mat == null) {
            return;
        }
        this.hand.setItemStack(new ItemStack(mat, 1));
    }
    
    @ClickHandler(slot = { 0, 1 }, filter = { InventoryAction.PICKUP_ALL, InventoryAction.PLACE_ALL })
    public void setHand(InventoryMenuSlot slot, final CitizensInventoryClickEvent event) {
        if (event.getAction() == InventoryAction.PICKUP_ALL && event.getCursor() != null) {
            event.setResult(Event.Result.DENY);
            return;
        }
        if (event.getAction() == InventoryAction.PLACE_ALL && (event.getCurrentItem() != null || !event.getCursor().getType().isBlock() || event.getCursorNonNull().getAmount() > 1)) {
            event.setResult(Event.Result.DENY);
            return;
        }
        if (SpigotUtil.isUsing1_13API()) {
            ((Enderman)this.npc.getEntity()).setCarriedBlock((event.getAction() == InventoryAction.PLACE_ALL) ? event.getResultItem().getType().createBlockData() : null);
        }
        else {
            ((Enderman)this.npc.getEntity()).setCarriedMaterial((event.getAction() == InventoryAction.PLACE_ALL) ? event.getResultItem().getData() : null);
        }
    }
}
