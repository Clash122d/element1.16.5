// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon;

import org.bukkit.event.inventory.ClickType;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import java.time.Duration;
import ru.boomearo.menuinv.api.InfinityUpdateDelay;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.Delayable;

public class DummyIconHandler extends IconHandler
{
    public static final DummyIconHandler INSTANCE;
    private final Delayable<InventoryPage> delayable;
    
    public DummyIconHandler() {
        this.delayable = new InfinityUpdateDelay<InventoryPage>();
    }
    
    @Override
    public Duration onUpdateTime(final InventoryPage data, final boolean force) {
        return this.delayable.onUpdateTime(data, force);
    }
    
    @Override
    public ItemStack onUpdate(final InventoryPage consume, final Player player) {
        return null;
    }
    
    @Override
    public void onClick(final InventoryPage page, final ItemIcon icon, final Player player, final ClickType click) {
    }
    
    static {
        INSTANCE = new DummyIconHandler();
    }
}
