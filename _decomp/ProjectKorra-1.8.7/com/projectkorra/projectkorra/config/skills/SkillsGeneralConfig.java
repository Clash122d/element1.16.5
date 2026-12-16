// 
// Decompiled by Procyon v0.6.0
// 

package com.projectkorra.projectkorra.config.skills;

import lombok.Generated;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonSetter;
import java.util.Iterator;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonGetter;
import java.util.Collection;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import com.projectkorra.projectkorra.data.skill.upgrade.LevelCost;
import java.util.LinkedHashMap;
import com.projectkorra.projectkorra.ProjectKorra;
import ru.cwcode.tkach.locale.Message;
import ru.cwcode.tkach.config.relocate.com.fasterxml.jackson.annotation.JsonProperty;
import com.projectkorra.projectkorra.data.skill.upgrade.LevelData;
import com.projectkorra.projectkorra.data.skill.SkillType;
import java.util.Map;
import ru.cwcode.tkach.config.annotation.Reloadable;
import ru.cwcode.tkach.config.jackson.yaml.YmlConfig;

public class SkillsGeneralConfig extends YmlConfig implements Reloadable
{
    private static SkillsGeneralConfig instance;
    private final Map<SkillType, LevelData> upgrades;
    @JsonProperty("ultimate-skill-cost")
    private int ultimateSkillCost;
    @JsonProperty("custom-model-data-on-cooldown")
    private int customModelDataOnCooldown;
    @JsonProperty("message-to-many-exp-levels-for-upgrade")
    private Message messageNoExpLevelsForUpgrade;
    @JsonProperty("message-to-many-gems-for-upgrade")
    private Message messageNoGemsForUpgrade;
    
    private static void load() {
        SkillsGeneralConfig.instance = (SkillsGeneralConfig)ProjectKorra.getYmlConfigManager().load("config/skills/general", (Class)SkillsGeneralConfig.class);
    }
    
