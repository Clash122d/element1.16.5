// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener.extra;

import org.bukkit.event.EventHandler;
import java.util.List;
import org.bukkit.entity.Player;
import it.emmerrei.mycommand.listener.EventCommandExecuter;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import it.emmerrei.mycommand.utilities.Language;
import it.emmerrei.mycommand.utilities.SignAndBlockCooldowns;
import org.bukkit.event.block.Action;
import org.bukkit.inventory.EquipmentSlot;
import it.emmerrei.mycommand.Main;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.Listener;

public class PlayerInteract implements Listener
{
    @EventHandler
    public void onPlayerInteract(final PlayerInteractEvent event) {
        if (event.isCancelled()) {
            return;
        }
        if (!Main.FIX_FOR_VERY_OLDS_VERSION && event.getHand() == EquipmentSlot.OFF_HAND) {
            return;
        }
        if ((event.getAction() != Action.RIGHT_CLICK_BLOCK && event.getAction() != Action.PHYSICAL) || !ExtraListener.ListOfInteractiveMaterials.contains(event.getClickedBlock().getType().name()) || Main.instance.playereventconfig.getStringList("PlayerInteractEvent.materials." + event.getClickedBlock().getType().name()).isEmpty()) {
            return;
        }
        final Player player = event.getPlayer();
        if (SignAndBlockCooldowns.inOnInteractionCooldown.contains(player)) {
            player.sendMessage(String.format(String.valueOf(Language.CHAT_PREFIX) + Language.NPCS_DELAY, SignAndBlockCooldowns.INTERACTION_SEC));
            event.setCancelled(true);
            return;
        }
        if (SignAndBlockCooldowns.INTERACTION_SEC != 0) {
            SignAndBlockCooldowns.AddInteractionCooldown(player);
        }
        final List<String> Commands_list = Main.instance.playereventconfig.getStringList("PlayerInteractEvent.materials." + event.getClickedBlock().getType().name());
        EventCommandExecuter.Execute(player, Commands_list, ExecuteByType.PLAYER, EventCommandExecuter.RunningFromEvent.EXTRA_EVENTS);
        if (ExtraListener.CANCEL_EVENT_AFTER_EXECUTED_INTERACT_EVENT) {
            event.setCancelled(true);
        }
    }
}
