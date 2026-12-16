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
import com.projectkorra.projectkorra.chiblocking.elementcraft.SpiritualStrike;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class SpiritualStrikeConfig extends YmlConfig implements Reloadable, SkillConfig<SpiritualStrike>
{
    private static SpiritualStrikeConfig instance;
    private Long[] duration;
    private Long[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    private SpiritualStrikeConfig() {
        this.duration = new Long[] { 5000L, 5000L, 5000L, 5000L, 5000L };
        this.cooldown = new Long[] { 15000L, 15000L, 15000L, 15000L, 15000L };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0414\u0443\u0445\u043e\u0432\u043d\u044b\u0439 \u0443\u0434\u0430\u0440</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u0418\u0441\u043f\u043e\u043b\u044c\u0437\u0443\u044f \u0441\u0432\u043e\u044e \u0426\u0438,</white>", "<white>\u0430\u0442\u0430\u043a\u0443\u0439 \u0432\u0440\u0430\u0433\u0430 \u043f\u0443\u0441\u0442\u043e\u0439 \u0440\u0443\u043a\u043e\u0439, \u043f\u0440\u043e\u0431\u0438\u0432\u0430\u044f \u0435\u0433\u043e</white>", "<white>\u0431\u0440\u043e\u043d\u044e \u043d\u0430\u0441\u043a\u0432\u043e\u0437\u044c, \u0442\u0430\u043a, \u043a\u0430\u043a \u0431\u0443\u0434\u0442\u043e \u0435\u0435 \u043d\u0435\u0442.</white>", "", "<aqua>\u231b <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0411\u043b\u0438\u0436\u043d\u044f\u044f", "<aqua>\u231a <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><duration> \u0441\u0435\u043a." }), 10070);
        this.modelDataIfNotLearned = 10071;
    }
    
    public static SpiritualStrikeConfig getInstance() {
        if (SpiritualStrikeConfig.instance == null) {
            load();
        }
        return SpiritualStrikeConfig.instance;
    }
    
    private static void load() {
        SpiritualStrikeConfig.instance = (SpiritualStrikeConfig)ProjectKorra.getYmlConfigManager().load("config/elements/chiblock/spiritual-strike", (Class)SpiritualStrikeConfig.class);
    }
    
    public long getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.A;
    }
    
    public Class<SpiritualStrike> getSkillClass() {
        return SpiritualStrike.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("duration", this.getDuration(level) / 1000L).add("cooldown", this.getCooldown(level) / 1000L);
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
