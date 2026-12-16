// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.frames;

import ru.boomearo.menuinv.api.icon.IconHandler;
import java.util.List;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;

@FunctionalInterface
public interface PagedIconsUpdate
{
    List<IconHandler> onUpdate(final InventoryPage p0, final Player p1);
}
