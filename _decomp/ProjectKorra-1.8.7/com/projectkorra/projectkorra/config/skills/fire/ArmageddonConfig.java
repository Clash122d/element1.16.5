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
import com.projectkorra.projectkorra.firebending.elementcraft.Armageddon;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class ArmageddonConfig extends YmlConfig implements Reloadable, SkillConfig<Armageddon>
{
    private static ArmageddonConfig instance;
    private Integer[] damage;
    private Integer[] fallDelay;
    private int cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public ArmageddonConfig() {
        this.damage = new Integer[] { 10, 10, 12, 14, 16 };
        this.fallDelay = new Integer[] { 4000, 3000, 3000, 3000, 3000 };
        this.cooldown = 120000;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0410\u0440\u043c\u0430\u0433\u0435\u0434\u0434\u043e\u043d</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0423\u041b\u042c\u0422\u0410. </green><white>\u0421\u043c\u043e\u0442\u0440\u0438\u0442\u0435 \u043d\u0430 \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u0430,</white>", "<white>\u0447\u0442\u043e\u0431\u044b \u043e\u0431\u0440\u0443\u0448\u0438\u0442\u044c \u043d\u0430 \u0435\u0433\u043e \u0433\u043e\u043b\u043e\u0432\u0443 \u0433\u0438\u0433\u0430\u043d\u0442\u0441\u043a\u0438\u0439</white>", "<white>\u043e\u0433\u043d\u0435\u043d\u043d\u044b\u0439 \u0448\u0430\u0440. \u0411\u0443\u0434\u0435\u0442 \u0431\u043e\u043b\u044c\u043d\u043e!</white>", "", "<aqua>\u2620\ufe0f <white>\u0423\u0440\u043e\u043d <aqua><damage> \u0435\u0434.", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0414\u0430\u043b\u044c\u043d\u044f\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua>3 \u0441\u0435\u043a.", "", "<dark_red>\u041a\u0430\u0436\u0434\u043e\u0435 \u043f\u0440\u0438\u043c\u0435\u043d\u0435\u043d\u0438\u0435 \u0443\u043b\u044c\u0442\u044b \u0442\u0440\u0430\u0442\u0438\u0442 30 \u0443\u0440.</dark_red>", "<dark_red>\u043e\u043f\u044b\u0442\u0430 \u0438 \u043d\u0430\u043a\u043b\u0430\u0434\u044b\u0432\u0430\u0435\u0442 \u043e\u0431\u0449\u0435\u0435 \u0434\u043b\u044f \u0443\u043b\u044c\u0442 \u041a\u0414.</dark_red>" }), 10008);
        this.modelDataIfNotLearned = 10026;
    }
    
    public static ArmageddonConfig getInstance() {
        if (ArmageddonConfig.instance == null) {
            load();
        }
        return ArmageddonConfig.instance;
    }
    
    private static void load() {
        ArmageddonConfig.instance = (ArmageddonConfig)ProjectKorra.getYmlConfigManager().load("config/elements/fire/armageddon", (Class)ArmageddonConfig.class);
    }
    
    public int getDamage(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "damage", this.damage);
    }
    
    public int getFallDelay(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "fall-delay", this.fallDelay);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public SkillType getSkillType() {
        return SkillType.U;
    }
    
    public Class<Armageddon> getSkillClass() {
        return Armageddon.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("damage", this.getDamage(level)).add("cooldown", this.getCooldown() / 1000L).add("falldelay", this.getFallDelay(level) / 1000);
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
