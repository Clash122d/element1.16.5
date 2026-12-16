// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills;

import ru.elementcraft.commons.__libraries__.nbtapi.iface.ReadWriteItemNBT;
import ru.cwcode.cwutils.items.ItemBuilder;
import ru.elementcraft.commons.__libraries__.nbtapi.NBT;
import org.bukkit.inventory.ItemStack;
import org.bukkit.entity.Player;
import com.projectkorra.projectkorra.ProjectKorra;
import com.projectkorra.projectkorra.data.skill.upgrade.LevelData;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.tkach.locale.Placeholders;
import ru.cwcode.tkach.locale.MessageArr;
import java.util.Optional;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.data.skill.upgrade.Upgradeable;
import com.projectkorra.projectkorra.ability.CoreAbility;

public interface SkillConfig<T extends CoreAbility & Upgradeable>
{
    SkillType getSkillType();
    
    Class<T> getSkillClass();
    
    ItemData getItemData();
    
    int getModelDataIfNotLearned();
    
    default Optional<MessageArr> getUpgradeItemDescription(final int level) {
        return Optional.empty();
    }
    
    default Placeholders getPlaceholders(final int level) {
        final Placeholders placeholders = Placeholder.add("level", (level == 0) ? "\u043d\u0435 \u0438\u0437\u0443\u0447\u0435\u043d\u043e" : String.valueOf(level));
        for (int i = 1; i <= ProjectKorra.getSkillUpgradeService().getLevelData(this.getSkillClass()).orElseThrow().maxLevel(); ++i) {
            placeholders.add("level" + i, (level >= i) ? "<white>" : "<gray>");
        }
        return placeholders;
    }
    
    default Placeholders getPlaceholders(final Player player) {
        final int level = ProjectKorra.getSkillUpgradeService().getLevel(player, this.getSkillClass());
        return this.getPlaceholders(level);
    }
    
    default ItemStack getItem(final Player player, final Placeholders placeholders) {
        final ItemBuilder itemBuilder = this.getItemData().getItemBuilder(placeholders);
        final boolean isLearned = ProjectKorra.getSkillUpgradeService().isLearned(player, this.getSkillClass());
        if (!isLearned) {
            itemBuilder.customModelData(this.getModelDataIfNotLearned());
        }
        final ItemStack item = itemBuilder.build();
        NBT.modify(item, nbt -> nbt.setString("korra_ability", CoreAbility.getAbilityCasted(this.getSkillClass()).getName()));
        return item;
    }
    
    default ItemStack getItem(final Player player) {
        return this.getItem(player, this.getPlaceholders(player));
    }
}
