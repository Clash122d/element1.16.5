// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.commands.executor;

import ru.cwcode.tkach.comprador.data.Category;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import ru.cwcode.tkach.comprador.menu.BuyerMenu;
import ru.cwcode.tkach.comprador.config.Properties;
import ru.cwcode.tkach.comprador.service.AutoSellAreaService;
import ru.cwcode.tkach.refreshmenu.MenuManager;
import ru.cwcode.commands.paperplatform.executor.AutowiredExecutor;

public class BuyerOpen extends AutowiredExecutor
{
    private static MenuManager menuManager;
    private static AutoSellAreaService autoSellAreaService;
    private static Properties properties;
    private final boolean hot;
    
    public BuyerOpen(final boolean hot) {
        this.hot = hot;
    }
    
    public void open() {
        if (BuyerOpen.properties.isBuyerMenuAvailableOnlyAtAutoSellArea() && !BuyerOpen.autoSellAreaService.isInAutoSellArea(this.player())) {
            return;
        }
        if (this.hot) {
            BuyerOpen.menuManager.open((Menu)new BuyerMenu("hot"), this.player());
            return;
        }
        BuyerOpen.menuManager.open((Menu)new BuyerMenu(), this.player());
    }
    
    public void open(final Category category) {
        if (BuyerOpen.properties.isBuyerMenuAvailableOnlyAtAutoSellArea() && !BuyerOpen.autoSellAreaService.isInAutoSellArea(this.player())) {
            return;
        }
        BuyerOpen.menuManager.open((Menu)new BuyerMenu(category.getKey()), this.player());
    }
}
