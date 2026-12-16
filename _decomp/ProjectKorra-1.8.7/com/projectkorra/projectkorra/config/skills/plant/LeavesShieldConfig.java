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
import com.projectkorra.projectkorra.plantbending.elementcraft.LeavesShield;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class LeavesShieldConfig extends YmlConfig implements Reloadable, SkillConfig<LeavesShield>
{
    private static LeavesShieldConfig instance;
    private double sourceRange;
    private int domeRadius;
    private Long[] duration;
    private Long[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private LeavesShieldConfig() {
        this.sourceRange = 8.0;
        this.domeRadius = 3;
        this.duration = new Long[] { 3000L, 4000L, 6000L, 8000L, 10000L };
        this.cooldown = new Long[] { 70000L, 60000L, 50000L, 40000L, 30000L };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041a\u0443\u043f\u043e\u043b \u043b\u0438\u0441\u0442\u044c\u0435\u0432</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u0421\u043e\u0437\u0434\u0430\u0439\u0442\u0435 \u0432\u043e\u043a\u0440\u0443\u0433 \u0441\u0435\u0431\u044f</white>", "<white>\u043a\u0443\u043f\u043e\u043b \u0438\u0437 \u043b\u0438\u0441\u0442\u044c\u0435\u0432, \u043a\u043e\u0442\u043e\u0440\u044b\u0439 \u0437\u0430\u0449\u0438\u0442\u0438\u0442 \u0432\u0430\u0441</white>", "<white>\u043e\u0442 \u0432\u0440\u0430\u0436\u0435\u0441\u043a\u0438\u0445 \u0430\u0442\u0430\u043a.</white>", "", "<aqua>\u231b <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0412\u043e\u043a\u0440\u0443\u0433 \u0441\u0435\u0431\u044f", "<aqua>\u231a <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><duration> \u0441\u0435\u043a." }), 10062);
        this.modelDataIfNotLearned = 10063;
    }
    
    public static LeavesShieldConfig getInstance() {
        if (LeavesShieldConfig.instance == null) {
            load();
        }
        return LeavesShieldConfig.instance;
    }
    
    private static void load() {
        LeavesShieldConfig.instance = (LeavesShieldConfig)ProjectKorra.getYmlConfigManager().load("config/elements/plant/leaves-shield", (Class)LeavesShieldConfig.class);
    }
    
    public long getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.G;
    }
    
    public Class<LeavesShield> getSkillClass() {
        return LeavesShield.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("duration", this.getDuration(level) / 1000L).add("cooldown", this.getCooldown(level) / 1000L);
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
    public int getDomeRadius() {
        return this.domeRadius;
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
