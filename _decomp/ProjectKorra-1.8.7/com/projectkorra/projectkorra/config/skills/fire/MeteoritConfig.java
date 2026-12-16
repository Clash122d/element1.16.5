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
import com.projectkorra.projectkorra.firebending.elementcraft.Meteorit;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class MeteoritConfig extends YmlConfig implements Reloadable, SkillConfig<Meteorit>
{
    private static MeteoritConfig instance;
    private Integer[] damage;
    private int cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public MeteoritConfig() {
        this.damage = new Integer[] { 4, 5, 6, 7, 8 };
        this.cooldown = 30000;
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u041c\u0435\u0442\u0435\u043e\u0440\u0438\u0442</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u041f\u0440\u0438\u0437\u043e\u0432\u0438\u0442\u0435 \u043c\u0435\u0442\u0435\u043e\u0440\u0438\u0442, \u043a\u043e\u0442\u043e\u0440\u044b\u0439</white>", "<white>\u0432\u0437\u043e\u0440\u0432\u0435\u0442 \u0437\u0435\u043c\u043b\u044e, \u043d\u0430\u043d\u0435\u0441\u0435\u0442 \u0443\u0440\u043e\u043d \u0438 \u043e\u0442\u0431\u0440\u043e\u0441\u0438\u0442</white>", "<white>\u0432\u0441\u0435\u0445 \u0432\u0440\u0430\u0433\u043e\u0432 \u0432 \u043c\u0435\u0441\u0442\u0435 \u043f\u043e\u043f\u0430\u0434\u0430\u043d\u0438\u044f.</white>", "", "<aqua>\u2620\ufe0f <white>\u0423\u0440\u043e\u043d <aqua><damage> \u0435\u0434.", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0414\u0430\u043b\u044c\u043d\u044f\u044f", "<aqua>\u25b6\ufe0f\u25b6\ufe0f <white>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u231a\ufe0f <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua>\u041c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u043e" }), 10008);
        this.modelDataIfNotLearned = 10026;
    }
    
    public static MeteoritConfig getInstance() {
        if (MeteoritConfig.instance == null) {
            load();
        }
        return MeteoritConfig.instance;
    }
    
    private static void load() {
        MeteoritConfig.instance = (MeteoritConfig)ProjectKorra.getYmlConfigManager().load("config/elements/fire/meteorit", (Class)MeteoritConfig.class);
    }
    
    public int getDamage(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "damage", this.damage);
    }
    
    public long getCooldown() {
        return this.cooldown;
    }
    
    public SkillType getSkillType() {
        return SkillType.F;
    }
    
    public Class<Meteorit> getSkillClass() {
        return Meteorit.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("damage", this.getDamage(level)).add("cooldown", this.getCooldown() / 1000L);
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
