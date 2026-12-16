// 
// Decompiled by Procyon v0.6.0
// 

package org.by1337.blib.inventory;

import net.kyori.adventure.text.Component;
import org.by1337.blib.BLib;
import org.bukkit.inventory.Inventory;

@Deprecated(since = "1.4.1")
public interface FakeTitle
{
    @Deprecated(since = "1.0.7")
    default void send(final Inventory inventory, final String newTitle) {
        this.send(inventory, BLib.getApi().getMessage().componentBuilder(newTitle));
    }
    
    void send(final Inventory p0, final Component p1);
}
