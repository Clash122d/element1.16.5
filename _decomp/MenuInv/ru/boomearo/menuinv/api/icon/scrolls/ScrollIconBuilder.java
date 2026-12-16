// 
// Decompiled by Procyon v0.6.0
// 

package ru.boomearo.menuinv.api.icon.scrolls;

import org.bukkit.inventory.ItemStack;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.entity.Player;
import ru.boomearo.menuinv.api.icon.ItemIcon;
import ru.boomearo.menuinv.api.icon.IconHandler;
import ru.boomearo.menuinv.api.icon.IconHandlerFactory;
import com.google.common.base.Preconditions;
import ru.boomearo.menuinv.api.DefaultUpdateDelay;
import ru.boomearo.menuinv.api.icon.DefaultIconClickDelay;
import ru.boomearo.menuinv.api.InventoryPage;
import ru.boomearo.menuinv.api.Delayable;
import ru.boomearo.menuinv.api.icon.IconClickDelay;
import ru.boomearo.menuinv.api.icon.IconClick;
import ru.boomearo.menuinv.api.icon.ElementBuilderUpdatable;

public class ScrollIconBuilder implements ElementBuilderUpdatable<ScrollIconBuilder>
{
    private ScrollType scrollType;
    private String name;
    private ScrollUpdate scrollVisibleUpdate;
    private ScrollUpdate scrollHideUpdate;
    private IconClick iconClick;
    private IconClickDelay iconClickDelay;
    private Delayable<InventoryPage> updateDelay;
    
    public ScrollIconBuilder() {
        this.scrollType = ScrollType.NEXT;
        this.name = "";
        this.scrollVisibleUpdate = ((inventoryPage, player, scrollType, currentPage, maxPage) -> null);
        this.scrollHideUpdate = ((inventoryPage, player, scrollType, currentPage, maxPage) -> null);
        this.iconClick = ((inventoryPage, icon, player, clickType) -> {});
        this.iconClickDelay = new DefaultIconClickDelay();
        this.updateDelay = new DefaultUpdateDelay<InventoryPage>();
    }
    
    public ScrollIconBuilder setScrollType(final ScrollType scrollType) {
        Preconditions.checkArgument(scrollType != null, (Object)"scrollType is null!");
        this.scrollType = scrollType;
        return this;
    }
    
    public ScrollIconBuilder setName(final String name) {
        Preconditions.checkArgument(name != null, (Object)"name is null!");
        this.name = name;
        return this;
    }
    
    public ScrollIconBuilder setIconClick(final IconClick iconClick) {
        Preconditions.checkArgument(iconClick != null, (Object)"iconClick is null!");
        this.iconClick = iconClick;
        return this;
    }
    
    public ScrollIconBuilder setScrollVisibleUpdate(final ScrollUpdate scrollUpdate) {
        Preconditions.checkArgument(scrollUpdate != null, (Object)"scrollUpdate is null!");
        this.scrollVisibleUpdate = scrollUpdate;
        return this;
    }
    
    public ScrollIconBuilder setScrollHideUpdate(final ScrollUpdate scrollUpdate) {
        Preconditions.checkArgument(scrollUpdate != null, (Object)"scrollUpdate is null!");
        this.scrollHideUpdate = scrollUpdate;
        return this;
    }
    
    @Override
    public ScrollIconBuilder setUpdateDelay(final Delayable<InventoryPage> updateDelay) {
        Preconditions.checkArgument(updateDelay != null, (Object)"updateDelay is null!");
        this.updateDelay = updateDelay;
        return this;
    }
    
    public ScrollIconBuilder setIconClickDelay(final IconClickDelay iconClickDelay) {
        Preconditions.checkArgument(iconClickDelay != null, (Object)"iconClickDelay is null!");
        this.iconClickDelay = iconClickDelay;
        return this;
    }
    
    @Override
    public IconHandlerFactory build() {
        return () -> new ScrollIconHandler(this.name, this.scrollType, this.iconClick, this.iconClickDelay, this.updateDelay, this.scrollHideUpdate, this.scrollVisibleUpdate);
    }
}
