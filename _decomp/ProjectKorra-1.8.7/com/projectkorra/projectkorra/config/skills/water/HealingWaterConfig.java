// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.water;

import lombok.Generated;
import ru.cwcode.tkach.locale.Placeholders;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.waterbending.elementcraft.HealingWater;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class HealingWaterConfig extends YmlConfig implements Reloadable, SkillConfig<HealingWater>
{
    private static HealingWaterConfig instance;
    private Integer[] healAmount;
    private Integer[] duration;
    private Boolean[] selfHeal;
    private Integer[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public HealingWaterConfig() {
        this.healAmount = new Integer[] { 10, 10, 15, 20, 20 };
        this.duration = new Integer[] { 25000, 20000, 20000, 20000, 10000 };
        this.selfHeal = new Boolean[] { false, false, false, false, true };
        this.cooldown = new Integer[] { 60000, 40000, 40000, 40000, 40000 };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041b\u0435\u0447\u0430\u0449\u0438\u0435 \u0432\u043e\u0434\u044b</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u041b\u0435\u0447\u0438\u0442\u0435 \u0441\u043e\u044e\u0437\u043d\u0438\u043a\u0430 \u0440\u044f\u0434\u043e\u043c</white>", "<white>\u0441 \u0432\u0430\u043c\u0438 \u0446\u0435\u043b\u0435\u0431\u043d\u044b\u043c\u0438 \u0432\u043e\u0434\u0430\u043c\u0438, \u0430 \u043d\u0430 5 \u0443\u0440\u043e\u0432\u043d\u0435</white>", "<white>\u043b\u0435\u0447\u0438\u0442\u0435 \u0442\u0430\u043a \u0436\u0435 \u0438 \u0441\u0435\u0431\u044f.</white>", "", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><duration> \u0441\u0435\u043a.", "<aqua>\u2622\ufe0f <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b \u041b\u0435\u0447\u0435\u043d\u0438\u0435 <aqua><healAmount>\u0445\u043f" }), 10016);
        this.modelDataIfNotLearned = 10034;
    }
    
    public static HealingWaterConfig getInstance() {
        if (HealingWaterConfig.instance == null) {
            load();
        }
        return HealingWaterConfig.instance;
    }
    
    private static void load() {
        HealingWaterConfig.instance = (HealingWaterConfig)ProjectKorra.getYmlConfigManager().load("config/elements/water/healing-water", (Class)HealingWaterConfig.class);
    }
    
    public int getHealAmount(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "heal-amount", this.healAmount);
    }
    
    public int getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public boolean isSelfHeal(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "self-heal", this.selfHeal);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.H;
    }
    
    public Class<HealingWater> getSkillClass() {
        return HealingWater.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("healAmount", this.getHealAmount(level)).add("duration", this.getDuration(level) / 1000).add("cooldown", this.getCooldown(level) / 1000L);
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    public boolean reload() {
        load();
        return true;
    }
    
    @Generated
    public ItemData getItemData() {
        return this.itemData;
    }
    
    @Generated
    public int getModelDataIfNotLearned() {
        return this.modelDataIfNotLearned;
    }
}
