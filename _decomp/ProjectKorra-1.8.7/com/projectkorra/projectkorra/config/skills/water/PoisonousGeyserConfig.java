// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.water;

import lombok.Generated;
import ru.cwcode.tkach.locale.Placeholders;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.locale.MessageArr;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.waterbending.elementcraft.PoisonousGeyser;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class PoisonousGeyserConfig extends YmlConfig implements Reloadable, SkillConfig<PoisonousGeyser>
{
    private static PoisonousGeyserConfig instance;
    private Integer[] poisonTicks;
    private Integer[] cooldown;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    
    public PoisonousGeyserConfig() {
        this.poisonTicks = new Integer[] { 40, 80, 120, 120, 120 };
        this.cooldown = new Integer[] { 40000, 40000, 40000, 30000, 20000 };
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u042f\u0434\u043e\u0432\u0438\u0442\u044b\u0439 \u0413\u0435\u0439\u0437\u0435\u0440</dark_purple>"), new MessageArr(new String[] { "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<green>\u0410\u0422\u0410\u041a\u0410. </green><white>\u0421\u043e\u0437\u0434\u0430\u0439\u0442\u0435 \u044f\u0434\u043e\u0432\u0438\u0442\u044b\u0439 \u0433\u0435\u0439\u0437\u0435\u0440</white>", "<white>\u043f\u043e\u0434 \u043f\u0440\u043e\u0442\u0438\u0432\u043d\u0438\u043a\u043e\u043c \u0440\u044f\u0434\u043e\u043c \u0441 \u0432\u0430\u043c\u0438, \u0447\u0442\u043e\u0431\u044b</white>", "<white>\u043f\u043e\u0434\u0431\u0440\u043e\u0441\u0438\u0442\u044c \u0435\u0433\u043e \u0438 \u043d\u0430\u043b\u043e\u0436\u0438\u0442\u044c \u043e\u0442\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435.</white>", "", "<aqua>\u231b\ufe0f <white>\u041f\u0435\u0440\u0435\u0437\u0430\u0440\u044f\u0434\u043a\u0430 <aqua><cooldown> \u0441\u0435\u043a.", "<aqua>\u299e <white>\u0414\u0438\u0441\u0442\u0430\u043d\u0446\u0438\u044f <aqua>\u0421\u0440\u0435\u0434\u043d\u044f\u044f", "<aqua>\u231a <white>\u0414\u043b\u0438\u0442\u0435\u043b\u044c\u043d\u043e\u0441\u0442\u044c <aqua>\u041c\u0433\u043d\u043e\u0432\u0435\u043d\u043d\u043e", "<aqua>\u2622 <white>\u042d\u0444\u0444\u0435\u043a\u0442\u044b \u041e\u0442\u0440\u0430\u0432\u043b\u0435\u043d\u0438\u0435 <aqua><poisonticks> \u0441\u0435\u043a." }), 10016);
        this.modelDataIfNotLearned = 10034;
    }
    
    public static PoisonousGeyserConfig getInstance() {
        if (PoisonousGeyserConfig.instance == null) {
            load();
        }
        return PoisonousGeyserConfig.instance;
    }
    
    private static void load() {
        PoisonousGeyserConfig.instance = (PoisonousGeyserConfig)ProjectKorra.getYmlConfigManager().load("config/elements/water/poisonousgeyser", (Class)PoisonousGeyserConfig.class);
    }
    
    public int getPoisonTicks(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "poison-ticks", this.poisonTicks);
    }
    
    public long getCooldown(final int level) {
        return ProjectKorra.getSkillUpgradeService().getValue(level, this.getSkillClass(), "cooldown", this.cooldown);
    }
    
    public SkillType getSkillType() {
        return SkillType.E;
    }
    
    public Class<PoisonousGeyser> getSkillClass() {
        return PoisonousGeyser.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return super.getPlaceholders(level).add("poisonTicks", this.getPoisonTicks(level) / 20).add("cooldown", this.getCooldown(level) / 1000L);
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