    private SkillsGeneralConfig() {
        this.upgrades = new LinkedHashMap<SkillType, LevelData>();
        this.ultimateSkillCost = 30;
        this.customModelDataOnCooldown = 0;
        this.messageNoExpLevelsForUpgrade = new Message("<red>\u0423 \u0432\u0430\u0441 \u043d\u0435\u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u0443\u0440\u043e\u0432\u043d\u0435\u0439 \u043e\u043f\u044b\u0442\u0430!");
        this.messageNoGemsForUpgrade = new Message("<red>\u0423 \u0432\u0430\u0441 \u043d\u0435\u0434\u043e\u0441\u0442\u0430\u0442\u043e\u0447\u043d\u043e \u0433\u0435\u043c\u043e\u0432!");
        this.upgrades.put(SkillType.A, new LevelData(SkillType.A, 5, new LinkedHashMap<Integer, LevelCost>() {
            {
                this.put(1, new LevelCost(1, 0, 0));
                this.put(2, new LevelCost(2, 3, 1));
                this.put(3, new LevelCost(3, 5, 1));
                this.put(4, new LevelCost(4, 7, 1));
                this.put(5, new LevelCost(5, 10, 1));
            }
        }));
        this.upgrades.put(SkillType.B, new LevelData(SkillType.B, 5, new LinkedHashMap<Integer, LevelCost>() {
            {
                this.put(1, new LevelCost(1, 3, 1));
                this.put(2, new LevelCost(2, 5, 1));
                this.put(3, new LevelCost(3, 7, 1));
                this.put(4, new LevelCost(4, 10, 1));
                this.put(5, new LevelCost(5, 20, 1));
            }
        }));
        this.upgrades.put(SkillType.C, new LevelData(SkillType.C, 5, new LinkedHashMap<Integer, LevelCost>() {
            {
                this.put(1, new LevelCost(1, 5, 1));
                this.put(2, new LevelCost(2, 7, 1));
                this.put(3, new LevelCost(3, 10, 1));
                this.put(4, new LevelCost(4, 20, 1));
                this.put(5, new LevelCost(5, 30, 1));
            }
        }));
        this.upgrades.put(SkillType.D, new LevelData(SkillType.D, 5, new LinkedHashMap<Integer, LevelCost>() {
            {
                this.put(1, new LevelCost(1, 7, 1));
                this.put(2, new LevelCost(2, 10, 1));
                this.put(3, new LevelCost(3, 20, 1));
                this.put(4, new LevelCost(4, 30, 1));
                this.put(5, new LevelCost(5, 40, 1));
            }
        }));
        this.upgrades.put(SkillType.E, new LevelData(SkillType.E, 5, new LinkedHashMap<Integer, LevelCost>() {
            {
                this.put(1, new LevelCost(1, 10, 1));
                this.put(2, new LevelCost(2, 20, 1));
                this.put(3, new LevelCost(3, 30, 1));
                this.put(4, new LevelCost(4, 40, 1));
                this.put(5, new LevelCost(5, 50, 1));
            }
        }));
        this.upgrades.put(SkillType.F, new LevelData(SkillType.F, 5, new LinkedHashMap<Integer, LevelCost>() {
            {
                this.put(1, new LevelCost(1, 20, 1));
                this.put(2, new LevelCost(2, 30, 1));
                this.put(3, new LevelCost(3, 40, 1));
                this.put(4, new LevelCost(4, 50, 1));
                this.put(5, new LevelCost(5, 60, 1));
            }
        }));
        this.upgrades.put(SkillType.G, new LevelData(SkillType.G, 5, new LinkedHashMap<Integer, LevelCost>() {
            {
                this.put(1, new LevelCost(1, 30, 1));
                this.put(2, new LevelCost(2, 40, 1));
                this.put(3, new LevelCost(3, 50, 1));
                this.put(4, new LevelCost(4, 60, 1));
                this.put(5, new LevelCost(5, 70, 1));
            }
        }));
        this.upgrades.put(SkillType.H, new LevelData(SkillType.H, 5, new LinkedHashMap<Integer, LevelCost>() {
            {
                this.put(1, new LevelCost(1, 40, 1));
                this.put(2, new LevelCost(2, 50, 1));
                this.put(3, new LevelCost(3, 60, 1));
                this.put(4, new LevelCost(4, 70, 1));
                this.put(5, new LevelCost(5, 80, 1));
            }
        }));
        this.upgrades.put(SkillType.U, new LevelData(SkillType.U, 5, new LinkedHashMap<Integer, LevelCost>() {
            {
                this.put(1, new LevelCost(1, 50, 1));
                this.put(2, new LevelCost(2, 60, 1));
                this.put(3, new LevelCost(3, 70, 1));
                this.put(4, new LevelCost(4, 80, 1));
                this.put(5, new LevelCost(5, 90, 1));
            }
        }));
    }
    
    public static SkillsGeneralConfig getInstance() {
        if (SkillsGeneralConfig.instance == null) {
            load();
        }
        return SkillsGeneralConfig.instance;
    }
    
    public LevelData getLevelData(final SkillType skillType) {
        return this.upgrades.getOrDefault(skillType, new LevelData(skillType, 0, Collections.emptyMap()));
    }
    
    @JsonGetter("upgrades")
    public List<LevelData> getUpgrades() {
        return new ArrayList<LevelData>(this.upgrades.values());
    }
    
    @JsonSetter("upgrades")
    private void setUpgrades(final List<LevelData> levels) {
        this.upgrades.clear();
        for (final LevelData levelData : levels) {
            this.upgrades.put(levelData.skillType(), levelData);
        }
    }
    
    public boolean saveAllEnabled() {
        return false;
    }
    
    public boolean reload() {
        load();
        return true;
    }
    
    @Generated
    public int getUltimateSkillCost() {
        return this.ultimateSkillCost;
    }
    
    @Generated
    public int getCustomModelDataOnCooldown() {
        return this.customModelDataOnCooldown;
    }
    
    @Generated
    public Message getMessageNoExpLevelsForUpgrade() {
        return this.messageNoExpLevelsForUpgrade;
    }
    
    @Generated
    public Message getMessageNoGemsForUpgrade() {
        return this.messageNoGemsForUpgrade;
    }
}
