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
import com.projectkorra.projectkorra.firebending.elementcraft.FireRocket;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class FireRocketConfig extends YmlConfig implements Reloadable, SkillConfig<FireRocket>
{
    private static FireRocketConfig instance;
    private Integer[] radius;
    private Integer[] fireSeconds;
    private int cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public FireRocketConfig() {
        this.radius = new Integer[] { 1, 2, 2, 2, 3 };
        this.fireSeconds = new Integer[] { 2, 2, 4, 6, 6 };
        this.cooldown = 15000;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041f\u0440\u044b\u0436\u043e\u043a \u0441 \u043f\u043e\u0434\u0436\u043e\u0433\u043e\u043c</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u0412\u044b \u043f\u043e\u0434\u043f\u0440\u044b\u0433\u043d\u0438\u0442\u0435 \u0438</white>", "<white>\u043f\u043e\u0434\u043e\u0436\u0436\u0435\u0442\u0435 \u0437\u0435\u043c\u043b\u044e \u0432 \u043d\u0435\u0431\u043e\u043b\u044c\u0448\u043e\u0439 \u0437\u043e\u043d\u0435 \u043f\u043e\u0434 \u0441\u043e\u0431\u043e\u0439.</white>", "<white>\u0420\u0430\u0437\u043c\u0435\u0440 \u0437\u043e\u043d\u044b \u0443\u0432\u0435\u043b\u0438\u0447\u0438\u0432\u0430\u0435\u0442\u0441\u044f \u0441 \u043f\u0440\u043e\u043a\u0430\u0447\u043a\u043e\u0439!</white>", "", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u041f\u043e\u0434 \u0441\u043e\u0431\u043e\u0439", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua>\u041c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u043e", "<aqua>\u2622\ufe0f <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b \u0413\u043e\u0440\u0435\u043d\u0438\u0435 <aqua><fireseconds> \u0441\u0435\u043a." }), 10008);
        this.modelDataIfNotLearned = 10026;
    }
    
    public static FireRocketConfig getInstance() {
        if (FireRocketConfig.instance == null) {
            load();
        }
        return FireRocketConfig.instance;
    }
    
    private static void load() {
        FireRocketConfig.instance = (FireRocketConfig)ProjectKorra.getYmlConfigManager().load("config/elements/fire/fire-rocket", (Class)FireRocketConfig.class);
    }
    
    public int getRadius(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "radius", this.radius);
    }
    
    public int getFireSeconds(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "fire-seconds", this.fireSeconds);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public SkillType getSkillType() {
        return SkillType.B;
    }
    
    public Class<FireRocket> getSkillClass() {
        return FireRocket.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("radius", this.getRadius(level)).add("cooldown", this.getCooldown() / 1000L).add("fireseconds", this.getFireSeconds(level));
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
