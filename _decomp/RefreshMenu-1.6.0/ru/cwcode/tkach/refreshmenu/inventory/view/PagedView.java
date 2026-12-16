// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view;

import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.ViewDrawer;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.Collection;
import java.util.Set;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import java.util.Optional;
import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.PagedViewDrawer;
import org.bukkit.event.inventory.ClickType;
import java.util.ArrayList;
import org.bukkit.entity.Player;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.refresh.Refreshable;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public class PagedView<T extends Ingredient> extends View implements Refreshable
{
    protected transient List<T> dynamic;
    protected transient int page;
    protected transient int maxPage;
    protected transient int pageSize;
    protected char dynamicChar;
    protected Player player;
    
    public PagedView() {
        this.dynamic = new ArrayList<T>();
        this.page = 0;
        this.maxPage = 0;
        this.pageSize = 0;
        this.dynamicChar = '#';
        this.behavior.bind('<', ClickType.LEFT, this::prevPage);
        this.behavior.bind('>', ClickType.LEFT, this::nextPage);
    }
    
    @Override
    public PagedViewDrawer getDrawer() {
        return (PagedViewDrawer)this.drawer;
    }
    
    public void setDynamic(final List<T> dynamic) {
        this.dynamic = dynamic;
        this.pageSize = this.shape.howMany(this.dynamicChar);
        if (this.pageSize == 0) {
            return;
        }
        this.maxPage = dynamic.size() / this.pageSize + ((dynamic.size() % this.pageSize != 0) ? 1 : 0);
        this.placeholders.add("max_page", this.maxPage);
        this.updatePlaceholders();
    }
    
    @Override
    public void open(final Player player) {
        super.open(this.player = player);
    }
    
    public boolean hasViewers() {
        return !this.getInventory().getViewers().isEmpty();
    }
    
    @Override
    public void refresh() {
        if (this.getInventory().getViewers().isEmpty()) {
            return;
        }
        this.updateRequired(this.player);
    }
    
    @Override
    public void updateStates() {
        super.updateStates();
        this.setState("hasNextPage", this.hasNextPage() ? "true" : "false");
        this.setState("hasPrevPage", this.hasPrevPage() ? "true" : "false");
    }
    
    protected void updatePlaceholders() {
        this.placeholders.add("page", this.page + 1);
        this.placeholders.add("next_page", Math.min(this.maxPage, this.page + 2));
        this.placeholders.add("prev_page", Math.max(1, this.page));
    }
    
    protected Optional<T> getDynamic(final int slot) {
        final int indexAtPage = (int)this.shape.getJoinedShape().substring(0, slot).chars().filter(ch -> ch == this.dynamicChar).count();
        final int indexAtDynamic = this.page * this.pageSize + indexAtPage;
        return (indexAtDynamic >= this.dynamic.size()) ? Optional.empty() : Optional.ofNullable(this.dynamic.get(indexAtDynamic));
    }
    
    public boolean hasNextPage() {
        return this.page + 1 < this.maxPage;
    }
    
    public void nextPage() {
        if (this.hasNextPage()) {
            ++this.page;
            this.updateDynamicContent(this.player);
        }
    }
    
    public boolean hasPrevPage() {
        return this.page > 0;
    }
    
    public void prevPage() {
        if (this.hasPrevPage()) {
            --this.page;
            this.updateDynamicContent(this.player);
        }
    }
    
    protected void updateDynamicContent(final Player player) {
        this.prepareForDrawing();
        this.drawer.drawChars(new MenuContext(this, player), Set.of(this.getDynamicChar(), '<', '>'));
    }
    
    @Override
    protected void initializeDrawer() {
        this.drawer = new PagedViewDrawer();
    }
    
    @Override
    protected boolean handleIngredientClickAction(final InventoryClickEvent event, final char character) {
        final boolean isHandled = super.handleIngredientClickAction(event, character);
        if (isHandled) {
            return true;
        }
        int slot = event.getSlot();
        if (event.getView().getInventory(event.getRawSlot()) != this.getInventory()) {
            slot = this.getInventory().getSize() + ((slot < 9) ? (slot + 27) : (slot - 9));
        }
        final Ingredient clickedIngredient = (character == this.dynamicChar) ? ((T)this.getDynamic(slot).orElse(null)) : this.shape.getIngredientMap().get(character);
        if (clickedIngredient == null) {
            return false;
        }
        this.execute((Player)event.getWhoClicked(), () -> {
            final MenuContext context = new MenuContext(this, (Player)event.getWhoClicked());
            clickedIngredient.onClick(context, event);
            this.prepareForDrawing();
            event.getView().setItem(event.getRawSlot(), clickedIngredient.getItem(context));
            return;
        });
        return true;
    }
    
    public List<T> getDynamic() {
        return this.dynamic;
    }
    
    public int getPage() {
        return this.page;
    }
    
    public char getDynamicChar() {
        return this.dynamicChar;
    }
    
    protected void setDynamicChar(final char dynamicChar) {
        this.dynamicChar = dynamicChar;
    }
    
    public Player getPlayer() {
        return this.player;
    }
    
    protected void setPlayer(final Player player) {
        this.player = player;
    }
}
