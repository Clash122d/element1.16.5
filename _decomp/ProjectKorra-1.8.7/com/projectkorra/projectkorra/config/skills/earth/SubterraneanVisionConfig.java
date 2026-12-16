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
import com.projectkorra.projectkorra.earthbending.elementcraft.SubterraneanVision;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class SubterraneanVisionConfig extends YmlConfig implements Reloadable, SkillConfig<SubterraneanVision>
{
    private static SubterraneanVisionConfig instance;
    private Integer[] range;
    private Integer[] duration;
    private Integer[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public SubterraneanVisionConfig() {
        this.range = new Integer[] { 9, 30, 30, 30, 30 };
        this.duration = new Integer[] { 3000, 4000, 5000, 5000, 5000 };
        this.cooldown = new Integer[] { 30000, 30000, 30000, 20000, 10000 };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041f\u043e\u0434\u0437\u0435\u043c\u043d\u043e\u0435 \u0437\u0440\u0435\u043d\u0438\u0435</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u0410\u043a\u0442\u0438\u0432\u0438\u0440\u0443\u0439\u0442\u0435 \u0441\u043f\u0435\u0446\u0438\u0430\u043b\u044c\u043d\u043e\u0435</white>", "<white>\u0437\u0440\u0435\u043d\u0438\u0435, \u0447\u0442\u043e\u0431\u044b \u0432\u0438\u0434\u0435\u0442\u044c \u043d\u0435\u0432\u0438\u0434\u0438\u043c\u044b\u0445 \u0432\u0440\u0430\u0433\u043e\u0432</white>", "<white>\u0438 \u0432\u0440\u0430\u0433\u043e\u0432 \u0437\u0430 \u043f\u0440\u0435\u043f\u044f\u0442\u0441\u0442\u0432\u0438\u0435\u043c.</white>", "", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0414\u0430\u043b\u044c\u043d\u044f\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><duration> \u0441\u0435\u043a." }), 10005);
        this.modelDataIfNotLearned = 10023;
    }
    
    public static SubterraneanVisionConfig getInstance() {
        if (SubterraneanVisionConfig.instance == null) {
            load();
        }
        return SubterraneanVisionConfig.instance;
    }
    
    private static void load() {
        SubterraneanVisionConfig.instance = (SubterraneanVisionConfig)ProjectKorra.getYmlConfigManager().load("config/elements/earth/subterranean-vision", (Class)SubterraneanVisionConfig.class);
    }
    
    public int getRange(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "range", this.range);
    }
    
    public int getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.F;
    }
    
    public Class<SubterraneanVision> getSkillClass() {
        return SubterraneanVision.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("range", this.getRange(level)).add("duration", this.getDuration(level) / 1000).add("cooldown", this.getCooldown(level) / 1000L);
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
