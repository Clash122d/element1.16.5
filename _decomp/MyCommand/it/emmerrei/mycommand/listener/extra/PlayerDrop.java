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
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.Listener;

public class PlayerDrop implements Listener
{
    @EventHandler
    public void onPlayerDrop(final PlayerDropItemEvent event) {
        if (ExtraListener.ListOfDropMaterials.contains(event.getItemDrop().getItemStack().getType().name())) {
            final List<String> ListOfActions = Main.instance.playereventconfig.getStringList("PlayerDropItem.materials." + event.getItemDrop().getItemStack().getType().name());
            final List<String> commandsToRun = new ArrayList<String>();
            for (String s : ListOfActions) {
                if (s.equalsIgnoreCase("%setCancelled%")) {
                    event.setCancelled(true);
                }
                else if (s.startsWith("%setCancelledCustomName%")) {
                    String customname = s.split("%setCancelledCustomName%")[1];
                    if (!event.getItemDrop().getItemStack().hasItemMeta()) {
                        continue;
                    }
                    customname = ReplaceVariables.Replace(event.getPlayer(), customname, "", ReplaceVariables.ReplaceExceptions.ONLY_COLORCODE, 0, true);
                    if (!customname.equalsIgnoreCase(event.getItemDrop().getItemStack().getItemMeta().getDisplayName())) {
                        continue;
                    }
                    event.setCancelled(true);
                }
                else {
                    s = s.replace("$droppeditem_name", event.getItemDrop().getItemStack().getType().name());
                    if (event.getItemDrop().getItemStack().hasItemMeta()) {
                        s = s.replace("$droppeditem_customname", event.getItemDrop().getItemStack().getItemMeta().getDisplayName());
                    }
                    commandsToRun.add(s);
                }
            }
            if (!commandsToRun.isEmpty()) {
                EventCommandExecuter.Execute(event.getPlayer(), commandsToRun, ExecuteByType.PLAYER, EventCommandExecuter.RunningFromEvent.EXTRA_EVENTS);
            }
        }
    }
}
