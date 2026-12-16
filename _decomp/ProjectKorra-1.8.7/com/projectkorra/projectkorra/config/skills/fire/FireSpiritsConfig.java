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
import com.projectkorra.projectkorra.firebending.elementcraft.FireSpirits;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class FireSpiritsConfig extends YmlConfig implements Reloadable, SkillConfig<FireSpirits>
{
    private static FireSpiritsConfig instance;
    private Integer[] damagePerShot;
    private Integer[] knockback;
    private int cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public FireSpiritsConfig() {
        this.damagePerShot = new Integer[] { 1, 2, 3, 3, 3 };
        this.knockback = new Integer[] { 0, 0, 0, 2, 4 };
        this.cooldown = 80000;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041e\u0433\u043d\u0435\u043d\u043d\u044b\u0439 \u0434\u0443\u0445</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u041f\u0415\u0422\u042b. </green><white>\u041f\u0440\u0438\u0437\u043e\u0432\u0438\u0442\u0435 \u0434\u0443\u0445\u0430 \u043e\u0433\u043d\u044f \u043d\u0430 \u0441\u0432\u043e\u044e</white>", "<white>\u0441\u0442\u043e\u0440\u043e\u043d\u0443, \u0447\u0442\u043e\u0431\u044b \u043e\u043d \u0430\u0442\u0430\u043a\u043e\u0432\u0430\u043b \u0432\u0430\u0448\u0438\u0445</white>", "<white>\u0432\u0440\u0430\u0433\u043e\u0432 \u043d\u0430 \u043d\u0435\u0431\u043e\u043b\u044c\u0448\u043e\u043c \u0440\u0430\u0441\u0441\u0442\u043e\u044f\u043d\u0438\u0438 \u043e\u0442 \u0441\u0435\u0431\u044f.</white>", "<white>\u041e\u0442\u043b\u0438\u0447\u043d\u043e \u043f\u0440\u0438\u043a\u0440\u043e\u0435\u0442 \u0441\u043f\u0438\u043d\u0443 \u0432 \u043f\u0435\u0449\u0435\u0440\u0430\u0445.</white>", "", "<aqua>\u2620\ufe0f <white>\u0423\u0440\u043e\u043d <aqua><damagePerShot> \u0435\u0434.", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua>30 \u0441\u0435\u043a." }), 10008);
        this.modelDataIfNotLearned = 10026;
    }
    
    public static FireSpiritsConfig getInstance() {
        if (FireSpiritsConfig.instance == null) {
            load();
        }
        return FireSpiritsConfig.instance;
    }
    
    private static void load() {
        FireSpiritsConfig.instance = (FireSpiritsConfig)ProjectKorra.getYmlConfigManager().load("config/elements/fire/fire-spirits", (Class)FireSpiritsConfig.class);
    }
    
    public int getDamagePerShot(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "damage-per-shot", this.damagePerShot);
    }
    
    public int getKnockback(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "knockback", this.knockback);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public SkillType getSkillType() {
        return SkillType.H;
    }
    
    public Class<FireSpirits> getSkillClass() {
        return FireSpirits.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("damagePerShot", this.getDamagePerShot(level)).add("cooldown", this.getCooldown() / 1000L).add("knockback", (this.getKnockback(level) >= 0) ? this.getKnockback(level) : 1);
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
