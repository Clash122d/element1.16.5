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
import com.projectkorra.projectkorra.waterbending.elementcraft.WaterProtection;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class WaterProtectionConfig extends YmlConfig implements Reloadable, SkillConfig<WaterProtection>
{
    private static WaterProtectionConfig instance;
    private Integer[] duration;
    private Integer[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public WaterProtectionConfig() {
        this.duration = new Integer[] { 5000, 5000, 10000, 15000, 20000 };
        this.cooldown = new Integer[] { 50000, 30000, 30000, 30000, 30000 };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0412\u043e\u0434\u043d\u0430\u044f \u0437\u0430\u0449\u0438\u0442\u0430</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u0421\u043e\u0437\u0434\u0430\u0439\u0442\u0435 \u043d\u0435\u043f\u0440\u043e\u0431\u0438\u0432\u0430\u0435\u043c\u044b\u0439</white>", "<white>\u0449\u0438\u0442, \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u044b\u0439 \u043f\u043e\u0433\u043b\u043e\u0442\u0438\u0442\u044c \u043b\u044e\u0431\u0443\u044e \u0430\u0442\u0430\u043a\u0443.</white>", "", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u231a <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><duration> \u0441\u0435\u043a" }), 10016);
        this.modelDataIfNotLearned = 10034;
    }
    
    public static WaterProtectionConfig getInstance() {
        if (WaterProtectionConfig.instance == null) {
            load();
        }
        return WaterProtectionConfig.instance;
    }
    
    private static void load() {
        WaterProtectionConfig.instance = (WaterProtectionConfig)ProjectKorra.getYmlConfigManager().load("config/elements/water/water-protection", (Class)WaterProtectionConfig.class);
    }
    
    public int getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.D;
    }
    
    public Class<WaterProtection> getSkillClass() {
        return WaterProtection.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("duration", this.getDuration(level) / 1000).add("cooldown", this.getCooldown(level) / 1000L);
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
