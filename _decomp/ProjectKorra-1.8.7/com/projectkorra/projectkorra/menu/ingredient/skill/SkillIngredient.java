// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.menu.ingredient.skill;

import com.projectkorra.projectkorra.ability.CoreAbility;
import ru.elementcraft.commons.__libraries__.com.google.common.base.Supplier;
import com.projectkorra.projectkorra.event.SkillItemTakeEvent;
import com.projectkorra.projectkorra.ability.PassiveAbility;
import com.projectkorra.projectkorra.ProjectKorra;
import org.bukkit.event.inventory.InventoryClickEvent;
import ru.cwcode.tkach.locale.Placeholders;
import org.bukkit.inventory.ItemStack;
import ru.cwcode.tkach.refreshmenu.MenuContext;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.refreshmenu.inventory.ingredient.Ingredient;

record SkillIngredient(SkillConfig<?> skillConfig) implements Ingredient {
    public ItemStack getItem(final MenuContext context) {
        Placeholders placeholders = context.view().getPlaceholders();
        placeholders = this.skillConfig.getPlaceholders(context.player()).merge(placeholders);
        return this.skillConfig().getItem(context.player(), placeholders);
    }
    
    public void onClick(final MenuContext context, final InventoryClickEvent event) {
        ProjectKorra.getSkillUpgradeService().ifHasLevel(context.player(), this.skillConfig().getSkillClass(), 1, () -> {
            final boolean isPassiveSkill = PassiveAbility.class.isAssignableFrom(this.skillConfig().getSkillClass());
            if (!isPassiveSkill) {
                final Supplier supplier = () -> new SkillItemTakeEvent(context.player(), this.skillConfig(), CoreAbility.getAbilityCasted(this.skillConfig().getSkillClass()), this.getItem(context));
                switch (event.getClick()) {
                    case LEFT: {
                        final SkillItemTakeEvent skillItemTakeEvent = (SkillItemTakeEvent)supplier.get();
                        skillItemTakeEvent.callEvent();
                        if (skillItemTakeEvent.isCancelled()) {
                            return;
                        }
                        else {
                            context.player().setItemOnCursor(skillItemTakeEvent.getItemStack());
                            break;
                        }
                        break;
                    }
                    case NUMBER_KEY: {
                        final ItemStack item = context.player().getInventory().getItem(event.getHotbarButton());
                        if (item != null) {
                            return;
                        }
                        else {
                            final SkillItemTakeEvent skillItemTakeEvent2 = (SkillItemTakeEvent)supplier.get();
                            skillItemTakeEvent2.callEvent();
                            if (skillItemTakeEvent2.isCancelled()) {
                                return;
                            }
                            else {
                                context.player().getInventory().setItem(event.getHotbarButton(), skillItemTakeEvent2.getItemStack());
                                break;
                            }
                        }
                        break;
                    }
                }
            }
        });
    }
}
