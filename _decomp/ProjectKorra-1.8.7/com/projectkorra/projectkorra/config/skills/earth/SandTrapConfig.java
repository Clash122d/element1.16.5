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
import com.projectkorra.projectkorra.earthbending.elementcraft.SandTrap;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class SandTrapConfig extends YmlConfig implements Reloadable, SkillConfig<SandTrap>
{
    private static SandTrapConfig instance;
    private Integer[] activationRange;
    private Integer[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public SandTrapConfig() {
        this.activationRange = new Integer[] { 10, 10, 10, 20, 30 };
        this.cooldown = new Integer[] { 40000, 20000, 15000, 15000, 15000 };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041f\u043e\u0433\u0440\u0435\u0431\u0435\u043d\u0438\u0435</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u041e\u0431\u0440\u0443\u0448\u044c\u0442\u0435 \u043d\u0430 \u0432\u0440\u0430\u0433\u0430</white>", "<white>\u0433\u043e\u0440\u0443 \u043f\u0435\u0441\u043a\u0430, \u0435\u0441\u043b\u0438 \u0442\u043e\u0442 \u0437\u0430\u043c\u0435\u0448\u043a\u0430\u0435\u0442\u0441\u044f, \u0442\u043e</white>", "<white>\u0431\u0443\u0434\u0435\u0442 \u043f\u043e\u0433\u0440\u0435\u0431\u0435\u043d \u043f\u043e\u0434 \u043d\u0435\u0439 \u0437\u0430\u0436\u0438\u0432\u043e.</white>", "", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0414\u0430\u043b\u044c\u043d\u044f\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua>\u041c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u043e" }), 10005);
        this.modelDataIfNotLearned = 10023;
    }
    
    public static SandTrapConfig getInstance() {
        if (SandTrapConfig.instance == null) {
            load();
        }
        return SandTrapConfig.instance;
    }
    
    private static void load() {
        SandTrapConfig.instance = (SandTrapConfig)ProjectKorra.getYmlConfigManager().load("config/elements/earth/sand-trap", (Class)SandTrapConfig.class);
    }
    
    public int getActivationRange(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "activation-range", this.activationRange);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.B;
    }
    
    public Class<SandTrap> getSkillClass() {
        return SandTrap.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("activationRange", this.getActivationRange(level)).add("cooldown", this.getCooldown(level) / 1000L);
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
