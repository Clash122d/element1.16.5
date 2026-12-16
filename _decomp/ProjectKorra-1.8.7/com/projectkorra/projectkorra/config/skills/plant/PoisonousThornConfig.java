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
import com.projectkorra.projectkorra.plantbending.elementcraft.PoisonousThorn;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class PoisonousThornConfig extends YmlConfig implements Reloadable, SkillConfig<PoisonousThorn>
{
    private static PoisonousThornConfig instance;
    private double velocityMultiplier;
    private double sourceRange;
    private Integer[] damage;
    private Integer[] poisonLevel;
    private Integer[] poisonDuration;
    private Long[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private PoisonousThornConfig() {
        this.velocityMultiplier = 1.5;
        this.sourceRange = 8.0;
        this.damage = new Integer[] { 1, 1, 1, 2, 2 };
        this.poisonLevel = new Integer[] { 1, 1, 1, 1, 1 };
        this.poisonDuration = new Integer[] { 100, 200, 400, 400, 600 };
        this.cooldown = new Long[] { 30000L, 30000L, 30000L, 20000L, 20000L };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u042f\u0434\u043e\u0432\u0438\u0442\u044b\u0439 \u0448\u0438\u043f</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u041f\u043e\u0440\u0430\u0437\u0438\u0442\u0435 \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u0430</white>", "<white>\u044f\u0434\u043e\u0432\u0438\u0442\u044b\u043c \u0448\u0438\u043f\u043e\u043c \u0438 \u043d\u0430\u043b\u043e\u0436\u0438\u0442\u0435 \u043e\u0442\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435.</white>", "", "<aqua>\u2620 <white>\u0423\u0440\u043e\u043d <aqua><damage> \u0435\u0434.", "<aqua>\u231b <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0414\u0430\u043b\u044c\u043d\u044f\u044f", "<aqua>\u25b6\u25b6 <white>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u2622 <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b: \u041e\u0442\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435 <aqua><poison_duration> \u0441\u0435\u043a." }), 10050);
        this.modelDataIfNotLearned = 10051;
    }
    
    public static PoisonousThornConfig getInstance() {
        if (PoisonousThornConfig.instance == null) {
            load();
        }
        return PoisonousThornConfig.instance;
    }
    
    private static void load() {
        PoisonousThornConfig.instance = (PoisonousThornConfig)ProjectKorra.getYmlConfigManager().load("config/elements/plant/poisonous-thorn", (Class)PoisonousThornConfig.class);
    }
    
    public int getDamage(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "damage", this.damage);
    }
    
    public int getPoisonLevel(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "poison-level", this.poisonLevel);
    }
    
    public int getPoisonDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "poison-duration", this.poisonDuration);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.A;
    }
    
    public Class<PoisonousThorn> getSkillClass() {
        return PoisonousThorn.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("damage", this.getDamage(level)).add("cooldown", this.getCooldown(level) / 1000L).add("poison_duration", this.getPoisonDuration(level) / 20).add("poison_level", this.getPoisonLevel(level));
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    public boolean reload() {
        load();
        return true;
    }
    
    @Generated
    public double getVelocityMultiplier() {
        return this.velocityMultiplier;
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
