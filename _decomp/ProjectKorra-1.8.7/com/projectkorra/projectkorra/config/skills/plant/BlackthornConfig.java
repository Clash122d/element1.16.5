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
import com.projectkorra.projectkorra.plantbending.elementcraft.Blackthorn;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class BlackthornConfig extends YmlConfig implements Reloadable, SkillConfig<Blackthorn>
{
    private static BlackthornConfig instance;
    private double sourceRange;
    private Integer[] range;
    private Long[] duration;
    private Long[] cooldown;
    private int basePoisonDamage;
    private int movementPoisonDamage;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private BlackthornConfig() {
        this.sourceRange = 8.0;
        this.range = new Integer[] { 9, 20, 30, 30, 30 };
        this.duration = new Long[] { 6000L, 6000L, 6000L, 8000L, 10000L };
        this.cooldown = new Long[] { 120000L, 120000L, 120000L, 120000L, 120000L };
        this.basePoisonDamage = 1;
        this.movementPoisonDamage = 2;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0422\u0435\u0440\u043d\u043e\u0432\u043d\u0438\u043a</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0423\u041b\u042c\u0422\u0410. </green><white>\u041e\u0431\u0432\u0435\u0439\u0442\u0435 \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u0430 \u043a\u043e\u043b\u044e\u0447\u0438\u043c\u0438</white>", "<white>\u0432\u0435\u0442\u0432\u044f\u043c\u0438. \u041f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a \u0431\u0443\u0434\u0435\u0442 \u043f\u043e\u043b\u0443\u0447\u0430\u0442\u044c \u0443\u0440\u043e\u043d</white>", "<white>\u043e\u0442 \u044f\u0434\u0430. \u0410 \u0435\u0441\u043b\u0438 \u043d\u0430\u0447\u043d\u0435\u0442 \u0434\u0432\u0438\u0433\u0430\u0442\u044c\u0441\u044f, \u0442\u043e</white>", "<white>\u043f\u043e\u043b\u0443\u0447\u0438\u0442 \u0432\u0434\u0432\u043e\u0435 \u0431\u043e\u043b\u044c\u0448\u0435.</white>", "", "<aqua>\u231b <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0414\u0430\u043b\u044c\u043d\u044f\u044f", "<aqua>\u2622 <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b: \u041e\u0442\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435 <aqua><duration> \u0441\u0435\u043a." }), 10066);
        this.modelDataIfNotLearned = 10067;
    }
    
    public static BlackthornConfig getInstance() {
        if (BlackthornConfig.instance == null) {
            load();
        }
        return BlackthornConfig.instance;
    }
    
    private static void load() {
        BlackthornConfig.instance = (BlackthornConfig)ProjectKorra.getYmlConfigManager().load("config/elements/plant/blackthorn", (Class)BlackthornConfig.class);
    }
    
    public int getRange(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "range", this.range);
    }
    
    public long getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.U;
    }
    
    public Class<Blackthorn> getSkillClass() {
        return Blackthorn.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("range", this.getRange(level)).add("duration", this.getDuration(level) / 1000L).add("cooldown", this.getCooldown(level) / 1000L);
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
    public int getBasePoisonDamage() {
        return this.basePoisonDamage;
    }
    
    @Generated
    public int getMovementPoisonDamage() {
        return this.movementPoisonDamage;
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
