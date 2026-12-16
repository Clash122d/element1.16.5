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
import com.projectkorra.projectkorra.earthbending.elementcraft.WolfPit;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class WolfPitConfig extends YmlConfig implements Reloadable, SkillConfig<WolfPit>
{
    private static WolfPitConfig instance;
    private Integer[] length;
    private Integer[] duration;
    private Integer[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public WolfPitConfig() {
        this.length = new Integer[] { 8, 8, 12, 16, 20 };
        this.duration = new Integer[] { 5000, 10000, 10000, 10000, 10000 };
        this.cooldown = new Integer[] { 40000, 40000, 40000, 40000, 30000 };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0412\u043e\u043b\u0447\u044c\u044f \u044f\u043c\u0430</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u0412\u044b\u0440\u043e\u0439\u0442\u0435 \u043e\u0433\u0440\u043e\u043c\u043d\u0443\u044e \u044f\u043c\u0443</white>", "<white>\u0447\u0442\u043e\u0431\u044b \u043f\u0435\u0440\u0435\u0434\u0432\u0438\u0433\u0430\u0442\u044c\u0441\u044f \u0438\u043b\u0438 \u043f\u043e\u0439\u043c\u0430\u0442\u044c \u0432\u0440\u0430\u0433\u0430,</white>", "<white>\u043a\u043e\u0442\u043e\u0440\u043e\u0433\u043e \u0440\u0430\u0437\u0434\u0430\u0432\u0438\u0442, \u043a\u043e\u0433\u0434\u0430 \u044f\u043c\u0430 \u0437\u0430\u0440\u0430\u0441\u0442\u0435\u0442.</white>", "", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><duration> \u0441\u0435\u043a." }), 10005);
        this.modelDataIfNotLearned = 10023;
    }
    
    public static WolfPitConfig getInstance() {
        if (WolfPitConfig.instance == null) {
            load();
        }
        return WolfPitConfig.instance;
    }
    
    private static void load() {
        WolfPitConfig.instance = (WolfPitConfig)ProjectKorra.getYmlConfigManager().load("config/elements/earth/wolf-pit", (Class)WolfPitConfig.class);
    }
    
    public int getLength(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "length", this.length);
    }
    
    public int getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.E;
    }
    
    public Class<WolfPit> getSkillClass() {
        return WolfPit.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("length", this.getLength(level)).add("duration", this.getDuration(level) / 1000).add("cooldown", this.getCooldown(level) / 1000L);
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
