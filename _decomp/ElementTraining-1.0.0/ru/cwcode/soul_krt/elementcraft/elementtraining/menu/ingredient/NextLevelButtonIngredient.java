// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementtraining.menu.ingredient;

import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.ArtIngredient;

record NextLevelButtonIngredient(@JsonProperty("menu-char") Character menuChar, @JsonProperty("max-draws") byte maxDraws, ItemData item) implements ArtIngredient {
    public char getChar() {
        return this.menuChar();
    }
    
    public byte getMaxDraws() {
        return this.maxDraws();
    }
    
    public ItemStack getItem(final Placeholders placeholders) {
        return this.item.getItemBuilder(placeholders).build();
    }
    
    @JsonProperty("menu-char")
    public Character menuChar() {
        return this.menuChar;
    }
    
    @JsonProperty("max-draws")
    public byte maxDraws() {
        return this.maxDraws;
    }
}
