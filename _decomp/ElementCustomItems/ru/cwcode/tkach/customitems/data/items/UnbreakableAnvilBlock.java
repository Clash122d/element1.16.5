// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customitems.data.items;

import org.bukkit.Location;
import org.bukkit.event.block.Action;
import dev.lone.itemsadder.api.Events.CustomBlockInteractEvent;

public class UnbreakableAnvilBlock extends CustomItem
{
    @Override
    public void handleCustomBlockInteract(final CustomBlockInteractEvent event) {
        if (event.getAction() == Action.RIGHT_CLICK_BLOCK) {
            event.getPlayer().swingMainHand();
            event.getPlayer().openAnvil((Location)null, true);
        }
    }
}
