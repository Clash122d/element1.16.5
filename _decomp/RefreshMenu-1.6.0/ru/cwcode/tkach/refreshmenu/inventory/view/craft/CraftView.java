// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view.craft;

import org.bukkit.entity.HumanEntity;
import java.util.Set;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.refresh.Refreshable;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;

public class CraftView extends View implements Refreshable
{
    List<CraftViewPage> pages;
    int page;
    
    public CraftView() {
        this.pages = new ArrayList<CraftViewPage>(List.of(new CraftViewPage()));
        this.page = 0;
        this.behavior.bind('<', ClickType.LEFT, x -> this.prevPage((Player)x.getWhoClicked()));
        this.behavior.bind('>', ClickType.LEFT, x -> this.nextPage((Player)x.getWhoClicked()));
    }
    
    @Override
    public void open(final Player player) {
        this.updatePlaceholders();
        super.open(player);
    }
    
    @Override
    protected void initializeDrawer() {
        this.drawer = new CraftDrawer();
    }
    
    protected void updatePlaceholders() {
        this.placeholders.add("page", this.page + 1);
        this.placeholders.add("next_page", Math.min(this.pages.size(), this.page + 2));
        this.placeholders.add("prev_page", Math.max(1, this.page));
        this.placeholders.add("max_page", this.pages.size());
    }
    
    public CraftViewPage getCurrentPage() {
        return this.pages.get(this.page);
    }
    
    public CraftViewPage getPage(final int page) {
        if (page < 0 || page > this.pages.size()) {
            throw new IllegalArgumentException("No such page");
        }
        if (page == this.pages.size()) {
            final CraftViewPage newPage = new CraftViewPage();
            this.pages.add(newPage);
            return newPage;
        }
        return this.pages.get(page);
    }
    
    @Override
    public void onInventoryClick(final InventoryClickEvent event) {
        super.onInventoryClick(event);
        final Ingredient ingredient = this.getCurrentPage().getIngredients().get(event.getSlot());
        if (ingredient != null) {
            final MenuContext context = new MenuContext(this, (Player)event.getWhoClicked());
            ingredient.onClick(context, event);
            final ItemStack item = ingredient.getItem(context);
            if (item != null) {
                this.getInventory().setItem(event.getSlot(), item);
            }
        }
    }
    
    @Override
    public void refresh() {
        this.getInventory().getViewers().stream().findFirst().ifPresent(humanEntity -> this.updateRequired((Player)humanEntity));
    }
    
    protected void nextPage(final Player player) {
        if (this.page + 1 < this.pages.size()) {
            ++this.page;
            this.updatePlaceholders();
            this.updateDynamicContent(player);
        }
    }
    
    private void updateDynamicContent(final Player player) {
        this.drawer.drawChars(new MenuContext(this, player), Set.of('#', '<', '>'));
    }
    
    protected void prevPage(final Player player) {
        if (this.page > 0) {
            --this.page;
            this.updatePlaceholders();
            this.updateDynamicContent(player);
        }
    }
}
