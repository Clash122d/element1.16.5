// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.fire;

import lombok.Generated;
import java.util.Optional;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.HashMap;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.locale.MessageArr;
import java.util.Map;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.firebending.elementcraft.FireUnity;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class FireUnityConfig extends YmlConfig implements Reloadable, SkillConfig<FireUnity>
{
    private static FireUnityConfig instance;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    @JsonProperty("upgrade-item-descriptions")
    private final Map<Integer, MessageArr> upgradeItemDescriptions;
    
    public FireUnityConfig() {
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0415\u0434\u0438\u043d\u0441\u0442\u0432\u043e \u0441 \u043e\u0433\u043d\u0435\u043c</dark_purple>"), new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 1</gold> <level1>\u0412 \u0442\u0435\u043c\u043d\u043e\u0442\u0435 \u0440\u044f\u0434\u043e\u043c \u0441 \u0432\u0430\u043c\u0438, \u0432\u0441\u0435\u0433\u0434\u0430", "<level1>\u0431\u0443\u0434\u0435\u0442 \u043f\u043e\u044f\u0432\u043b\u044f\u0442\u044c\u0441\u044f \u0438\u0441\u0442\u043e\u0447\u043d\u0438\u043a \u0441\u0432\u0435\u0442\u0430.", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 2</gold> <level2>\u0417\u0432\u0435\u0440\u0438 \u0443\u0431\u0438\u0442\u044b\u0435 \u0432\u0430\u0448\u0438\u043c\u0438 \u043e\u0433\u043d\u0435\u043d\u043d\u044b\u043c\u0438", "<level2>\u0430\u0442\u0430\u043a\u0430\u043c\u0438 \u0430\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u043f\u043e\u0434\u0436\u0430\u0440\u0435\u043d\u044b.", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 3</gold> <level3>\u0412\u0441\u0435 \u0432\u044b\u043f\u0443\u0449\u0435\u043d\u043d\u044b\u0435 \u0432\u0430\u043c\u0438", "<level3>\u0442\u0435\u043f\u0435\u0440\u044c \u0433\u043e\u0440\u044f\u0442 \u043e\u0442 \u0432\u0430\u0448\u0435\u0433\u043e \u043e\u0433\u043d\u044f.", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 4</gold> <level4>\u041f\u0435\u0447\u0438 \u043a\u043e\u0442\u043e\u0440\u044b\u0435 \u0432\u044b", "<level4>\u0443\u0441\u0442\u0430\u043d\u0430\u0432\u043b\u0438\u0432\u0430\u0435\u0442\u0435, \u0432\u0441\u0435\u0433\u0434\u0430 \u0440\u0430\u0431\u043e\u0442\u0430\u044e\u0442 \u0431\u044b\u0441\u0442\u0440\u0435\u0435.", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 5</gold> <level5>\u0412\u044b \u043f\u043e\u043b\u0443\u0447\u0430\u0435\u0442\u0435 \u0432\u0440\u0435\u043c\u0435\u043d\u043d\u0443\u044e", "<level5>\u0443\u0441\u0442\u043e\u0439\u0447\u0438\u0432\u043e\u0441\u0442\u044c \u043a \u0433\u043e\u0440\u0435\u043d\u0438\u044e \u0432 \u043b\u0430\u0432\u0435" }), 10008);
        this.modelDataIfNotLearned = 10026;
        this.upgradeItemDescriptions = new HashMap<Integer, MessageArr>() {
            {
                this.put(1, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 1</gold> <level1>\u0412 \u0442\u0435\u043c\u043d\u043e\u0442\u0435 \u0440\u044f\u0434\u043e\u043c \u0441 \u0432\u0430\u043c\u0438, \u0432\u0441\u0435\u0433\u0434\u0430", "<level1>\u0431\u0443\u0434\u0435\u0442 \u043f\u043e\u044f\u0432\u043b\u044f\u0442\u044c\u0441\u044f \u0438\u0441\u0442\u043e\u0447\u043d\u0438\u043a \u0441\u0432\u0435\u0442\u0430." }));
                this.put(2, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 2</gold><level2> \u0417\u0432\u0435\u0440\u0438 \u0443\u0431\u0438\u0442\u044b\u0435 \u0432\u0430\u0448\u0438\u043c\u0438 \u043e\u0433\u043d\u0435\u043d\u043d\u044b\u043c\u0438", "<level2>\u0430\u0442\u0430\u043a\u0430\u043c\u0438 \u0430\u0432\u0442\u043e\u043c\u0430\u0442\u0438\u0447\u0435\u0441\u043a\u0438 \u043f\u043e\u0434\u0436\u0430\u0440\u0435\u043d\u044b." }));
                this.put(3, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 3</gold><level3> \u0412\u0441\u0435 \u0432\u044b\u043f\u0443\u0449\u0435\u043d\u043d\u044b\u0435 \u0432\u0430\u043c\u0438", "<level3>\u0442\u0435\u043f\u0435\u0440\u044c \u0433\u043e\u0440\u044f\u0442 \u043e\u0442 \u0432\u0430\u0448\u0435\u0433\u043e \u043e\u0433\u043d\u044f." }));
                this.put(4, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 4</gold><level4> \u041f\u0435\u0447\u0438 \u043a\u043e\u0442\u043e\u0440\u044b\u0435 \u0432\u044b", "<level4>\u0443\u0441\u0442\u0430\u043d\u0430\u0432\u043b\u0438\u0432\u0430\u0435\u0442\u0435, \u0432\u0441\u0435\u0433\u0434\u0430 \u0440\u0430\u0431\u043e\u0442\u0430\u044e\u0442 \u0431\u044b\u0441\u0442\u0440\u0435\u0435." }));
                this.put(5, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 5</gold><level5> \u0412\u044b \u043f\u043e\u043b\u0443\u0447\u0430\u0435\u0442\u0435 \u0432\u0440\u0435\u043c\u0435\u043d\u043d\u0443\u044e", "<level5>\u0443\u0441\u0442\u043e\u0439\u0447\u0438\u0432\u043e\u0441\u0442\u044c \u043a \u0433\u043e\u0440\u0435\u043d\u0438\u044e \u0432 \u043b\u0430\u0432\u0435" }));
            }
        };
    }
    
    public static FireUnityConfig getInstance() {
        if (FireUnityConfig.instance == null) {
            load();
        }
        return FireUnityConfig.instance;
    }
    
    private static void load() {
        FireUnityConfig.instance = (FireUnityConfig)ProjectKorra.getYmlConfigManager().load("config/elements/fire/fire-unity", (Class)FireUnityConfig.class);
    }
    
    public SkillType getSkillType() {
        return SkillType.C;
    }
    
    public Class<FireUnity> getSkillClass() {
        return FireUnity.class;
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
