// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.air;

import lombok.Generated;
import ru.cwcode.tkach.locale.Placeholders;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.airbending.elementcraft.AirRunning;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class AirRunningConfig extends YmlConfig implements Reloadable, SkillConfig<AirRunning>
{
    private static AirRunningConfig instance;
    private Integer[] duration;
    private Integer[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public AirRunningConfig() {
        this.duration = new Integer[] { 4000, 4000, 6000, 8000, 10000 };
        this.cooldown = new Integer[] { 50000, 30000, 30000, 30000, 30000 };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0412\u043e\u0437\u0434\u0443\u0448\u043d\u044b\u0439 \u0421\u043a\u0443\u0442\u0435\u0440</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u041f\u043e\u0437\u0432\u043e\u043b\u044f\u0435\u0442 \u0432\u0430\u043c</white>", "<white>\u0431\u044b\u0441\u0442\u0440\u043e \u043f\u0435\u0440\u0435\u0434\u0432\u0438\u0433\u0430\u0442\u044c\u0441\u044f \u043f\u0430\u0440\u044f \u043d\u0430\u0434 \u043b\u044e\u0431\u043e\u0439</white>", "<white>\u043f\u043e\u0432\u0435\u0440\u0445\u043d\u043e\u0441\u0442\u044c\u044e.</white>", "", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><duration> \u0441\u0435\u043a." }), 10000);
        this.modelDataIfNotLearned = 10018;
    }
    
    public static AirRunningConfig getInstance() {
        if (AirRunningConfig.instance == null) {
            load();
        }
        return AirRunningConfig.instance;
    }
    
    private static void load() {
        AirRunningConfig.instance = (AirRunningConfig)ProjectKorra.getYmlConfigManager().load("config/elements/air/air-running", (Class)AirRunningConfig.class);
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
    
    public Class<AirRunning> getSkillClass() {
        return AirRunning.class;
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
