// 
// Decompiled by Procyon v0.6.0
// 

package ia.m;

import org.bukkit.event.EventHandler;
import org.bukkit.event.inventory.InventoryEvent;
import java.util.Objects;
import org.bukkit.event.inventory.PrepareGrindstoneEvent;
import org.bukkit.event.Listener;

public class gt implements Listener
{
    @EventHandler
    private void a(final PrepareGrindstoneEvent obj) {
        Objects.requireNonNull(obj);
        gq.a((InventoryEvent)obj, obj::setResult);
    }
}
