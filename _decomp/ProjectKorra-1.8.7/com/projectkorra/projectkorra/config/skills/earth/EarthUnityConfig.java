// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills.earth;

import lombok.Generated;
import java.util.Optional;
import com.projectkorra.projectkorra.data.skill.SkillType;
import com.projectkorra.projectkorra.ProjectKorra;
import java.util.HashMap;
import ru.cwcode.tkach.locale.Message;
import org.bukkit.Material;
import ru.cwcode.tkach.locale.MessageArr;
import java.util.Map;
import ru.elementcraft.commons.__libraries__.com.fasterxml.jackson.annotation.JsonProperty;
import ru.cwcode.tkach.locale.paper.data.ItemData;
import com.projectkorra.projectkorra.earthbending.elementcraft.EarthUnity;
import com.projectkorra.projectkorra.config.skills.SkillConfig;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class EarthUnityConfig extends YmlConfig implements Reloadable, SkillConfig<EarthUnity>
{
    private static EarthUnityConfig instance;
    @JsonProperty("item-data")
    private ItemData itemData;
    @JsonProperty("model-data-if-not-learned")
    private int modelDataIfNotLearned;
    @JsonProperty("upgrade-item-descriptions")
    private final Map<Integer, MessageArr> upgradeItemDescriptions;
    
    public EarthUnityConfig() {
        this.itemData = new ItemData(Material.PAPER, new Message("<dark_purple>\u0415\u0434\u0438\u043d\u0441\u0442\u0432\u043e \u0441 \u0437\u0435\u043c\u043b\u0435\u0439</dark_purple>"), new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 1</gold> <level1>\u0412\u044b \u043d\u0430\u0432\u0441\u0435\u0433\u0434\u0430 \u043f\u043e\u043b\u0443\u0447\u0430\u0435\u0442\u0435", "<level1>\u043f\u043b\u044e\u0441 1 \u043a \u043b\u044e\u0431\u043e\u0439 \u0441\u043a\u043e\u0440\u043e\u0441\u0442\u0438 \u043a\u043e\u043f\u0430\u043d\u0438\u044f.", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 2</gold> <level2>\u0423\u0432\u0435\u043b\u0438\u0447\u0438\u0432\u0430\u0435\u0442 \u0432\u0430\u0448\u0443 \u0432\u044b\u0436\u0438\u0432\u0430\u0435\u043c\u043e\u0441\u0442\u044c,", "<level2>\u0435\u0441\u043b\u0438 \u0432\u044b \u0437\u0430\u0441\u0442\u0440\u044f\u043b\u0438 \u0438\u043b\u0438 \u0432\u0430\u0441 \u0437\u0430\u0432\u0430\u043b\u0438\u043b\u043e \u043f\u0435\u0441\u043a\u043e\u043c.", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 3</gold> <level3>\u0412\u044b \u043d\u0430\u0432\u0441\u0435\u0433\u0434\u0430 \u043f\u043e\u043b\u0443\u0447\u0430\u0435\u0442\u0435", "<level3>\u043f\u043b\u044e\u0441 1 \u043a \u0443\u0434\u0430\u0447\u0435 \u043d\u0430 \u043b\u044e\u0431\u043e\u043c \u0438\u043d\u0441\u0442\u0440\u0443\u043c\u0435\u043d\u0442\u0435.", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 4</gold> <level4>\u041f\u043e\u0441\u0430\u0436\u0435\u043d\u043d\u044b\u0439 \u0432\u0430\u043c\u0438 \u0441\u0430\u0436\u0435\u043d\u0435\u0446", "<level4>\u043b\u044e\u0431\u043e\u0433\u043e \u0434\u0435\u0440\u0435\u0432\u0430 \u0432\u044b\u0440\u0430\u0441\u0442\u0430\u0435\u0442 \u043c\u043e\u043c\u0435\u043d\u0442\u0430\u043b\u044c\u043d\u043e.", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 5</gold> <level5>\u0412\u044b \u043d\u0430\u0432\u0441\u0435\u0433\u0434\u0430 \u043f\u043e\u043b\u0443\u0447\u0430\u0435\u0442\u0435", "<level5>\u043f\u043e\u0432\u044b\u0448\u0435\u043d\u0438\u0435 \u0441\u043e\u043f\u0440\u043e\u0442\u0438\u0432\u043b\u0435\u043d\u0438\u044e \u0437\u0430\u043c\u0435\u0434\u043b\u0435\u043d\u0438\u044f." }), 10005);
        this.modelDataIfNotLearned = 10023;
        this.upgradeItemDescriptions = new HashMap<Integer, MessageArr>() {
            {
                this.put(1, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 1</gold><level1> \u0412\u044b \u043d\u0430\u0432\u0441\u0435\u0433\u0434\u0430 \u043f\u043e\u043b\u0443\u0447\u0430\u0435\u0442\u0435", "<level1>\u043f\u043b\u044e\u0441 1 \u043a \u043b\u044e\u0431\u043e\u0439 \u0441\u043a\u043e\u0440\u043e\u0441\u0442\u0438 \u043a\u043e\u043f\u0430\u043d\u0438\u044f." }));
                this.put(2, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 2</gold><level2> \u0423\u0432\u0435\u043b\u0438\u0447\u0438\u0432\u0430\u0435\u0442 \u0432\u0430\u0448\u0443 \u0432\u044b\u0436\u0438\u0432\u0430\u0435\u043c\u043e\u0441\u0442\u044c,", "<level2>\u0435\u0441\u043b\u0438 \u0432\u044b \u0437\u0430\u0441\u0442\u0440\u044f\u043b\u0438 \u0438\u043b\u0438 \u0432\u0430\u0441 \u0437\u0430\u0432\u0430\u043b\u0438\u043b\u043e \u043f\u0435\u0441\u043a\u043e\u043c." }));
                this.put(3, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 3</gold><level3> \u0412\u044b \u043d\u0430\u0432\u0441\u0435\u0433\u0434\u0430 \u043f\u043e\u043b\u0443\u0447\u0430\u0435\u0442\u0435", "<level3>\u043f\u043b\u044e\u0441 1 \u043a \u0443\u0434\u0430\u0447\u0435 \u043d\u0430 \u043b\u044e\u0431\u043e\u043c \u0438\u043d\u0441\u0442\u0440\u0443\u043c\u0435\u043d\u0442\u0435." }));
                this.put(4, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 4</gold><level4> \u041f\u043e\u0441\u0430\u0436\u0435\u043d\u043d\u044b\u0439 \u0432\u0430\u043c\u0438 \u0441\u0430\u0436\u0435\u043d\u0435\u0446", "<level4>\u043b\u044e\u0431\u043e\u0433\u043e \u0434\u0435\u0440\u0435\u0432\u0430 \u0432\u044b\u0440\u0430\u0441\u0442\u0430\u0435\u0442 \u043c\u043e\u043c\u0435\u043d\u0442\u0430\u043b\u044c\u043d\u043e." }));
                this.put(5, new MessageArr(new String[] { "<green>\u041f\u0430\u0441\u0441\u0438\u0432\u043a\u0430. </green>", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c: <level></gold>", "", "<gold>\u0423\u0440\u043e\u0432\u0435\u043d\u044c 5</gold><level5> \u0412\u044b \u043d\u0430\u0432\u0441\u0435\u0433\u0434\u0430 \u043f\u043e\u043b\u0443\u0447\u0430\u0435\u0442\u0435", "<level5>\u043f\u043e\u0432\u044b\u0448\u0435\u043d\u0438\u0435 \u0441\u043e\u043f\u0440\u043e\u0442\u0438\u0432\u043b\u0435\u043d\u0438\u044e \u0437\u0430\u043c\u0435\u0434\u043b\u0435\u043d\u0438\u044f." }));
            }
        };
    }
    
    public static EarthUnityConfig getInstance() {
        if (EarthUnityConfig.instance == null) {
            load();
        }
        return EarthUnityConfig.instance;
    }
    
    private static void load() {
        EarthUnityConfig.instance = (EarthUnityConfig)ProjectKorra.getYmlConfigManager().load("config/elements/earth/earth-unity", (Class)EarthUnityConfig.class);
    }
    
    public SkillType getSkillType() {
        return SkillType.C;
    }
    
    public Class<EarthUnity> getSkillClass() {
        return EarthUnity.class;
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
