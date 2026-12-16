// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.config.menu;

import lombok.Generated;
import net.kyori.adventure.text.Component;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import java.util.Collection;
import ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button.MenuButton;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config(path = "config/menu/sell")
public class SellMenuConfig extends ReloadableYmlConfig
{
    @JsonProperty("menu-shape")
    private InventoryShape menuShape;
    @JsonProperty("group-min-price-can-buy")
    private Message groupMinPriceCanBuy;
    @JsonProperty("group-min-price-cant-buy")
    private Message groupMinPriceCantBuy;
    
    private SellMenuConfig() {
        this.menuShape = this.getDefaultShape();
        this.groupMinPriceCanBuy = new Message("\u041c\u0438\u043d\u0438\u043c\u0430\u043b\u044c\u043d\u0430\u044f \u0441\u0442\u043e\u0438\u043c\u043e\u0441\u0442\u044c: <money-cost>");
        this.groupMinPriceCantBuy = new Message("\u0423 \u0432\u0430\u0441 \u0443\u0436\u0435 \u0434\u043e\u043d\u0430\u0442 \u0434\u043e\u0440\u043e\u0436\u0435");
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
        return InventoryShape.builder().name("<green>\u041a\u0430\u0442\u0435\u0433\u043e\u0440\u0438\u0438").chest(27).shape(new String[] { "X........", "...\u0410.\u0411...", "........." }).ingredient('.', (Ingredient)Ingredient.builder().type(Material.LIGHT_GRAY_STAINED_GLASS_PANE).name((Component)Component.text("ElementCraft")).description("").customModelData(0).build()).build();
    }
    
    @Generated
    public Message getGroupMinPriceCanBuy() {
        return this.groupMinPriceCanBuy;
    }
    
    @Generated
    public Message getGroupMinPriceCantBuy() {
        return this.groupMinPriceCantBuy;
    }
    
    @Generated
    private InventoryShape getMenuShape() {
        return this.menuShape;
    }
}
