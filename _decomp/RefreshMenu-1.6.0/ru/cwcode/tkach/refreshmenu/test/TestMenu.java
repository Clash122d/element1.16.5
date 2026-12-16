// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.test;

import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.ClickType;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.refreshmenu.configurationUI.Configurable;
import ru.cwcode.tkach.refreshmenu.configurationUI.UIConfigurableView;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;

public class TestMenu extends Menu
{
    public TestMenu() {
        this.setView("default", new NavigateView());
        this.setView("config", new UIConfigurableView(TestConfig.getInstance()));
        this.setView("extended", new TestExtendedView());
    }
    
    private void save() {
    }
    
    private static class NavigateView extends View
    {
        public NavigateView() {
            InventoryShape.builder().chest(27).shape("#########", "##C#E#S##", "#########").ingredient('C', Ingredient.builder().type(Material.ARROW).name("\u041a\u043e\u043d\u0444\u0438\u0433\u0443\u0440\u0430\u0431\u043b\u0435").build()).ingredient('E', Ingredient.builder().type(Material.ARROW).name("\u042d\u043a\u0441\u0442\u0435\u043d\u0434\u0435\u0434").build()).ingredient('S', Ingredient.builder().type(Material.ARROW).name("\u0421\u043e\u0445\u0440\u0430\u043d\u0438\u0442\u044c").build()).build(this);
            this.getBehavior().bind('C', ClickType.LEFT, this::configurable);
            this.getBehavior().bind('E', ClickType.LEFT, this::extended);
        }
        
        private void extended(final InventoryClickEvent event) {
            this.getMenu().openView((Player)event.getWhoClicked(), "extended");
        }
        
        private void configurable(final InventoryClickEvent event) {
            this.getMenu().openView((Player)event.getWhoClicked(), "config");
        }
    }
}
