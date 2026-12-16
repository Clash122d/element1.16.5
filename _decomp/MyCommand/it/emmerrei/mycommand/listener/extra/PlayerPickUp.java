// 
// Decompiled by Procyon v0.6.0
// 

package it.emmerrei.mycommand.listener.extra;

import org.bukkit.event.EventHandler;
import java.util.Iterator;
import java.util.List;
import it.emmerrei.mycommand.listener.EventCommandExecuter;
import it.emmerrei.mycommand.utilities.enums.ExecuteByType;
import it.emmerrei.mycommand.utilities.ReplaceVariables;
import java.util.ArrayList;
import it.emmerrei.mycommand.Main;
import org.bukkit.entity.Player;
import org.bukkit.event.entity.EntityPickupItemEvent;
import org.bukkit.event.Listener;

public class PlayerPickUp implements Listener
{
    @EventHandler
    public void onPlayerPickUp(final EntityPickupItemEvent event) {
        if (!(event.getEntity() instanceof Player)) {
            return;
        }
        final Player player = (Player)event.getEntity();
        if (ExtraListener.ListOfPickupMaterials.contains(event.getItem().getItemStack().getType().name())) {
            final List<String> ListOfActions = Main.instance.playereventconfig.getStringList("PlayerPickupItem.materials." + event.getItem().getItemStack().getType().name());
            final List<String> commandsToRun = new ArrayList<String>();
            for (String s : ListOfActions) {
                if (s.equalsIgnoreCase("%setCancelled%")) {
                    event.setCancelled(true);
                }
                else if (s.startsWith("%setCancelledCustomName%")) {
                    String customname = s.split("%setCancelledCustomName%")[1];
                    if (!event.getItem().getItemStack().hasItemMeta()) {
                        continue;
                    }
                    customname = ReplaceVariables.Replace(player, customname, "", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, 0, true);
                    if (!customname.equalsIgnoreCase(event.getItem().getItemStack().getItemMeta().getDisplayName())) {
                        continue;
                    }
                    event.setCancelled(true);
                }
                else {
                    s = s.replace("$pickupitem_name", event.getItem().getItemStack().getType().name());
                    if (event.getItem().getItemStack().hasItemMeta()) {
                        s = s.replace("$pickupitem_customname", event.getItem().getItemStack().getItemMeta().getDisplayName());
                    }
                    commandsToRun.add(s);
                }
            }
            if (!commandsToRun.isEmpty()) {
                EventCommandExecuter.Execute(player, commandsToRun, ExecuteByType.PLAYER, EventCommandExecuter.RunningFromEvent.EXTRA_EVENTS);
            }
        }
    }
}
