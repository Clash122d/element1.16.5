// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.shape;

import java.util.Map;
import java.util.Optional;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.refreshmenu.Utils;
import org.bukkit.inventory.Inventory;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import org.bukkit.Material;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;
import java.util.HashMap;
import ru.cwcode.tkach.refreshmenu.inventory.type.InventoryTypeHolder;

public class InventoryShape
{
    InventoryTypeHolder type;
    String name;
    String[] shape;
    HashMap<Character, Ingredient> ingredientMap;
    transient String joinedShape;
    
    public InventoryShape(final String name, final String[] shape, final InventoryTypeHolder type, final HashMap<Character, Ingredient> ingredients) {
        this.ingredientMap = new HashMap<Character, Ingredient>();
        this.joinedShape = null;
        this.name = name;
        this.shape = shape;
        this.type = type;
        this.ingredientMap = ingredients;
    }
    
    public InventoryShape() {
        this.ingredientMap = new HashMap<Character, Ingredient>();
        this.joinedShape = null;
    }
    
    public static ShapeBuilder builder() {
        return new ShapeBuilder();
    }
    
    public static ShapeBuilder defaultPagedShape() {
        return builder().name("\u041c\u0435\u043d\u044e").chest(54).shape("#########", "#########", "#########", "#########", "#########", "#######<>").ingredient('<', Ingredient.builder().type(Material.ARROW).name("\u041d\u0430 <prev_page> \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0443").description("<page>/<max_page>").build()).ingredient('>', Ingredient.builder().type(Material.ARROW).name("\u041d\u0430 <next_page> \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0443").description("<page>/<max_page>").build());
    }
    
    public static ShapeBuilder defaultCraftShape() {
        return builder().name("\u041c\u0435\u043d\u044e").chest(54).shape("#########", "#########", "#########", "#########", "#########", "#######<>").ingredient('<', Ingredient.builder().type(Material.ARROW).name("\u041d\u0430 <prev_page> \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0443").description("<page>/<max_page>").build()).ingredient('>', Ingredient.builder().type(Material.ARROW).name("\u041d\u0430 <next_page> \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0443").description("<page>/<max_page>").build());
    }
    
    public static ShapeBuilder defaultArtExtendedShape() {
        return builder().name("\u041c\u0435\u043d\u044e").chest(54).shape("#########", "#########", "#########", "#########", "#########", "#########", "#########", "#########", "#########", "#######<>").ingredient('<', Ingredient.builder().type(Material.ARROW).name("\u041d\u0430 <prev_page> \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0443").description("<page>/<max_page>").build()).ingredient('>', Ingredient.builder().type(Material.ARROW).name("\u041d\u0430 <next_page> \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0443").description("<page>/<max_page>").build());
    }
    
    public static ShapeBuilder defaultMultiShapeArtExtendedShape() {
        return builder().name("\u041c\u0435\u043d\u044e").chest(54).shape("#########", "#########", "#########", "#########", "#########", "#########", "#########", "#########", "#########", "#######{}").ingredient('<', Ingredient.builder().type(Material.ARROW).name("\u041d\u0430 <prev_page> \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0443").description("<page>/<max_page>").build()).ingredient('>', Ingredient.builder().type(Material.ARROW).name("\u041d\u0430 <next_page> \u0441\u0442\u0440\u0430\u043d\u0438\u0446\u0443").description("<page>/<max_page>").build());
    }
    
    public Inventory createInventory(final View view) {
        return this.type.createInventory(view, Utils.deserialize(this.getName(), view.getPlaceholders(), null, false));
    }
    
    @Deprecated
    public char charAtIndex(final int index) {
        return this.getJoinedShape().charAt(index);
    }
    
    public Optional<Character> findCharAtIndex(final int index) {
        if (index < 0 || index >= this.getJoinedShape().length()) {
            return Optional.empty();
        }
        return Optional.of(this.getJoinedShape().charAt(index));
    }
    
    public int howMany(final char toCount) {
        int count = 0;
        for (final char c : this.getJoinedShape().toCharArray()) {
            if (c == toCount) {
                ++count;
            }
        }
        return count;
    }
    
    public void setShape(final String... shape) {
        this.shape = shape;
        this.joinedShape = null;
    }
    
    public String getJoinedShape() {
        if (this.joinedShape == null) {
            this.joinedShape = String.join("", (CharSequence[])this.getShape());
        }
        return this.joinedShape;
    }
    
    public InventoryShape clone() {
        return new InventoryShape(this.getName(), this.getShape().clone(), this.getType(), new HashMap<Character, Ingredient>(this.getIngredientMap()));
    }
    
    public void setType(final InventoryTypeHolder type) {
        this.type = type;
    }
    
    public InventoryTypeHolder getType() {
        return this.type;
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String[] getShape() {
        return this.shape;
    }
    
    public HashMap<Character, Ingredient> getIngredientMap() {
        return this.ingredientMap;
    }
}
