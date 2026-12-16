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
import com.projectkorra.projectkorra.airbending.elementcraft.CloudBridge;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class CloudBridgeConfig extends YmlConfig implements Reloadable, SkillConfig<CloudBridge>
{
    private static CloudBridgeConfig instance;
    private Integer[] length;
    private Integer[] duration;
    private int cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public CloudBridgeConfig() {
        this.length = new Integer[] { 5, 5, 7, 9, 9 };
        this.duration = new Integer[] { 3000, 7000, 7000, 7000, 10000 };
        this.cooldown = 30000;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041e\u0431\u043b\u0430\u0447\u043d\u044b\u0439 \u043c\u043e\u0441\u0442</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c <level></gold>", "", "<green>\u0421\u041f\u041e\u0421\u041e\u0411\u041d\u041e\u0421\u0422\u042c. </green><white>\u0421\u043e\u0437\u0434\u0430\u0439\u0442\u0435 \u043e\u0431\u043b\u0430\u043a\u043e</white>", "<white>\u043f\u0435\u0440\u0435\u0434 \u0432\u0430\u0448\u0438\u043c\u0438 \u043d\u043e\u0433\u0430\u043c\u0438, \u043f\u043e \u043a\u043e\u0442\u043e\u0440\u043e\u043c\u0443 \u043c\u043e\u0436\u043d\u043e</white>", "<white>\u043f\u0435\u0440\u0435\u043c\u0435\u0449\u0430\u0442\u044c\u0441\u044f \u043f\u0440\u0435\u043e\u0434\u043e\u043b\u0435\u0432\u0430\u044f \u043f\u0440\u0435\u043f\u044f\u0442\u0441\u0442\u0432\u0438\u044f.</white>", "", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u041f\u0435\u0440\u0435\u0434 \u0441\u043e\u0431\u043e\u0439", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua><duration> \u0441\u0435\u043a." }), 10000);
        this.modelDataIfNotLearned = 10018;
    }
    
    public static CloudBridgeConfig getInstance() {
        if (CloudBridgeConfig.instance == null) {
            load();
        }
        return CloudBridgeConfig.instance;
    }
    
    private static void load() {
        CloudBridgeConfig.instance = (CloudBridgeConfig)ProjectKorra.getYmlConfigManager().load("config/elements/air/cloud-bridge", (Class)CloudBridgeConfig.class);
    }
    
    public int getLength(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "length", this.length);
    }
    
    public int getDuration(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "duration", this.duration);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public SkillType getSkillType() {
        return SkillType.B;
    }
    
    public Class<CloudBridge> getSkillClass() {
        return CloudBridge.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("length", this.getLength(level)).add("duration", this.getDuration(level) / 1000).add("cooldown", this.getCooldown() / 1000L);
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
