// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient;

import java.util.ArrayList;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.extra.Extra;
import java.util.List;

public class ExtraIngredientBuilder extends IngredientBuilder<ExtraIngredient, ExtraIngredientBuilder>
{
    private final List<Extra> extras;
    
    public ExtraIngredientBuilder() {
        this.extras = new ArrayList<Extra>();
    }
    
    public ExtraIngredientBuilder extra(final Extra extra) {
        this.extras.add(extra);
        return this;
    }
    
    @Override
    public ExtraIngredient build() {
        return new ExtraIngredient(this.name, this.description, this.amount, this.type, this.customModelData, this.extras);
    }
}
