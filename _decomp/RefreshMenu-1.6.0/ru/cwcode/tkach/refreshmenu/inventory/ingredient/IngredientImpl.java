// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.tkach.refreshmenu.inventory.ingredient;

import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.cwutils.items.ItemBuilder;
import net.kyori.adventure.audience.Audience;
import ru.cwcode.tkach.refreshmenu.Utils;
import ru.cwcode.cwutils.items.ItemBuilderFactory;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import org.bukkit.Material;
import java.util.List;

public class IngredientImpl implements Ingredient
{
    String name;
    List<String> description;
    int amount;
    Material type;
    int customModelData;
    
    public IngredientImpl(final String name, final List<String> description, final int amount, final Material type, final int customModelData) {
        this.name = name;
        this.description = description;
        this.amount = amount;
        this.type = type;
        this.customModelData = customModelData;
    }
    
    public IngredientImpl() {
    }
    
    @Override
    public ItemStack getItem(final MenuContext context) {
        final ItemBuilder item = ItemBuilderFactory.of(this.type);
        if (this.name != null) {
            item.name(Utils.deserialize(this.name, context.view().getPlaceholders(), (Audience)context.player(), true));
        }
        if (this.description != null) {
            item.description((List)Utils.deserialize(this.description, context.view().getPlaceholders(), (Audience)context.player(), true));
        }
        if (this.amount != 0) {
            item.amount(this.amount);
        }
        if (this.customModelData != 0) {
            item.customModelData(this.customModelData);
        }
        return item.build();
    }
    
    @Override
    public ItemStack getItem(final Placeholders placeholders) {
        final ItemBuilder item = ItemBuilderFactory.of(this.type);
        if (this.name != null) {
            item.name(Utils.deserialize(this.name, placeholders, null, true));
        }
        if (this.description != null) {
            item.description((List)Utils.deserialize(this.description, placeholders, null, true));
        }
        if (this.amount != 0) {
            item.amount(this.amount);
        }
        if (this.customModelData != 0) {
            item.customModelData(this.customModelData);
        }
        return item.build();
    }
    
    public void setName(final String name) {
        this.name = name;
    }
    
    public void setDescription(final List<String> description) {
        this.description = description;
    }
    
    public void setAmount(final int amount) {
        this.amount = amount;
    }
    
    public void setType(final Material type) {
        this.type = type;
    }
    
    public void setCustomModelData(final int customModelData) {
        this.customModelData = customModelData;
    }
    
    public String getName() {
        return this.name;
    }
    
    public List<String> getDescription() {
        return this.description;
    }
    
    public int getAmount() {
        return this.amount;
    }
    
    public Material getType() {
        return this.type;
    }
    
    public int getCustomModelData() {
        return this.customModelData;
    }
}
