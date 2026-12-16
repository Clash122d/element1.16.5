// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import org.bukkit.Particle;
import it.emmerrei.mycommand.commands.mycmd.MyCmdRegions;
import it.emmerrei.mycommand.utilities.Language;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.EquipmentSlot;
import org.bukkit.event.player.PlayerInteractEvent;
import java.util.ArrayList;
import java.util.List;
import org.bukkit.event.Listener;

public class SelectionMode implements Listener
{
    public static List<String> players_in_selection_mode;
    
    static {
        SelectionMode.players_in_selection_mode = new ArrayList<String>();
    }
    
    @EventHandler
    public void onPlayerInteract(final PlayerInteractEvent event) {
        final Player player = event.getPlayer();
        if (event.getHand() == EquipmentSlot.OFF_HAND) {
            return;
        }
        if (SelectionMode.players_in_selection_mode.isEmpty()) {
            return;
        }
        if (!SelectionMode.players_in_selection_mode.contains(player.getName())) {
            return;
        }
        if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aPosition 2 set-up x" + event.getClickedBlock().getLocation().getBlockX() + " y" + event.getClickedBlock().getLocation().getBlockY() + " z" + event.getClickedBlock().getLocation().getBlockZ());
            MyCmdRegions.Region_pos2.put(player.getName(), event.getClickedBlock().getLocation());
            event.getClickedBlock().getWorld().spawnParticle(Particle.FLAME, event.getClickedBlock().getLocation(), 100);
            this.CheckIfBothAreSetUp(player);
            event.setCancelled(true);
            return;
        }
        if (event.getAction() == Action.LEFT_CLICK_BLOCK) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§aPosition 1 set-up x" + event.getClickedBlock().getLocation().getBlockX() + " y" + event.getClickedBlock().getLocation().getBlockY() + " z" + event.getClickedBlock().getLocation().getBlockZ());
            MyCmdRegions.Region_pos1.put(player.getName(), event.getClickedBlock().getLocation());
            event.getClickedBlock().getWorld().spawnParticle(Particle.FLAME, event.getClickedBlock().getLocation(), 100);
            this.CheckIfBothAreSetUp(player);
            event.setCancelled(true);
        }
    }
    
    public void CheckIfBothAreSetUp(final Player player) {
        if (MyCmdRegions.Region_pos1.containsKey(player.getName()) && MyCmdRegions.Region_pos2.containsKey(player.getName())) {
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§2Both position are set up!");
            player.sendMessage(String.valueOf(Language.CHAT_PREFIX) + "§2Type §a/mycmd region create <name> §2to create a new region");
        }
    }
}
