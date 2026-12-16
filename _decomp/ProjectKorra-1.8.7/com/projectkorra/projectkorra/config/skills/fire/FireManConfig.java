// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.fire;

import lombok.Generated;
import ru.cwcode.tkach.locale.Placeholders;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.firebending.elementcraft.FireMan;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class FireManConfig extends YmlConfig implements Reloadable, SkillConfig<FireMan>
{
    private static FireManConfig instance;
    private Integer[] dps;
    private Integer[] streamTicks;
    private Integer[] fireTicks;
    private int cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public FireManConfig() {
        this.dps = new Integer[] { 2, 3, 3, 3, 3 };
        this.streamTicks = new Integer[] { 40, 40, 60, 60, 60 };
        this.fireTicks = new Integer[] { 20, 20, 20, 40, 60 };
        this.cooldown = 20000;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041e\u0433\u043d\u0435\u043d\u043d\u043e\u0435 \u0434\u044b\u0445\u0430\u043d\u0438\u0435</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u0412\u044b\u043f\u0443\u0441\u0442\u0438\u0442\u0435 \u043a\u043e\u043d\u0443\u0441 \u043e\u0433\u043d\u044f,</white>", "<white>\u043a\u043e\u0442\u043e\u0440\u044b\u0439 \u043d\u0430\u043d\u0435\u0441\u0435\u0442 \u0443\u0440\u043e\u043d \u0438 \u043f\u043e\u0434\u043e\u0436\u0436\u0435\u0442 \u0432\u0441\u0435\u0445 \u0432\u0440\u0430\u0433\u043e\u0432.</white>", "", "<aqua>\u2620\ufe0f <white>\u0423\u0440\u043e\u043d <aqua><dps> \u0435\u0434./\u0441\u0435\u043a.", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u25b6\ufe0f\u25b6\ufe0f <white>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c <aqua>\u0411\u044b\u0441\u0442\u0440\u0430\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><streamTicks> \u0441\u0435\u043a.", "<aqua>\u2622\ufe0f <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b \u0413\u043e\u0440\u0435\u043d\u0438\u0435 <aqua><fireTicks> \u0441\u0435\u043a." }), 10008);
        this.modelDataIfNotLearned = 10026;
    }
    
    public static FireManConfig getInstance() {
        if (FireManConfig.instance == null) {
            load();
        }
        return FireManConfig.instance;
    }
    
    private static void load() {
        FireManConfig.instance = (FireManConfig)ProjectKorra.getYmlConfigManager().load("config/elements/fire/fireman", (Class)FireManConfig.class);
    }
    
    public int getDps(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "dps", this.dps);
    }
    
    public int getStreamTicks(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "stream-ticks", this.streamTicks);
    }
    
    public int getFireTicks(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "fire-ticks", this.fireTicks);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public SkillType getSkillType() {
        return SkillType.E;
    }
    
    public Class<FireMan> getSkillClass() {
        return FireMan.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("dps", this.getDps(level)).add("streamTicks", this.getStreamTicks(level) / 20).add("fireTicks", this.getFireTicks(level) / 20).add("cooldown", this.getCooldown() / 1000L);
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
