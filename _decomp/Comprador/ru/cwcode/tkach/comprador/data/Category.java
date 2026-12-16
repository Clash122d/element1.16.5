// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.comprador.data;

import lombok.Generated;
import java.util.Map;
import ru.cwcode.tkach.comprador.compatibility.ProductDeserializer;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import org.bukkit.Material;
import java.util.LinkedHashMap;
import ru.cwcode.tkach.config.repository.RepositoryEntry;

public class Category implements RepositoryEntry<String>
{
    String key;
    String shape;
    DisplayItemMaterial display;
    @JsonDeserialize(using = ProductDeserializer.class)
    LinkedHashMap<Material, Product> items;
    LinkedHashMap<Integer, CategoryLevel> levels;
    
    public Category() {
        this.key = "example";
        this.shape = "default";
        this.display = new DisplayItemMaterial();
        this.items = new LinkedHashMap<Material, Product>((Map<? extends Material, ? extends Product>)Map.of(Material.STONE, new Product(1.0, 1)));
        this.levels = new LinkedHashMap<Integer, CategoryLevel>() {
            {
                this.put(1, new CategoryLevel());
                this.put(2, new CategoryLevel());
                this.put(3, new CategoryLevel());
                this.put(4, new CategoryLevel());
                this.put(5, new CategoryLevel());
            }
        };
    }
    
    public String getKey() {
        return this.key;
    }
    
    @Generated
    public String getShape() {
        return this.shape;
    }
    
    @Generated
    public DisplayItemMaterial getDisplay() {
        return this.display;
    }
    
    @Generated
    public LinkedHashMap<Material, Product> getItems() {
        return this.items;
    }
    
    @Generated
    public LinkedHashMap<Integer, CategoryLevel> getLevels() {
        return this.levels;
    }
}
