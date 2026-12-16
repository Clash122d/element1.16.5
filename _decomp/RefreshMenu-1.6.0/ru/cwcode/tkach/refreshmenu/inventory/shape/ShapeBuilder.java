// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.shape;

import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import ru.cwcode.tkach.refreshmenu.inventory.type.ChestType;
import ru.cwcode.tkach.refreshmenu.inventory.type.InventoryTypeHolderImpl;
import org.bukkit.event.inventory.InventoryType;
import ru.cwcode.tkach.refreshmenu.inventory.type.InventoryTypeHolder;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import java.util.HashMap;

public class ShapeBuilder
{
    HashMap<Character, Ingredient> ingredients;
    private String name;
    private String[] shape;
    private InventoryTypeHolder type;
    
    public ShapeBuilder() {
        this.ingredients = new HashMap<Character, Ingredient>();
        this.name = "<rainbow>\u0421\u0442\u0443\u0434\u0438\u044f ClockWork vk.com/cwcode";
    }
    
    public ShapeBuilder type(final InventoryType type) {
        this.type = new InventoryTypeHolderImpl(type);
        return this;
    }
    
    public ShapeBuilder type(final InventoryTypeHolder type) {
        this.type = type;
        return this;
    }
    
    public ShapeBuilder chest(final int size) {
        this.type = new ChestType(size);
        return this;
    }
    
    public ShapeBuilder name(final String name) {
        this.name = name;
        return this;
    }
    
    public ShapeBuilder shape(final String... shape) {
        this.shape = shape;
        return this;
    }
    
    public InventoryShape build() {
        return new InventoryShape(this.name, this.shape, this.type, this.ingredients);
    }
    
    public void build(final View view) {
        view.setShape(new InventoryShape(this.name, this.shape, this.type, this.ingredients));
    }
    
    public ShapeBuilder ingredient(final char character, final Ingredient ingredient) {
        this.ingredients.put(character, ingredient);
        return this;
    }
}
