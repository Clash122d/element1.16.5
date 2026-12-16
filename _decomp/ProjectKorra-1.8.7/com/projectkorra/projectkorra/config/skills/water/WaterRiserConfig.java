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
import com.projectkorra.projectkorra.waterbending.elementcraft.WaterRiser;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class WaterRiserConfig extends YmlConfig implements Reloadable, SkillConfig<WaterRiser>
{
    private static WaterRiserConfig instance;
    private Integer[] duration;
    private Integer[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public WaterRiserConfig() {
        this.duration = new Integer[] { 4, 6, 8, 10, 10 };
        this.cooldown = new Integer[] { 40000, 40000, 40000, 40000, 30000 };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0412\u043e\u0434\u044f\u043d\u043e\u0439 \u0441\u0442\u043e\u044f\u043a</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u041e\u0441\u0435\u0434\u043b\u0430\u0439\u0442\u0435 \u0432\u043e\u0434\u0443,</white>", "<white>\u0447\u0442\u043e\u0431\u044b \u043f\u0435\u0440\u0435\u043c\u0435\u0449\u0430\u0442\u044c\u0441\u044f \u0432\u0432\u0435\u0440\u0445 \u0438 \u0432\u043d\u0438\u0437, \u0430 \u0442\u0430\u043a\u0436\u0435</white>", "<white>\u0432\u043f\u0435\u0440\u0435\u0434 \u043f\u043e \u043f\u043e\u0432\u0435\u0440\u0445\u043d\u043e\u0441\u0442\u0438 \u0438 \u0431\u044b\u0441\u0442\u0440\u043e \u043f\u043e \u0432\u043e\u0434\u0435.</white>", "<white>\u041d\u0435 \u0440\u0430\u0431\u043e\u0442\u0430\u0435\u0442 \u043d\u0430 \u043b\u0430\u0432\u0435 \u0438 \u0432 \u0430\u0434\u0443!</white>", "", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u041f\u043e\u0434 \u0441\u0435\u0431\u044f", "<aqua>\u25b6\u25b6 <white>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u231a <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><cooldown> \u0441\u0435\u043a." }), 10016);
        this.modelDataIfNotLearned = 10034;
    }
    
    public static WaterRiserConfig getInstance() {
        if (WaterRiserConfig.instance == null) {
            load();
        }
        return WaterRiserConfig.instance;
    }
    
    private static void load() {
        WaterRiserConfig.instance = (WaterRiserConfig)ProjectKorra.getYmlConfigManager().load("config/elements/water/water-riser", (Class)WaterRiserConfig.class);
    }
    
    public int getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.B;
    }
    
    public Class<WaterRiser> getSkillClass() {
        return WaterRiser.class;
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
