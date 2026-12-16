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
import com.projectkorra.projectkorra.firebending.elementcraft.FireClip;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class FireClipConfig extends YmlConfig implements Reloadable, SkillConfig<FireClip>
{
    private static FireClipConfig instance;
    private Integer[] shots;
    private Integer[] insideCooldown;
    private int cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public FireClipConfig() {
        this.shots = new Integer[] { 2, 3, 4, 4, 4 };
        this.insideCooldown = new Integer[] { 3, 3, 3, 2, 1 };
        this.cooldown = 15000;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041e\u0433\u043d\u0435\u043d\u043d\u0430\u044f \u041e\u0431\u043e\u0439\u043c\u0430</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u041d\u0430\u043a\u043e\u043f\u0438\u0442\u0435 <aqua><shots> \u0441\u043d\u0430\u0440\u044f\u0434\u0430,</white>", "<white>\u0437\u0430\u0442\u0435\u043c \u0431\u044b\u0441\u0442\u0440\u043e \u0440\u0430\u0441\u0441\u0442\u0440\u0435\u043b\u0438\u0432\u0430\u0439\u0442\u0435 \u0438\u043c\u0438 \u0432\u0440\u0430\u0433\u0430.</white>", "<white>\u0417\u0430\u0434\u0435\u0440\u0436\u043a\u0430 \u043c\u0435\u0436\u0434\u0443 \u0432\u044b\u0441\u0442\u0440\u0435\u043b\u0430\u043c\u0438, \u0443\u043c\u0435\u043d\u044c\u0448\u0430\u0435\u0442\u0441\u044f</white>", "<white>\u0441 \u043f\u0440\u043e\u043a\u0430\u0447\u043a\u043e\u0439 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u0438.</white>", "", "<aqua>\u2620\ufe0f <white>\u0423\u0440\u043e\u043d <aqua>3\u0445<shots> \u0435\u0434.", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0414\u0430\u043b\u044c\u043d\u044f\u044f", "<aqua>\u25b6\ufe0f\u25b6\ufe0f <white>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><insidecooldown> \u0441\u0435\u043a." }), 10008);
        this.modelDataIfNotLearned = 10026;
    }
    
    public static FireClipConfig getInstance() {
        if (FireClipConfig.instance == null) {
            load();
        }
        return FireClipConfig.instance;
    }
    
    private static void load() {
        FireClipConfig.instance = (FireClipConfig)ProjectKorra.getYmlConfigManager().load("config/elements/fire/fire-clip", (Class)FireClipConfig.class);
    }
    
    public int getShots(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "shots", this.shots);
    }
    
    public int getInsideCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "inside-cooldown", this.insideCooldown);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public SkillType getSkillType() {
        return SkillType.D;
    }
    
    public Class<FireClip> getSkillClass() {
        return FireClip.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("shots", this.getShots(level)).add("cooldown", this.getCooldown() / 1000L).add("insidecooldown", this.getInsideCooldown(level));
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
