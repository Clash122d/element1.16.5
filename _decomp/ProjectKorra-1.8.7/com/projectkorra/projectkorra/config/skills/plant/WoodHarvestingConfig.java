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
import com.projectkorra.projectkorra.plantbending.elementcraft.WoodHarvesting;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class WoodHarvestingConfig extends YmlConfig implements Reloadable, SkillConfig<WoodHarvesting>
{
    private static WoodHarvestingConfig instance;
    private double sourceRange;
    private Integer[] height;
    private Integer[] width;
    private Long[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private WoodHarvestingConfig() {
        this.sourceRange = 8.0;
        this.height = new Integer[] { 3, 4, 6, 8, 10 };
        this.width = new Integer[] { 1, 2, 3, 5, 6 };
        this.cooldown = new Long[] { 60000L, 40000L, 20000L, 20000L, 10000L };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0414\u0435\u0440\u0435\u0432\u043e\u0437\u0430\u0433\u043e\u0442\u043e\u0432\u043a\u0430</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u041c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u043e \u0441\u0440\u0443\u0431\u0438\u0442\u0435 \u0441\u0442\u0432\u043e\u043b</white>", "<white>\u0434\u0435\u0440\u0435\u0432\u0430 \u0440\u044f\u0434\u043e\u043c \u0441 \u0432\u0430\u043c\u0438 \u0438 \u043f\u043e\u043b\u0443\u0447\u0438\u0442\u0435 \u0434\u0440\u0435\u0432\u0435\u0441\u0438\u043d\u0443.</white>", "", "<aqua>\u231b <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0411\u043b\u0438\u0436\u043d\u044f\u044f", "<aqua>\u231a <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua>\u041c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u043e" }), 10054);
        this.modelDataIfNotLearned = 10055;
    }
    
    public static WoodHarvestingConfig getInstance() {
        if (WoodHarvestingConfig.instance == null) {
            load();
        }
        return WoodHarvestingConfig.instance;
    }
    
    private static void load() {
        WoodHarvestingConfig.instance = (WoodHarvestingConfig)ProjectKorra.getYmlConfigManager().load("config/elements/plant/wood-harvesting", (Class)WoodHarvestingConfig.class);
    }
    
    public int getHeight(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "height", this.height);
    }
    
    public int getWidth(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "width", this.width);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.C;
    }
    
    public Class<WoodHarvesting> getSkillClass() {
        return WoodHarvesting.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("height", this.getHeight(level)).add("width", this.getWidth(level)).add("cooldown", this.getCooldown(level) / 1000L);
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
