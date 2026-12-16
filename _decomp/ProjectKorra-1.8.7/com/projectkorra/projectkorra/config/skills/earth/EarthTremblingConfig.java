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
import ru.cwcode.tkach.locale.paper.data.ItemData;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import com.projectkorra.projectkorra.earthbending.elementcraft.EarthTrembling;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class EarthTremblingConfig extends YmlConfig implements Reloadable, SkillConfig<EarthTrembling>
{
    private static EarthTremblingConfig instance;
    private int range;
    @JsonProperty("damage-range")
    private double damageRange;
    private double velocity;
    @JsonProperty("cooldown-per-block-ms")
    private long cooldownPerBlockMs;
    @JsonProperty("deal-damage-at-range")
    private Integer[] dealDamageAtRange;
    private Integer[] damage;
    private Integer[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public EarthTremblingConfig() {
        this.range = 5;
        this.damageRange = 4.0;
        this.velocity = 0.3;
        this.cooldownPerBlockMs = 200L;
        this.dealDamageAtRange = new Integer[] { 2, 2, 2, 2, 2 };
        this.damage = new Integer[] { 5, 6, 7, 8, 9 };
        this.cooldown = new Integer[] { 20000, 15000, 15000, 15000, 15000 };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0414\u0440\u043e\u0436\u044c \u0437\u0435\u043c\u043b\u0438</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u041f\u043e\u0440\u0430\u0437\u0438\u0442\u0435 \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u043e\u0432,</white>", "<white>\u043e\u043a\u0440\u0443\u0436\u0438\u0432\u0448\u0438\u0445 \u0432\u0430\u0441, \u043d\u0430\u043d\u0435\u0441\u044f \u0443\u0440\u043e\u043d \u0437\u0435\u043c\u043b\u0435\u0439.</white>", "", "<aqua>\u2620\ufe0f <white>\u0423\u0440\u043e\u043d \u0437\u0430 \u0440\u0430\u0441\u0441\u0442\u043e\u044f\u043d\u0438\u0435 <aqua><deal-damage-at-range> \u0435\u0434.", "<aqua>\u2620\ufe0f <white>\u0423\u0440\u043e\u043d <aqua><damage> \u0435\u0434.", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0411\u043b\u0438\u0436\u043d\u044f\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua>\u041c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u043e" }), 10005);
        this.modelDataIfNotLearned = 10023;
    }
    
    public static EarthTremblingConfig getInstance() {
        if (EarthTremblingConfig.instance == null) {
            load();
        }
        return EarthTremblingConfig.instance;
    }
    
    private static void load() {
        EarthTremblingConfig.instance = (EarthTremblingConfig)ProjectKorra.getYmlConfigManager().load("config/elements/earth/earth-trembling", (Class)EarthTremblingConfig.class);
    }
    
    public int getDealDamageAtRange(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "deal-damage-at-range", this.dealDamageAtRange);
    }
    
    public int getDamage(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "damage", this.damage);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.A;
    }
    
    public Class<EarthTrembling> getSkillClass() {
        return EarthTrembling.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("deal-damage-at-range", this.getDealDamageAtRange(level)).add("damage", this.getDamage(level)).add("cooldown", this.getCooldown(level) / 1000L);
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    public boolean reload() {
        load();
        return true;
    }
    
    @Generated
    public int getRange() {
        return this.range;
    }
    
    @Generated
    public double getDamageRange() {
        return this.damageRange;
    }
    
    @Generated
    public double getVelocity() {
        return this.velocity;
    }
    
    @Generated
    public long getCooldownPerBlockMs() {
        return this.cooldownPerBlockMs;
    }
    
    @Generated
    public Integer[] getDealDamageAtRange() {
        return this.dealDamageAtRange;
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
