// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.air;

import lombok.Generated;
import ru.cwcode.tkach.locale.Placeholders;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.airbending.elementcraft.Hurricane;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class HurricaneConfig extends YmlConfig implements Reloadable, SkillConfig<Hurricane>
{
    private static HurricaneConfig instance;
    private Integer[] damage;
    private Integer[] captureRadius;
    private Integer[] duration;
    private int cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public HurricaneConfig() {
        this.damage = new Integer[] { 0, 0, 0, 0, 1 };
        this.captureRadius = new Integer[] { 3, 6, 9, 9, 9 };
        this.duration = new Integer[] { 7000, 7000, 7000, 10000, 10000 };
        this.cooldown = 120000;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0422\u043e\u0440\u043d\u0430\u0434\u043e</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0423\u041b\u042c\u0422\u0410. </green><white>\u0421\u043e\u0437\u0434\u0430\u0439\u0442\u0435 \u0433\u0438\u0433\u0430\u043d\u0442\u0441\u043a\u0438\u0439 \u0442\u043e\u0440\u043d\u0430\u0434\u043e,</white>", "<white>\u043a\u043e\u0442\u043e\u0440\u044b\u0439 \u0437\u0430\u0442\u044f\u043d\u0435\u0442 \u043e\u043a\u0430\u0437\u0430\u0432\u0448\u0438\u0445\u0441\u044f \u0440\u044f\u0434\u043e\u043c</white>", "<white>\u0432\u0440\u0430\u0433\u043e\u0432 \u0438 \u0431\u0443\u0434\u0435\u0442 \u043f\u043e\u0441\u0442\u043e\u044f\u043d\u043d\u043e \u043d\u0430\u043d\u043e\u0441\u0438\u0442\u044c \u0443\u0440\u043e\u043d.</white>", "<white>\u0421 \u0443\u0440\u043e\u0432\u043d\u0435\u043c \u0440\u0430\u0441\u0442\u0435\u0442 \u043e\u0431\u043b\u0430\u0441\u0442\u044c \u0437\u0430\u0445\u0432\u0430\u0442\u0430 \u0432\u0440\u0430\u0433\u043e\u0432</white>", "", "<aqua>\u2620\ufe0f <white>\u0423\u0440\u043e\u043d <aqua><damage> \u0435\u0434.", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u25b6\ufe0f\u25b6\ufe0f <white>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c <aqua>\u041c\u0435\u0434\u043b\u0435\u043d\u043d\u0430\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><duration> \u0441\u0435\u043a.", "", "<dark_red>\u041a\u0430\u0436\u0434\u043e\u0435 \u043f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u0443\u043b\u044c\u0442\u044b \u0442\u0440\u0430\u0442\u0438\u0442 30 \u0443\u0440.</dark_red>", "<dark_red>\u043e\u043f\u044b\u0442\u0430 \u0438 \u043d\u0430\u043a\u043b\u0430\u0434\u044b\u0432\u0430\u0435\u0442 \u043e\u0431\u0449\u0435\u0435 \u0434\u043b\u044f \u0443\u043b\u044c\u0442 \u041a\u0414.</dark_red>" }), 10000);
        this.modelDataIfNotLearned = 10018;
    }
    
    public static HurricaneConfig getInstance() {
        if (HurricaneConfig.instance == null) {
            load();
        }
        return HurricaneConfig.instance;
    }
    
    private static void load() {
        HurricaneConfig.instance = (HurricaneConfig)ProjectKorra.getYmlConfigManager().load("config/elements/air/hurricane", (Class)HurricaneConfig.class);
    }
    
    public int getDamage(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "damage", this.damage);
    }
    
    public int getCaptureRadius(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "capture-radius", this.captureRadius);
    }
    
    public int getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public SkillType getSkillType() {
        return SkillType.U;
    }
    
    public Class<Hurricane> getSkillClass() {
        return Hurricane.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("captureRadius", this.getCaptureRadius(level)).add("damage", this.getDamage(level)).add("duration", this.getDuration(level) / 1000).add("cooldown", this.getCooldown() / 1000L);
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
