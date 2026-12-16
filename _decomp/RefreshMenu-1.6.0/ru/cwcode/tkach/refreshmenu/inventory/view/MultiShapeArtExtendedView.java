// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.view;

import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.ClickType;
import java.util.ArrayList;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.ArtIngredient;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public class MultiShapeArtExtendedView<T extends Ingredient, ART extends ArtIngredient> extends ArtExtendedView<T, ART>
{
    List<InventoryShape> shapes;
    int shapePointer;
    
    public MultiShapeArtExtendedView() {
        this.shapes = new ArrayList<InventoryShape>();
        this.shapePointer = 0;
        this.getBehavior().bind('{', ClickType.LEFT, event -> this.prevShape((Player)event.getWhoClicked()));
        this.getBehavior().bind('}', ClickType.LEFT, event -> this.nextShape((Player)event.getWhoClicked()));
    }
    
    public void nextShape(final Player player) {
        if (this.shapePointer + 1 < this.shapes.size()) {
            ++this.shapePointer;
            this.shape = this.shapes.get(this.shapePointer);
            this.updatePlaceholders();
            this.drawInventory(player);
            this.updateInventoryTitle(player);
        }
    }
    
    public void prevShape(final Player player) {
        if (this.shapePointer > 0) {
            --this.shapePointer;
            this.shape = this.shapes.get(this.shapePointer);
            this.updatePlaceholders();
            this.drawInventory(player);
            this.updateInventoryTitle(player);
        }
    }
    
    @Override
    protected void updatePlaceholders() {
        super.updatePlaceholders();
        this.placeholders.add("shape", this.shapePointer + 1);
        this.placeholders.add("shapes", this.shapes.size());
        this.placeholders.add("nextShape", Math.min(this.shapes.size(), this.shapePointer + 2));
        this.placeholders.add("prevShape", Math.max(1, this.shapePointer));
    }
    
    public void setShapes(final List<InventoryShape> shapes) {
        this.shapes = shapes;
        this.shape = shapes.get(0);
        this.updatePlaceholders();
    }
    
    public List<InventoryShape> getShapes() {
        return this.shapes;
    }
    
    public int getShapePointer() {
        return this.shapePointer;
    }
}
