// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.example;

import org.bukkit.event.EventHandler;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.session.InventorySession;
import ru.boomearo.menuinv.api.PluginPage;
import ru.boomearo.menuinv.api.Menu;
import org.bukkit.event.Event;
import org.bukkit.event.block.Action;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.Listener;

public class ExampleListener implements Listener
{
    @EventHandler
    public void onPlayerInteractEvent(final PlayerInteractEvent e) {
        final Player pl = e.getPlayer();
        if (e.getAction() == Action.LEFT_CLICK_BLOCK) {
            e.setUseInteractedBlock(Event.Result.DENY);
            e.setUseItemInHand(Event.Result.DENY);
            Menu.open(ExampleMenuPage.MAIN, pl, new ExampleSession());
        }
    }
}
