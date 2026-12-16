// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.menu.view;

import org.bukkit.event.inventory.InventoryDragEvent;
import ru.cwcode.cwutils.event.DragType;
import org.bukkit.event.inventory.InventoryClickEvent;
import com.projectkorra.projectkorra.upgrade.skill.SkillUpgradeService;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.refreshmenu.inventory.shape.InventoryShape;
import com.projectkorra.projectkorra.data.skill.upgrade.UpgradeMode;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.config.menu.SkillsMenuConfig;
import com.projectkorra.projectkorra.menu.ingredient.skill.UpgradeIngredient;
import com.projectkorra.projectkorra.menu.ingredient.skill.SkillIngredient;
import java.util.Map;
import org.bukkit.entity.Player;
import org.bukkit.event.inventory.InventoryAction;
import java.util.Set;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;

public class SkillsView extends View
{
    private static final Set<InventoryAction> AVAILABLE_ACTIONS;
    
    public SkillsView(final Player player, final Map<Character, SkillIngredient> skills, final Map<Character, UpgradeIngredient> upgrades) {
        final InventoryShape menuShape = SkillsMenuConfig.getInstance().getMenuShape();
        menuShape.getIngredientMap().putAll(skills);
        menuShape.getIngredientMap().putAll(upgrades);
        this.setShape(menuShape);
        final SkillConfig<?> skillConfig = skills.get(SkillType.A.getSkillChar()).skillConfig();
        final SkillUpgradeService upgradeService = ProjectKorra.getSkillUpgradeService();
        final int level = upgradeService.getLevel(player, skillConfig.getSkillClass());
        if (level == 0) {
            upgradeService.tryUpgrade(UpgradeMode.LEVELS, player, skillConfig.getSkillClass());
        }
    }
    
    public void onOwnInventoryClick(final InventoryClickEvent event) {
        super.onOwnInventoryClick(event);
        if (!SkillsView.AVAILABLE_ACTIONS.contains(event.getAction())) {
            return;
        }
        event.setCancelled(false);
    }
    
    public void onOutsideClick(final InventoryClickEvent event) {
        super.onOutsideClick(event);
        event.setCancelled(false);
    }
    
    public void onDrag(final DragType dragType, final InventoryDragEvent event) {
        super.onDrag(dragType, event);
        if (dragType != DragType.OWN_INVENTORY) {
            return;
        }
        event.setCancelled(false);
    }
    
    static {
        AVAILABLE_ACTIONS = Set.of(new InventoryAction[] { InventoryAction.PICKUP_ONE, InventoryAction.PICKUP_SOME, InventoryAction.PICKUP_ALL, InventoryAction.PICKUP_HALF, InventoryAction.PLACE_ONE, InventoryAction.PLACE_SOME, InventoryAction.PLACE_ALL, InventoryAction.SWAP_WITH_CURSOR, InventoryAction.DROP_ONE_SLOT, InventoryAction.DROP_ALL_SLOT, InventoryAction.DROP_ONE_CURSOR, InventoryAction.DROP_ALL_CURSOR });
    }
}
