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
import com.projectkorra.projectkorra.airbending.elementcraft.AirDash;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class AirDashConfig extends YmlConfig implements Reloadable, SkillConfig<AirDash>
{
    private static AirDashConfig instance;
    private Integer[] distance;
    private Integer[] damage;
    private Integer[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public AirDashConfig() {
        this.distance = new Integer[] { 6, 8, 10, 10, 10 };
        this.damage = new Integer[] { 0, 0, 0, 2, 2 };
        this.cooldown = new Integer[] { 30000, 20000, 20000, 20000, 15000 };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0412\u043e\u0437\u0434\u0443\u0448\u043d\u044b\u0439 \u0440\u044b\u0432\u043e\u043a</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u0421\u043e\u0432\u0435\u0440\u0448\u0438\u0442\u0435 \u0431\u044b\u0441\u0442\u0440\u044b\u0439 \u0440\u044b\u0432\u043e\u043a</white>", "<white>\u0441\u043e\u043a\u0440\u0430\u0442\u0438\u0432 \u0434\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044e \u0441 \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u043e\u043c \u0438</white>", "<white>\u043d\u0430\u043d\u0435\u0441\u044f \u0443\u0440\u043e\u043d \u043b\u044e\u0431\u043e\u043c\u0443 \u0432\u0440\u0430\u0433\u0443 \u043d\u0430 \u0432\u0430\u0448\u0435\u043c \u043f\u0443\u0442\u0438</white>", "", "<aqua>\u2620 <white>\u0423\u0440\u043e\u043d <aqua><damage> \u0435\u0434.", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u25b6\u25b6 <white>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c <aqua>\u0412\u044b\u0441\u043e\u043a\u0430\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua>\u041c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u043e" }), 10000);
        this.modelDataIfNotLearned = 10018;
    }
    
    public static AirDashConfig getInstance() {
        if (AirDashConfig.instance == null) {
            load();
        }
        return AirDashConfig.instance;
    }
    
    private static void load() {
        AirDashConfig.instance = (AirDashConfig)ProjectKorra.getYmlConfigManager().load("config/elements/air/air-dash", (Class)AirDashConfig.class);
    }
    
    public int getDistance(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "distance", this.distance);
    }
    
    public int getDamage(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "damage", this.damage);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.F;
    }
    
    public Class<AirDash> getSkillClass() {
        return AirDash.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("distance", this.getDistance(level)).add("damage", this.getDamage(level)).add("cooldown", this.getCooldown(level) / 1000L);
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
