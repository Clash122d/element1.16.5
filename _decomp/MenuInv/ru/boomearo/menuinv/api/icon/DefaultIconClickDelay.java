// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon;

import java.time.Duration;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.InventoryPage;

public class DefaultIconClickDelay implements IconClickDelay
{
    @Override
    public Duration getClickTime(final InventoryPage page, final Player player, final ClickType click) {
        return Duration.ofMillis(250L);
    }
}
