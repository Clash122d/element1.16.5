// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon;

import org.bukkit.inventory.ItemStack;
import java.time.Duration;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import com.google.common.base.Preconditions;
import ru.boomearo.menuinv.api.DefaultUpdateDelay;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.Delayable;

public class IconBuilder implements ElementBuilderUpdatable<IconBuilder>
{
    private IconClick iconClick;
    private IconClickDelay iconClickDelay;
    private IconUpdate iconUpdate;
    private Delayable<InventoryPage> updateDelay;
    
    public IconBuilder() {
        this.iconClick = ((inventoryPage, icon, player, clickType) -> {});
        this.iconClickDelay = new DefaultIconClickDelay();
        this.iconUpdate = ((inventoryPage, player) -> null);
        this.updateDelay = new DefaultUpdateDelay<InventoryPage>();
    }
    
    public IconBuilder setIconClick(final IconClick iconClick) {
        Preconditions.checkArgument(iconClick != null, (Object)"iconClick is null!");
        this.iconClick = iconClick;
        return this;
    }
    
    public IconBuilder setIconUpdate(final IconUpdate iconUpdate) {
        Preconditions.checkArgument(iconUpdate != null, (Object)"iconUpdate is null!");
        this.iconUpdate = iconUpdate;
        return this;
    }
    
    @Override
    public IconBuilder setUpdateDelay(final Delayable<InventoryPage> updateDelay) {
        Preconditions.checkArgument(updateDelay != null, (Object)"updateDelay is null!");
        this.updateDelay = updateDelay;
        return this;
    }
    
    public IconBuilder setIconClickDelay(final IconClickDelay iconClickDelay) {
        Preconditions.checkArgument(iconClickDelay != null, (Object)"iconClickDelay is null!");
        this.iconClickDelay = iconClickDelay;
        return this;
    }
    
    @Override
    public IconHandlerFactory build() {
        return () -> new IconHandler() {
            @Override
            public void onClick(final InventoryPage page, final ItemIcon icon, final Player player, final ClickType click) {
                IconBuilder.this.iconClick.onClick(page, icon, player, click);
            }
            
            @Override
            public Duration getClickTime(final InventoryPage page, final Player player, final ClickType click) {
                return IconBuilder.this.iconClickDelay.getClickTime(page, player, click);
            }
            
            @Override
            public ItemStack onUpdate(final InventoryPage consume, final Player player) {
                return IconBuilder.this.iconUpdate.onUpdate(consume, player);
            }
            
            @Override
            public Duration onUpdateTime(final InventoryPage page, final boolean force) {
                return IconBuilder.this.updateDelay.onUpdateTime(page, force);
            }
        };
    }
}
