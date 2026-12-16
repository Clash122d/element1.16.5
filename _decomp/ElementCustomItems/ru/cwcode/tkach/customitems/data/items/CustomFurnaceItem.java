// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.data.items;

import org.bukkit.block.BlockState;
import dev.lone.itemsadder.api.CustomStack;
import org.bukkit.inventory.ItemStack;
import org.bukkit.block.Block;
import org.bukkit.persistence.PersistentDataType;
import org.bukkit.block.Furnace;
import org.bukkit.block.data.BlockData;
import ru.cwcode.cwutils.location.LocationUtils;
import org.bukkit.block.data.Directional;
import org.bukkit.Material;
import ru.cwcode.cwutils.event.EventUtils;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import ru.cwcode.cwutils.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.block.BlockBreakEvent;
import org.bukkit.NamespacedKey;

public class CustomFurnaceItem extends CustomItem
{
    private static NamespacedKey CUSTOM_FURNACE_KEY;
    private double cookSpeedMultiplier;
    
    public CustomFurnaceItem() {
        this.cookSpeedMultiplier = 3.0;
        this.subscribe(BlockBreakEvent.class, EventPriority.HIGHEST, (EventHandler.TemporaryEvent<BlockBreakEvent>)(event -> {
            final BlockState patt1005$temp = event.getBlock().getState();
            if (patt1005$temp instanceof final Furnace furnace) {
                if (((String)furnace.getPersistentDataContainer().getOrDefault(CustomFurnaceItem.CUSTOM_FURNACE_KEY, PersistentDataType.STRING, (Object)"")).equals(this.getKey().toLowerCase())) {
                    event.setCancelled(true);
                    event.getBlock().setType(Material.AIR);
                    CustomStack.getInstance(this.getKey()).drop(event.getBlock().getLocation().toCenterLocation());
                }
            }
        }));
    }
    
    @Override
    public void handleEvent(final PlayerInteractEvent event) {
        event.setCancelled(true);
        final Block clickedBlock = event.getClickedBlock();
        if (clickedBlock == null || event.getAction() != Action.RIGHT_CLICK_BLOCK) {
            return;
        }
        final Block locationToPlace = clickedBlock.getRelative(event.getBlockFace());
        if (!locationToPlace.isReplaceable()) {
            return;
        }
        if (!EventUtils.canPlace(event.getPlayer(), locationToPlace.getLocation())) {
            return;
        }
        locationToPlace.breakNaturally();
        final ItemStack item = event.getItem();
        item.subtract();
        locationToPlace.setType(Material.FURNACE);
        final Directional directional = (Directional)locationToPlace.getBlockData();
        directional.setFacing(LocationUtils.getBlockFaceFromYaw(event.getPlayer().getLocation().getYaw()).getOppositeFace());
        locationToPlace.setBlockData((BlockData)directional);
        final Furnace furnace = (Furnace)locationToPlace.getState();
        furnace.setCookSpeedMultiplier(this.cookSpeedMultiplier);
        furnace.getPersistentDataContainer().set(CustomFurnaceItem.CUSTOM_FURNACE_KEY, PersistentDataType.STRING, (Object)this.getKey().toLowerCase());
        furnace.update(true);
    }
    
    static {
        CustomFurnaceItem.CUSTOM_FURNACE_KEY = NamespacedKey.fromString("customitems:furnace");
    }
}
