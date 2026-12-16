// 
// Decompiled by Procyon v0.6.0
// 

package net.citizensnpcs.editor;

import java.util.Iterator;
import net.citizensnpcs.api.CitizensAPI;
import net.citizensnpcs.util.Util;
import org.bukkit.event.player.PlayerInteractEntityEvent;
import org.bukkit.event.Event;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;
import org.bukkit.event.inventory.InventoryDragEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.command.CommandSender;
import net.citizensnpcs.api.util.Messaging;
import org.bukkit.entity.HumanEntity;
import com.google.common.collect.Maps;
import net.citizensnpcs.api.gui.InventoryMenuPage;
import org.bukkit.entity.EntityType;
import java.util.Map;
import org.bukkit.entity.Player;
import net.citizensnpcs.api.npc.NPC;
import net.citizensnpcs.api.gui.InventoryMenu;

public class EquipmentEditor extends Editor
{
    private InventoryMenu menu;
    private final NPC npc;
    private final Player player;
    private static final Map<EntityType, Class<? extends InventoryMenuPage>> EQUIPPER_GUIS;
    private static final Map<EntityType, Equipper> EQUIPPERS;
    
    public EquipmentEditor(final Player player, final NPC npc) {
        this.player = player;
        this.npc = npc;
    }
    
    @Override
    public void begin() {
        if (EquipmentEditor.EQUIPPER_GUIS.containsKey(this.npc.getEntity().getType()) || !EquipmentEditor.EQUIPPERS.containsKey(this.npc.getEntity().getType())) {
            final Map<String, Object> ctx = Maps.newHashMap();
            ctx.put("npc", this.npc);
            (this.menu = InventoryMenu.createWithContext(EquipmentEditor.EQUIPPER_GUIS.getOrDefault(this.npc.getEntity().getType(), GenericEquipperGUI.class), ctx)).present((HumanEntity)this.player);
            return;
        }
        Messaging.sendTr((CommandSender)this.player, "citizens.editors.equipment.begin", new Object[0]);
    }
    
    @Override
    public void end() {
        if (this.menu != null) {
            this.menu.close();
            this.menu = null;
            return;
        }
        Messaging.sendTr((CommandSender)this.player, "citizens.editors.equipment.end", new Object[0]);
    }
    
    @EventHandler
    public void onInventoryClick(final InventoryClickEvent event) {
        if (this.menu != null && event.getWhoClicked().equals(this.player)) {
            this.menu.onInventoryClick(event);
        }
    }
    
    @EventHandler
    public void onInventoryClick(final InventoryDragEvent event) {
        if (this.menu != null && event.getWhoClicked().equals(this.player)) {
            this.menu.onInventoryDrag(event);
        }
    }
    
    @EventHandler
    public void onInventoryClose(final InventoryCloseEvent event) {
        if (this.menu != null && event.getPlayer().equals(this.player)) {
            this.menu.onInventoryClose(event);
            Editor.leave((Player)event.getPlayer());
        }
    }
    
    @EventHandler
    public void onPlayerInteract(final PlayerInteractEvent event) {
        if (event.getAction() == Action.RIGHT_CLICK_AIR && event.getPlayer().equals(this.player)) {
            event.setUseItemInHand(Event.Result.DENY);
        }
    }
    
    @EventHandler
    public void onPlayerInteractEntity(final PlayerInteractEntityEvent event) {
        if (!this.npc.isSpawned() || !event.getPlayer().equals(this.player) || Util.isOffHand(event) || !this.npc.equals(CitizensAPI.getNPCRegistry().getNPC(event.getRightClicked()))) {
            return;
        }
        final Equipper equipper = EquipmentEditor.EQUIPPERS.get(this.npc.getEntity().getType());
        equipper.equip(event.getPlayer(), this.npc);
        event.setCancelled(true);
    }
    
    static {
        EQUIPPER_GUIS = Maps.newEnumMap((Class)EntityType.class);
        EQUIPPERS = Maps.newEnumMap((Class)EntityType.class);
        EquipmentEditor.EQUIPPER_GUIS.put(EntityType.PIG, SteerableEquipperGUI.class);
        try {
            EquipmentEditor.EQUIPPER_GUIS.put(EntityType.valueOf("STRIDER"), SteerableEquipperGUI.class);
        }
        catch (final IllegalArgumentException ex) {}
        EquipmentEditor.EQUIPPER_GUIS.put(EntityType.ENDERMAN, EndermanEquipperGUI.class);
        EquipmentEditor.EQUIPPERS.put(EntityType.SHEEP, new SheepEquipper());
        EquipmentEditor.EQUIPPERS.put(EntityType.HORSE, new HorseEquipper());
        for (final EntityType type : Util.optionalEntitySet("ZOMBIE_HORSE", "LLAMA", "TRADER_LLAMA", "DONKEY", "MULE", "SKELETON_HORSE")) {
            EquipmentEditor.EQUIPPERS.put(type, new HorseEquipper());
        }
    }
}
