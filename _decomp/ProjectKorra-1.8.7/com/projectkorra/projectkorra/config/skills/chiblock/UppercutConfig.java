// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.chiblock;

import lombok.Generated;
import ru.cwcode.tkach.locale.Placeholders;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.chiblocking.elementcraft.Uppercut;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class UppercutConfig extends YmlConfig implements Reloadable, SkillConfig<Uppercut>
{
    private static UppercutConfig instance;
    private Double[] damage;
    private Double[] knockupHeight;
    private Integer[] slownessDuration;
    private Integer[] slownessLevel;
    private Double[] range;
    private Long[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private UppercutConfig() {
        this.damage = new Double[] { 8.0, 8.0, 8.0, 8.0, 8.0 };
        this.knockupHeight = new Double[] { 4.0, 4.0, 4.0, 4.0, 4.0 };
        this.slownessDuration = new Integer[] { 2, 2, 2, 2, 2 };
        this.slownessLevel = new Integer[] { 6, 6, 6, 6, 6 };
        this.range = new Double[] { 3.0, 3.0, 3.0, 3.0, 3.0 };
        this.cooldown = new Long[] { 30000L, 30000L, 30000L, 30000L, 30000L };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0410\u043f\u043f\u0435\u0440\u043a\u043e\u0442</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u041d\u0430\u043d\u0435\u0441\u0438\u0442\u0435 \u0432\u0440\u0430\u0433\u0443 \u0441\u0438\u043b\u044c\u043d\u044b\u0439</white>", "<white>\u0443\u0434\u0430\u0440 \u0432 \u0431\u043b\u0438\u0436\u043d\u0435\u043c \u0431\u043e\u044e, \u043a\u043e\u0442\u043e\u0440\u044b\u0439 \u043f\u043e\u0434\u0431\u0440\u043e\u0441\u0438\u0442</white>", "<white>\u0435\u0433\u043e \u0438 \u0432\u0440\u0435\u043c\u0435\u043d\u043d\u043e \u0437\u0430\u043c\u0435\u0434\u043b\u0438\u0442.</white>", "", "<aqua>\u2620\ufe0f <white>\u0423\u0440\u043e\u043d <aqua><damage> \u0435\u0434.", "<aqua>\u231b <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0411\u043b\u0438\u0436\u043d\u044f\u044f", "<aqua>\u2622 <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b \u0417\u0430\u043c\u0435\u0434\u043b\u0435\u043d\u0438\u0435 <aqua><slowness_duration> \u0441\u0435\u043a." }), 10074);
        this.modelDataIfNotLearned = 10075;
    }
    
    public static UppercutConfig getInstance() {
        if (UppercutConfig.instance == null) {
            load();
        }
        return UppercutConfig.instance;
    }
    
    private static void load() {
        UppercutConfig.instance = (UppercutConfig)ProjectKorra.getYmlConfigManager().load("config/elements/chiblock/uppercut", (Class)UppercutConfig.class);
    }
    
    public double getDamage(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "damage", this.damage);
    }
    
    public double getKnockupHeight(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "knockupHeight", this.knockupHeight);
    }
    
    public int getSlownessDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "slownessDuration", this.slownessDuration);
    }
    
    public int getSlownessLevel(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "slownessLevel", this.slownessLevel);
    }
    
    public double getRange(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "range", this.range);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.C;
    }
    
    public Class<Uppercut> getSkillClass() {
        return Uppercut.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("damage", (int)this.getDamage(level)).add("knockup_height", (int)this.getKnockupHeight(level)).add("slowness_duration", this.getSlownessDuration(level)).add("slowness_level", this.getSlownessLevel(level)).add("range", this.getRange(level)).add("cooldown", this.getCooldown(level) / 1000L);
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
