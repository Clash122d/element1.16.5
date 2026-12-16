// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view;

import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.ViewDrawer;
import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.PagedViewDrawer;
import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.ExtendedViewDrawer;
import org.bukkit.inventory.ItemStack;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.refreshmenu.inventory.view.drawer.ArtExtendedViewDrawer;
import java.util.function.Function;
import java.util.Objects;
import java.util.Optional;
import org.bukkit.event.inventory.InventoryClickEvent;
import java.util.function.Consumer;
import org.bukkit.event.inventory.ClickType;
import java.util.List;
import java.util.Iterator;
import java.util.Collection;
import java.util.HashMap;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.ArtIngredient;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public class ArtExtendedView<T extends Ingredient, ART extends ArtIngredient> extends ExtendedView<T>
{
    private final HashMap<Character, ART> arts;
    
    public ArtExtendedView() {
        this.arts = new HashMap<Character, ART>();
    }
    
    public void setArts(final Collection<ART> arts) {
        this.arts.clear();
        for (final ART art : arts) {
            this.arts.put(art.getChar(), art);
        }
    }
    
    public void setArts(final ART... arts) {
        this.setArts(List.of(arts));
    }
    
    public void bindArt(final ArtIngredient art, final ClickType clickType, final Runnable runnable) {
        this.getBehavior().bind(art.getChar(), clickType, runnable);
    }
    
    public void bindArt(final ArtIngredient art, final ClickType clickType, final Consumer<InventoryClickEvent> consumer) {
        this.getBehavior().bind(art.getChar(), clickType, consumer);
    }
    
    public void bindArts(final ClickType clickType, final Runnable runnable) {
        for (final ArtIngredient art : this.arts.values()) {
            this.bindArt(art, clickType, runnable);
        }
    }
    
    public void bindArts(final ClickType clickType, final Consumer<InventoryClickEvent> consumer) {
        for (final ArtIngredient art : this.arts.values()) {
            this.bindArt(art, clickType, consumer);
        }
    }
    
    protected Optional<ART> getArt(final int slot) {
        final Optional<Character> charAtIndex = this.shape.findCharAtIndex(slot);
        final HashMap<Character, ART> arts = this.arts;
        Objects.requireNonNull(arts);
        return (Optional<ART>)charAtIndex.map((Function<? super Character, ?>)arts::get);
    }
    
    @Override
    protected void initializeDrawer() {
        this.drawer = new ArtExtendedViewDrawer();
    }
    
    @Override
    public ArtExtendedViewDrawer getDrawer() {
        return (ArtExtendedViewDrawer)this.drawer;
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
        final Ingredient clickedIngredient = this.arts.containsKey(character) ? this.getArt(slot).orElse(null) : this.shape.getIngredientMap().get(character);
        if (clickedIngredient == null) {
            return false;
        }
        this.execute((Player)event.getWhoClicked(), () -> {
            final MenuContext context = new MenuContext(this, (Player)event.getWhoClicked());
            clickedIngredient.onClick(context, event);
            final ItemStack itemStack = event.getView().getItem(event.getRawSlot());
            if (itemStack == null || itemStack.getType() == Material.AIR) {
                return;
            }
            else {
                event.getView().setItem(event.getRawSlot(), clickedIngredient.getItem(context));
                return;
            }
        });
        return true;
    }
    
    public HashMap<Character, ART> getArts() {
        return this.arts;
    }
}
