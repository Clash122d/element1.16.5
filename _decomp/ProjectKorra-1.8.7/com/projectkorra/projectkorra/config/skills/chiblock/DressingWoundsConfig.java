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
import com.projectkorra.projectkorra.chiblocking.elementcraft.DressingWounds;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class DressingWoundsConfig extends YmlConfig implements Reloadable, SkillConfig<DressingWounds>
{
    private static DressingWoundsConfig instance;
    private Long[] channelTime;
    private Integer[] healAmount;
    private Long[] cooldown;
    private Boolean[] removeDebuffs;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private DressingWoundsConfig() {
        this.channelTime = new Long[] { 3000L, 3000L, 3000L, 3000L, 3000L };
        this.healAmount = new Integer[] { 2, 3, 4, 5, 6 };
        this.cooldown = new Long[] { 20000L, 20000L, 20000L, 20000L, 20000L };
        this.removeDebuffs = new Boolean[] { false, false, false, false, true };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041f\u0435\u0440\u0435\u0432\u044f\u0437\u043a\u0430 \u0440\u0430\u043d</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u041d\u0435 \u0434\u0432\u0438\u0433\u0430\u0439\u0442\u0435\u0441\u044c \u0447\u0442\u043e\u0431\u044b</white>", "<white>\u0434\u043e\u0441\u0442\u0438\u0447\u044c \u043f\u0440\u043e\u0441\u0432\u0435\u0442\u043b\u0435\u043d\u0438\u044f \u0438 \u0432\u043e\u0441\u0441\u0442\u0430\u043d\u043e\u0432\u0438\u0442\u044c</white>", "<white>\u0437\u0434\u043e\u0440\u043e\u0432\u044c\u0435, \u0430 \u043d\u0430 5 \u0443\u0440\u043e\u0432\u043d\u0435 \u0434\u043e\u043f\u043e\u043b\u043d\u0438\u0442\u0435\u043b\u044c\u043d\u043e</white>", "<white>\u0441\u043d\u0438\u043c\u0438\u0442\u0435 \u0441 \u0441\u0435\u0431\u044f \u0432\u0441\u0435 \u0434\u0435\u0431\u0430\u0444\u044b.</white>", "", "<aqua>\u231b <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u041d\u0430 \u0441\u0435\u0431\u044f", "<aqua>\u231a <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><channel_time> \u0441\u0435\u043a.", "<aqua>\u2622 <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b \u041e\u0442\u0445\u0438\u043b <aqua><heal_amount> \u0435\u0434." }), 10072);
        this.modelDataIfNotLearned = 10073;
    }
    
    public static DressingWoundsConfig getInstance() {
        if (DressingWoundsConfig.instance == null) {
            load();
        }
        return DressingWoundsConfig.instance;
    }
    
    private static void load() {
        DressingWoundsConfig.instance = (DressingWoundsConfig)ProjectKorra.getYmlConfigManager().load("config/elements/chiblock/dressing-wounds", (Class)DressingWoundsConfig.class);
    }
    
    public long getChannelTime(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "channelTime", this.channelTime);
    }
    
    public int getHealAmount(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "healAmount", this.healAmount);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public boolean isRemoveDebuffs(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "removeDebuffs", this.removeDebuffs);
    }
    
    public SkillType getSkillType() {
        return SkillType.B;
    }
    
    public Class<DressingWounds> getSkillClass() {
        return DressingWounds.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("channel_time", this.getChannelTime(level) / 1000L).add("heal_amount", this.getHealAmount(level)).add("cooldown", this.getCooldown(level) / 1000L);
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
