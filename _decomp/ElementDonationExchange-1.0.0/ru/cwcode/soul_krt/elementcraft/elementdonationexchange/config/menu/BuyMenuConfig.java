// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu;

import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import java.util.Collection;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.MenuButton;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config(path = "config/menu/buy")
public class BuyMenuConfig extends ReloadableYmlConfig
{
    @JsonProperty("menu-shape")
    private InventoryShape menuShape;
    
    private BuyMenuConfig() {
        this.menuShape = this.getDefaultShape();
    }
    
    public InventoryShape getShape(final MenuButton... buttons) {
        final InventoryShape shape = this.menuShape.clone();
        for (final MenuButton button : buttons) {
            shape.getIngredientMap().put(button.getMenuChar(), button);
        }
        return shape;
    }
    
    public InventoryShape getShape(final Collection<MenuButton> buttons) {
        return this.getShape((MenuButton[])buttons.toArray(new MenuButton[0]));
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    private InventoryShape getDefaultShape() {
        return InventoryShape.builder().name("<green>\u0417\u0430\u043a\u0430\u0437\u044b").chest(54).shape(new String[] { "X........", ".#######.", ".#######.", ".#######.", ".<.U.@.>.", "........." }).ingredient('.', (Ingredient)Ingredient.builder().type(Material.LIGHT_GRAY_STAINED_GLASS_PANE).name((Component)Component.text("ElementCraft")).description("").customModelData(0).build()).build();
    }
}
