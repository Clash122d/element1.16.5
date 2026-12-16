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
import com.projectkorra.projectkorra.plantbending.elementcraft.BarbedShot;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class BarbedShotConfig extends YmlConfig implements Reloadable, SkillConfig<BarbedShot>
{
    private static BarbedShotConfig instance;
    private double sourceRange;
    private double range;
    private double velocityMultiplier;
    private Integer[] damage;
    private Long[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private BarbedShotConfig() {
        this.sourceRange = 8.0;
        this.range = 9.0;
        this.velocityMultiplier = 2.0;
        this.damage = new Integer[] { 6, 7, 8, 9, 10 };
        this.cooldown = new Long[] { 50000L, 40000L, 30000L, 20000L, 15000L };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041a\u043e\u043b\u044e\u0447\u0438\u0439 \u0432\u044b\u0441\u0442\u0440\u0435\u043b</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u0412\u044b\u0441\u0442\u0440\u0435\u043b\u0438\u0442\u0435 \u0432 \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u043e\u0432</white>", "<white>\u043a\u043e\u043b\u044e\u0447\u0435\u0439 \u043b\u043e\u0437\u043e\u0439, \u043f\u043e \u043f\u0443\u0442\u0438 \u043d\u0430\u043d\u043e\u0441\u044f \u0443\u0440\u043e\u043d \u0432\u0441\u0435\u043c,</white>", "<white>\u043a\u043e\u0433\u043e \u043e\u043d\u0430 \u0437\u0430\u0434\u0435\u043d\u0435\u0442.</white>", "", "<aqua>\u2620 <white>\u0423\u0440\u043e\u043d <aqua><damage> \u0435\u0434.", "<aqua>\u231b <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u25b6\u25b6 <white>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c <aqua>\u0411\u044b\u0441\u0442\u0440\u0430\u044f" }), 10056);
        this.modelDataIfNotLearned = 10057;
    }
    
    public static BarbedShotConfig getInstance() {
        if (BarbedShotConfig.instance == null) {
            load();
        }
        return BarbedShotConfig.instance;
    }
    
    private static void load() {
        BarbedShotConfig.instance = (BarbedShotConfig)ProjectKorra.getYmlConfigManager().load("config/elements/plant/barbed-shot", (Class)BarbedShotConfig.class);
    }
    
    public int getDamage(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "damage", this.damage);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.D;
    }
    
    public Class<BarbedShot> getSkillClass() {
        return BarbedShot.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("damage", this.getDamage(level)).add("cooldown", this.getCooldown(level) / 1000L);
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
    public double getRange() {
        return this.range;
    }
    
    @Generated
    public double getVelocityMultiplier() {
        return this.velocityMultiplier;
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
