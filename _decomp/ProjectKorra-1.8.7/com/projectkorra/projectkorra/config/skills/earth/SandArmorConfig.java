// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.earth;

import lombok.Generated;
import ru.cwcode.tkach.locale.Placeholders;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.earthbending.elementcraft.SandArmor;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class SandArmorConfig extends YmlConfig implements Reloadable, SkillConfig<SandArmor>
{
    private static SandArmorConfig instance;
    private Integer[] defenseBonus;
    private Integer[] duration;
    private int cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public SandArmorConfig() {
        this.defenseBonus = new Integer[] { 2, 4, 6, 8, 8 };
        this.duration = new Integer[] { 15000, 15000, 15000, 15000, 30000 };
        this.cooldown = 90000;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041f\u0435\u0441\u0447\u0430\u043d\u0430\u044f \u0411\u0440\u043e\u043d\u044f</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u0421\u043e\u0437\u0434\u0430\u0439\u0442\u0435 \u0441\u0435\u0431\u0435 \u0431\u0440\u043e\u043d\u044e</white>", "<white>\u0438\u0437 \u0437\u0435\u043c\u043b\u0438, \u043a\u043e\u0442\u043e\u0440\u0430\u044f \u0432\u0440\u0435\u043c\u0435\u043d\u043d\u043e \u0434\u043e\u0431\u0430\u0432\u0438\u0442\u0441\u044f</white>", "<white>\u043a \u043b\u044e\u0431\u043e\u0439 \u0432\u0430\u0448\u0435\u0439 \u0442\u0435\u043a\u0443\u0449\u0435\u0439 \u0437\u0430\u0449\u0438\u0442\u0435.</white>", "<white>\u0412 \u044d\u0442\u043e \u0432\u0440\u0435\u043c\u044f \u0432\u044b \u0431\u0443\u0434\u0435\u0442\u0435 \u0434\u0432\u0438\u0433\u0430\u0442\u044c\u0441\u044f \u043c\u0435\u0434\u043b\u0435\u043d\u043d\u0435\u0435</white>", "", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><duration> \u0441\u0435\u043a.", "<aqua>\u2622\ufe0f <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b \u0417\u0430\u0449\u0438\u0442\u0430 <aqua>+<defenseBonus>\u0435\u0434." }), 10005);
        this.modelDataIfNotLearned = 10023;
    }
    
    public static SandArmorConfig getInstance() {
        if (SandArmorConfig.instance == null) {
            load();
        }
        return SandArmorConfig.instance;
    }
    
    private static void load() {
        SandArmorConfig.instance = (SandArmorConfig)ProjectKorra.getYmlConfigManager().load("config/elements/earth/sand-armor", (Class)SandArmorConfig.class);
    }
    
    public int getDefenseBonus(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "defense-bonus", this.defenseBonus);
    }
    
    public int getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public SkillType getSkillType() {
        return SkillType.H;
    }
    
    public Class<SandArmor> getSkillClass() {
        return SandArmor.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("defenseBonus", this.getDefenseBonus(level)).add("duration", this.getDuration(level) / 1000).add("cooldown", this.getCooldown() / 1000L);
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
