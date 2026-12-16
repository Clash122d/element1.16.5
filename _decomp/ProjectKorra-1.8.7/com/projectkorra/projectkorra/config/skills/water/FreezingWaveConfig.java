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
import com.projectkorra.projectkorra.waterbending.elementcraft.FreezingWave;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class FreezingWaveConfig extends YmlConfig implements Reloadable, SkillConfig<FreezingWave>
{
    private static FreezingWaveConfig instance;
    private int length;
    private int width;
    private Integer[] damage;
    private Integer[] slownessLevel;
    private Integer[] slownessDuration;
    private long cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private FreezingWaveConfig() {
        this.length = 9;
        this.width = 3;
        this.damage = new Integer[] { 3, 3, 4, 4, 4 };
        this.slownessLevel = new Integer[] { 2, 3, 3, 5, 5 };
        this.slownessDuration = new Integer[] { 40, 60, 60, 60, 80 };
        this.cooldown = 20000L;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0412\u043e\u043b\u043d\u0430 \u0437\u0430\u043c\u043e\u0440\u043e\u0437\u043a\u0438</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u041e\u0431\u0440\u0443\u0448\u0442\u0435 \u0432\u043e\u043b\u043d\u0443 \u043b\u044c\u0434\u0430</white>", "<white>\u043d\u0430 \u0432\u0440\u0430\u0433\u043e\u0432 \u0440\u044f\u0434\u043e\u043c \u0441 \u0432\u0430\u043c\u0438, \u043d\u0430\u043d\u0435\u0441\u044f \u0443\u0440\u043e\u043d \u0438</white>", "<white>\u043e\u0445\u043b\u0430\u0434\u0438\u0432 \u0437\u0430\u043c\u0435\u0434\u043b\u0438\u0442\u0435 \u0438\u0445.</white>", "", "<aqua>\u2620\ufe0f <white>\u0423\u0440\u043e\u043d <aqua><damage> \u0435\u0434.", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u25b6\ufe0f\u25b6\ufe0f <white>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c <aqua>\u0411\u044b\u0441\u0442\u0440\u0430\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua>\u041c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u043e", "<aqua>\u2622\ufe0f <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b \u0417\u0430\u043c\u0435\u0434\u043b\u0435\u043d\u0438\u0435 \u0443\u0440 <slownesslevel> <aqua><duration> \u0441\u0435\u043a." }), 10016);
        this.modelDataIfNotLearned = 10034;
    }
    
    public static FreezingWaveConfig getInstance() {
        if (FreezingWaveConfig.instance == null) {
            load();
        }
        return FreezingWaveConfig.instance;
    }
    
    private static void load() {
        FreezingWaveConfig.instance = (FreezingWaveConfig)ProjectKorra.getYmlConfigManager().load("config/elements/water/freezing-wave", (Class)FreezingWaveConfig.class);
    }
    
    public int getDamage(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "damage", this.damage);
    }
    
    public int getSlownessLevel(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "slowness-level", this.slownessLevel);
    }
    
    public int getSlownessDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "slowness-duration", this.slownessDuration);
    }
    
    public SkillType getSkillType() {
        return SkillType.F;
    }
    
    public Class<FreezingWave> getSkillClass() {
        return FreezingWave.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("damage", this.getDamage(level)).add("cooldown", this.getCooldown() / 1000L).add("duration", this.getSlownessDuration(level) / 20).add("slownesslevel", this.getSlownessLevel(level));
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    public boolean reload() {
        load();
        return true;
    }
    
    @Generated
    public int getLength() {
        return this.length;
    }
    
    @Generated
    public int getWidth() {
        return this.width;
    }
    
    @Generated
    public long getCooldown() {
        return this.cooldown;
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
