// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.config.menu;

import lombok.Generated;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.soul_krt.elementcraft.elementtraining.menu.ingredient.CloseButtonIngredient;
import ru.cwcode.soul_krt.elementcraft.elementtraining.menu.ingredient.NextLevelButtonIngredient;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config(path = "config/menu/complete-level")
public class MenuConfig extends ReloadableYmlConfig
{
    @JsonProperty("menu-shape")
    private InventoryShape menuShape;
    private NextLevelButtonIngredient nextLevelButtonIngredient;
    private CloseButtonIngredient closeButtonIngredient;
    
    private MenuConfig() {
        this.menuShape = getDefaultShape();
        this.nextLevelButtonIngredient = new NextLevelButtonIngredient('>', (byte)(-1), new ItemData(Material.GREEN_STAINED_GLASS, new Message("\u0421\u043b\u0435\u0434\u0443\u044e\u0449\u0438\u0439 \u0443\u0440\u043e\u0432\u0435\u043d\u044c"), new MessageArr(new String[] { "" }), 0));
        this.closeButtonIngredient = new CloseButtonIngredient('X', (byte)(-1), new ItemData(Material.RED_STAINED_GLASS, new Message("\u0417\u0430\u043a\u0440\u044b\u0442\u044c"), new MessageArr(new String[] { "" }), 0));
    }
    
    public InventoryShape getMenuShape() {
        return this.menuShape.clone();
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    public static InventoryShape getDefaultShape() {
        return InventoryShape.builder().name("<green>\u0423\u0440\u043e\u0432\u0435\u043d\u044c \u043f\u0440\u043e\u0439\u0434\u0435\u043d!").chest(54).shape(new String[] { "XXXX#>>>>", "XXXX#>>>>", "XXXX#>>>>", "XXXX#>>>>", "XXXX#>>>>", "XXXX#>>>>" }).build();
    }
    
    @Generated
    public NextLevelButtonIngredient getNextLevelButtonIngredient() {
        return this.nextLevelButtonIngredient;
    }
    
    @Generated
    public CloseButtonIngredient getCloseButtonIngredient() {
        return this.closeButtonIngredient;
    }
}
