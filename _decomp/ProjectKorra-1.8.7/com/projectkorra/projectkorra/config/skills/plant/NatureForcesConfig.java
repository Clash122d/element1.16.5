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
import com.projectkorra.projectkorra.plantbending.elementcraft.NatureForces;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class NatureForcesConfig extends YmlConfig implements Reloadable, SkillConfig<NatureForces>
{
    private static NatureForcesConfig instance;
    private double sourceRange;
    private Integer[] radius;
    private Long[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private NatureForcesConfig() {
        this.sourceRange = 8.0;
        this.radius = new Integer[] { 3, 3, 3, 5, 7 };
        this.cooldown = new Long[] { 80000L, 60000L, 40000L, 20000L, 10000L };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0421\u0438\u043b\u0430 \u043f\u0440\u0438\u0440\u043e\u0434\u044b</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u041f\u043e\u0437\u0432\u043e\u043b\u044f\u0435\u0442 \u0432\u0430\u043c \u043c\u043e\u043c\u0435\u043d\u0442\u0430\u043b\u044c\u043d\u043e</white>", "<white>\u0432\u044b\u0440\u0430\u0441\u0442\u0438\u0442\u044c \u043f\u043e\u0441\u0435\u0432\u044b \u0438 \u0440\u0430\u0441\u0442\u0435\u043d\u0438\u044f \u0440\u044f\u0434\u043e\u043c \u0441 \u0432\u0430\u043c\u0438.</white>", "", "<aqua>\u231b <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0411\u043b\u0438\u0436\u043d\u044f\u044f" }), 10052);
        this.modelDataIfNotLearned = 10053;
    }
    
    public static NatureForcesConfig getInstance() {
        if (NatureForcesConfig.instance == null) {
            load();
        }
        return NatureForcesConfig.instance;
    }
    
    private static void load() {
        NatureForcesConfig.instance = (NatureForcesConfig)ProjectKorra.getYmlConfigManager().load("config/elements/plant/nature-forces", (Class)NatureForcesConfig.class);
    }
    
    public int getRadius(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "radius", this.radius);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.B;
    }
    
    public Class<NatureForces> getSkillClass() {
        return NatureForces.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("radius", this.getRadius(level)).add("cooldown", this.getCooldown(level) / 1000L);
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
