// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.air;

import lombok.Generated;
import ru.cwcode.tkach.locale.Placeholders;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.airbending.elementcraft.AirRazor;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class AirRazorConfig extends YmlConfig implements Reloadable, SkillConfig<AirRazor>
{
    private static AirRazorConfig instance;
    private Integer[] damage;
    private Integer[] range;
    private Integer[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public AirRazorConfig() {
        this.damage = new Integer[] { 3, 3, 3, 4, 5 };
        this.range = new Integer[] { 9, 9, 9, 9, 9 };
        this.cooldown = new Integer[] { 20000, 15000, 10000, 10000, 10000 };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0412\u043e\u0437\u0434\u0443\u0448\u043d\u043e\u0435 \u041b\u0435\u0437\u0432\u0438\u0435</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u0421\u043e\u0437\u0434\u0430\u0439\u0442\u0435 \u043b\u0435\u0437\u0432\u0438\u0435</white>", "<white>\u0438\u0437 \u0432\u043e\u0437\u0434\u0443\u0445\u0430, \u043f\u0440\u043e\u0440\u0443\u0431\u0430\u044e\u0449\u0435\u0435 \u0432\u0440\u0430\u0433\u043e\u0432 \u043d\u0430\u0441\u043a\u0432\u043e\u0437\u044c.</white>", "", "<aqua>\u2620\ufe0f <white>\u0423\u0440\u043e\u043d <aqua><damage> \u0435\u0434.", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f, <range> \u0435\u0434.", "<aqua>\u25b6\ufe0f\u25b6\ufe0f <white>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua>\u041c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u043e" }), 10000);
        this.modelDataIfNotLearned = 10018;
    }
    
    public static AirRazorConfig getInstance() {
        if (AirRazorConfig.instance == null) {
            load();
        }
        return AirRazorConfig.instance;
    }
    
    private static void load() {
        AirRazorConfig.instance = (AirRazorConfig)ProjectKorra.getYmlConfigManager().load("config/elements/air/air-razor", (Class)AirRazorConfig.class);
    }
    
    public int getDamage(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "damage", this.damage);
    }
    
    public int getRange(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "range", this.range);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.A;
    }
    
    public Class<AirRazor> getSkillClass() {
        return AirRazor.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("damage", this.getDamage(level)).add("range", this.getRange(level)).add("cooldown", this.getCooldown(level) / 1000L);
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
