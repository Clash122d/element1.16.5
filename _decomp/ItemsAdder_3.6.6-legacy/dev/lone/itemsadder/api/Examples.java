// 
// Decompiled by Procyon v0.6.0
// 

package dev.lone.itemsadder.api;

import org.bukkit.event.player.PlayerInteractAtEntityEvent;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.EventHandler;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.entity.Player;
import dev.lone.itemsadder.api.Events.CustomEntityDeathEvent;
import ia.m.U;

public class Examples implements U
{
    @EventHandler
    void test(final CustomEntityDeathEvent customEntityDeathEvent) {
        System.out.println(customEntityDeathEvent.getKiller().getName() + " killed " + customEntityDeathEvent.getNamespacedID());
        final Player player = (Player)customEntityDeathEvent.getKiller();
        final CustomStack byItemStack = CustomStack.byItemStack(player.getItemInHand());
        if (byItemStack == null) {
            System.out.println("killed using: " + player.getItemInHand().getType() + " (non custom item)");
            return;
        }
        System.out.println("killed using: " + byItemStack.getNamespacedID());
        System.out.println("       model_path:    " + byItemStack.getModelPath());
        System.out.println("       config_path:   " + byItemStack.getConfigPath());
        System.out.println("       attack_damage: " + byItemStack.getDamageMainhand());
        final ItemMeta itemMeta = byItemStack.getItemStack().getItemMeta();
        itemMeta.setDisplayName("TEST");
        byItemStack.getItemStack().setItemMeta(itemMeta);
    }
    
    @EventHandler
    void test(final PlayerInteractEvent playerInteractEvent) {
        if (playerInteractEvent.getAction() != Action.RIGHT_CLICK_BLOCK || playerInteractEvent.getHand() == EquipmentSlot.OFF_HAND) {
            return;
        }
        final CustomBlock instance = CustomBlock.getInstance("ruby_ore");
        instance.place(playerInteractEvent.getClickedBlock().getLocation().add(1.0, 0.0, 1.0));
        if (instance != null) {
            instance.setCurrentLightLevel(15);
            System.out.println(instance.getLoot());
        }
        final CustomCrop place = CustomCrop.place("tomato_seeds", playerInteractEvent.getClickedBlock().getLocation().add(0.0, 1.0, 0.0));
        place.setFullyGrown();
        if (place != null) {
            System.out.println(place.getSeed().getItemStack());
        }
        ItemsAdder.playTotemAnimation(playerInteractEvent.getPlayer(), "bruh");
        final CustomMob spawn = CustomMob.spawn("soul", playerInteractEvent.getClickedBlock().getLocation().add(0.0, 1.0, 0.0));
        if (spawn != null) {
            System.out.println("Spawned mob: " + spawn.getName());
        }
    }
    
    @EventHandler
    void interact(final PlayerInteractEvent playerInteractEvent) {
        if (playerInteractEvent.getHand() == EquipmentSlot.OFF_HAND) {
            return;
        }
        final CustomCrop byAlreadyPlaced = CustomCrop.byAlreadyPlaced(playerInteractEvent.getClickedBlock());
        if (byAlreadyPlaced == null) {
            System.out.println("Not a crop");
        }
        else {
            System.out.println(byAlreadyPlaced.getSeed().getNamespacedID());
        }
        final CustomBlock byAlreadyPlaced2 = CustomBlock.byAlreadyPlaced(playerInteractEvent.getClickedBlock());
        if (byAlreadyPlaced2 == null) {
            System.out.println("Not a custom block");
        }
        else {
            System.out.println(byAlreadyPlaced2.getNamespacedID());
            System.out.println(byAlreadyPlaced2.generateBlockData());
        }
    }
    
    @EventHandler
    void interact(final PlayerInteractAtEntityEvent playerInteractAtEntityEvent) {
        if (playerInteractAtEntityEvent.getHand() == EquipmentSlot.OFF_HAND) {
            return;
        }
        final CustomMob byAlreadySpawned = CustomMob.byAlreadySpawned(playerInteractAtEntityEvent.getRightClicked());
        if (byAlreadySpawned == null) {
            System.out.println("Not a custom mob");
            return;
        }
        System.out.println(byAlreadySpawned.getNamespacedID());
    }
}
