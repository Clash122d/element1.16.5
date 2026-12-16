// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient;

import java.util.Collections;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import net.kyori.adventure.text.Component;
import java.util.List;

public class HeadIngredientBuilder
{
    private String name;
    private List<String> description;
    private int amount;
    private String texture;
    
    public HeadIngredientBuilder() {
        this.name = "";
        this.amount = 1;
    }
    
    public HeadIngredientBuilder name(final String name) {
        this.name = name;
        return this;
    }
    
    public HeadIngredientBuilder texture(final String texture) {
        this.texture = texture;
        return this;
    }
    
    public HeadIngredientBuilder name(final Component name) {
        this.name = MiniLocale.getInstance().miniMessageWrapper().serialize(name);
        return this;
    }
    
    public HeadIngredientBuilder description(final List<String> description) {
        this.description = description;
        return this;
    }
    
    public HeadIngredientBuilder description(final String... description) {
        this.description = List.of(description);
        return this;
    }
    
    public HeadIngredientBuilder description(final String description) {
        this.description = Collections.singletonList(description);
        return this;
    }
    
    public HeadIngredientBuilder descriptionFromComponent(final List<Component> description) {
        this.description = MiniLocale.getInstance().miniMessageWrapper().serialize((List)description);
        return this;
    }
    
    public HeadIngredientBuilder descriptionFromComponent(final Component... description) {
        this.description = MiniLocale.getInstance().miniMessageWrapper().serialize(description);
        return this;
    }
    
    public HeadIngredientBuilder descriptionFromComponent(final Component description) {
        this.description = Collections.singletonList(MiniLocale.getInstance().miniMessageWrapper().serialize(description));
        return this;
    }
    
    public HeadIngredientBuilder amount(final int amount) {
        this.amount = amount;
        return this;
    }
    
    public HeadIngredient build() {
        return new HeadIngredient(this.name, this.description, this.amount, this.texture);
    }
}
