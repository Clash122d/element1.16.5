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
import com.projectkorra.projectkorra.earthbending.elementcraft.Seism;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class SeismConfig extends YmlConfig implements Reloadable, SkillConfig<Seism>
{
    private static SeismConfig instance;
    private Integer[] radius;
    private Integer[] duration;
    private int cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public SeismConfig() {
        this.radius = new Integer[] { 20, 25, 30, 30, 30 };
        this.duration = new Integer[] { 10000, 10000, 10000, 15000, 15000 };
        this.cooldown = 120000;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0417\u0435\u043c\u043b\u0435\u0442\u0440\u044f\u0441\u0435\u043d\u0438\u0435</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0423\u041b\u042c\u0422\u0410. </green><white>\u0423\u0441\u0442\u0440\u043e\u0439\u0442\u0435 \u0437\u0435\u043c\u043b\u0435\u0442\u0440\u044f\u0441\u0435\u043d\u0438\u0435.</white>", "<white>\u0412\u0441\u0435 \u0432\u0440\u0430\u0433\u0438 \u0432 \u0431\u043e\u043b\u044c\u0448\u043e\u0439 \u043e\u0431\u043b\u0430\u0441\u0442\u0438 \u0432\u043e\u043a\u0440\u0443\u0433 \u0432\u0430\u0441,</white>", "<white>\u0431\u0443\u0434\u0443\u0442 \u0437\u0430\u043c\u0435\u0434\u043b\u0435\u043d\u044b, \u043f\u043e\u043a\u0430 \u043d\u0435 \u043f\u043e\u043a\u0438\u043d\u0443\u0442 \u0437\u043e\u043d\u0443.</white>", "", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0414\u0430\u043b\u044c\u043d\u044f\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><duration> \u0441\u0435\u043a.", "<aqua>\u2622\ufe0f <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b \u0417\u0430\u043c\u0435\u0434\u043b\u0435\u043d\u0438\u0435 <aqua>\u041f\u043e\u0441\u0442\u043e\u044f\u043d\u043d\u043e", "", "<dark_red>\u041a\u0430\u0436\u0434\u043e\u0435 \u043f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u0443\u043b\u044c\u0442\u044b \u0442\u0440\u0430\u0442\u0438\u0442 30 \u0443\u0440.</dark_red>", "<dark_red>\u043e\u043f\u044b\u0442\u0430 \u0438 \u043d\u0430\u043a\u043b\u0430\u0434\u044b\u0432\u0430\u0435\u0442 \u043e\u0431\u0449\u0435\u0435 \u0434\u043b\u044f \u0443\u043b\u044c\u0442 \u041a\u0414.</dark_red>" }), 10005);
        this.modelDataIfNotLearned = 10023;
    }
    
    public static SeismConfig getInstance() {
        if (SeismConfig.instance == null) {
            load();
        }
        return SeismConfig.instance;
    }
    
    private static void load() {
        SeismConfig.instance = (SeismConfig)ProjectKorra.getYmlConfigManager().load("config/elements/earth/seism", (Class)SeismConfig.class);
    }
    
    public int getRadius(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "radius", this.radius);
    }
    
    public int getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public SkillType getSkillType() {
        return SkillType.U;
    }
    
    public Class<Seism> getSkillClass() {
        return Seism.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("radius", this.getRadius(level)).add("duration", this.getDuration(level) / 1000).add("cooldown", this.getCooldown() / 1000L);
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
