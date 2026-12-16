// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.fire;

import lombok.Generated;
import ru.cwcode.tkach.locale.Placeholders;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.firebending.elementcraft.FlameOfFury;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class FlameOfFuryConfig extends YmlConfig implements Reloadable, SkillConfig<FlameOfFury>
{
    private static FlameOfFuryConfig instance;
    private Integer[] duration;
    private Integer[] aggroRadius;
    private int cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public FlameOfFuryConfig() {
        this.duration = new Integer[] { 100, 100, 200, 300, 400 };
        this.aggroRadius = new Integer[] { 9, 30, 30, 30, 30 };
        this.cooldown = 40000;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041f\u043b\u0430\u043c\u044f \u044f\u0440\u043e\u0441\u0442\u0438</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u041f\u0440\u0438\u043a\u0430\u0436\u0438\u0442\u0435 \u0432\u0440\u0430\u0433\u0430\u043c \u0432\u043e\u043a\u0440\u0443\u0433</white>", "<white>\u0430\u0442\u0430\u043a\u043e\u0432\u0430\u0442\u044c \u0446\u0435\u043b\u044c, \u043d\u0430 \u043a\u043e\u0442\u043e\u0440\u0443\u044e \u0432\u044b \u0441\u043c\u043e\u0442\u0440\u0438\u0442\u0435</white>", "<white>\u0438\u043b\u0438 \u0432\u0430\u0441, \u0435\u0441\u043b\u0438 \u0434\u0440\u0443\u0433\u043e\u0439 \u0446\u0435\u043b\u0438 \u043d\u0435\u0442.</white>", "", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0414\u0430\u043b\u044c\u043d\u044f\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><duration> \u0441\u0435\u043a." }), 10008);
        this.modelDataIfNotLearned = 10026;
    }
    
    public static FlameOfFuryConfig getInstance() {
        if (FlameOfFuryConfig.instance == null) {
            load();
        }
        return FlameOfFuryConfig.instance;
    }
    
    private static void load() {
        FlameOfFuryConfig.instance = (FlameOfFuryConfig)ProjectKorra.getYmlConfigManager().load("config/elements/fire/flame-of-fury", (Class)FlameOfFuryConfig.class);
    }
    
    public int getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public int getAggroRadius(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "aggro-radius", this.aggroRadius);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public SkillType getSkillType() {
        return SkillType.G;
    }
    
    public Class<FlameOfFury> getSkillClass() {
        return FlameOfFury.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("duration", this.getDuration(level) / 20).add("aggroRadius", this.getAggroRadius(level)).add("cooldown", this.getCooldown() / 1000L);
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
