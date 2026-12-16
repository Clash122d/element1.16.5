// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.customenchantments.config;

import lombok.Generated;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.IngredientImpl;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import ru.cwcode.tkach.minedi.common.cwcode.config.Config;
import ru.cwcode.tkach.minedi.common.cwcode.config.ReloadableYmlConfig;

@Config
public class FilterMenuConfig extends ReloadableYmlConfig
{
    InventoryShape shape;
    IngredientImpl filterItem;
    
    public FilterMenuConfig() {
        this.shape = InventoryShape.defaultPagedShape().build();
        this.filterItem = Ingredient.builder().name("<name>").description("<white>\u041d\u0430\u0436\u043c\u0438 \u041b\u041a\u041c \u0447\u0442\u043e\u0431\u044b \u0443\u0431\u0440\u0430\u0442\u044c").build();
    }
    
    @Generated
    public InventoryShape getShape() {
        return this.shape;
    }
    
    @Generated
    public IngredientImpl getFilterItem() {
        return this.filterItem;
    }
}
