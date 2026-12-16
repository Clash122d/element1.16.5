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
import com.projectkorra.projectkorra.chiblocking.elementcraft.Paralysis;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class ParalysisConfig extends YmlConfig implements Reloadable, SkillConfig<Paralysis>
{
    private static ParalysisConfig instance;
    private Long[] windowDuration;
    private Integer[] paralysisDuration;
    private Long[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private ParalysisConfig() {
        this.windowDuration = new Long[] { 5000L, 5000L, 5000L, 5000L, 5000L };
        this.paralysisDuration = new Integer[] { 2, 2, 2, 2, 2 };
        this.cooldown = new Long[] { 60000L, 60000L, 60000L, 60000L, 60000L };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041f\u0430\u0440\u0430\u043b\u0438\u0447</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u0410\u043a\u0442\u0438\u0432\u0438\u0440\u0443\u0439\u0442\u0435 \u044d\u0442\u0443 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c</white>", "<white>\u0438 \u0432 \u0442\u0435\u0447\u0435\u043d\u0438\u0438 5 \u0441\u0435\u043a\u0443\u043d\u0434 \u0430\u0442\u0430\u043a\u0443\u0439\u0442\u0435 \u0432\u0440\u0430\u0433\u0430</white>", "<white>\u0440\u0443\u043a\u043e\u0439, \u043e\u0440\u0443\u0436\u0438\u0435\u043c \u0438\u043b\u0438 \u0441\u043d\u0430\u0440\u044f\u0434\u043e\u043c \u0447\u0442\u043e\u0431\u044b</white>", "<white>\u0434\u043e\u043f\u043e\u043b\u043d\u0438\u0442\u0435\u043b\u044c\u043d\u043e \u043f\u0430\u0440\u0430\u043b\u0438\u0437\u043e\u0432\u0430\u0442\u044c \u0446\u0435\u043b\u044c.</white>", "", "<aqua>\u231b <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u231a <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><window_duration> \u0441\u0435\u043a.", "<aqua>\u2622 <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b \u041f\u0430\u0440\u0430\u043b\u0438\u0447 <aqua><paralysis_duration> \u0441\u0435\u043a." }), 10084);
        this.modelDataIfNotLearned = 10085;
    }
    
    public static ParalysisConfig getInstance() {
        if (ParalysisConfig.instance == null) {
            load();
        }
        return ParalysisConfig.instance;
    }
    
    private static void load() {
        ParalysisConfig.instance = (ParalysisConfig)ProjectKorra.getYmlConfigManager().load("config/elements/chiblock/paralysis", (Class)ParalysisConfig.class);
    }
    
    public long getWindowDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "windowDuration", this.windowDuration);
    }
    
    public int getParalysisDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "paralysisDuration", this.paralysisDuration);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.H;
    }
    
    public Class<Paralysis> getSkillClass() {
        return Paralysis.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("window_duration", this.getWindowDuration(level) / 1000L).add("paralysis_duration", this.getParalysisDuration(level)).add("cooldown", this.getCooldown(level) / 1000L);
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
