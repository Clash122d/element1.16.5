// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.water;

import lombok.Generated;
import java.util.Optional;
import ru.cwcode.tkach.locale.Placeholder;
import ru.cwcode.tkach.locale.Placeholders;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.HashMap;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.locale.MessageArr;
import java.util.Map;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.waterbending.elementcraft.WaterUnity;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class WaterUnityConfig extends YmlConfig implements Reloadable, SkillConfig<WaterUnity>
{
    private static WaterUnityConfig instance;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    @JsonProperty("upgrade-item-descriptions")
    private final Map<Integer, MessageArr> upgradeItemDescriptions;
    
    public WaterUnityConfig() {
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0415\u0434\u0438\u043d\u0441\u0442\u0432\u043e \u0441 \u0432\u043e\u0434\u043e\u0439</dark_purple>"), new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 1</gold> <level1>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c \u0432\u0430\u0448\u0435\u0433\u043e \u043f\u043b\u0430\u0432\u0430\u043d\u0438\u044f", "<level1>\u0432 \u0432\u043e\u0434\u0435, \u043d\u0430\u0432\u0441\u0435\u0433\u0434\u0430 \u0443\u0432\u0435\u043b\u0438\u0447\u0438\u0432\u0430\u0435\u0442\u0441\u044f.", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 2</gold> <level2>\u0412\u044b \u043d\u0430\u0432\u0441\u0435\u0433\u0434\u0430 \u043f\u043e\u043b\u0443\u0447\u0430\u0435\u0442\u0435", "<level2>\u043c\u043e\u0440\u0441\u043a\u043e\u0435 \u0437\u0440\u0435\u043d\u0438\u0435 \u043f\u043e\u0434 \u0432\u043e\u0434\u043e\u0439.", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 3</gold> <level3>\u0412\u044b \u043c\u0435\u0434\u043b\u0435\u043d\u043d\u0435\u0435 \u0440\u0430\u0441\u0445\u043e\u0434\u0443\u0435\u0442\u0435", "<level3>\u0432\u043e\u0437\u0434\u0443\u0445 \u043f\u0440\u0438 \u043f\u043b\u0430\u0432\u0430\u043d\u0438\u0438 \u043f\u043e\u0434 \u0432\u043e\u0434\u043e\u0439.", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 4</gold> <level4>\u0412\u044b \u043d\u0430\u043f\u043e\u043b\u043d\u044f\u0435\u0442\u0435 \u0431\u0443\u0442\u044b\u043b\u044c\u043a\u0438 \u0432\u043e\u0434\u043e\u0439", "<level4>\u043f\u0440\u044f\u043c\u043e \u0438\u0437 \u0432\u043e\u0437\u0434\u0443\u0445\u0430, \u043a\u043b\u0438\u043a\u0430\u044f \u043f\u043e \u043d\u0435\u043c\u0443.", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 5</gold> <level5>\u0412\u044b \u043f\u043e\u043b\u0443\u0447\u0430\u0435\u0442\u0435 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c", "<level5>\u0440\u044b\u0431\u0430\u0447\u0438\u0442\u044c \u043f\u0443\u0441\u0442\u044b\u043c\u0438 \u0440\u0443\u043a\u0430\u043c\u0438, \u0431\u0435\u0437 \u0443\u0434\u043e\u0447\u043a\u0438." }), 10016);
        this.modelDataIfNotLearned = 10034;
        this.upgradeItemDescriptions = new HashMap<Integer, MessageArr>() {
            {
                this.put(1, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 1</gold> <level1>\u0421\u043a\u043e\u0440\u043e\u0441\u0442\u044c \u0432\u0430\u0448\u0435\u0433\u043e \u043f\u043b\u0430\u0432\u0430\u043d\u0438\u044f", "<level1>\u0432 \u0432\u043e\u0434\u0435, \u043d\u0430\u0432\u0441\u0435\u0433\u0434\u0430 \u0443\u0432\u0435\u043b\u0438\u0447\u0438\u0432\u0430\u0435\u0442\u0441\u044f." }));
                this.put(2, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 2</gold> <level2>\u0412\u044b \u043d\u0430\u0432\u0441\u0435\u0433\u0434\u0430 \u043f\u043e\u043b\u0443\u0447\u0430\u0435\u0442\u0435", "<level2>\u043c\u043e\u0440\u0441\u043a\u043e\u0435 \u0437\u0440\u0435\u043d\u0438\u0435 \u043f\u043e\u0434 \u0432\u043e\u0434\u043e\u0439." }));
                this.put(3, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 3</gold> <level3>\u0412\u044b \u043c\u0435\u0434\u043b\u0435\u043d\u043d\u0435\u0435 \u0440\u0430\u0441\u0445\u043e\u0434\u0443\u0435\u0442\u0435", "<level3>\u0432\u043e\u0437\u0434\u0443\u0445 \u043f\u0440\u0438 \u043f\u043b\u0430\u0432\u0430\u043d\u0438\u0438 \u043f\u043e\u0434 \u0432\u043e\u0434\u043e\u0439." }));
                this.put(4, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 4</gold> <level4>\u0412\u044b \u043d\u0430\u043f\u043e\u043b\u043d\u044f\u0435\u0442\u0435 \u0431\u0443\u0442\u044b\u043b\u044c\u043a\u0438 \u0432\u043e\u0434\u043e\u0439", "<level4>\u043f\u0440\u044f\u043c\u043e \u0438\u0437 \u0432\u043e\u0437\u0434\u0443\u0445\u0430, \u043a\u043b\u0438\u043a\u0430\u044f \u043f\u043e \u043d\u0435\u043c\u0443." }));
                this.put(5, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 5</gold> <level5>\u0412\u044b \u043f\u043e\u043b\u0443\u0447\u0430\u0435\u0442\u0435 \u0441\u043f\u043e\u0441\u043e\u0431\u043d\u043e\u0441\u0442\u044c", "<level5>\u0440\u044b\u0431\u0430\u0447\u0438\u0442\u044c \u043f\u0443\u0441\u0442\u044b\u043c\u0438 \u0440\u0443\u043a\u0430\u043c\u0438, \u0431\u0435\u0437 \u0443\u0434\u043e\u0447\u043a\u0438." }));
            }
        };
    }
    
    public static WaterUnityConfig getInstance() {
        if (WaterUnityConfig.instance == null) {
            load();
        }
        return WaterUnityConfig.instance;
    }
    
    private static void load() {
        WaterUnityConfig.instance = (WaterUnityConfig)ProjectKorra.getYmlConfigManager().load("config/elements/water/water-unity", (Class)WaterUnityConfig.class);
    }
    
    public SkillType getSkillType() {
        return SkillType.C;
    }
    
    public Class<WaterUnity> getSkillClass() {
        return WaterUnity.class;
    }
    
    public Placeholders getPlaceholders(final int level) {
        return Placeholder.add("level", (level == 0) ? "\u043d\u0435 \u0438\u0437\u0443\u0447\u0435\u043d\u043e" : String.valueOf(level)).add("level1", (level >= 1) ? "<white>" : "<gray>").add("level2", (level >= 2) ? "<white>" : "<gray>").add("level3", (level >= 3) ? "<white>" : "<gray>").add("level4", (level >= 4) ? "<white>" : "<gray>").add("level5", (level >= 5) ? "<white>" : "<gray>");
    }
    
    public Optional<MessageArr> getUpgradeItemDescription(final int level) {
        return Optional.ofNullable(this.upgradeItemDescriptions.get(level));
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
    
    @Generated
    public Map<Integer, MessageArr> getUpgradeItemDescriptions() {
        return this.upgradeItemDescriptions;
    }
}
