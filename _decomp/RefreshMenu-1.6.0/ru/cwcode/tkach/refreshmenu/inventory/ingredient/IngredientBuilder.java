// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient;

import java.util.Collections;
import ru.cwcode.tkach.locale.platform.MiniLocale;
import net.kyori.adventure.text.Component;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import org.bukkit.Material;
import java.util.List;

public class IngredientBuilder<I extends IngredientImpl, B extends IngredientBuilder<I, B>> extends AbstractIngredientBuilder<I, B>
{
    protected String name;
    protected List<String> description;
    protected int amount;
    protected Material type;
    protected int customModelData;
    
    public IngredientBuilder() {
        this.name = "";
        this.amount = 1;
        this.type = Material.STONE;
        this.customModelData = 0;
    }
    
    public B fromItemData(final ItemData itemData) {
        this.type = itemData.getMaterial();
        this.name = itemData.getName().serialize();
        this.description = itemData.getDescription().toList();
        this.customModelData = itemData.getCustomModelData();
        return this.getThis();
    }
    
    public B name(final String name) {
        this.name = name;
        return this.getThis();
    }
    
    public B name(final Component name) {
        this.name = MiniLocale.getInstance().miniMessageWrapper().serialize(name);
        return this.getThis();
    }
    
    public B description(final List<String> description) {
        this.description = description;
        return this.getThis();
    }
    
    public B description(final String... description) {
        this.description = List.of(description);
        return this.getThis();
    }
    
    public B description(final String description) {
        this.description = Collections.singletonList(description);
        return this.getThis();
    }
    
    public B descriptionFromComponent(final List<Component> description) {
        this.description = MiniLocale.getInstance().miniMessageWrapper().serialize((List)description);
        return this.getThis();
    }
    
    public B descriptionFromComponent(final Component... description) {
        this.description = MiniLocale.getInstance().miniMessageWrapper().serialize(description);
        return this.getThis();
    }
    
    public B descriptionFromComponent(final Component description) {
        this.description = Collections.singletonList(MiniLocale.getInstance().miniMessageWrapper().serialize(description));
        return this.getThis();
    }
    
    public B amount(final int amount) {
        this.amount = amount;
        return this.getThis();
    }
    
    public B type(final Material type) {
        this.type = type;
        return this.getThis();
    }
    
    public B customModelData(final int data) {
        this.customModelData = data;
        return this.getThis();
    }
    
    @Override
    public I build() {
        return (I)new IngredientImpl(this.name, this.description, this.amount, this.type, this.customModelData);
    }
}
