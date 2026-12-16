// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.menu;

import com.projectkorra.projectkorra.config.skills.SkillConfig;
import java.util.List;
import ru.cwcode.tkach.refreshmenu.inventory.view.View;
import com.projectkorra.projectkorra.menu.view.SkillsView;
import com.projectkorra.projectkorra.menu.ingredient.skill.UpgradeIngredient;
import java.util.stream.Collectors;
import com.projectkorra.projectkorra.menu.ingredient.skill.SkillIngredient;
import java.util.Map;
import java.util.function.Predicate;
import java.util.Objects;
import java.util.function.Function;
import com.projectkorra.projectkorra.ability.CoreAbility;
import org.bukkit.entity.Player;
import ru.cwcode.tkach.refreshmenu.inventory.Menu;

public class SkillsMenu extends Menu
{
    public SkillsMenu(final Player player, final String elementName) {
        final List<? extends SkillConfig<?>> configs = (List<? extends SkillConfig<?>>)CoreAbility.getAbilities().stream().filter(ability -> ability.getElement().getName().equalsIgnoreCase(elementName)).map((Function<? super Object, ?>)CoreAbility::getSkillConfig).filter(Objects::nonNull).toList();
        final Map<Character, SkillIngredient> skills = configs.stream().collect(Collectors.toMap(skillConfig -> Character.valueOf(skillConfig.getSkillType().getSkillChar()), (Function<? super Object, ? extends SkillIngredient>)SkillIngredient::new));
        final Map<Character, UpgradeIngredient> upgrades = configs.stream().collect(Collectors.toMap(skillConfig -> Character.valueOf(skillConfig.getSkillType().getUpgradeChar()), (Function<? super Object, ? extends UpgradeIngredient>)UpgradeIngredient::new));
        this.setView("default", (View)new SkillsView(player, skills, upgrades));
    }
}
