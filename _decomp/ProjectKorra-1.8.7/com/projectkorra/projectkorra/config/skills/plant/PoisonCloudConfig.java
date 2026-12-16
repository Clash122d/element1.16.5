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
import com.projectkorra.projectkorra.plantbending.elementcraft.PoisonCloud;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class PoisonCloudConfig extends YmlConfig implements Reloadable, SkillConfig<PoisonCloud>
{
    private static PoisonCloudConfig instance;
    private double sourceRange;
    private Integer[] radius;
    private Long[] duration;
    private Long[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private PoisonCloudConfig() {
        this.sourceRange = 8.0;
        this.radius = new Integer[] { 5, 7, 7, 7, 7 };
        this.duration = new Long[] { 5000L, 5000L, 10000L, 15000L, 20000L };
        this.cooldown = new Long[] { 60000L, 50000L, 40000L, 30000L, 30000L };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u042f\u0434\u043e\u0432\u0438\u0442\u043e\u0435 \u043e\u0431\u043b\u0430\u043a\u043e</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u0421\u043e\u0437\u0434\u0430\u0439\u0442\u0435 \u043d\u0430\u0434 \u0441\u043e\u0431\u043e\u0439</white>", "<white>\u044f\u0434\u043e\u0432\u0438\u0442\u043e\u0435 \u043e\u0431\u043b\u0430\u043a\u043e, \u043b\u044e\u0431\u043e\u0439, \u043a\u0442\u043e \u0432 \u043d\u0435\u0433\u043e</white>", "<white>\u043f\u043e\u043f\u0430\u0434\u0435\u0442, \u0432\u043a\u043b\u044e\u0447\u0430\u044f \u0432\u0430\u0441, \u043f\u043e\u043b\u0443\u0447\u0438\u0442 \u043e\u0442\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435.</white>", "", "<aqua>\u231b <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u041d\u0430\u0434 \u0441\u043e\u0431\u043e\u0439", "<aqua>\u2622 <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b: \u041e\u0442\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435 <aqua><duration> \u0441\u0435\u043a." }), 10064);
        this.modelDataIfNotLearned = 10065;
    }
    
    public static PoisonCloudConfig getInstance() {
        if (PoisonCloudConfig.instance == null) {
            load();
        }
        return PoisonCloudConfig.instance;
    }
    
    private static void load() {
        PoisonCloudConfig.instance = (PoisonCloudConfig)ProjectKorra.getYmlConfigManager().load("config/elements/plant/poison-cloud", (Class)PoisonCloudConfig.class);
    }
    
    public int getRadius(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "radius", this.radius);
    }
    
    public long getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.H;
    }
    
    public Class<PoisonCloud> getSkillClass() {
        return PoisonCloud.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("radius", this.getRadius(level)).add("duration", this.getDuration(level) / 1000L).add("cooldown", this.getCooldown(level) / 1000L);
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
