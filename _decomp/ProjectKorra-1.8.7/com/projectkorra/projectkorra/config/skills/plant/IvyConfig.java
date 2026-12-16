// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.plant;

import lombok.Generated;
import ru.cwcode.tkach.locale.Placeholders;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.plantbending.elementcraft.Ivy;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class IvyConfig extends YmlConfig implements Reloadable, SkillConfig<Ivy>
{
    private static IvyConfig instance;
    private double sourceRange;
    private Integer[] range;
    private Long[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private IvyConfig() {
        this.sourceRange = 8.0;
        this.range = new Integer[] { 6, 8, 10, 12, 14 };
        this.cooldown = new Long[] { 60000L, 40000L, 20000L, 10000L, 5000L };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041f\u043b\u044e\u0449</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u0439\u0442\u0435 \u0441\u0432\u043e\u0439\u0441\u0442\u0432\u0430 \u043f\u043b\u044e\u0449\u0430</white>", "<white>\u0447\u0442\u043e\u0431\u044b \u0437\u0430\u0446\u0435\u043f\u0438\u0442\u044c\u0441\u044f \u0437\u0430 \u0441\u0442\u0435\u043d\u0443 \u0438\u043b\u0438 \u043f\u043e\u0442\u043e\u043b\u043e\u043a \u0438</white>", "<white>\u0437\u0430\u0432\u0438\u0441\u043d\u0443\u0442\u044c. \u041f\u043e\u0434\u0445\u043e\u0434\u0438\u0442 \u0434\u043b\u044f \u0441\u0431\u043e\u0440\u0430 \u0440\u0435\u0441\u0443\u0440\u0441\u043e\u0432 \u0438</white>", "<white>\u0447\u0442\u043e\u0431\u044b \u0432\u044b\u0431\u0440\u0430\u0442\u044c\u0441\u044f \u0438\u0437 \u043f\u0440\u043e\u043f\u0430\u0441\u0442\u0438 \u043d\u0430\u0432\u0435\u0440\u0445.</white>", "", "<aqua>\u231b <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u231a <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua>\u041f\u043e\u0441\u0442\u043e\u044f\u043d\u043d\u043e" }), 10058);
        this.modelDataIfNotLearned = 10059;
    }
    
    public static IvyConfig getInstance() {
        if (IvyConfig.instance == null) {
            load();
        }
        return IvyConfig.instance;
    }
    
    private static void load() {
        IvyConfig.instance = (IvyConfig)ProjectKorra.getYmlConfigManager().load("config/elements/plant/ivy", (Class)IvyConfig.class);
    }
    
    public int getRange(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "range", this.range);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.E;
    }
    
    public Class<Ivy> getSkillClass() {
        return Ivy.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("range", this.getRange(level)).add("cooldown", this.getCooldown(level) / 1000L);
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    public boolean reload() {
        load();
        return true;
    }
    
    @Generated
    public double getSourceRange() {
        return this.sourceRange;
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
