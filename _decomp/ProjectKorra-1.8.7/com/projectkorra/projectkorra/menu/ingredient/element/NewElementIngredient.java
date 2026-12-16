// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.menu.ingredient.element;

import ru.cwcode.tkach.refreshmenu.inventory.Menu;
import com.projectkorra.projectkorra.menu.SkillsMenu;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonCreator;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;

public class NewElementIngredient extends ElementIngredient
{
    @JsonCreator
    public NewElementIngredient(@JsonProperty("name") final String name, @JsonProperty("check-element") final boolean checkElement, @JsonProperty("permission") final String permission, @JsonProperty("item") final ItemData item, @JsonProperty("item-if-has-not-element") final ItemData itemIfHasNotElement, @JsonProperty("menu-char") final Character menuChar) {
        super(name, checkElement, permission, item, itemIfHasNotElement, menuChar);
    }
    
    @Override
    public void onClick(final MenuContext context, final Player player) {
        final String elementName = this.getName();
        ProjectKorra.getMenuManager().open((Menu)new SkillsMenu(player, elementName), player);
    }
}
