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
import com.projectkorra.projectkorra.firebending.elementcraft.FireBullet;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class FireBulletConfig extends YmlConfig implements Reloadable, SkillConfig<FireBullet>
{
    private static FireBulletConfig instance;
    private Integer[] damage;
    private Integer[] fireTicks;
    private int cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public FireBulletConfig() {
        this.damage = new Integer[] { 3, 4, 5, 6, 6 };
        this.fireTicks = new Integer[] { 20, 20, 20, 20, 60 };
        this.cooldown = 15000;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0424\u0430\u0435\u0440\u0431\u043e\u043b</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u041f\u043e\u0440\u0430\u0437\u0438\u0442\u0435 \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u0430</white>", "<white>\u043e\u0433\u043d\u0435\u043d\u043d\u044b\u043c \u0441\u043d\u0430\u0440\u044f\u0434\u043e\u043c \u0438 \u043f\u043e\u0434\u043e\u0436\u0433\u0438\u0442\u0435.</white>", "", "<aqua>\u2620\ufe0f <white>\u0423\u0440\u043e\u043d <aqua><damage> \u0435\u0434.", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0414\u0430\u043b\u044c\u043d\u044f\u044f", "<aqua>\u25b6\ufe0f\u25b6\ufe0f <white>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua>\u041c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u043e", "<aqua>\u2622\ufe0f <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b \u0413\u043e\u0440\u0435\u043d\u0438\u0435 <aqua><fireTicks> \u0441\u0435\u043a." }), 10008);
        this.modelDataIfNotLearned = 10026;
    }
    
    public static FireBulletConfig getInstance() {
        if (FireBulletConfig.instance == null) {
            load();
        }
        return FireBulletConfig.instance;
    }
    
    private static void load() {
        FireBulletConfig.instance = (FireBulletConfig)ProjectKorra.getYmlConfigManager().load("config/elements/fire/fire-bullet", (Class)FireBulletConfig.class);
    }
    
    public int getDamage(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "damage", this.damage);
    }
    
    public int getFireTicks(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "fire-ticks", this.fireTicks);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public SkillType getSkillType() {
        return SkillType.A;
    }
    
    public Class<FireBullet> getSkillClass() {
        return FireBullet.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("damage", this.getDamage(level)).add("cooldown", this.getCooldown() / 1000L).add("fireTicks", this.getFireTicks(level) / 20);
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
