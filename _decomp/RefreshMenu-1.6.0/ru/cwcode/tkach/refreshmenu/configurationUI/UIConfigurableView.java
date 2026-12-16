// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.configurationUI;

import java.lang.reflect.Field;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.configurationUI.valueSupplier.ValueSupplier;
import java.util.ArrayList;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.ClickType;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.refreshmenu.inventory.type.ChestType;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import org.bukkit.entity.Player;
import java.util.function.Consumer;
import ru.cwcode.tkach.refreshmenu.inventory.view.PagedView;

public class UIConfigurableView extends PagedView<ConfigurableIngredient>
{
    private final Consumer<Player> onExit;
    Configurable configurable;
    
    public UIConfigurableView(final Configurable configurable) {
        this(configurable, __ -> {});
    }
    
    public UIConfigurableView(final Configurable configurable, final Consumer<Player> onExit) {
        this.configurable = configurable;
        this.onExit = onExit;
        this.updateFields();
        InventoryShape.builder().chest(ChestType.getNearest(this.getDynamic().size())).name("\u041d\u0430\u0441\u0442\u0440\u043e\u0439\u043a\u0430").shape("X########", "#########", "#########", "#########", "#########", "#########").ingredient('X', Ingredient.builder().name("\u041d\u0430\u0437\u0430\u0434").type(Material.SPECTRAL_ARROW).build()).build(this);
        this.getBehavior().bind('#', ClickType.LEFT, this::interact);
        this.getBehavior().bind('X', ClickType.LEFT, this::back);
    }
    
    private void back(final InventoryClickEvent event) {
        this.onExit.accept((Player)event.getWhoClicked());
    }
    
    private void interact(final InventoryClickEvent event) {
        this.getDynamic(event.getSlot()).ifPresent(field -> field.requireValue(this.configurable, (Player)event.getWhoClicked(), this));
    }
    
    private void updateFields() {
        final List<ConfigurableIngredient> ingredients = new ArrayList<ConfigurableIngredient>();
        for (final Field field : this.configurable.getClass().getDeclaredFields()) {
            final UIConfigurable annotation = field.getAnnotation(UIConfigurable.class);
            if (annotation != null) {
                if (ValueSupplier.registry.supports(field.getType())) {
                    field.setAccessible(true);
                    ingredients.add(new ConfigurableIngredient(this.configurable, field, annotation));
                }
            }
        }
        this.setDynamic(ingredients);
    }
}
