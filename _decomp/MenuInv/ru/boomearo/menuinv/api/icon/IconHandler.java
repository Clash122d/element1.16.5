// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon;

import java.util.HashMap;
import java.time.Duration;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import java.util.Map;
import ru.boomearo.menuinv.api.InventoryPage;
import org.bukkit.inventory.ItemStack;
import ru.boomearo.menuinv.api.Updatable;

public abstract class IconHandler implements Updatable<ItemStack, InventoryPage>, Comparable<IconHandler>
{
    private static final Map<String, Long> CLICK_COOLDOWN;
    
    public abstract void onClick(final InventoryPage p0, final ItemIcon p1, final Player p2, final ClickType p3);
    
    public Duration getClickTime(final InventoryPage page, final Player player, final ClickType click) {
        return Duration.ofMillis(250L);
    }
    
    public void handleClick(final InventoryPage page, final ItemIcon icon, final Player player, final ClickType click) {
        Duration duration = this.getClickTime(page, player, click);
        if (duration == null) {
            duration = Duration.ZERO;
        }
        if (hasClicked(player.getName(), duration.toMillis())) {
            IconHandler.CLICK_COOLDOWN.put(player.getName(), System.currentTimeMillis());
            this.onClick(page, icon, player, click);
        }
    }
    
    private static boolean hasClicked(final String name, final long cd) {
        final Long value = IconHandler.CLICK_COOLDOWN.get(name);
        if (value == null) {
            return true;
        }
        if (System.currentTimeMillis() - value > cd) {
            IconHandler.CLICK_COOLDOWN.remove(name);
            return true;
        }
        return false;
    }
    
    @Override
    public int compareTo(final IconHandler other) {
        return 1;
    }
    
    static {
        CLICK_COOLDOWN = new HashMap<String, Long>();
    }
}
