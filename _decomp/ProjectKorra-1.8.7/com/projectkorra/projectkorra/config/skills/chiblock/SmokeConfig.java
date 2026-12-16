// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.chiblock;

import lombok.Generated;
import ru.cwcode.tkach.locale.Placeholders;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.chiblocking.elementcraft.Smoke;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class SmokeConfig extends YmlConfig implements Reloadable, SkillConfig<Smoke>
{
    private static SmokeConfig instance;
    private Double[] damage;
    private Double[] radius;
    private Integer[] blindnessDuration;
    private Double[] projectileSpeed;
    private Long[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private SmokeConfig() {
        this.damage = new Double[] { 3.0, 3.0, 3.0, 3.0, 3.0 };
        this.radius = new Double[] { 4.0, 4.0, 4.0, 4.0, 4.0 };
        this.blindnessDuration = new Integer[] { 5, 5, 5, 5, 5 };
        this.projectileSpeed = new Double[] { 0.8, 0.8, 0.8, 0.8, 0.8 };
        this.cooldown = new Long[] { 20000L, 20000L, 20000L, 20000L, 20000L };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0414\u044b\u043c\u043e\u0432\u0430\u044f \u0437\u0430\u0432\u0435\u0441\u0430</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u0417\u0430\u043f\u0443\u0441\u0442\u0438\u0442\u0435 \u0432 \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u043e\u0432</white>", "<white>\u0434\u044b\u043c\u043e\u0432\u0443\u044e \u0448\u0430\u0448\u043a\u0443, \u0447\u0442\u043e\u0431\u044b \u0432\u0440\u0435\u043c\u0435\u043d\u043d\u043e \u043e\u0441\u043b\u0435\u043f\u0438\u0442\u044c</white>", "<white>\u0432\u0441\u0435\u0445, \u043a\u0442\u043e \u043f\u043e\u043f\u0430\u0434\u0435\u0442 \u0432 \u0440\u0430\u0434\u0438\u0443\u0441 \u0435\u0435 \u0434\u0435\u0439\u0441\u0442\u0432\u0438\u044f.</white>", "", "<aqua>\u2620\ufe0f <white>\u0423\u0440\u043e\u043d <aqua><damage> \u0435\u0434.", "<aqua>\u231b <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0414\u0430\u043b\u044c\u043d\u044f\u044f", "<aqua>\u25b6\ufe0f\u25b6\ufe0f <white>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c <aqua>\u041c\u0435\u0434\u043b\u0435\u043d\u043d\u0430\u044f", "<aqua>\u2622 <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b \u0421\u043b\u0435\u043f\u043e\u0442\u0430 <aqua><blindness_duration> \u0441\u0435\u043a." }), 10076);
        this.modelDataIfNotLearned = 10077;
    }
    
    public static SmokeConfig getInstance() {
        if (SmokeConfig.instance == null) {
            load();
        }
        return SmokeConfig.instance;
    }
    
    private static void load() {
        SmokeConfig.instance = (SmokeConfig)ProjectKorra.getYmlConfigManager().load("config/elements/chiblock/smoke", (Class)SmokeConfig.class);
    }
    
    public double getDamage(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "damage", this.damage);
    }
    
    public double getRadius(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "radius", this.radius);
    }
    
    public int getBlindnessDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "blindnessDuration", this.blindnessDuration);
    }
    
    public double getProjectileSpeed(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "projectileSpeed", this.projectileSpeed);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.D;
    }
    
    public Class<Smoke> getSkillClass() {
        return Smoke.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("damage", (int)this.getDamage(level)).add("radius", (int)this.getRadius(level)).add("blindness_duration", this.getBlindnessDuration(level)).add("projectile_speed", this.getProjectileSpeed(level)).add("cooldown", this.getCooldown(level) / 1000L);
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
