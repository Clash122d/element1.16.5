// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.menu.ingredient.element;

import org.bukkit.command.CommandSender;
import org.bukkit.Bukkit;
import com.projectkorra.projectkorra.config.menu.ElementsMenuConfig;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonCreator;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;

public class OldElementIngredient extends ElementIngredient
{
    @JsonCreator
    public OldElementIngredient(@JsonProperty("name") final String name, @JsonProperty("check-element") final boolean checkElement, @JsonProperty("permission") final String permission, @JsonProperty("item") final ItemData item, @JsonProperty("item-if-has-not-element") final ItemData itemIfHasNotElement, @JsonProperty("menu-char") final Character menuChar) {
        super(name, checkElement, permission, item, itemIfHasNotElement, menuChar);
    }
    
    @Override
    public void onClick(final MenuContext context, final Player player) {
        final String command = ElementsMenuConfig.getInstance().getCommandPattern(player, this.getName());
        Bukkit.dispatchCommand((CommandSender)player, command);
    }
}
