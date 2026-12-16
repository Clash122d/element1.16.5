// 
// Decompiled by Procyon v0.6.0
// 

package ru.cwcode.soul_krt.elementcraft.elementdonationexchange.menu.ingredient.button;

import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

public interface MenuButton extends Ingredient
{
    char getMenuChar();
    
    Ingredient getMenuItem();
}
